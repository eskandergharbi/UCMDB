package com.nettom.ace.ucmdb.domain.repository.version;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.GlobalStaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface GlobalStaticRoutingProtocolRepository extends UcmdbAbstractEntityRepository<GlobalStaticRoutingProtocol, String>{

	GlobalStaticRoutingProtocol findByNodeIdAndVersionId(String nodeId, String versionId);

}
