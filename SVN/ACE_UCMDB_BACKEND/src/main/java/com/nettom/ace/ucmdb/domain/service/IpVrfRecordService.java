package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.IpVrfRecord;
import com.nettom.ace.ucmdb.domain.repository.version.IpVrfRecordRepository;

@Service
public class IpVrfRecordService extends UcmdbGenericEntityService<IpVrfRecord, String, IpVrfRecordRepository>{

	public List<IpVrfRecord> findByVpnId(String vpnId) {
		return getRepository().findByVpnId(vpnId);
	}

}
