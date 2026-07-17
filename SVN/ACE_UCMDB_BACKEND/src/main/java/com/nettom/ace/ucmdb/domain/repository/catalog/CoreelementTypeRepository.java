package com.nettom.ace.ucmdb.domain.repository.catalog;

import com.nettom.ace.ucmdb.domain.model.catalog.CoreelementType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface CoreelementTypeRepository extends UcmdbAbstractEntityRepository<CoreelementType, String>{

	CoreelementType findByNameIgnoreCase(String type);

}
