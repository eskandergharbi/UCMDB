package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.network.InvCCInformation;
import com.nettom.ace.ucmdb.domain.repository.view.InvCCInformationRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvCCInformationService extends UcmdbGenericEntityService<InvCCInformation, String, InvCCInformationRepository> {
	
	public InvCCInformation findByObjectIdAndVersionId(String objectId, String versionId){
		return getRepository().findByObjectIdAndVersionId(objectId, versionId).orElse(null);
	}
}
