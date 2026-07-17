package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.CircuitType;
import com.nettom.ace.ucmdb.domain.repository.catalog.CircuitTypeRepository;
import com.nettom.ace.ucmdb.domain.service.FollowedEntityService;

@Service
public class CircuitTypeService extends FollowedEntityService<CircuitType, String, CircuitTypeRepository> {
	
}
