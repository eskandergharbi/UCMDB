package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.network.qos.cir.InvQosCir;
import com.nettom.ace.ucmdb.domain.repository.InvQosCirRepository;

@Service
public class InvQosCirService  extends UcmdbGenericEntityService<InvQosCir, String, InvQosCirRepository> {

}