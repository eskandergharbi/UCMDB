package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.MultiTechnologyAccessType;
import com.nettom.ace.ucmdb.domain.repository.catalog.MultiTechnologyAccessTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class MultiTechnologyAccessTypeService extends UcmdbGenericEntityService<MultiTechnologyAccessType, String, MultiTechnologyAccessTypeRepository> {

	public MultiTechnologyAccessType findByName(String name) {
		return getRepository().findByName(name);
		
	}
	
}
