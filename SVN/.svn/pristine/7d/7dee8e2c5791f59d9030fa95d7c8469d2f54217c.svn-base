package com.nettom.ace.ucmdb.domain.service.view;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvInterfaceAssociation;
import com.nettom.ace.ucmdb.domain.repository.view.InvInterfaceAssociationRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvInterfaceAssociationService extends UcmdbGenericEntityService<InvInterfaceAssociation, String, InvInterfaceAssociationRepository> {

	public List<InvInterfaceAssociation> findByVersionIdAndNodeId(String versionId, String nodeId) {
		return getRepository().findByVersionIdAndNodeId(versionId, nodeId);
	}

	public List<String> findAssociationInterfaceKey(String versionId, String nodeId, String mainInterfaceKey, String dtype) {

		return getRepository().findByVersionIdAndNodeIdAndMainInterfaceKeyAndDtype(versionId, nodeId, mainInterfaceKey, dtype).stream().map(InvInterfaceAssociation::getAssociatedInterfaceKey)
				.collect(Collectors.toList());
	}

	public boolean getMainInterfaceKey(String versionId, String nodeId, String nodeIndex) {
		return getRepository().findByVersionIdAndNodeIdAndMainInterfaceKey(versionId, nodeId, nodeIndex).size() > 0;
	}

	public List<InvInterfaceAssociation> findByVersionIdAndNodeIdAndMainInterfaceKey(String versionId, String nodeId, String nodeIndex) {
		return getRepository().findByVersionIdAndNodeIdAndMainInterfaceKey(versionId, nodeId, nodeIndex);
	}

	public List<InvInterfaceAssociation> findByVersionIdAndNodeIdAndDtype(String versionId, String nodeId, String interfaceChannel) {
		return getRepository().findByVersionIdAndNodeIdAndDtype(versionId, nodeId, interfaceChannel);
	}

	public InvInterfaceAssociation findFirstByVersionIdAndNodeIdAndMainInterfaceKey(String versionId, String nodeId, String nodeIndex) {
		return getRepository().findFirstByVersionIdAndNodeIdAndMainInterfaceKey(versionId, nodeId, nodeIndex);
	}
	public List<InvInterfaceAssociation> findProtectionInterface(String versionId, String nodeId, String mainInterfaceKey) {

		return getRepository().findByVersionIdAndNodeIdAndMainInterfaceKeyAndDtype(versionId, nodeId, mainInterfaceKey, "InterfaceProtection");
	}
}
