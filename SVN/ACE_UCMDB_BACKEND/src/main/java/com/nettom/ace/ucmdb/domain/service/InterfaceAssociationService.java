package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.InterfaceAssociation;
import com.nettom.ace.ucmdb.domain.repository.network.InterfaceAssociationRepository;

@Service
public class InterfaceAssociationService extends UcmdbGenericEntityService<InterfaceAssociation, String, InterfaceAssociationRepository> {
	List<InterfaceAssociation> findByNodeIdAndVersionId(String nodeId, String versionId){
		return getRepository().findByNodeIdAndVersionId(nodeId, versionId);
	}
}
