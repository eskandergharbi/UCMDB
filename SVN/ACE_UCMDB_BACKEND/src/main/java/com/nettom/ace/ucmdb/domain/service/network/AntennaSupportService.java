package com.nettom.ace.ucmdb.domain.service.network;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.model.network.AntennaSupport;
import com.nettom.ace.ucmdb.domain.model.network.QAntennaSupport;
import com.nettom.ace.ucmdb.domain.repository.network.AntennaSupportRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class AntennaSupportService extends UcmdbGenericEntityService<AntennaSupport, String, AntennaSupportRepository> {
	@ToBeImplemented
	public AntennaSupport findByObjectIdAndVersionId(String objectId, String versionId) {
		return null;
	}

	public AntennaSupport findByVersionIdAndElementId(String versionId, String elementId) {
		return findAnyMatching(QAntennaSupport.antennaSupport.versionId.eq(versionId).and(QAntennaSupport.antennaSupport.objectId.eq(elementId)))
				.stream()
				.findFirst()
				.orElse(null);
	}
}
