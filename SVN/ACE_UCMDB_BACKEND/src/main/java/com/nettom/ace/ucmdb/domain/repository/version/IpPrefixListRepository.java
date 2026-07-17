package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;
import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.mpls.route.map.IpPrefixList;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface IpPrefixListRepository extends UcmdbAbstractEntityRepository<IpPrefixList, String>{

	List<IpPrefixList> findByVersionIdAndNodeId(String versionId, String nodeId);
	Optional<IpPrefixList> findByVersionIdAndId(String versionId, String id);
	Optional<IpPrefixList> findByNameAndVersionIdAndNodeId(String name, String versionId, String id);
}
