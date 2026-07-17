package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.domain.repository.view.InvBscRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;

@Service
public class InvBscService extends NetworkElementService<InvBsc, String, InvBscRepository> {

	public InvBsc findByRoleContainer(String roleContainer, String versionId) {
		return getRepository().findByRoleContainerAndVersionId(roleContainer, versionId);
	}

	public Set<InvBsc> findByVersionIdAndConnectedNode( String versionId,String nodeId,PossibleNodeType nodeType) {
		return getRepository().findByVersionIdAndConnectedNode(versionId, nodeId, nodeType).stream().collect(Collectors.toSet());
	}
}
