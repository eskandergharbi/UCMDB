package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHlr;
import com.nettom.ace.ucmdb.domain.repository.view.InvHlrRepository;
import com.nettom.ace.ucmdb.domain.service.HlrService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;

@Service
public class InvHlrService extends NetworkElementService<InvHlr, String, InvHlrRepository> {
	@Autowired
	private HlrService hlrService;
	
	@Override
	public void delete(InvHlr invHlr) {
		try {
			hlrService.deleteHlr(invHlr);
		} catch (UcmdbException msg) {
			getLogger().error("Errr whie deeting HLR ",msg.getMessage());
		}
	}

	public Set<InvHlr> findByVersionIdAndConnectedNode( String versionId,String nodeId,PossibleNodeType nodeType){
		return getRepository().findByVersionIdAndConnectedNode(versionId, nodeId, nodeType).stream().collect(Collectors.toSet());
	}
}
