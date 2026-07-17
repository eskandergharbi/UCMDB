package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.CoreelementType;
import com.nettom.ace.ucmdb.domain.repository.catalog.CoreelementTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class CoreelementTypeService extends UcmdbGenericEntityService<CoreelementType, String, CoreelementTypeRepository> {

	public CoreelementType findByName(String type) {
		return getRepository().findByNameIgnoreCase(type);
	}
	
}
