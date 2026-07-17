package com.nettom.ace.ucmdb.ui.gis.layers;

import java.util.List;

import org.locationtech.jts.geom.Envelope;
import org.springframework.stereotype.Service;

import com.nettom.ace.gis.spi.layer.GeoLayerService;
import com.nettom.ace.gis.spi.service.AbstractEntityFeatureService;
import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.support.common.GeoQuery;
import com.nettom.ace.gis.support.geojson.Feature;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.QFoCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.QFoCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.service.dwdm.FoCableService;
import com.nettom.ace.ucmdb.domain.service.dwdm.OspPathwayService;
import com.nettom.ace.ucmdb.ui.gis.CableFromOspPathwayGeometryProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

@Service
public class FoCableLayerService extends AbstractEntityFeatureService<FoCable> {

	public static final String FoCable_LAYERID = "FoCable";
	
	protected final CableFromOspPathwayGeometryProvider cableFromOspPathwayGeometryProvider;
	
	public FoCableLayerService(FoCableService foCableService, 
			OspPathwayService ospPathwayService, 
			GeoLayerService featureLayerService,
			QuerydslSpatialPredicates spatialPredicates) {
		super(
				FoCable_LAYERID,
				foCableService, 
				featureLayerService,
				QFoCable.foCable.id,  
				QFoCable.foCable.name,
				null);
	
		this.cableFromOspPathwayGeometryProvider = new CableFromOspPathwayGeometryProvider(
				entityViewService,
				spatialPredicates,
				QFoCable.foCable,
				QFoCable.foCable.id,
				QFoCable.foCable.versionId,
				
				QFoCableToOspPathwayMapping.foCableToOspPathwayMapping,
				QFoCableToOspPathwayMapping.foCableToOspPathwayMapping.foCable,
				QFoCableToOspPathwayMapping.foCableToOspPathwayMapping.ospPathway,
				QFoCableToOspPathwayMapping.foCableToOspPathwayMapping.index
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

