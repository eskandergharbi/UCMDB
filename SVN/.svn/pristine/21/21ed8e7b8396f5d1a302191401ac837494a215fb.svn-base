package com.nettom.ace.ucmdb.domain.service.dwdm;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.dwdm.CopperCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.repository.dwdm.CopperCableToOspPathwayMappingRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class CopperCableToOspPathwayMappingService extends UcmdbGenericEntityService<CopperCableToOspPathwayMapping, String, CopperCableToOspPathwayMappingRepository>{

	List<CopperCableToOspPathwayMapping> findCopperCableToOspPathwayMappingByCopperCable (String copperCable){
		if(copperCable==null) return null;
		return getRepository().findCopperCableToOspPathwayMappingByCopperCable(copperCable);
	}
}
