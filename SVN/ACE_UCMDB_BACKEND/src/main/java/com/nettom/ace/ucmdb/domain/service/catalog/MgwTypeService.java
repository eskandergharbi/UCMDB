package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.MgwType;
import com.nettom.ace.ucmdb.domain.repository.catalog.MgwTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class MgwTypeService extends UcmdbGenericEntityService<MgwType, String, MgwTypeRepository> {

	public MgwType findMgwTypeByName(String name) {
		return getRepository().findMgwTypeByName(name);
	}
	
}
