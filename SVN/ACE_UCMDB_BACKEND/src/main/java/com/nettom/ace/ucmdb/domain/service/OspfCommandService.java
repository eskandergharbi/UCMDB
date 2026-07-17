package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfCommand;
import com.nettom.ace.ucmdb.domain.repository.OspfCommandRepository;

@Service
public class OspfCommandService extends UcmdbGenericEntityService<OspfCommand, String, OspfCommandRepository> {

}
