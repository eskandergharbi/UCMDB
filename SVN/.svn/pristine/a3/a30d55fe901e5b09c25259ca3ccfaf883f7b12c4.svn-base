package com.nettom.ace.ucmdb.domain.service.network;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.Idu;
import com.nettom.ace.ucmdb.domain.model.network.QSplitter;
import com.nettom.ace.ucmdb.domain.model.network.Splitter;
import com.nettom.ace.ucmdb.domain.repository.network.SplitterRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class SplitterService extends UcmdbGenericEntityService<Splitter, String, SplitterRepository>{
	@ToBeImplemented
	public Splitter findByObjectIdAndVersionId(String objectId, String versionId) throws UcmdbException{
		return null;
	}

	public Splitter findByVersionIdAndElementId(String versionId, String nodeID) {
		return findAnyMatching(QSplitter.splitter.versionId.eq(versionId).and(QSplitter.splitter.id.eq(nodeID)))
				.stream()
				.findFirst()
				.orElse(null);
	}

}
