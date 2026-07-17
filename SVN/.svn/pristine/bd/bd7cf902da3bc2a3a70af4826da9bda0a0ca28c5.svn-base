package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGNodeB;
import com.nettom.ace.ucmdb.domain.repository.view.InvGNodeBRepository;
import com.nettom.ace.ucmdb.domain.service.GNodeBService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;

@Service
public class InvGNodeBService extends NetworkElementService<InvGNodeB, String, InvGNodeBRepository> {

	@Autowired
	private GNodeBService gNodeBService ;
	
	@Override
	public InvGNodeB save(InvGNodeB invNode) {
		try {
			gNodeBService.saveGNodeB(invNode, invNode.getVersionId(), false);
		} catch (UcmdbException e) {
			getLogger().error("Error while saving gnodeb : ",e);
			throw new RuntimeException(e.getMessage());
		}
		return invNode ;
	}

	public void delete(InvGNodeB invNode, String versionId) throws UcmdbException {

       gNodeBService.deleteGNodeB(invNode, versionId);
		
	}
}
