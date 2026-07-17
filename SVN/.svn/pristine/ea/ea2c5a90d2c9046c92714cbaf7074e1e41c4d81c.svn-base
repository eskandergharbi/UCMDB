package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.RouterType;
import com.nettom.ace.ucmdb.domain.repository.catalog.RouterTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class RouterTypeService extends UcmdbGenericEntityService<RouterType, String, RouterTypeRepository> {

	public RouterType findByName(String catalogTypeName) {
 		return getRepository().findByName(catalogTypeName);
	}

	public RouterType findById(String id) {
		return getRepository().findById(id).orElse(null);
	}
	
}
