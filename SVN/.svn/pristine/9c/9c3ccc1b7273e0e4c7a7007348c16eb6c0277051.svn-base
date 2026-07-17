package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.gsm.PcuCard;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QPcuCard;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.repository.version.PcuCardRepository;

@Service
public class PcuCardService extends UcmdbGenericEntityService<PcuCard, String, PcuCardRepository>{

	public void deletePcuCard(InvNode invNode,String versionId) {
		//  to be implemeted later 
		// 
	}
	
	public void removeSgsnsForPcuCard(String sgsnId){
		List<PcuCard> pcuCards = findAnyMatching(QPcuCard.pcuCard.sgsn.eq(sgsnId));
		if(pcuCards != null) {
			for(PcuCard pcuCard :pcuCards) {
				pcuCard.setSgsn(null);
				save(pcuCard);
			}
		}
	}
	
	public PcuCard findById(String id) {
		return getRepository().findById(id).orElse(null);
	}

	public PcuCard findByVersionIdAndElementId(String versionId, String elementId) {
		return findAnyMatching(QPcuCard.pcuCard.objectId.eq(elementId))
				.stream()
				.findFirst()
				.orElse(null);
	}
}
