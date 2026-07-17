package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.StaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface StaticRoutingProtocolRepository extends UcmdbAbstractEntityRepository<StaticRoutingProtocol, String>{

	List<StaticRoutingProtocol> findByGlobalStaticRoutingProtocolIdAndVersionId(String globalStaticRoutingProtocolI,String versionId);

}
