package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.FunctionalRole;
import com.nettom.ace.ucmdb.domain.repository.version.FunctionalRoleRepository;

@Service
public class FunctionalRoleService  extends UcmdbGenericEntityService<FunctionalRole,String,FunctionalRoleRepository>{
	
	List<FunctionalRole> findByCatalogAndId(String catalog, String id){
		return getRepository().findByCatalogAndId(catalog,id);
	}

	public List<FunctionalRole> findByCoreElementType(String typeId) {
 		return getRepository().findCoreElementType(typeId);
	}

	public FunctionalRole findByName(String name) {
		return getRepository().findByNameIgnoreCase(name);
	}

}
