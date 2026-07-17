package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.RepeaterType;
import com.nettom.ace.ucmdb.domain.repository.catalog.RepeaterTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class RepeaterTypeService extends UcmdbGenericEntityService<RepeaterType, String, RepeaterTypeRepository>{

}
