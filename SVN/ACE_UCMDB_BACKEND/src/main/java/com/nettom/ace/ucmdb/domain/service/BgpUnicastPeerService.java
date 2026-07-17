package com.nettom.ace.ucmdb.domain.service;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BgpUnicastPeer;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.QBgpUnicastPeer;
import com.nettom.ace.ucmdb.domain.repository.version.BgpUnicastPeerRepository;

@Service
public class BgpUnicastPeerService extends UcmdbGenericEntityService<BgpUnicastPeer, String, BgpUnicastPeerRepository> {
	@Autowired
	IPDataService ipDataService;

	public Collection<BgpUnicastPeer> findByUnicastAttributesFamilyId(String unicastAttributesFamilyId) {
		return getRepository().findByUnicastAttributesFamilyId(unicastAttributesFamilyId);
	}

	@Transactional
	public void delete(BgpUnicastPeer peer) {
		getRepository().delete(peer);
	}

	// validation is done beforehand
	@Transactional
	public BgpUnicastPeer saveBgpUnicastPeer(BgpUnicastPeer peer, String versionId) throws UcmdbException {
		if (peer.getId() == null)
			peer.setId(getIdStatic());
		return getRepository().save(peer);
	}

//	// TODO
//	public boolean validatePeer(BgpUnicastPeer peer, String versionId) throws UcmdbException {
//		if (!ipDataService.doesIpExit(peer.getPeer(), versionId))
//			throw new UcmdbException("Ip does not exist");
//
//		return true;
//	}
	
	public boolean isDuplicate(BgpUnicastPeer peer) {
		QBgpUnicastPeer unicastPeer = QBgpUnicastPeer.bgpUnicastPeer;
		return getRepository().exists(unicastPeer.value.eq(peer.getValue())
				.and(unicastPeer.peerCommand.eq(peer.getPeerCommand()))
				.and(unicastPeer.peer.eq(peer.getPeer()))
				.and(unicastPeer.unicastAttributesFamilyId.eq(peer.getUnicastAttributesFamilyId())));
	}
}
