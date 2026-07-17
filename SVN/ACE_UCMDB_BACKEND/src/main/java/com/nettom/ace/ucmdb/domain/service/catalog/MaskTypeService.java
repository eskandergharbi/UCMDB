package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.transmission.MaskType;
import com.nettom.ace.ucmdb.domain.repository.catalog.MaskTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class MaskTypeService extends UcmdbGenericEntityService<MaskType, String, MaskTypeRepository> {

	public MaskType findByName(String name) {
		return getRepository().findByName(name).orElse(null);
	}
}
