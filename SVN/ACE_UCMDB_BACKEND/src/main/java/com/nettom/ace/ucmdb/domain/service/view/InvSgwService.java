package com.nettom.ace.ucmdb.domain.service.view;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgw;
import com.nettom.ace.ucmdb.domain.repository.view.InvSgwRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.domain.service.SGWService;

@Service
public class InvSgwService extends NetworkElementService<InvSgw, String, InvSgwRepository> {

	@Autowired
	private SGWService sgwService;
	
	public List<InvSgw> findByVersionIdAndSiteId(String versionId, String siteId) {
		return getRepository().findByVersionIdAndSiteId(versionId, siteId);
	}
	
	@Override
	public void delete(InvSgw invSgw) {
		try {
			sgwService.deleteSgw(invSgw);
		} catch (UcmdbException msg) {
			getLogger().error(msg.getMessage());
		}
	}

	public Set<InvSgw> findByVersionIdAndConnectedNode( String versionId,String nodeId,PossibleNodeType nodeType){
		return getRepository().findByVersionIdAndConnectedNode(versionId, nodeId, nodeType).stream().collect(Collectors.toSet());
	}

}
