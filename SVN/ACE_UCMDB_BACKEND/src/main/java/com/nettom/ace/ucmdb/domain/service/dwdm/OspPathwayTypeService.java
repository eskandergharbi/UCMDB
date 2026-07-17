package com.nettom.ace.ucmdb.domain.service.dwdm;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.dwdm.OspPathwayType;
import com.nettom.ace.ucmdb.domain.repository.dwdm.OspPathwayTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class OspPathwayTypeService extends UcmdbGenericEntityService<OspPathwayType, String, OspPathwayTypeRepository>{

	public OspPathwayType findOspPathwayTypeByName(String name) {
		return getRepository().findOspPathwayTypeByName(name);
	}
}
