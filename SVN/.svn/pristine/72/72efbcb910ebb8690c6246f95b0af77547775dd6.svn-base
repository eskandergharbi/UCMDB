package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.BscType;
import com.nettom.ace.ucmdb.domain.model.catalog.QBscType;
import com.nettom.ace.ucmdb.domain.repository.catalog.BscTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class BscTypeService extends UcmdbGenericEntityService<BscType, String, BscTypeRepository> {
	
	public BscType findByRoleTypeContainer(String roleTypeContainer) {
		
		if(roleTypeContainer == null)
			return null;
		
		return getRepository().findByRoleTypeContainer(roleTypeContainer);
	}

	public BscType findByName(String name) {
		return getJPAQueryFactory().selectFrom(QBscType.bscType)
				.where(QBscType.bscType.name.equalsIgnoreCase(name))
				.fetchFirst();
	}
	
}
