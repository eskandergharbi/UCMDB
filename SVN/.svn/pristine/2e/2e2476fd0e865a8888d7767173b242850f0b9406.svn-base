package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgsn;
import com.nettom.ace.ucmdb.domain.repository.view.InvSgsnRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.domain.service.SgsnService;

@Service
public class InvSgsnService extends NetworkElementService<InvSgsn, String, InvSgsnRepository> {
	
	@Autowired
	private SgsnService sgsnService;
	
	@Override
	public void delete(InvSgsn invSgsn) {
		try {
			sgsnService.deleteSgsn(invSgsn);
		} catch (UcmdbException msg) {
			getLogger().error(msg.getMessage());
		}
	}
	
	public Set<InvSgsn> findByVersionIdAndConnectedNode( String versionId,String nodeId,PossibleNodeType nodeType){
		return getRepository().findByVersionIdAndConnectedNode(versionId, nodeId, nodeType).stream().collect(Collectors.toSet());
	}

}
