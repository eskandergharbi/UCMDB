package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvManufacturer;
import com.nettom.ace.ucmdb.domain.repository.catalog.InvManufacturerRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvManufacturerService extends UcmdbGenericEntityService<InvManufacturer, String, InvManufacturerRepository> {
	
	public InvManufacturer findById(String id) {
		return getRepository().findById(id).orElse(null);
	}
}
