package com.nettom.ace.ucmdb.domain.repository.catalog;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.catalog.XdslBoxType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface XdslBoxTypeRepository extends UcmdbAbstractEntityRepository<XdslBoxType, String> {
	Optional<XdslBoxType> findXdslBoxTypeByName(String name);
}
