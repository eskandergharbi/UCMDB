package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.BDInterface;
import com.nettom.ace.ucmdb.domain.repository.version.BDInterfaceRepository;

@Service
public class BDInterfaceService extends UcmdbGenericEntityService<BDInterface, String,BDInterfaceRepository>{

}
