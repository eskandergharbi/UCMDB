package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaService;
import com.nettom.ace.ucmdb.domain.repository.view.InvLambdaSRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvLambdaServiceService extends UcmdbGenericEntityService<InvLambdaService, String, InvLambdaSRepository> {
	
	public InvLambdaService findByNameAndVersionId(String name, String versionId) {
		return getRepository().findByNameAndVersionId(name, versionId).orElse(null);
	}
}
