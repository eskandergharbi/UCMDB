package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ProcessingBoardMapping;
import com.nettom.ace.ucmdb.domain.repository.version.ProcessingBoardMappingRepository;

@Service
public class ProcessingBoardMappingService
		extends UcmdbGenericEntityService<ProcessingBoardMapping, String, ProcessingBoardMappingRepository> {

	public Iterable<ProcessingBoardMapping> findByModelName(String modelName) {
 		return getRepository().findByModelName(modelName);
	}

}
