package com.nettom.ace.ucmdb.domain.service.network;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.service.PsServiceForVersion;
import com.nettom.ace.ucmdb.domain.repository.network.PsServiceForVersionRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class PsServiceForVersionService extends UcmdbGenericEntityService<PsServiceForVersion, String, PsServiceForVersionRepository> {

	public PsServiceForVersion findByIdAndVersionId(String id, String versionId) {
		return getRepository().findByIdAndVersionId(id, versionId).orElse(null);
	}
}
