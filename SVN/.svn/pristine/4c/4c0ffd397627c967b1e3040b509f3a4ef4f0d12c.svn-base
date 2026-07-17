package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.TrauType;
import com.nettom.ace.ucmdb.domain.repository.catalog.TrauTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class TrauTypeService extends UcmdbGenericEntityService<TrauType, String, TrauTypeRepository> {

	public TrauType findTrauTypeByName(String name) {
		return getRepository().findTrauTypeByName(name);
	}
	
}
