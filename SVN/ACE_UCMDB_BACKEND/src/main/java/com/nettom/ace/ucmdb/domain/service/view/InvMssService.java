package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMss;
import com.nettom.ace.ucmdb.domain.repository.view.InvMssRepository;
import com.nettom.ace.ucmdb.domain.service.MssService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;

@Service
public class InvMssService extends NetworkElementService<InvMss, String, InvMssRepository> {

	@Autowired
	private MssService mssService;
	@Override
	public void delete(InvMss invMss) {
		try {
			mssService.deleteMss(invMss);
		} catch (UcmdbException msg) {
			getLogger().error(msg.getMessage());
		}
	}
	public Set<InvMss> findByVersionIdAndConnectedNode( String versionId,String nodeId,PossibleNodeType nodeType){
		return getRepository().findByVersionIdAndConnectedNode(versionId, nodeId, nodeType).stream().collect(Collectors.toSet());
	}
}
