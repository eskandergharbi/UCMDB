package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.repository.SubNetStatusRepository;

@Service
public class SubNetStatusService extends UcmdbGenericEntityService<SubNetStatus, String, SubNetStatusRepository> {
	
	public List<SubNetStatus> findAllSubNetStatusByNepStatusAttribute(String nepStatusAttributeId) {
		return getRepository().findAllSubNetStatusByNepStatusAttribute(nepStatusAttributeId);
	}

	public SubNetStatus findSubNetStatusbyName(String name) {
		return getRepository().findSubNetStatusByName(name);
	}
}
