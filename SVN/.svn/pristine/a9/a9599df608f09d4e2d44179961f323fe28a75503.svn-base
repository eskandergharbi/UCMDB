package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.catalog.FunctionalRole;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCoreElement;
import com.nettom.ace.ucmdb.domain.repository.view.InvCoreElementRepository;
import com.nettom.ace.ucmdb.domain.service.CoreElementService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;

@Service
public class InvCoreElementService extends NetworkElementService<InvCoreElement, String, InvCoreElementRepository> {
	
	@Autowired
	private CoreElementService coreElementService;
	
	@Override
	public void delete(InvCoreElement invCoreElement) {
		try {
			coreElementService.deleteCoreElement(invCoreElement);
		}catch (UcmdbException msg) {
			getLogger().error(msg.getMessage());
		}
	}
	
	public Set<FunctionalRole> findSelectedFunctionalRoles(InvCoreElement editedElement) {
		return getRepository().findSelectedFunctionalRoles(editedElement.getId());
	}

}
