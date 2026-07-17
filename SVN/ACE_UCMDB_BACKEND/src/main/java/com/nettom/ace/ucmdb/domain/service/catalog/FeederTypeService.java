package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.transmission.FeederType;
import com.nettom.ace.ucmdb.domain.repository.catalog.FeederTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class FeederTypeService extends UcmdbGenericEntityService<FeederType, String, FeederTypeRepository>{

}
