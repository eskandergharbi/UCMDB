package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.MfsType;
import com.nettom.ace.ucmdb.domain.repository.catalog.MfsTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class MfsTypeService extends UcmdbGenericEntityService<MfsType, String, MfsTypeRepository> {

	public MfsType findMfsTypeByName(String name) {
		return getRepository().findMfsTypeByName(name);
	}
	
}
