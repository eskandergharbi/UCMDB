package com.nettom.ace.ucmdb.domain.service.dwdm;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.repository.dwdm.CoaxCableToOspPathwayMappingRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class CoaxCableToOspPathwayMappingService extends UcmdbGenericEntityService<CoaxCableToOspPathwayMapping, String, CoaxCableToOspPathwayMappingRepository>{

	public List<CoaxCableToOspPathwayMapping> findCoaxCableToOspPathwayMappingByCoaxCable(String coaxCable) {
		if(coaxCable==null) return null;
		return getRepository().findCoaxCableToOspPathwayMappingByCoaxCable(coaxCable);
	}

}
