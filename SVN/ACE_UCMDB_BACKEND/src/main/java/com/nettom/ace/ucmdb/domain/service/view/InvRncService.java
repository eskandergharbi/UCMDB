package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.domain.repository.view.InvRncRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class InvRncService extends NetworkElementService<InvRnc, String, InvRncRepository> {
	
	
	
	public InvRnc findByRoleContainer(String roleContainer, String versionId) {
		return getRepository().findByRoleContainerAndVersionId(roleContainer, versionId);
	}
	
	@Override
	public void delete(InvRnc invRnc) {
		try {
			UcmdbServiceProvider.getInstance().getRncService().deleteRnc(invRnc);
		} catch (UcmdbException msg) {
			getLogger().error(msg.getMessage());
		}
	}

	public Set<InvRnc> findByVersionIdAndConnectedNode( String versionId,String nodeId,PossibleNodeType nodeType) {
		return getRepository().findByVersionIdAndConnectedNode(versionId, nodeId, nodeType).stream().collect(Collectors.toSet());
	}
}
