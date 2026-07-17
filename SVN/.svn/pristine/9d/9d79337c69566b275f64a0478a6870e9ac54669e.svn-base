package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.ENodeBType;
import com.nettom.ace.ucmdb.domain.repository.catalog.ENodeBTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class ENodeBTypeService extends UcmdbGenericEntityService<ENodeBType, String, ENodeBTypeRepository> {
	
	public ENodeBType findByRoleTypeContainer(String roleTypeContainer) {
		if(roleTypeContainer == null)
			return null;
		return getRepository().findByRoleTypeContainer(roleTypeContainer);
	}

	public ENodeBType findByName(String name) {
		return getRepository().findByNameIgnoreCase(name);
	}
	
}
