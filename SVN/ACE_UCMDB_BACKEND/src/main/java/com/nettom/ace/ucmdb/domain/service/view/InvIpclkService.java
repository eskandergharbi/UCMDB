package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.network.InvIpclk;
import com.nettom.ace.ucmdb.domain.repository.view.InvIpclkRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;

@Service
public class InvIpclkService extends NetworkElementService<InvIpclk, String, InvIpclkRepository> {

}
