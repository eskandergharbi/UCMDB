package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SignalFlow;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface SignalFlowRepository extends UcmdbAbstractEntityRepository<SignalFlow, String>{
	
	List<SignalFlow> findAllByNodeIdAndVersionId(String nodeId,String versionId);
}

