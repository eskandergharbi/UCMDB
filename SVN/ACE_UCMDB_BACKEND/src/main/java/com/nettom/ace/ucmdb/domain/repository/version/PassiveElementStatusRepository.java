package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementStatus;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface PassiveElementStatusRepository extends UcmdbAbstractEntityRepository<PassiveElementStatus, String> {
	Optional<PassiveElementStatus> findByName(String name);
}
