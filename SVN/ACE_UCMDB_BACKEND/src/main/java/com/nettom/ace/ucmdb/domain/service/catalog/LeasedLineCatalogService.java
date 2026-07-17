package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.transmission.LeasedLineCatalog;
import com.nettom.ace.ucmdb.domain.repository.catalog.LeasedLineCatalogRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class LeasedLineCatalogService
		extends UcmdbGenericEntityService<LeasedLineCatalog, String, LeasedLineCatalogRepository> {

}
