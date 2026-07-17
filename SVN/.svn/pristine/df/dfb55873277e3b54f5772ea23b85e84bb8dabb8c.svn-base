package com.nettom.ace.ucmdb.ui.gis.layers;

import java.util.List;

import org.locationtech.jts.geom.Envelope;
import org.springframework.stereotype.Service;

import com.nettom.ace.gis.spi.layer.GeoLayerService;
import com.nettom.ace.gis.spi.service.AbstractEntityFeatureService;
import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.support.common.GeoQuery;
import com.nettom.ace.gis.support.geojson.Feature;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCoaxCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCoaxCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.service.dwdm.CoaxCableService;
import com.nettom.ace.ucmdb.domain.service.dwdm.OspPathwayService;
import com.nettom.ace.ucmdb.ui.gis.CableFromOspPathwayGeometryProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

@Service
public class CoaxCableLayerService extends AbstractEntityFeatureService<CoaxCable>{
	
	public static final String COAXCABLE_LAYERID = "CoaxCable";
	protected final CableFromOspPathwayGeometryProvider cableFromOspPathwayGeometryProvider;
	
	public CoaxCableLayerService(CoaxCableService coaxCableService, 
			OspPathwayService ospPathwayService, 
			GeoLayerService featureLayerService,
			QuerydslSpatialPredicates spatialPredicates) {
		super(
				COAXCABLE_LAYERID, 
				coaxCableService, 
				featureLayerService,
				QCoaxCable.coaxCable.id, 
				QCoaxCable.coaxCable.name,
				QCoaxCable.coaxCable.versionId);
		
		
		this.cableFromOspPathwayGeometryProvider = new CableFromOspPathwayGeometryProvider(
				entityViewService,
				spatialPredicates,
				QCoaxCable.coaxCable,
				QCoaxCable.coaxCable.id,
				QCoaxCable.coaxCable.versionId,
				
				QCoaxCableToOspPathwayMapping.coaxCableToOspPathwayMapping,
				QCoaxCableToOspPathwayMapping.coaxCableToOspPathwayMapping.coaxCable,
				QCoaxCableToOspPathwayMapping.coaxCableToOspPathwayMapping.ospPathway,
				QCoaxCableToOspPathwayMapping.coaxCableToOspPathwayMapping.index
				);
	}
	
	
	@Override
	public List<Feature> fetchGeometries(GeoQuery geoQuery, Predicate filter, Expression<?>... properties) {
		return cableFromOspPathwayGeometryProvider.fetchGeometries(geoQuery, filter, properties);
	}
	
	@Override
	public Envelope fetchBounds(Predicate filter) {
		return cableFromOspPathwayGeometryProvider.fetchBounds(filter);
	}
		

}
