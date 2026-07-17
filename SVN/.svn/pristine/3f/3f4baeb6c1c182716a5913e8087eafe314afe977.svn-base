package com.nettom.ace.ucmdb.domain.service.network;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.hibernate.QFeeder;
import com.nettom.ace.ucmdb.domain.model.network.Feeder;
import com.nettom.ace.ucmdb.domain.repository.network.FeederRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class FeederService extends UcmdbGenericEntityService<Feeder, String, FeederRepository>{
	@ToBeImplemented
	public Feeder findByObjectIdAndVersionId(String objectId, String versionId) /*throws UcmdbException*/ {
		return getRepository().findByObjectIdAndVersionId(objectId,versionId);
	}

	public Feeder findByVersionIdAndElementId(String versionId, String elementId) {
		return findByObjectIdAndVersionId(elementId,versionId);
	}
}