package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHss;
import com.nettom.ace.ucmdb.domain.repository.view.InvHssRepository;
import com.nettom.ace.ucmdb.domain.service.HssService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;

@Service
public class InvHssService extends NetworkElementService<InvHss, String, InvHssRepository> {

	@Autowired
	private HssService hssService;
	@Override
	public void delete(InvHss invHss) {
		try {
			hssService.deleteHss(invHss);
		} catch (UcmdbException msg) {
			getLogger().error(msg.getMessage());
		}
	}
	public Set<InvHss> findByVersionIdAndConnectedNode( String versionId,String nodeId,PossibleNodeType nodeType){
		return getRepository().findByVersionIdAndConnectedNode(versionId, nodeId, nodeType).stream().collect(Collectors.toSet());
	}
}
