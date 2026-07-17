package com.nettom.ace.ucmdb.domain.service.view;

import java.util.LinkedHashSet;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.bilgi.geokit.kernel.feature.geom.GKPoint;
import com.bilgi.geokit.kernel.funmw.calculations.Datum;
import com.bilgi.geokit.kernel.funmw.calculations.MWCalculationUtils;
import com.bilgi.geokit.kernel.funmw.calculations.Position;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspPathwayPoint;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspPathwayType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOspPathway;
import com.nettom.ace.ucmdb.domain.repository.view.InvOspPathwayRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;


@Service
public class InvOspPathwayService extends UcmdbGenericEntityService<InvOspPathway, String, InvOspPathwayRepository> {

	public InvOspPathway findByNameAndVersionId(String elementObjectId, String selectedVersionId) {
		return getRepository().findByNameAndVersionId(elementObjectId, selectedVersionId);
	}
	
	
	public  Double getOspPathwayLength(InvOspPathway ospPahway, Double site1Long, Double site1Lat, Double site2Long, Double site2Lat) throws UcmdbException {
		
		GKPoint pointSite1 = new GKPoint(site1Long, site1Lat);
		GKPoint pointSite2 = new GKPoint(site2Long, site2Lat);
		
		Set<GKPoint> points = new LinkedHashSet<GKPoint>();
		points.add(pointSite1);
		Double distance = 0d;
		
		for (OspPathwayPoint ospPahwayPoint : UcmdbServiceProvider.getInstance().getOspPathwayPointService().findOspPathwayPointByOspPathway(ospPahway.getId()))
		{
			GKPoint point = new GKPoint(ospPahwayPoint.getX(), ospPahwayPoint.getY());
			
			points.add(point);
		}
		points.add(pointSite2);
		
		for (int i = 0; i < points.size() - 1; i++)
		{
			GKPoint point1 = (GKPoint) points.toArray()[i];
			GKPoint point2 = (GKPoint) points.toArray()[i + 1];
			Position position1 = new Position(point1.getX(), point1.getY(), new Datum());
			Position position2 = new Position(point2.getX(), point2.getY(), new Datum());
			distance += MWCalculationUtils.calculateDistances("", position1, position2);
		}
		
		return distance;
	 
	}


	public int getCountOfInnerDuct(InvOspPathway pathway, String versionId) {

	    if (pathway == null 
	        || pathway.getId() == null 
	        || pathway.getOsppathwaytypeId() == null) {
	        return 0; 
	    }

	    OspPathwayType foDepType =
	        UcmdbServiceProvider.getInstance()
	            .getOspPathwayTypeService()
	            .loadById(pathway.getOsppathwaytypeId());

	    if (foDepType == null || foDepType.getCountOfInnerDucts() == null) {
	        return 0;
	    }

	    return foDepType.getCountOfInnerDucts();
	}


}
