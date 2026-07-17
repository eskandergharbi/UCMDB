package com.nettom.ace.ucmdb.domain.repository.cr;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.cr.CrLog;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface CrLogRepository extends UcmdbAbstractEntityRepository<CrLog, String>{
	Optional<CrLog> findByCrId(String crId);
}
