package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.network.InvEthernetSwitch;
import com.nettom.ace.ucmdb.domain.repository.view.InvEthernetSwitchRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;

@Service
public class InvEthernetSwitchService extends NetworkElementService<InvEthernetSwitch, String, InvEthernetSwitchRepository> {
	
	public final Boolean isRoutingTableEnabled(InvEthernetSwitch entity) {
		Boolean flag = entity.getRoutingTableAbility();		
		return flag == null ? false : flag;
	}
}
