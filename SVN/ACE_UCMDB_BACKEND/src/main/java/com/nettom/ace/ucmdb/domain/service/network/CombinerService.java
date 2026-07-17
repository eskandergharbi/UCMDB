package com.nettom.ace.ucmdb.domain.service.network;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.Combiner;
import com.nettom.ace.ucmdb.domain.model.network.QCombiner;
import com.nettom.ace.ucmdb.domain.repository.network.CombinerRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class CombinerService extends UcmdbGenericEntityService<Combiner, String, CombinerRepository>{
	@ToBeImplemented
	public Combiner findByObjectIdAndVersionId(String objectId, String versionId) throws UcmdbException{
		return null;
	}

	public Combiner findByVersionIdAndElementId(String versionId, String nodeID) {
		return findAnyMatching(QCombiner.combiner.versionId.eq(versionId).and(QCombiner.combiner.id.eq(nodeID)))
				.stream()
				.findFirst()
				.orElse(null);
	}
}
