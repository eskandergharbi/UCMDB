package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.QRncType;
import com.nettom.ace.ucmdb.domain.model.catalog.RncType;
import com.nettom.ace.ucmdb.domain.repository.catalog.RncTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class RncTypeService extends UcmdbGenericEntityService<RncType, String, RncTypeRepository> {
	
	public RncType findByRoleTypeContainer(String roleTypeContainer) {
		if(roleTypeContainer == null)
			return null;
		return getRepository().findByRoleTypeContainer(roleTypeContainer);
	}

	public RncType findByName(String name) {
		return getJPAQueryFactory().selectFrom(QRncType.rncType)
				.where(QRncType.rncType.name.equalsIgnoreCase(name))
				.fetchFirst();
	}
}
