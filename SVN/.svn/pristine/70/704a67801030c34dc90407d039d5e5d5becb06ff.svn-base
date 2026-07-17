package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.logical.RanInterfaceParticipant;
import com.nettom.ace.ucmdb.domain.repository.version.RanInterfaceParticipantRepository;

@Service
public class RanInterfaceParticipantService extends UcmdbGenericEntityService<RanInterfaceParticipant, String,RanInterfaceParticipantRepository>{

	
	public List<RanInterfaceParticipant> findByInterfaceRef(String interfaceRef){
		return getRepository().findByInterfaceRef(interfaceRef);
	}
}
