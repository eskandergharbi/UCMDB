package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.SiteCategory;
import com.nettom.ace.ucmdb.domain.repository.catalog.SiteCategoryRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class SiteCategoryService extends UcmdbGenericEntityService<SiteCategory, String, SiteCategoryRepository> {
	public SiteCategory findByName(String name) {
		return getRepository().findByName(name);
	}
}
