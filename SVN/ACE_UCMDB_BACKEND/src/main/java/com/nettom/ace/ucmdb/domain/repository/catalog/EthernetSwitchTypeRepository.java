package com.nettom.ace.ucmdb.domain.repository.catalog;

import com.nettom.ace.ucmdb.domain.model.catalog.EthernetSwitchType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface EthernetSwitchTypeRepository extends UcmdbAbstractEntityRepository<EthernetSwitchType, String>{

	EthernetSwitchType findByName(String name);

}
