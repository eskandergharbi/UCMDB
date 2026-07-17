package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.StatusAttributeSubNetStatusId;
import com.nettom.ace.ucmdb.domain.model.StatusAttributeSubNetStatusRelation;
import com.nettom.ace.ucmdb.domain.repository.StatusAttributeSubNetStatusRelationRepository;

@Service
public class StatusAttributeSubNetStatusRelationService
        extends UcmdbGenericEntityService<StatusAttributeSubNetStatusRelation, StatusAttributeSubNetStatusId, StatusAttributeSubNetStatusRelationRepository> {
	public List<StatusAttributeSubNetStatusRelation> findByNepStatusAttribute_Id(String nepStatusAttributeId){
		return getRepository().findByNepStatusAttributeId(nepStatusAttributeId);
	}
}
