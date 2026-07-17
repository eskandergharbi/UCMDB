package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.mpls.route.map.IfMatchRouteMapCommand;
import com.nettom.ace.ucmdb.domain.repository.IfMatchRouteMapCommandRepository;

@Service
public class IfMatchRouteMapCommandService
		extends UcmdbGenericEntityService<IfMatchRouteMapCommand, String, IfMatchRouteMapCommandRepository> {

}
