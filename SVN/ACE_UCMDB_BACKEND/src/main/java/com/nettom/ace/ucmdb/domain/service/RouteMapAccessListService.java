package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMapAccessList;
import com.nettom.ace.ucmdb.domain.repository.RouteMapAccessListRepository;

@Service
public class RouteMapAccessListService
		extends UcmdbGenericEntityService<RouteMapAccessList, String, RouteMapAccessListRepository> {

	List<RouteMapAccessList> findByAccessListAndVersionId(String accessList, String versionId){
		return getRepository().findByAccessListAndVersionId(accessList, versionId);
	}
}
