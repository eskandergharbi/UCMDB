package com.nettom.ace.ucmdb.domain.service.network.mpls.vpn;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.mpls.vpn.QosCir;
import com.nettom.ace.ucmdb.domain.repository.network.mpls.vpn.QosCirRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class QosCirService extends UcmdbGenericEntityService<QosCir, String, QosCirRepository> {

}
