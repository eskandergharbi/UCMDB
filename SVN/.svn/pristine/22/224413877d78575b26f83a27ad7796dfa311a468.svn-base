package com.nettom.ace.ucmdb.domain.service.view;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.network.InvRadioAntenna;
import com.nettom.ace.ucmdb.domain.repository.view.InvRadioAntennaRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvRadioAntennaService extends UcmdbGenericEntityService<InvRadioAntenna, String, InvRadioAntennaRepository> {
	
	public List<InvRadioAntenna> findByVersionIdAndSite(String versionId, String site) {
		
		if(versionId == null || site == null)
		{
			throw new IllegalArgumentException("VersionId and Site must not be null");
		}
		return getRepository().findByVersionIdAndSite(versionId, site);
	}
	
	public Set<InvRadioAntenna> findByVersionIdAndConnectedNode( String versionId,String nodeId, String nodeType){
		return getRepository().findByVersionIdAndConnectedNode(versionId, nodeId, nodeType).stream().collect(Collectors.toSet());
	}

	
}
