package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.transmission.SpliceModuleType;
import com.nettom.ace.ucmdb.domain.repository.catalog.SpliceModuleTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class SpliceModuleTypeService extends UcmdbGenericEntityService<SpliceModuleType, String, SpliceModuleTypeRepository> {

	public SpliceModuleType findByName(String name) {
		return getRepository().findByName(name).orElse(null);
	}
}