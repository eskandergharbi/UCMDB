package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.logical.RanLogicalInterfacePort;
import com.nettom.ace.ucmdb.domain.repository.version.RanLogicalInterfacePortRepository;

@Service
public class RanLogicalInterfacePortService extends UcmdbGenericEntityService<RanLogicalInterfacePort, String, RanLogicalInterfacePortRepository>{

	public List<RanLogicalInterfacePort> findByParticipant(String participant){
		return getRepository().findByParticipant(participant);
	}
}
