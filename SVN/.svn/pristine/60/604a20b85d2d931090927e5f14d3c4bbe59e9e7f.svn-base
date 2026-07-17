package com.nettom.ace.ucmdb.domain.service.view;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.logical.InvRanInterfacePort;
import com.nettom.ace.ucmdb.domain.repository.view.InvRanInterfacePortRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvRanInterfacePortService extends UcmdbGenericEntityService<InvRanInterfacePort, String, InvRanInterfacePortRepository> {
	
	public List<InvRanInterfacePort> findbyParticipantId(String nodeId) {
		return getRepository().findByParticipantId(nodeId);
	}
	
}
