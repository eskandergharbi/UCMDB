package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMgw;
import com.nettom.ace.ucmdb.domain.repository.view.InvMgwRepository;
import com.nettom.ace.ucmdb.domain.service.MgwService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;

@Service
public class InvMgwService extends NetworkElementService<InvMgw, String, InvMgwRepository> {
	
	@Autowired
	private MgwService mgwService;
	@Override
	public void delete(InvMgw invMgw) {
		try {
			mgwService.deleteMgw(invMgw);
		} catch (UcmdbException msg) {
			getLogger().error(msg.getMessage());
		}
	}
	
	public Set<InvMgw> findByVersionIdAndConnectedNode( String versionId,String nodeId,PossibleNodeType nodeType){
		return getRepository().findByVersionIdAndConnectedNode(versionId, nodeId, nodeType).stream().collect(Collectors.toSet());
	}
 
}
