package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.view.network.qos.InvQosConfiguration;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvQosConfigurationRepository extends UcmdbAbstractEntityRepository<InvQosConfiguration, String>{

	List<InvQosConfiguration> findByNodeIdAndVersionId(String nodeId, String versionId);
	
	

}
