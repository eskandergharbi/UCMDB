package com.nettom.ace.ucmdb.domain.service.network;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.Jumper;
import com.nettom.ace.ucmdb.domain.model.network.QJumper;
import com.nettom.ace.ucmdb.domain.repository.network.JumperRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class JumperService extends UcmdbGenericEntityService<Jumper, String, JumperRepository>{
	@ToBeImplemented
	public Jumper findByObjectIdAndVersionId(String objectId, String versionId) throws UcmdbException {
		return null;
	}

	public Jumper findByVersionIdAndElementId(String versionId, String elementId) {
		return findAnyMatching(QJumper.jumper.versionId.eq(versionId).and(QJumper.jumper.id.eq(elementId)))
				.stream()
				.findFirst()
				.orElse(null);
	}
}