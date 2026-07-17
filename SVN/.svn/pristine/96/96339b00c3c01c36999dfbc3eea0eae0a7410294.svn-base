package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvInterfaceAssociation;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvInterfaceAssociationRepository extends UcmdbAbstractEntityRepository<InvInterfaceAssociation, String>{

	List<InvInterfaceAssociation> findByVersionIdAndNodeId(String versionId, String nodeId);
	List<InvInterfaceAssociation> findByVersionIdAndNodeIdAndMainInterfaceKeyAndDtype(String versionId, String nodeId,String mainInterfaceKey,String dtype);
	List<InvInterfaceAssociation> findByVersionIdAndNodeIdAndMainInterfaceKey(String versionId, String nodeId,String nodeIndex);
	List<InvInterfaceAssociation> findByVersionIdAndNodeIdAndDtype(String versionId, String nodeId,
			String interfaceChannel);
	InvInterfaceAssociation findFirstByVersionIdAndNodeIdAndMainInterfaceKey(String versionId, String nodeId,
			String nodeIndex);
}
