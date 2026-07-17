package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvAccessListRecord;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvAccessListRecordRepository extends UcmdbAbstractEntityRepository<InvAccessListRecord, String> {
	List<InvAccessListRecord> findByNodeIdAndVersionId(String nodeId, String versionId);
}
