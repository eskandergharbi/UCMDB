package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.domain.repository.view.InvBtsRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;

@Service
public class InvBtsService extends NetworkElementService<InvBts, String, InvBtsRepository> {

	public InvBts findByRoleContainer(String roleContainer, String versionId) {
		if (roleContainer == null || versionId == null)
			return null;
		return getRepository().findByRoleContainerAndVersionId(roleContainer, versionId);
	}
	
	public InvBts findGsmByObjectIdAndVersionId(String editedelementId, String selectedVersionId) {
		return getRepository().findByObjectIdAndVersionId(editedelementId, selectedVersionId);
	}
}
