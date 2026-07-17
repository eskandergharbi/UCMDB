package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.IpclkType;
import com.nettom.ace.ucmdb.domain.repository.catalog.IpclkTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class IpclkTypeService extends UcmdbGenericEntityService<IpclkType, String, IpclkTypeRepository> {
	
	public IpclkType findByName(String name) {
		return getRepository().findByName(name);
	}
}
