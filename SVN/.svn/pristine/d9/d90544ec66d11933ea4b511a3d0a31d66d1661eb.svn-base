package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAtmSwitch;
import com.nettom.ace.ucmdb.domain.repository.view.InvAtmSwitchRepository;
import com.nettom.ace.ucmdb.domain.service.AtmSwitchServcie;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;

@Service
public class InvAtmSwitchService extends NetworkElementService<InvAtmSwitch, String, InvAtmSwitchRepository> {

	@Autowired
	private AtmSwitchServcie atmSwitchServcie;
	
	@Override
	public void delete(InvAtmSwitch invAtmSwitch) {
		try {
			atmSwitchServcie.deleteAtmSwitch(invAtmSwitch);
		}catch (UcmdbException msg) {
			getLogger().error(msg.getMessage());
		}
	}
	
	public final Boolean isRoutingTableEnabled(InvAtmSwitch entity) {
		Boolean flag = entity.getRoutingTableAbility();		
		return flag == null ? false : flag;
	}
}
