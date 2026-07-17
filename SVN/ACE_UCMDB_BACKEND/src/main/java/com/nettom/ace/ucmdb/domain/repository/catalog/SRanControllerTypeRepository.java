package com.nettom.ace.ucmdb.domain.repository.catalog;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.catalog.SRanControllerType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface SRanControllerTypeRepository extends UcmdbAbstractEntityRepository<SRanControllerType, String> {
	Optional<SRanControllerType> findByName(String name);
}
