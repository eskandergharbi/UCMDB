package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.vlan.QinQServiceOuterVlan;
import com.nettom.ace.ucmdb.domain.repository.version.QinQServiceOuterVlanRepository;

@Service
@Transactional(readOnly = true)
public class QinQServiceOuterVlanService extends  UcmdbGenericEntityService<QinQServiceOuterVlan, String, QinQServiceOuterVlanRepository> {

}
