package com.nettom.ace.ucmdb.domain.service.dwdm;

import java.util.Set;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.dwdm.OspPathwayPoint;
import com.nettom.ace.ucmdb.domain.repository.dwdm.OspPathwayPointRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class OspPathwayPointService extends UcmdbGenericEntityService<OspPathwayPoint, String, OspPathwayPointRepository>{
	
	public Set<OspPathwayPoint> findOspPathwayPointByOspPathway(String ospPathway){
		return getRepository().findOspPathwayPointByOspPathway(ospPathway);
	}

}
