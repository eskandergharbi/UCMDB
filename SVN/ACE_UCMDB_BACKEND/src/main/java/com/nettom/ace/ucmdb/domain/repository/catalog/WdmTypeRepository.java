package com.nettom.ace.ucmdb.domain.repository.catalog;

import com.nettom.ace.ucmdb.domain.model.catalog.WdmType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface WdmTypeRepository extends UcmdbAbstractEntityRepository<WdmType, String>{

	WdmType findByName(String name);

}
