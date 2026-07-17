package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.MmeType;
import com.nettom.ace.ucmdb.domain.repository.catalog.MmeTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class MmeTypeService extends UcmdbGenericEntityService<MmeType, String, MmeTypeRepository> {

	public MmeType findMmeTypeByName(String name) {
		return getRepository().findMmeTypeByName(name);
	}
	
}
