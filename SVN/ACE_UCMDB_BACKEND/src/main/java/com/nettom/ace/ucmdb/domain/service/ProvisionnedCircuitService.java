package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.ProvisionnedCircuit;
import com.nettom.ace.ucmdb.domain.repository.version.ProvisionnedCircuitRepository;

@Service
public class ProvisionnedCircuitService extends UcmdbGenericEntityService<ProvisionnedCircuit, String, ProvisionnedCircuitRepository>{

	public List<ProvisionnedCircuit> findByCircuitTrafficId(String id_NPT) {
		return getRepository().findByCircuitTrafficId(id_NPT);
	}
	
}
