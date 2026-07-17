package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Collection;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPPeer;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface BGPPeerRepository extends UcmdbAbstractEntityRepository<BGPPeer, String> {
	Collection<BGPPeer> findByBgpId(String bgpId);
}
