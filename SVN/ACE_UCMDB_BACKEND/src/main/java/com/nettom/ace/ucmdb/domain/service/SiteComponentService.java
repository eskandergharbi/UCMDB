package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.network.SiteComponent;
import com.nettom.ace.ucmdb.domain.repository.version.SiteComponentRepository;

@Service
public class SiteComponentService extends UcmdbGenericEntityService<SiteComponent, String, SiteComponentRepository> {

	public void saveSiteComponent(Object node, String versionId)
	{
//		try
//        {
//			SiteComponent newSiteComponent = SiteComponentManager.newSiteComponent(node, versionId, versionService);
//			
//			deleteSiteComponent(newSiteComponent.getKey(), versionId);
//	       
//			addService.saveSiteComponent(newSiteComponent, versionService.getVersion(versionId).getID_NPT());
//        }
//        catch(NptException e)
//        {
//	        log.error(e);
//        }
	}
}
