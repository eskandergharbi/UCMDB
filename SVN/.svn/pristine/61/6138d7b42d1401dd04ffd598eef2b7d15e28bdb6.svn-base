package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.ipaddress.IPDataV6;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface IPDataV6Repository extends UcmdbAbstractEntityRepository<IPDataV6, String>{

	List<IPDataV6> findByVersionIdAndId(String versionId, String id);

	IPDataV6 findByVersionIdAndIpAddress(String versionId, String ipAddress);
	
	List<IPDataV6> findByVersionIdAndNodeId(String versionId, String nodeId);
}
