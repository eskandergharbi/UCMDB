package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.SiteManager;
import com.nettom.ace.ucmdb.domain.repository.catalog.SiteManagerRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class SiteManagerService extends UcmdbGenericEntityService<SiteManager, String, SiteManagerRepository> {
	
	public SiteManager findByName(String name) {
		return getRepository().findByName(name);
	}

	public String getSiteManagerByName(String managedBy) {
		if (managedBy == null || managedBy.isEmpty()) {
			return null;
		}
		
		SiteManager siteManager = getRepository().findByName(managedBy);
		if (siteManager != null) {
			return siteManager.getId();
		}
		
		return null;
	}
	
}
