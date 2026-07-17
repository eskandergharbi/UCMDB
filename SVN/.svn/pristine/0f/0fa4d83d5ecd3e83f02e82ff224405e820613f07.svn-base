package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;
import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfRoutingProtocol;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface OspfRoutingProtocolRepository extends UcmdbAbstractEntityRepository<OspfRoutingProtocol, String> {

	List<OspfRoutingProtocol> findByRouterIdAndVersionId(String routerId, String versionId);

	List<OspfRoutingProtocol> findByNodeIdAndVersionId(String nodeId, String versionId);

	Optional<OspfRoutingProtocol> findByProcessId(int processId);
	
	Optional<OspfRoutingProtocol> findByIdAndVersionId(String id, String versionId);
}
