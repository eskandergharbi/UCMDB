package com.nettom.ace.ucmdb.domain.repository.network;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.InterfaceAssociation;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface InterfaceAssociationRepository extends UcmdbAbstractEntityRepository<InterfaceAssociation, String> {
	List<InterfaceAssociation> findByNodeIdAndVersionId(String nodeId, String versionId);
	List<InterfaceAssociation> findByNodeId(String nodeId);
}
