package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.logical.PointCode;
import com.nettom.ace.ucmdb.domain.repository.version.PointCodeRepository;

@Service
public class PointCodeService extends UcmdbGenericEntityService<PointCode, String, PointCodeRepository>{

	public List<PointCode> findByParticipant(String participant){
		return getRepository().findByParticipant(participant);
	}
}
