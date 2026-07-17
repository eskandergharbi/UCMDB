package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.SitePriority;
import com.nettom.ace.ucmdb.domain.repository.catalog.SitePriorityRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class SitePriorityService extends UcmdbGenericEntityService<SitePriority, String, SitePriorityRepository> {
	
	public SitePriority findByName(String name) {
		return getRepository().findByName(name);
	}
	
	public String findByNameAsString(String name) {
		SitePriority sitePriority = findByName(name);
		return sitePriority != null ? sitePriority.getId() : null;
	}
}
