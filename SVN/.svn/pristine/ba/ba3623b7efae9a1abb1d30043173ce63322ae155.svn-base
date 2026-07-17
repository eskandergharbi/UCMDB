package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperCable;
import com.nettom.ace.ucmdb.domain.repository.view.InvCopperCableRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvCopperCableService extends UcmdbGenericEntityService<InvCopperCable, String, InvCopperCableRepository> {

	public InvCopperCable findByNameAndVersionId(String elementObjectId, String selectedVersionId) {
		return getRepository().findByNameAndVersionId(elementObjectId, selectedVersionId);
	}
	
}
