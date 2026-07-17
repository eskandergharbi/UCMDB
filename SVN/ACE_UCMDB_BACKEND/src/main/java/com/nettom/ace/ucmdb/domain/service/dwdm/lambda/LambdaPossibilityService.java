package com.nettom.ace.ucmdb.domain.service.dwdm.lambda;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaPossibility;
import com.nettom.ace.ucmdb.domain.repository.dwdm.lambda.LambdaPossibilityRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class LambdaPossibilityService extends UcmdbGenericEntityService<LambdaPossibility, String, LambdaPossibilityRepository> {

	public LambdaPossibility findById(String id) {
		return getRepository().findById(id).orElse(null);
	}
}
