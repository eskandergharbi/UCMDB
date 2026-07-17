package com.nettom.ace.ucmdb.domain.service.network;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.PsServiceForNetwork;
import com.nettom.ace.ucmdb.domain.repository.network.PsServiceForNetworkRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class PsServiceForNetworkService extends UcmdbGenericEntityService<PsServiceForNetwork, String, PsServiceForNetworkRepository> {

	public PsServiceForNetwork findById(String id) {
		return getRepository().findById(id).orElse(null);
	}
}
