package com.nettom.ace.ucmdb.domain.repository.catalog;

import com.nettom.ace.ucmdb.domain.model.catalog.SmartExtensionType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface SmartExtensionTypeRepository extends UcmdbAbstractEntityRepository<SmartExtensionType, String>{

	SmartExtensionType findByName(String name);

}
