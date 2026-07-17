package com.nettom.ace.ucmdb.domain.service.network;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.QTmb;
import com.nettom.ace.ucmdb.domain.model.network.Tmb;
import com.nettom.ace.ucmdb.domain.repository.network.TmbRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class TmbService extends UcmdbGenericEntityService<Tmb, String, TmbRepository>{
	@ToBeImplemented
	public Tmb findByObjectIdAndVersionId(String objectId, String versionId) throws UcmdbException{
		return null;
	}

	public Tmb findByVersionIdAndElementId(String versionId, String elementId) {
		return findAnyMatching(QTmb.tmb.versionId.eq(versionId).and(QTmb.tmb.id.eq(elementId)))
				.stream()
				.findFirst()
				.orElse(null);
	}
}
