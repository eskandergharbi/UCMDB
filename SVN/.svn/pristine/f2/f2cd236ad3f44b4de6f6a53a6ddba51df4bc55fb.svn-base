package com.nettom.ace.ucmdb.domain.service.network;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.service.CsServiceForNetwork;
import com.nettom.ace.ucmdb.domain.repository.network.CsServiceForNetworkRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class CsServiceForNetworkService extends UcmdbGenericEntityService<CsServiceForNetwork, String, CsServiceForNetworkRepository> {

	public CsServiceForNetwork findById(String id) {
		return getRepository().findById(id).orElse(null);
	}
}
