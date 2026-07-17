package com.nettom.ace.ucmdb.domain.repository.catalog;

import com.nettom.ace.ucmdb.domain.model.catalog.DxxType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface DxxTypeRepository extends UcmdbAbstractEntityRepository< DxxType, String>{

	DxxType findByName(String name);

}
