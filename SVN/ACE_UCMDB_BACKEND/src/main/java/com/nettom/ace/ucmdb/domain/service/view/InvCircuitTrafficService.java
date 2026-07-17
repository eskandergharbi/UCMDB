package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvCircuitTraffic;
import com.nettom.ace.ucmdb.domain.repository.view.InvCircuitTrafficRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;

@Service
public class InvCircuitTrafficService extends NetworkElementService<InvCircuitTraffic, String, InvCircuitTrafficRepository> {
	
	public InvCircuitTraffic findByObjectIdAndVersionId(String objectId, String idVersion) {
		return getRepository().findByObjectIdAndVersionId(objectId, idVersion);
	}
	
	public InvCircuitTraffic findById(String editedelementId) {
		return getRepository().findById(editedelementId).orElse(null);
	}
	
}
