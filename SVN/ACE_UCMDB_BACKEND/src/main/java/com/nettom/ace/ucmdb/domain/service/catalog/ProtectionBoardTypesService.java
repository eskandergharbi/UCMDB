package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.ProtectionBoardTypes;
import com.nettom.ace.ucmdb.domain.repository.catalog.ProtectionBoardTypesRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class ProtectionBoardTypesService extends UcmdbGenericEntityService<ProtectionBoardTypes, String, ProtectionBoardTypesRepository>{

}

