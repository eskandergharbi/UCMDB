package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;
import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMap;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface RouteMapRepository extends UcmdbAbstractEntityRepository<RouteMap, String>{

	List<RouteMap> findByVersionIdAndNodeId(String versionId, String nodeId);
	Optional<RouteMap> findByVersionIdAndId(String versionId, String id);
}
