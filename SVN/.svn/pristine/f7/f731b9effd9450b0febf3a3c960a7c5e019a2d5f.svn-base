package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;
import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.mpls.route.map.AccessList;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface AccessListRepository extends UcmdbAbstractEntityRepository<AccessList, String>{

	List<AccessList> findByVersionIdAndNodeId(String versionId, String nodeId);
	Optional<AccessList> findByVersionIdAndId(String versionId, String id);
	Optional<AccessList> findByIdentifierAndVersionIdAndNodeId(String identifier, String versionId, String id);
}
