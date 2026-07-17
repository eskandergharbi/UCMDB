package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Optional;
import java.util.Vector;

import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface IPDataRepository extends UcmdbAbstractEntityRepository<IPData, String>{

	Vector<IPData> findByNodeIdAndVersionId(String nodeId, String versionId);

	IPData findByVersionIdAndIpAddress(String versionId, String ipAddress);
	Optional<IPData> findByVersionIdAndId(String versionId,String id);
}
