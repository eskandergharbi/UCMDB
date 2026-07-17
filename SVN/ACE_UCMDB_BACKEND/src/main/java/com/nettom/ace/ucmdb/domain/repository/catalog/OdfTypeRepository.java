package com.nettom.ace.ucmdb.domain.repository.catalog;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.catalog.OdfType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface OdfTypeRepository extends UcmdbAbstractEntityRepository<OdfType, String>{
	Optional<OdfType> findByName(String name);
}
