package com.nettom.ace.ucmdb.domain.repository.cr;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.cr.view.InvCrLog;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface InvCrLogRepository extends UcmdbAbstractEntityRepository<InvCrLog, String>{
	Optional<InvCrLog> findByCrId(String crId);
}
