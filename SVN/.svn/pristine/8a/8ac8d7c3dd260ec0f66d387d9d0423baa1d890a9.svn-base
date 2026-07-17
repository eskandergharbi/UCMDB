package com.nettom.ace.ucmdb.domain.service.network;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.VersionBackupConfiguration;
import com.nettom.ace.ucmdb.domain.repository.network.VersionBackupConfigurationRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class VersionBackupConfigurationService
		extends UcmdbGenericEntityService<VersionBackupConfiguration, String, VersionBackupConfigurationRepository> {

	public VersionBackupConfiguration findByVersionId(String versionId) {
		return getRepository().findByVersionId(versionId).orElse(null);
	}
}
