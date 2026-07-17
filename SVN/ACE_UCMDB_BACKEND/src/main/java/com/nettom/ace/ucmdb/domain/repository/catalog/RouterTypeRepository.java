package com.nettom.ace.ucmdb.domain.repository.catalog;

import com.nettom.ace.ucmdb.domain.model.catalog.RouterType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface RouterTypeRepository extends UcmdbAbstractEntityRepository<RouterType, String>{

	RouterType findByName(String catalogTypeName);

}
