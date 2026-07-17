package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.TrauBoardType;
import com.nettom.ace.ucmdb.domain.repository.catalog.TrauBoardTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class TrauBoardTypeService extends UcmdbGenericEntityService<TrauBoardType, String, TrauBoardTypeRepository> {
	
	public TrauBoardType findTrauBoardTypeByName(String name) {
		return getRepository().findTrauBoardTypeByName(name);
	}
	
}
