package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRepeater;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvRepeater;
import com.nettom.ace.ucmdb.domain.repository.view.InvRepeaterRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvRepeaterService extends UcmdbGenericEntityService<InvRepeater, String, InvRepeaterRepository>{

	public InvRepeater findByObjectIdAndVersionId(String elementObjectId, String selectedVersionId) {
		return findAnyMatching(QInvRepeater.invRepeater.objectId.eq(elementObjectId).and(QInvRepeater.invRepeater.versionId.eq(selectedVersionId))).stream().findAny().orElse(null);
	}
	
}
