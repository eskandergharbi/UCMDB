package com.nettom.ace.ucmdb.domain.service.network;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.AntennaArm;
import com.nettom.ace.ucmdb.domain.model.network.QAntennaArm;
import com.nettom.ace.ucmdb.domain.repository.network.AntennaArmRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class AntennaArmService extends UcmdbGenericEntityService<AntennaArm, String, AntennaArmRepository>{
	@ToBeImplemented
	public AntennaArm findByObjectIdAndVersionId(String objectId, String versionId) throws UcmdbException {
		return null;
	}

	public AntennaArm findByVersionIdAndElementId(String versionId, String elementId) {
		return findAnyMatching(QAntennaArm.antennaArm.versionId.eq(versionId).and(QAntennaArm.antennaArm.objectId.eq(elementId)))
				.stream()
				.findFirst()
				.orElse(null);
	}
}
