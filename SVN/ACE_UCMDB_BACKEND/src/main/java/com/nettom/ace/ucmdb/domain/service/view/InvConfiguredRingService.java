package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvConfiguredRing;
import com.nettom.ace.ucmdb.domain.repository.view.InvConfiguredRingRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvConfiguredRingService extends UcmdbGenericEntityService<InvConfiguredRing, String, InvConfiguredRingRepository> {
	
	public InvConfiguredRing findConfiguredRingByNeIdAndNeTypeAndVersionId(String neId, PossibleNodeType nodeType, String versionId) {
		return getRepository().findConfiguredRingByNeIdAndNeTypeAndVersionId(neId, nodeType, versionId);
	}

	public InvConfiguredRing findByRingIdAndVersionId(String ringId, String versionId) {
		return getRepository().findByRingIdAndVersionId(ringId, versionId).orElse(null);
	}
}
