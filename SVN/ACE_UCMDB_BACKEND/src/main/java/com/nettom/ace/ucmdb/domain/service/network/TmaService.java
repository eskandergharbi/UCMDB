package com.nettom.ace.ucmdb.domain.service.network;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.QTma;
import com.nettom.ace.ucmdb.domain.model.network.Tma;
import com.nettom.ace.ucmdb.domain.repository.network.TmaRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class TmaService extends UcmdbGenericEntityService<Tma, String, TmaRepository>{
	@ToBeImplemented
	public Tma findByObjectIdAndVersionId(String objectId, String versionId) throws UcmdbException{
		return null;
	}

	public Tma findByVersionIdAndElementId(String versionId, String nodeId) {
		return findAnyMatching(QTma.tma.versionId.eq(versionId).and(QTma.tma.id.eq(nodeId)))
				.stream()
				.findFirst()
				.orElse(null);
	}
}
