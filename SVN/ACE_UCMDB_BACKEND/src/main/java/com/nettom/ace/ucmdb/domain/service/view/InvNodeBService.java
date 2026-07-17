package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.domain.repository.view.InvNodeBRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.domain.service.NodeBService;

@Service
public class InvNodeBService extends NetworkElementService<InvNodeB, String, InvNodeBRepository> {
	
	@Autowired
	private NodeBService nodeBService;

	public InvNodeB findByRoleContainer(String roleContainer, String versionId) {
		if (roleContainer == null || versionId == null)
			return null;
		return getRepository().findByRoleContainerAndVersionId(roleContainer, versionId);
	}
	
	@Override
	public void delete(InvNodeB invNodeB) {
		try {
			nodeBService.deleteNodeB(invNodeB);
		} catch (UcmdbException msg) {
			getLogger().error(msg.getMessage());
		}
	}
	
	public InvNodeB findThreeGCellByObjectIdAndVersionId(String editedelementId, String selectedVersionId) {
		return getRepository().findByObjectIdAndVersionId(editedelementId, selectedVersionId);
	}
}
