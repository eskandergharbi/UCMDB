package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAdm;
import com.nettom.ace.ucmdb.domain.repository.view.InvAdmRepository;
import com.nettom.ace.ucmdb.domain.service.AdmService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;

@Service
public class InvAdmService extends NetworkElementService<InvAdm, String, InvAdmRepository> {

	@Autowired
	private AdmService  admService;
	@Override
	public InvAdm save(InvAdm invNode) {
		  try {
			admService.saveAdm(invNode, invNode.getVersionId(), false);
		} catch (UcmdbException e) {
		 
			e.printStackTrace();
		}
		  return loadById(invNode.getId());
	}
	
	public final Boolean isRoutingTableEnabled(InvAdm entity) {
		Boolean flag = entity.getRoutingTableAbility();		
		return flag == null ? false : flag;
	}
}
