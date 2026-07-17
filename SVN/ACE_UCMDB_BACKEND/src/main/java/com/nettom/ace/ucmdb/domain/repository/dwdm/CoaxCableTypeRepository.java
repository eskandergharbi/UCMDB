package com.nettom.ace.ucmdb.domain.repository.dwdm;

import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxCableType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface CoaxCableTypeRepository extends UcmdbAbstractEntityRepository<CoaxCableType, String>{

	CoaxCableType findCoaxCableTypeByName(String name);

}
