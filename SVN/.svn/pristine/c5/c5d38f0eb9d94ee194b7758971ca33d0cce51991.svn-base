package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.OntType;
import com.nettom.ace.ucmdb.domain.repository.catalog.OntTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class OntTypeService extends UcmdbGenericEntityService<OntType, String, OntTypeRepository> {
	public OntType findOntTypeByName(String name) {
		return getRepository().findByName(name);
	}
}
