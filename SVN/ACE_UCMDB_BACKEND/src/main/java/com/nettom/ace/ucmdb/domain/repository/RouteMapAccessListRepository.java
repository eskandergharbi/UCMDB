package com.nettom.ace.ucmdb.domain.repository;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMapAccessList;

public interface RouteMapAccessListRepository extends UcmdbAbstractEntityRepository<RouteMapAccessList, String> {
	List<RouteMapAccessList> findByAccessListAndVersionId(String accessList, String versionId);
}
