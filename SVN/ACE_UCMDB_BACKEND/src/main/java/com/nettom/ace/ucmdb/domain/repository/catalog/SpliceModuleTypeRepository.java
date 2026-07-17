package com.nettom.ace.ucmdb.domain.repository.catalog;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.catalog.transmission.SpliceModuleType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface SpliceModuleTypeRepository extends UcmdbAbstractEntityRepository<SpliceModuleType, String>{
	Optional<SpliceModuleType> findByName(String name);
}