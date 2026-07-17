package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.MduType;
import com.nettom.ace.ucmdb.domain.repository.catalog.MduTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class MduTypeService extends UcmdbGenericEntityService<MduType, String, MduTypeRepository> {
	
	public MduType findMduTypeByName(String name) {
		return getRepository().findMduTypeByName(name).orElse(null);
	}
}
