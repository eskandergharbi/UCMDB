#!/usr/bin/env groovy
/**
 * Post-build System Groovy script with fallback to 'svn mkdir' on repository if WC parents are missing.
 *
 * - Computes next version from ace_ucmdb_version.
 * - Creates database/{nextVersion}/oracle and /mysql with .keep files locally.
 * - Attempts to add/commit via working-copy svn add/commit (adding missing parents top-down).
 * - If WC commit fails, falls back to creating the directories directly in the repository using svn mkdir <URL> (-m message).
 *
 * Run as "Execute system Groovy script".
 */

try {
    if (!(this.binding.hasVariable('build') && this.binding.hasVariable('listener'))) {
        throw new IllegalStateException("This script must run as a System Groovy script where 'build' and 'listener' are bound.")
    }

    def env = build.getEnvironment(listener)
    def workspace = env['WORKSPACE']
    def aceVer = env['ace_ucmdb_version'] ?: env['ACE_UCMDB_VERSION']

    if (!workspace) throw new IllegalStateException("WORKSPACE not set")
    if (!aceVer) throw new IllegalArgumentException("ace_ucmdb_version not set")

    println "Current ace_ucmdb_version: ${aceVer}"

    def computeNextVersion = { String v ->
        def parts = v.tokenize('.')
        if (parts.size() == 0) return v + ".1"
        def last = parts[-1]
        try {
            def num = Integer.parseInt(last)
            parts[-1] = (num + 1).toString()
            return parts.join('.')
        } catch (NumberFormatException e) {
            return v + ".1"
        }
    }

    def nextVersion = computeNextVersion(aceVer)
    println "Computed next version: ${nextVersion}"

    def basePath = new File(workspace, "ACE_UCMDB_MODEL/src/main/resources/database/${nextVersion}")
    def oracleDir = new File(basePath, "oracle")
    def mysqlDir  = new File(basePath, "mysql")

    def ensureDirAndKeep = { File dir ->
        if (!dir.exists()) {
            if (!dir.mkdirs()) throw new IOException("Failed to create ${dir.absolutePath}")
            println "Created: ${dir.absolutePath}"
        } else {
            println "Exists: ${dir.absolutePath}"
        }
        def keep = new File(dir, ".keep")
        if (!keep.exists()) {
            keep.withWriter('UTF-8') { w -> w.println("# Placeholder for ${nextVersion}") }
            println "Created: ${keep.absolutePath}"
        } else {
            println "Keep exists: ${keep.absolutePath}"
        }
        return keep
    }

    def keep1 = ensureDirAndKeep(oracleDir)
    def keep2 = ensureDirAndKeep(mysqlDir)

    // Normalized runCmd (convert all elements to java.lang.String)
    def runCmd = { List cmdList, File workingDir = new File(workspace) ->
        def normalized = cmdList.collect { it == null ? "" : it.toString() }
        println "Running: ${normalized.join(' ')} (cwd: ${workingDir.absolutePath})"
        def pb = new ProcessBuilder(normalized)
        pb.directory(workingDir)
        pb.redirectErrorStream(true)
        def proc = pb.start()
        def out = new StringBuilder()
        proc.inputStream.withReader { r -> r.eachLine { line -> out.append(line).append(System.lineSeparator()) } }
        int exit = proc.waitFor()
        return [exitCode: exit, output: out.toString()]
    }

    // Verify svn available
    def svnCheck = runCmd(['svn', '--version'])
    if (svnCheck.exitCode != 0) {
        println svnCheck.output
        throw new IllegalStateException("svn CLI not available")
    }
    println "svn found: " + (svnCheck.output ? svnCheck.output.readLines().getAt(0) : "version output empty")

    // Helper: find nearest versioned ancestor for a given file/dir
    def findNearestVersionedAncestor = { File f ->
        File cur = f
        while (cur != null) {
            def info = runCmd(['svn', 'info', cur.absolutePath], new File(workspace))
            if (info.exitCode == 0) {
                // parse the URL line
                def urlLine = info.output.readLines().find { it.startsWith('URL:') }
                def url = urlLine ? urlLine.substring('URL:'.length()).trim() : null
                return [file: cur, url: url]
            }
            if (cur.absolutePath == new File(workspace).absolutePath) break
            cur = cur.getParentFile()
        }
        return null
    }

    // Helper: add missing parents top-down between ancestor (exclusive) and target (inclusive)
    def addMissingParents = { File target ->
        def anc = findNearestVersionedAncestor(target)
        File ancestorFile = null
        if (anc == null) {
            ancestorFile = new File(workspace)
            println "No versioned ancestor found; treating workspace as ancestor: ${ancestorFile}"
        } else {
            ancestorFile = anc.file
            println "Nearest versioned ancestor: ${ancestorFile.absolutePath} (URL: ${anc.url})"
        }

        // collect path segments from after ancestor to target
        def stack = []
        File cur = target
        while (cur != null && cur.absolutePath != ancestorFile.absolutePath) {
            stack << cur
            cur = cur.parentFile
        }
        stack.reverse(true) // top-down
        stack.each { File dirToAdd ->
            def info = runCmd(['svn', 'info', dirToAdd.absolutePath])
            if (info.exitCode == 0) {
                println "Already versioned: ${dirToAdd.absolutePath}"
            } else {
                println "Adding to svn (wc): ${dirToAdd.absolutePath}"
                def addRes = runCmd(['svn', 'add', '--force', dirToAdd.absolutePath])
                println addRes.output
                if (addRes.exitCode != 0) {
                    println "Warning: svn add returned ${addRes.exitCode} for ${dirToAdd.absolutePath}"
                }
            }
        }
    }

    // Try WC approach first
    println "Attempting to add parents and commit from working copy..."
    addMissingParents(oracleDir)
    addMissingParents(mysqlDir)

    def filesToAdd = [keep1.absolutePath, keep2.absolutePath]
    def addResult = runCmd(['svn', 'add', '--force'] + filesToAdd)
    println addResult.output
    if (addResult.exitCode != 0) {
        println "svn add returned ${addResult.exitCode}, continuing to commit attempt"
    }

    def commitMessage = "Create DB script folder for next version ${nextVersion}"
    def commitCmd = ['svn', 'commit', '-m', commitMessage.toString()] + filesToAdd
    def commitResult = runCmd(commitCmd)
    println commitResult.output

    if (commitResult.exitCode == 0) {
        println "SVN commit successful via working copy."
        return
    } else {
        println "WC commit failed (exit ${commitResult.exitCode}). Falling back to repository mkdir approach."
    }

    // FALLBACK: create directories directly in repository using svn mkdir <URL>
    // Determine ancestor URL and repository root to compute target URLs
    def anyAnc = findNearestVersionedAncestor(new File(workspace))
    if (anyAnc == null || !anyAnc.url) {
        println "Cannot determine repository URL from workspace; aborting fallback. Please run 'svn info' manually in workspace to inspect."
        throw new IllegalStateException("Cannot determine repository URL for fallback")
    }
    // We'll use the URL of the nearest versioned ancestor under ACE_UCMDB_MODEL/src/main/resources/database,
    // but to be robust, compute parent path segments relative to that ancestor.
    // Find the path on repository for the basePath's parent that exists in repo.
    def dbRootRelPath = "ACE_UCMDB_MODEL/src/main/resources/database"
    // find URL of dbRoot (if versioned) by walking up from basePath until match
    def ancForBase = findNearestVersionedAncestor(basePath)
    if (ancForBase == null || !ancForBase.url) {
        println "No versioned ancestor found for basePath (${basePath}). Using workspace ancestor URL: ${anyAnc.url}"
    }

    // We'll compute target URLs relative to ancestorFile/url of the nearest versioned ancestor we found earlier (anyAnc)
    def ancestorFile = anyAnc.file
    def ancestorUrl  = anyAnc.url

    // Build relative path from ancestorFile to each target dir, then append to ancestorUrl
    def buildUrlFor = { File target ->
        // Get list of path parts from ancestorFile to target
        def parts = []
        File cur = target
        while (cur != null && cur.absolutePath != ancestorFile.absolutePath) {
            parts << cur.name
            cur = cur.parentFile
        }
        if (cur == null) {
            // ancestorFile is not actually an ancestor; fallback to appending full relative path under workspace
            // compute relative path from workspace to target
            def ws = new File(workspace).toURI()
            def tgt = target.toURI()
            def rel = ws.relativize(tgt).path // may include forward slashes
            return ancestorUrl + "/" + rel.replaceAll("^/+", "")
        }
        parts.reverse(true)
        def relPath = parts.join('/')
        return ancestorUrl + "/" + relPath
    }

    def urlOracle = buildUrlFor(oracleDir)
    def urlMysql  = buildUrlFor(mysqlDir)
    println "Fallback target repository URLs:"
    println " - oracle: ${urlOracle}"
    println " - mysql : ${urlMysql}"

    // Try to use svn mkdir --parents if available
    def mkdirCmd = ['svn', 'mkdir', '--parents', urlOracle, urlMysql, '-m', "Create DB script folder for next version ${nextVersion}"]
    def mkdirResult = runCmd(mkdirCmd, new File(workspace))
    println mkdirResult.output
    if (mkdirResult.exitCode == 0) {
        println "SVN mkdir --parents succeeded; repository directories created."
        return
    } else {
        println "svn mkdir --parents failed (exit ${mkdirResult.exitCode}). Trying top-down mkdir per URL (may create multiple commits)."
        // Attempt top-down creation for each URL: create parent segments progressively
        def createUrlTopDown = { String url ->
            // split path segments
            def uri = new URI(url)
            def base = uri.getScheme() + "://" + uri.getHost()
            // we will simply call svn mkdir --parents for each URL separately without assuming --parents exists:
            def cmd = ['svn', 'mkdir', url, '-m', "Create DB script folder for next version ${nextVersion}"]
            def res = runCmd(cmd)
            println res.output
            return res.exitCode == 0
        }
        def ok1 = createUrlTopDown(urlOracle)
        def ok2 = createUrlTopDown(urlMysql)
        if (ok1 || ok2) {
            println "At least one svn mkdir succeeded. You may want to check repository to verify both directories."
            return
        } else {
            throw new IllegalStateException("Repository mkdir fallback failed for both URLs.")
        }
    }

} catch (Throwable t) {
    println "ERROR: ${t.class.name}: ${t.message}"
    t?.stackTrace?.each { println "  at ${it}" }
    throw t
}