package com.nettom.ace.ucmdb.domain.repository.catalog;

import com.nettom.ace.ucmdb.domain.model.catalog.MscType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface MscTypeRepository extends UcmdbAbstractEntityRepository<MscType, String>{

	MscType findByNameIgnoreCase(String typeName);

}
