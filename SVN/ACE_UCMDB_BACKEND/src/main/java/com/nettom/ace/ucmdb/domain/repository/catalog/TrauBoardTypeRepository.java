package com.nettom.ace.ucmdb.domain.repository.catalog;

import com.nettom.ace.ucmdb.domain.model.catalog.TrauBoardType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface TrauBoardTypeRepository extends UcmdbAbstractEntityRepository<TrauBoardType, String>{

	TrauBoardType findTrauBoardTypeByName(String name);

}
