package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.GlobalStaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.repository.version.GlobalStaticRoutingProtocolRepository;

@Service
public class GlobalStaticRoutingProtocolService  extends UcmdbGenericEntityService<GlobalStaticRoutingProtocol, String, GlobalStaticRoutingProtocolRepository>{

	public GlobalStaticRoutingProtocol findByNodeIdAndVersionId(String nodeId, String versionId) {
		return getRepository().findByNodeIdAndVersionId(nodeId,versionId);
	}

}
