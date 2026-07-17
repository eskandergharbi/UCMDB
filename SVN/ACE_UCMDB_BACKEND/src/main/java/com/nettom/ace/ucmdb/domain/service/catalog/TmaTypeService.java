package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.transmission.TmaType;
import com.nettom.ace.ucmdb.domain.repository.catalog.TmaTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class TmaTypeService extends UcmdbGenericEntityService<TmaType, String, TmaTypeRepository>{

}
