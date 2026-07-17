package com.nettom.ace.ucmdb.domain.service.common;


import java.util.List;
import java.util.Map;

import com.bilgi.geokit.kernel.coordsys.GKCoordSysWarehouse;
import com.bilgi.geokit.kernel.coordsys.model.GKICoordinateSystem;
import com.bilgi.geokit.kernel.feature.geom.GKPoint;
import com.bilgi.geokit.kernel.transform.GKCoordinateTransformFactory;
import com.bilgi.geokit.kernel.transform.GKICoordinateTransform;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.Operator;
import com.nettom.ace.ucmdb.domain.model.QOperator;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.dsl.BooleanExpression;

public class ServerParser {
	protected ServerCsvHandler builder = null;
	String sep = ";";
	protected List<? extends NepObject> object;
	protected Operator defaultOperator;
	
	public ServerParser(ServerCsvHandler _builder, List<? extends NepObject> _object) {
		super();
		builder = _builder;
		if(builder != null)
		{
			builder.setIgnoreHeader(false);
			builder.setAutoImporter(true);
		}
		object = _object;
		
		initDefaultOperator();
	}
	
	private void initDefaultOperator() {
		
		defaultOperator = UcmdbServiceProvider.getInstance().getOperatorService()
				.findAnyMatching(QOperator.operator.isDefault.eq(true)).stream().findFirst().orElse(null);
			
				
		
	}

	public void parseNpsObject() throws UcmdbException {
		builder.startDocument();
		int lineNumber = 0;
		for (NepObject npsObject : object)
		{
			String[] champs = null;
			
			champs = getStrListFromObj(npsObject);
			// TODO check this code HK Deprecated this line
			lineNumber++;
			builder.line(champs, lineNumber);  
			
//				if( !npsObject.getXmlID().contains("null_null"))
			{
				Map<String, Object> mapObj = getMapFromObject(npsObject);
				builder.line(mapObj, lineNumber);
			}
		}
		builder.endDocument();		
	}
	
	protected String[] getStrListFromObj(NepObject object) {
		return null;
	}
	
	protected Map<String, Object> getMapFromObject(NepObject object)
	{
		return null;
	}
	
	protected String[] getStrListFromObj(NepObject object, List<Object> childs) {
		return null;
	}
	
	public static GKPoint getCoordinatesInSystem(Double x, Double y, String coordSysName) {
		
		if(x != null && y != null)
		{
			if(coordSysName == null || coordSysName.trim().isEmpty())
				coordSysName = "geo_wgs84";
			
			GKPoint point = new GKPoint(x, y);
			GKICoordinateSystem srccoordSys = GKCoordSysWarehouse.getGeographicCoordinateSystem(coordSysName);
			if(srccoordSys == null)
				srccoordSys = GKCoordSysWarehouse.getProjectedCoordinateSystem(coordSysName);
			GKICoordinateSystem coorSysDest = null;
			coorSysDest = GKCoordSysWarehouse.getGeographicCoordinateSystem("geo_wgs84");
			if(coorSysDest == null)
				coorSysDest = GKCoordSysWarehouse.getProjectedCoordinateSystem("geo_wgs84");
			GKICoordinateTransform coorTr = GKCoordinateTransformFactory.defaultFactory.createFromCoordinateSystems(srccoordSys, coorSysDest);
			coorTr.getMathTransform().transform(point);
			return point;
		}
		return null;
	}
}

