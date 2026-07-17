package com.nettom.ace.ucmdb.domain.repository.dwdm;

import com.nettom.ace.ucmdb.domain.model.dwdm.FoCableType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface FoCableTypeRepository extends UcmdbAbstractEntityRepository<FoCableType, String>{

	FoCableType findFoCableTypeByName(String name);

}
