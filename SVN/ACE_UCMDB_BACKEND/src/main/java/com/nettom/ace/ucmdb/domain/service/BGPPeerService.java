package com.nettom.ace.ucmdb.domain.service;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPPeer;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.QBGPPeer;
import com.nettom.ace.ucmdb.domain.repository.version.BGPPeerRepository;
import com.querydsl.core.BooleanBuilder;

@Service
public class BGPPeerService extends UcmdbGenericEntityService<BGPPeer, String, BGPPeerRepository> {
	@Autowired
	IPDataService ipDataService;

	public Collection<BGPPeer> findByBgpId(String bgpId) {
		return getRepository().findByBgpId(bgpId);
	}

	@Transactional
	public void delete(BGPPeer peer) {
		getRepository().delete(peer);
	}

	// TODO
	@Transactional
	public BGPPeer saveBGPPeer(BGPPeer peer, String versionId) throws UcmdbException {
//		validatePeer(peer, versionId);
		if (peer.getId() == null)
			peer.setId(getIdStatic());
		return getRepository().save(peer);
	}

	// TODO
	public boolean validatePeer(BGPPeer peer, String versionId) throws UcmdbException {
		if (!ipDataService.doesIpExit(peer.getPeer(), versionId))
			throw new UcmdbException("Ip does not exist");

		return true;
	}

	 public boolean isDuplicate(BGPPeer peer) {

	        QBGPPeer bgpPeer = QBGPPeer.bGPPeer;
	        BooleanBuilder where = new BooleanBuilder();

	        where.and(bgpPeer.peer.eq(peer.getPeer()));
	        where.and(bgpPeer.peerCommand.eq(peer.getPeerCommand()));
	        where.and(bgpPeer.bgpId.eq(peer.getBgpId()));

	        // value can be null
	        if (peer.getValue() != null) {
	            where.and(bgpPeer.value.eq(peer.getValue()));
	        } else {
	            where.and(bgpPeer.value.isNull());
	        }

	        // vpnv4FamilyId can be null
	        if (peer.getVpnv4FamilyId() != null) {
	            where.and(bgpPeer.vpnv4FamilyId.eq(peer.getVpnv4FamilyId()));
	        } else {
	            where.and(bgpPeer.vpnv4FamilyId.isNull());
	        }

	        return getRepository().exists(where);
	    }
}
