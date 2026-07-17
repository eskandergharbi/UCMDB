package com.nettom.ace.ucmdb.domain.service.network;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinetType;
import com.nettom.ace.ucmdb.domain.repository.network.MdfCabinetTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class MdfCabinetTypeService extends UcmdbGenericEntityService<MdfCabinetType, String, MdfCabinetTypeRepository>{

}
