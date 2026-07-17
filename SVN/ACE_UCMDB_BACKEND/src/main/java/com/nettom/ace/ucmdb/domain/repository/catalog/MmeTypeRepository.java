package com.nettom.ace.ucmdb.domain.repository.catalog;

import com.nettom.ace.ucmdb.domain.model.catalog.MmeType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface MmeTypeRepository extends UcmdbAbstractEntityRepository<MmeType, String>{

	MmeType findMmeTypeByName(String name);

}
