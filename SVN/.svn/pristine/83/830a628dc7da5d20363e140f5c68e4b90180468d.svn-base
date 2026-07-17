package com.nettom.ace.ucmdb.domain.service.view;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMme;
import com.nettom.ace.ucmdb.domain.repository.view.InvMmeRepository;
import com.nettom.ace.ucmdb.domain.service.MMEService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;

@Service
public class InvMmeService extends NetworkElementService<InvMme, String, InvMmeRepository> {

	@Autowired
	private MMEService mmeService;
	
	public List<InvMme> findByVersionIdAndSiteId(String versionId, String siteId) {
		return getRepository().findByVersionIdAndSiteId(versionId, siteId);
	}
	
	@Override
	public void delete(InvMme invMme) {
		try {
			mmeService.deleteMme(invMme);
		} catch (UcmdbException msg) {
			getLogger().error(msg.getMessage());
		}
	}
	
	public Set<InvMme> findByVersionIdAndConnectedNode( String versionId,String nodeId,PossibleNodeType nodeType){
		return getRepository().findByVersionIdAndConnectedNode(versionId, nodeId, nodeType).stream().collect(Collectors.toSet());
	}
}
