package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.ShelfType;
import com.nettom.ace.ucmdb.domain.repository.catalog.ShelfTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
@Service
public class ShelfTypeService  extends UcmdbGenericEntityService<ShelfType, String, ShelfTypeRepository> {

	public ShelfType findByShelfType(String shelfType) {
		return getRepository().findFirstByShelfTypeId(shelfType);
	}

}

