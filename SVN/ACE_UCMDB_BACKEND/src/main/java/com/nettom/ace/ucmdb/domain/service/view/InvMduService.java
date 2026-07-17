package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.network.InvMdu;
import com.nettom.ace.ucmdb.domain.repository.view.InvMduRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;

@Service
public class InvMduService extends NetworkElementService<InvMdu, String, InvMduRepository> {

}
