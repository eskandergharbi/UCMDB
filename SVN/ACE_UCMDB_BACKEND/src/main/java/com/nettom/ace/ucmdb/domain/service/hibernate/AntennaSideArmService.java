package com.nettom.ace.ucmdb.domain.service.hibernate;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.hibernate.AntennaSideArm;
import com.nettom.ace.ucmdb.domain.model.hibernate.QAntennaSideArm;
import com.nettom.ace.ucmdb.domain.repository.hibernate.AntennaSideArmRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class AntennaSideArmService extends UcmdbGenericEntityService<AntennaSideArm, String, AntennaSideArmRepository>{
	@ToBeImplemented
	public AntennaSideArm findByObjectIdAndVersionId(String objectId, String versionId) throws UcmdbException{
		return null;
	}

	public AntennaSideArm getAntennaSideArm(String versionId, String elementId) {
		return findAnyMatching(QAntennaSideArm.antennaSideArm.versionId.eq(versionId).and(QAntennaSideArm.antennaSideArm.objectId.eq(elementId)))
				.stream()
				.findFirst()
				.orElse(null);
	}
}