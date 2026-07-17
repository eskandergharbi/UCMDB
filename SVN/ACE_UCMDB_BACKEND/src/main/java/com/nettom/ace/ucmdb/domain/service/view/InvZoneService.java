package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.InvZone;
import com.nettom.ace.ucmdb.domain.repository.view.InvZoneRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvZoneService extends UcmdbGenericEntityService<InvZone, String, InvZoneRepository> {
	
	public InvZone findByName(String name) {
		return getRepository().findByName(name);
	}
	
	public InvZone findByObjectId(String objectId) {
		return getRepository().findByObjectId(objectId);
	}
}
