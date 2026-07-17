package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.vlan.QinQCustomerVlan;
import com.nettom.ace.ucmdb.domain.repository.version.QinQCustomerVlanRepository;

@Service
@Transactional(readOnly = true)
public class QinQCustomerVlanService extends  UcmdbGenericEntityService<QinQCustomerVlan, String, QinQCustomerVlanRepository> {

}
