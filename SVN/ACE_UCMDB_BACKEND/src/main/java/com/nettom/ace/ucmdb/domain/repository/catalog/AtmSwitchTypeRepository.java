package com.nettom.ace.ucmdb.domain.repository.catalog;

import com.nettom.ace.ucmdb.domain.model.catalog.AtmSwitchType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface AtmSwitchTypeRepository extends UcmdbAbstractEntityRepository<AtmSwitchType, String>{

	AtmSwitchType findByName(String name);

}
