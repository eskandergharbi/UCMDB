package com.nettom.ace.ucmdb.domain.service.dwdm;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.dwdm.FoCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.repository.dwdm.FoCableToOspPathwayMappingRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class FoCableToOspPathwayMappingService extends UcmdbGenericEntityService<FoCableToOspPathwayMapping, String, FoCableToOspPathwayMappingRepository>{
	
	List<FoCableToOspPathwayMapping> findFoCableToOspPathwayMappingByFoCable(String foCable){
		return getRepository().findFoCableToOspPathwayMappingByFoCable(foCable);
	}
	
	List<FoCableToOspPathwayMapping> findFoCableToOspPathwayMappingByOspPathway(String ospPathway){
		return getRepository().findFoCableToOspPathwayMappingByOspPathway(ospPathway);
	}
	
}
