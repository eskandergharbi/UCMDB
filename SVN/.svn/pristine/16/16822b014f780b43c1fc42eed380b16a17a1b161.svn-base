package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.SmartExtensionType;
import com.nettom.ace.ucmdb.domain.repository.catalog.SmartExtensionTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class SmartExtensionTypeService extends UcmdbGenericEntityService<SmartExtensionType, String, SmartExtensionTypeRepository> {

	public SmartExtensionType findByName(String name) {
		return getRepository().findByName(name);
	}

	public SmartExtensionType findById(String id) {
		return getRepository().findById(id).orElse(null);
	}
	
}
