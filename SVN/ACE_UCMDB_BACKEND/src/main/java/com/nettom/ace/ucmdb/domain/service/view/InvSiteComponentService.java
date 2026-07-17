package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.network.InvSiteComponent;
import com.nettom.ace.ucmdb.domain.repository.view.InvSiteComponentRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;

@Service
public class InvSiteComponentService extends NetworkElementService<InvSiteComponent, String, InvSiteComponentRepository> {
	
}
