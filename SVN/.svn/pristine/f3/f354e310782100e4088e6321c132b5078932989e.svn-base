package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Collection;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.network.InvFOCable;
import com.nettom.ace.ucmdb.domain.repository.view.InvFOCableRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvFOCableService extends UcmdbGenericEntityService<InvFOCable, String, InvFOCableRepository> {

	public InvFOCable findByNameAndVersionId(String elementObjectId, String selectedVersionId) {
		return getRepository().findByNameAndVersionId(elementObjectId, selectedVersionId);
	}
	
	public Collection<InvFOCable> findByVersionIdAndOspPathwayId(String versionId, String ospPathwayId) {
		return getRepository().findByVersionIdAndOspPathwayId(versionId, ospPathwayId);
	}
	
}
