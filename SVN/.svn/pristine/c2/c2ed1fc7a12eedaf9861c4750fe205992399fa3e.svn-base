package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTrafficDestination;
import com.nettom.ace.ucmdb.domain.repository.version.CircuitTrafficDestinationRepository;

@Service
public class CircuitTrafficDestinationService extends UcmdbGenericEntityService<CircuitTrafficDestination, String,CircuitTrafficDestinationRepository>{

	public List<CircuitTrafficDestination> findByIdAndNodeType(String id, PossibleNodeType nodeType) {
		return getRepository().findByIdAndNodeType(id,nodeType);
	}

	public CircuitTrafficDestination findByVersionIdAndId(String versionId, String id) {
		return getRepository().findByVersionIdAndId(versionId,id);
	}

	public void deleteCircuitTrafficDestination(String id_NPT, boolean b, String versionId) {
		// TODO Auto-generated method stub
		
	}

	public CircuitTrafficDestination findByVersionIdAndElementId(String versionId, String nodeID) {
		// TODO Auto-generated method stub
		return null;
	}

}
