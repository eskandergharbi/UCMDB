package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
import com.nettom.ace.ucmdb.domain.repository.view.InvENodeBRepository;
import com.nettom.ace.ucmdb.domain.service.ENodeBService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;

@Service
public class InvENodeBService extends NetworkElementService<InvENodeB, String, InvENodeBRepository> {
	
	@Autowired
	private ENodeBService eNodeBService;
	
	public InvENodeB findByRoleContainer(String roleContainer, String versionId) {
		if(roleContainer == null || versionId == null)
			return null;
		return getRepository().findByRoleContainerAndVersionId(roleContainer, versionId);
	}
	
	@Override
	public void delete(InvENodeB invENodeB) {
		try {
			eNodeBService.deleteENodeB(invENodeB);
		}catch (UcmdbException msg) {
			getLogger().error(msg.getMessage());
		}
	}
	
	public Set<InvENodeB> findByVersionIdAndConnectedNode( String versionId,String nodeId,PossibleNodeType nodeType){
		return getRepository().findByVersionIdAndConnectedNode(versionId, nodeId,nodeType).stream().collect(Collectors.toSet());
	}
	
	public InvENodeB findFourGCellByObjectIdAndVersionId(String editedelementId, String selectedVersionId) {
		return getRepository().findByObjectIdAndVersionId(editedelementId, selectedVersionId);
	}
}
