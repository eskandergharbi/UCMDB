package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvNodeInterfaceRepository extends UcmdbAbstractEntityRepository<InvNodeInterface, String>{
	InvNodeInterface findByNodeIdAndNodeIndex(String nodeId,String nodeIndex);

	List<InvNodeInterface> findByNodeIdAndVersionId(String nodeId, String versionId);
	InvNodeInterface findByTrLinkId(String trLinkId);
}
