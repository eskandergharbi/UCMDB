package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.InvUsedVlan;
import com.nettom.ace.ucmdb.domain.repository.InvUsedVlanRepository;

@Service
public class InvUsedVlanService extends UcmdbGenericEntityService<InvUsedVlan, String, InvUsedVlanRepository> {

	public InvUsedVlan findByIdAndVersionId(String id, String versionId) {
		return getRepository().findByIdAndVersionId(id, versionId).orElse(null);
	}
}
