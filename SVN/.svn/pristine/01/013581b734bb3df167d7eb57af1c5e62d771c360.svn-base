package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.GNodeBType;
import com.nettom.ace.ucmdb.domain.model.catalog.QGNodeBType;
import com.nettom.ace.ucmdb.domain.repository.catalog.GNodeBTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class GNodeBTypeService extends UcmdbGenericEntityService<GNodeBType, String, GNodeBTypeRepository> {
	
	public GNodeBType findGNodeBTypeByName(String name) {
		return findAnyMatching(QGNodeBType.gNodeBType.name.eq(name))
				.stream()
				.findAny()
				.orElse(null);
	}
}
