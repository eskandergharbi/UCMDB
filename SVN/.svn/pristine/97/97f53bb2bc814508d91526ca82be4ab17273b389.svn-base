package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.fourg.ENodeBBandwidth;
import com.nettom.ace.ucmdb.domain.repository.version.ENodeBBandwidthRepository;

@Service
public class ENodeBBandwidthService extends UcmdbGenericEntityService<ENodeBBandwidth, String, ENodeBBandwidthRepository>{

	public List<ENodeBBandwidth> findByEnodeB(String nodeId) {
		return getRepository().findByEnodeB(nodeId);
	}

}
