package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.network.InvCoaxCable;
import com.nettom.ace.ucmdb.domain.repository.view.InvCoaxCableRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvCoaxCableService extends UcmdbGenericEntityService<InvCoaxCable, String, InvCoaxCableRepository> {
	
	
	public InvCoaxCable findByNameAndVersionId(String elementObjectId, String selectedVersionId) {
		return getRepository().findByNameAndVersionId(elementObjectId, selectedVersionId);
	}
	
}
