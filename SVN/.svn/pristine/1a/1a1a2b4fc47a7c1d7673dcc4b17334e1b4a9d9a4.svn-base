package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.network.InvIdu;
import com.nettom.ace.ucmdb.domain.repository.view.InvIduRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;

@Service
public class InvIduService extends NetworkElementService<InvIdu, String, InvIduRepository> {

	public final Boolean isRoutingTableEnabled(InvIdu entity) {
		Boolean flag = entity.getRoutingTableAbility();		
		return flag == null ? false : flag;
	}
}
