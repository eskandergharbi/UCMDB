package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.RanBsNodeType;
import com.nettom.ace.ucmdb.domain.repository.catalog.RanBsNodeTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class RanBsNodeTypeService extends UcmdbGenericEntityService<RanBsNodeType, String, RanBsNodeTypeRepository> {

	public RanBsNodeType findRanBsTypeByName(String name) {
		return getRepository().findRanBsTypeByName(name);
	}
	
}
