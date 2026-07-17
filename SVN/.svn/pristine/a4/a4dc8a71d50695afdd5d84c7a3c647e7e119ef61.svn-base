package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceStatus;
import com.nettom.ace.ucmdb.domain.repository.version.NodeInterfaceStatusRepository;
@Service
public class NodeInterfaceStatusService extends FollowedEntityService<NodeInterfaceStatus, String, NodeInterfaceStatusRepository> {

	public NodeInterfaceStatus findNodeInterfaceStatusByName(String name) {
		return getRepository().findNodeInterfaceStatusByName(name).orElse(null);
	}
}
