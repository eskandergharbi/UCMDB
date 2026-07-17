package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.SgwType;
import com.nettom.ace.ucmdb.domain.repository.catalog.SgwTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class SgwTypeService extends UcmdbGenericEntityService<SgwType, String, SgwTypeRepository> {
	
	public SgwType findSgwTypeByName(String name) {
		return getRepository().findSgwTypeByName(name);
	}
}
