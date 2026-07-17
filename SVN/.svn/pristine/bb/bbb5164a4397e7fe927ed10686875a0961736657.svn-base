package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.SgsnType;
import com.nettom.ace.ucmdb.domain.repository.catalog.SgsnTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class SgsnTypeService extends UcmdbGenericEntityService<SgsnType, String, SgsnTypeRepository> {
	
	public SgsnType findByName(String name) {
		return getRepository().findByName(name);
	}
}
