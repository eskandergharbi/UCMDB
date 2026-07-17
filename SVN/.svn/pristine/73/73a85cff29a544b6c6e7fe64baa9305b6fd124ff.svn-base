package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.neighboring.NeighborRecord;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface NeighborRecordRepository extends UcmdbAbstractEntityRepository<NeighborRecord, String>{

	List<NeighborRecord> findByIdAndVersionId(String id, String versionId);

	List<NeighborRecord> findByFarNodeAndVersionId(String farNode, String versionId);

	List<NeighborRecord> findByNodeAndVersionId(String node, String versionId);
}
