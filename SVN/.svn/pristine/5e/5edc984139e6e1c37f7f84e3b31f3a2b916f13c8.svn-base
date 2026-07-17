package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.DxxType;
import com.nettom.ace.ucmdb.domain.repository.catalog.DxxTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class DxxTypeService extends UcmdbGenericEntityService<DxxType, String, DxxTypeRepository> {

	public DxxType findByName(String name) {
		return getRepository().findByName(name);
	}
	
	public DxxType findById(String id) {
		return getRepository().findById(id).orElse(null);
	}
	
}
