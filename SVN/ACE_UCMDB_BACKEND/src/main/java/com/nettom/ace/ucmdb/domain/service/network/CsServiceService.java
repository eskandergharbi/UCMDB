package com.nettom.ace.ucmdb.domain.service.network;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.service.CsService;
import com.nettom.ace.ucmdb.domain.repository.network.CsServiceRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class CsServiceService extends UcmdbGenericEntityService<CsService, String, CsServiceRepository> {

	public CsService findById(String id) {
		return getRepository().findById(id).orElse(null);
	}
}
