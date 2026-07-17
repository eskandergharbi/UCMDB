package com.nettom.ace.ucmdb.domain.service.view;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvPgw;
import com.nettom.ace.ucmdb.domain.repository.view.InvPgwRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.domain.service.PgwService;

@Service
public class InvPgwService extends NetworkElementService<InvPgw, String, InvPgwRepository> {

	@Autowired
	private PgwService pgwService;
	@Override
	public void delete(InvPgw invPgw) {
		try {
			pgwService.deletePgw(invPgw);
		} catch (UcmdbException msg) {
			getLogger().error(msg.getMessage());
		}
	}

	
	public Set<InvPgw> findByVersionIdAndConnectedNode( String versionId,String nodeId,PossibleNodeType nodeType){
		return getRepository().findByVersionIdAndConnectedNode(versionId, nodeId, nodeType).stream().collect(Collectors.toSet());
	}
	
	public boolean pgwExist(String versionId, String name, String id) {
		List<InvPgw> sitesList = getRepository().findByNameAndObjectIdAndVersionId(versionId, name, id);
		return sitesList!=null && sitesList.size() >0;
	}
}
