package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.CCInformation;
import com.nettom.ace.ucmdb.domain.repository.version.CCInformationRepository;

@Service
public class CCInformationService  extends UcmdbGenericEntityService<CCInformation, String, CCInformationRepository> {
	
	public List<CCInformation> findByNodeIdAndVersionId(String nodeId, String versionId){
		return getRepository().findByNodeIdAndVersionId(nodeId,versionId);
	}

}
