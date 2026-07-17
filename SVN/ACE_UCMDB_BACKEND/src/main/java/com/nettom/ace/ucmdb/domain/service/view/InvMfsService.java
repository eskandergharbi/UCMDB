package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.network.InvMfs;
import com.nettom.ace.ucmdb.domain.repository.view.InvMfsRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;

@Service
public class InvMfsService extends NetworkElementService<InvMfs, String, InvMfsRepository> {
	
}
