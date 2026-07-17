package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGgsn;
import com.nettom.ace.ucmdb.domain.repository.view.InvGgsnRepository;
import com.nettom.ace.ucmdb.domain.service.GgsnService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;

@Service
public class InvGgsnService extends NetworkElementService<InvGgsn, String, InvGgsnRepository> {
	
	@Autowired
	private GgsnService ggsnService;
	@Override
	public void delete(InvGgsn invGgsn) {
		try {
			ggsnService.deleteGgsn(invGgsn);
		} catch (UcmdbException msg) {
			getLogger().error("Errr whie deeting GGSN ",msg.getMessage());
		}
	}
	public Set<InvGgsn> findByVersionIdAndConnectedNode( String versionId,String nodeId,PossibleNodeType nodeType){
		return getRepository().findByVersionIdAndConnectedNode(versionId, nodeId, nodeType).stream().collect(Collectors.toSet());
	}

}
