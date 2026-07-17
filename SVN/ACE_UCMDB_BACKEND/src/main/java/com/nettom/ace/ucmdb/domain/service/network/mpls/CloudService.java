package com.nettom.ace.ucmdb.domain.service.network.mpls;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.mpls.cloud.Cloud;
import com.nettom.ace.ucmdb.domain.repository.network.mpls.CloudRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;

@Service
public class CloudService extends NetworkElementService<Cloud, String, CloudRepository> {
	@ToBeImplemented
	public Cloud getCloudByObjectId(String versionId, String neId) throws UcmdbException {
		return null;
	}
}
