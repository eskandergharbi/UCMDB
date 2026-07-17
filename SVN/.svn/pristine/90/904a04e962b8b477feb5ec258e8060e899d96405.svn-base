package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.MssType;
import com.nettom.ace.ucmdb.domain.model.catalog.QMssType;
import com.nettom.ace.ucmdb.domain.repository.catalog.MssTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class MssTypeService extends UcmdbGenericEntityService<MssType, String, MssTypeRepository> {

	
	public MssType findById(String id) {
 		return findAnyMatching(QMssType.mssType.id.eq(id)).stream().findAny().orElse(null);
	}

	public MssType findMssTypeByName(String name) {
		return getRepository().findMssTypeByName(name);
	}
}
