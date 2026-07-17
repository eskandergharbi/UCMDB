package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.autoimporter.NetworkElementDump;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface NetworkElementDumpRepository extends UcmdbAbstractEntityRepository<NetworkElementDump, String>{

	List<NetworkElementDump> findByVersionIdAndNodeId(String versionId, String nodeId);

}
