package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.QZoneType;
import com.nettom.ace.ucmdb.domain.model.catalog.ZoneType;
import com.nettom.ace.ucmdb.domain.repository.catalog.ZoneTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class ZoneTypeService extends UcmdbGenericEntityService<ZoneType, String, ZoneTypeRepository> {

	public ZoneType findByName(String name) {
		return getJPAQueryFactory().selectFrom(QZoneType.zoneType).where(QZoneType.zoneType.name.equalsIgnoreCase(name)).fetchFirst();
//		return getRepository().findByNameIgnoreCase(name);
	}
	
}
