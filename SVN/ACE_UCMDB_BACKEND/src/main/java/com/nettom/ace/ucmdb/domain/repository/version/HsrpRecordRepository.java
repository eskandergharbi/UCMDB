package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.ipprotocol.HsrpRecord;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface HsrpRecordRepository extends UcmdbAbstractEntityRepository<HsrpRecord, String>{

	List<HsrpRecord> findByVersionIdAndNepInterfaceId(String versionId, String nepInterfaceId);

}
