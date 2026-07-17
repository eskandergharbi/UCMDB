package com.nettom.ace.ucmdb.domain.service.network;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.service.PsService;
import com.nettom.ace.ucmdb.domain.repository.network.PsServiceRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class PsServiceService extends UcmdbGenericEntityService<PsService, String, PsServiceRepository> {

	public PsService findById(String id) {
		return getRepository().findById(id).orElse(null);
	}
}
