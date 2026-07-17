package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.SRanControllerType;
import com.nettom.ace.ucmdb.domain.repository.catalog.SRanControllerTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class SRanControllerTypeService extends UcmdbGenericEntityService<SRanControllerType, String, SRanControllerTypeRepository> {
	public SRanControllerType findByName(String name) {
		return getRepository().findByName(name).orElse(null);
	}
}
