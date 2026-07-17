package com.nettom.ace.ucmdb.domain.repository.network.vlan;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.vlan.QinQMplsVlan;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface QinQMplsVlanRepository extends UcmdbAbstractEntityRepository<QinQMplsVlan, String>{

}
