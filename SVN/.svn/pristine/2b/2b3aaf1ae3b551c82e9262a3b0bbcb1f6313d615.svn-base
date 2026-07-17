package com.nettom.ace.ucmdb.domain.service.network;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.AccessConfiguration;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.QAccessConfiguration;
import com.nettom.ace.ucmdb.domain.repository.network.AccessConfigurationRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class AccessConfigurationService extends UcmdbGenericEntityService<AccessConfiguration, String, AccessConfigurationRepository> {

	public List<AccessConfiguration> getAccessConfigurationByTelNode(String versionId, String nodeId) {
		return findAnyMatching(QAccessConfiguration.accessConfiguration.versionId.eq(versionId)
				.and(QAccessConfiguration.accessConfiguration.nodeId.eq(nodeId))
				);
	}
	 

}
