package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.MscType;
import com.nettom.ace.ucmdb.domain.repository.catalog.MscTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class MscTypeService extends UcmdbGenericEntityService<MscType, String, MscTypeRepository> {

	public MscType findByName(String typeName) {
		return getRepository().findByNameIgnoreCase(typeName);
	}
	
}
