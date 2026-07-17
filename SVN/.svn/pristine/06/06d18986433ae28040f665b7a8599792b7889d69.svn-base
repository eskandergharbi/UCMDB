package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisRoutingProtocol;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface IsisRoutingProtocolRepository extends UcmdbAbstractEntityRepository<IsisRoutingProtocol, String>{

	List<IsisRoutingProtocol> findByRouterIdAndVersionId(String routerI, String versionId);
	List<IsisRoutingProtocol> findByNodeIdAndVersionId(String nodeId, String versionId);
}
