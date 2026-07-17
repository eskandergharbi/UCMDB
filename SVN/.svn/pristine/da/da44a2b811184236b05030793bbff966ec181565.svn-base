package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.mpls.EquipmentMplsConfiguration;
import com.nettom.ace.ucmdb.domain.repository.version.EquipmentMplsConfigurationRepository;

@Service
public class EquipmentMplsConfigurationService extends UcmdbGenericEntityService<EquipmentMplsConfiguration, String,EquipmentMplsConfigurationRepository>{

	public EquipmentMplsConfiguration findByVersionIdAndNodeId(String versionId, String nodeId) {
		return getRepository().findByVersionIdAndNodeId(versionId,nodeId);
	}
	

}
