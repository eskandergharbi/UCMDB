package com.nettom.ace.ucmdb.domain.repository.catalog;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.catalog.MduType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface MduTypeRepository extends UcmdbAbstractEntityRepository<MduType, String> {
	Optional<MduType> findMduTypeByName(String name);
}
