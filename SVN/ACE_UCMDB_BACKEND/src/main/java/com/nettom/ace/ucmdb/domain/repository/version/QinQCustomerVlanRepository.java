package com.nettom.ace.ucmdb.domain.repository.version;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.vlan.QinQCustomerVlan;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface QinQCustomerVlanRepository extends UcmdbAbstractEntityRepository<QinQCustomerVlan, String> {

}
