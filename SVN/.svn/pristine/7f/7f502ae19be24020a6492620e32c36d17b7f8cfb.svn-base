package com.nettom.ace.ucmdb.domain.service.network;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.NpsNetwork;
import com.nettom.ace.ucmdb.domain.model.network.QNpsNetwork;
import com.nettom.ace.ucmdb.domain.repository.NpsNetworkRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class NpsNetworkService extends UcmdbGenericEntityService<NpsNetwork, String, NpsNetworkRepository> {

	public NpsNetwork findAny() {
		return getRepository().findOne(QNpsNetwork.npsNetwork.id.isNotNull()).orElse(null);
	}
}
