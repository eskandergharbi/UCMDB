package com.nettom.ace.ucmdb.domain.repository.version;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPRoutingProtocol;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface BGPRoutingProtocolRepository extends UcmdbAbstractEntityRepository<BGPRoutingProtocol, String>{

	BGPRoutingProtocol findByRouterIdAndVersionId(String routerId, String versionId);
	BGPRoutingProtocol findByNodeIdAndVersionId(String nodeId, String versionId);
}
