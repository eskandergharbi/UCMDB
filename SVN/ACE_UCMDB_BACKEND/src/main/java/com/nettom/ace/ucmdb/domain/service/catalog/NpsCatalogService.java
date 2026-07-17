package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.NpsCatalog;
import com.nettom.ace.ucmdb.domain.repository.catalog.NpsCatalogRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class NpsCatalogService extends UcmdbGenericEntityService<NpsCatalog, String, NpsCatalogRepository>{

}
