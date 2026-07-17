package com.nettom.ace.ucmdb.domain.service;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BgpUnicastPeer;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BgpVplsPeer;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.QBgpVplsPeer;
import com.nettom.ace.ucmdb.domain.repository.version.BgpVplsPeerRepository;

@Service
public class BgpVplsPeerService extends UcmdbGenericEntityService<BgpVplsPeer, String, BgpVplsPeerRepository> {
	@Autowired
	IPDataService ipDataService;

	public Collection<BgpVplsPeer> findByVplsAttributesFamilyId(String vplsAttributesFamilyId) {
		return getRepository().findByVplsAttributesFamilyId(vplsAttributesFamilyId);
	}

	@Transactional
	public void delete(BgpVplsPeer peer) {
		getRepository().delete(peer);
	}

	// TODO
	@Transactional
	public BgpVplsPeer saveBgpVplsPeer(BgpVplsPeer peer, String versionId) throws UcmdbException {
//			validatePeer(peer, versionId);
		if (peer.getId() == null)
			peer.setId(getIdStatic());
		return getRepository().save(peer);
	}

	// TODO
	public boolean validatePeer(BgpUnicastPeer peer, String versionId) throws UcmdbException {
		if (!ipDataService.doesIpExit(peer.getPeer(), versionId))
			throw new UcmdbException("Ip does not exist");

		return true;
	}
	
	public boolean isDuplicate(BgpVplsPeer peer) {
		QBgpVplsPeer vplsPeer = QBgpVplsPeer.bgpVplsPeer;
		return getRepository().exists(vplsPeer.value.eq(peer.getValue())
				.and(vplsPeer.peerCommand.eq(peer.getPeerCommand()))
				.and(vplsPeer.peer.eq(peer.getPeer()))
				.and(vplsPeer.vplsAttributesFamilyId.eq(peer.getVplsAttributesFamilyId())));
	}
}
