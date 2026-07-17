#!/usr/bin/env groovy
/**
 * System Groovy script (pre-step) — fixed to avoid ArrayStoreException by converting
 * command list elements to plain java.lang.String before ProcessBuilder.
 *
 * Behavior:
 * - Creates SQL files for oracle and mysql to insert DB version.
 * - svn add --force and svn commit the two files.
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

    if (!workspace) {
        throw new IllegalStateException("WORKSPACE environment variable is not set.")
    }
    if (!aceVer) {
        throw new IllegalArgumentException("ace_ucmdb_version environment variable is not set.")
    }

    println "Workspace: ${workspace}"
    println "ace_ucmdb_version: ${aceVer}"

    def versionValue = "UCMDB ${aceVer}"
    println "Computed version value: ${versionValue}"

    // Target directories
    def basePath = new File(workspace, "ACE_UCMDB_MODEL/src/main/resources/database/${aceVer}")
    def oracleDir = new File(basePath, "oracle")
    def mysqlDir  = new File(basePath, "mysql")

    [oracleDir, mysqlDir].each { d ->
        if (!d.exists()) {
            if (!d.mkdirs()) {
                throw new IOException("Failed to create directory: ${d.absolutePath}")
            }
            println "Created directory: ${d.absolutePath}"
        } else {
            println "Directory exists: ${d.absolutePath}"
        }
    }

    def oracleFile = new File(oracleDir, "insert_db_version_oracle.sql")
    def mysqlFile  = new File(mysqlDir,  "insert_db_version_mysql.sql")

    def oracleSql = "INSERT INTO database_version(version, modification_date) VALUES ('${versionValue}', SYSDATE);"
    def mysqlSql  = "INSERT INTO database_version(version, modification_date) VALUES ('${versionValue}', NOW());"

    oracleFile.withWriter('UTF-8') { w ->
        w.println("-- Oracle: insert db version ${versionValue}")
        w.println(oracleSql)
    }
    mysqlFile.withWriter('UTF-8') { w ->
        w.println("-- MySQL: insert db version ${versionValue}")
        w.println(mysqlSql)
    }

    println "Wrote files:"
    println " - ${oracleFile.absolutePath}"
    println " - ${mysqlFile.absolutePath}"

    // runCmd: converts all cmd parts to java.lang.String (avoids GString -> ArrayStoreException)
    def runCmd = { List cmdList, File workingDir = new File(workspace) ->
        // Normalize each element to String and replace null with empty string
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

    // Ensure svn is available
    def svnCheck = runCmd(['svn', '--version'])
    if (svnCheck.exitCode != 0) {
        println svnCheck.output
        throw new IllegalStateException("svn CLI not available")
    }
    println "svn found: " + (svnCheck.output ? svnCheck.output.readLines().getAt(0) : "version output empty")

    def filesToAdd = [oracleFile.absolutePath, mysqlFile.absolutePath]

    def addCmd = ['svn', 'add', '--force'] + filesToAdd
    def addResult = runCmd(addCmd)
    println addResult.output
    if (addResult.exitCode != 0) {
        println "svn add returned ${addResult.exitCode}, continuing (may already be versioned)"
    }

    def commitMessage = "Add DB version ${versionValue}"
    // Ensure commit message is a plain String
    def commitCmd = ['svn', 'commit', '-m', commitMessage.toString()] + filesToAdd
    def commitResult = runCmd(commitCmd)
    println commitResult.output
    if (commitResult.exitCode != 0) {
        throw new IllegalStateException("svn commit failed with exit code ${commitResult.exitCode}")
    }

    println "SVN commit successful."
} catch (Throwable t) {
    println "ERROR: ${t.class.name}: ${t.message}"
    if (t?.stackTrace) {
        println "Stacktrace:"
        t.stackTrace.each { println "  at ${it}" }
    }
    throw t
}