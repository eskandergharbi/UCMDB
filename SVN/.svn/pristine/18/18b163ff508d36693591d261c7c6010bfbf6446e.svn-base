package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMsc;
import com.nettom.ace.ucmdb.domain.repository.view.InvMscRepository;
import com.nettom.ace.ucmdb.domain.service.MscService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;

@Service
public class InvMscService extends NetworkElementService<InvMsc, String, InvMscRepository> {
	
	@Autowired
	private MscService mscService;
	@Override
	public void delete(InvMsc invMsc) {
		try {
			mscService.deleteMsc(invMsc);
		} catch (UcmdbException msg) {
			getLogger().error(msg.getMessage());
		}
	}
	
	public Set<InvMsc> findByVersionIdAndConnectedNode( String versionId,String nodeId,PossibleNodeType nodeType){
		return getRepository().findByVersionIdAndConnectedNode(versionId, nodeId, nodeType).stream().collect(Collectors.toSet());
	}

}
