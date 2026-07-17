package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.RadioAntenna;
import com.nettom.ace.ucmdb.domain.repository.version.RadioAntennaRepository;

@Service
public class RadioAntennaService extends FollowedEntityService<RadioAntenna, String, RadioAntennaRepository>{

	public RadioAntenna findByVersionIdAndId(String versionId, String id) {
		return getRepository().findByVersionIdAndId(versionId, id).orElse(null);
	}
	@ToBeImplemented
	public RadioAntenna findByObjectIdAndVersionId(String objectId, String versionId) throws UcmdbException {
		return null;
	}
}
