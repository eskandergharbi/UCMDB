package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.GgsnType;
import com.nettom.ace.ucmdb.domain.repository.catalog.GgsnTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class GgsnTypeService extends UcmdbGenericEntityService<GgsnType, String, GgsnTypeRepository> {

	public GgsnType findByName(String name) {
		return getRepository().findByName(name);
	}
	
}
