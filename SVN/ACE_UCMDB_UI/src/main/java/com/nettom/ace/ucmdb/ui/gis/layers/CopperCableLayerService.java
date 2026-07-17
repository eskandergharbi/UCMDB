package com.nettom.ace.ucmdb.ui.gis.layers;

import java.util.List;

import org.locationtech.jts.geom.Envelope;
import org.springframework.stereotype.Service;

import com.nettom.ace.gis.spi.layer.GeoLayerService;
import com.nettom.ace.gis.spi.service.AbstractEntityFeatureService;
import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.support.common.GeoQuery;
import com.nettom.ace.gis.support.geojson.Feature;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCopperCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCopperCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.service.dwdm.CopperCableService;
import com.nettom.ace.ucmdb.domain.service.dwdm.OspPathwayService;
import com.nettom.ace.ucmdb.ui.gis.CableFromOspPathwayGeometryProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

@Service
public class CopperCableLayerService extends AbstractEntityFeatureService<CopperCable>{

	public static final String COPPERCABLE_LAYERID = "CopperCable";
	protected final CableFromOspPathwayGeometryProvider cableFromOspPathwayGeometryProvider;
	
	public CopperCableLayerService(CopperCableService copperCableService, 
			OspPathwayService ospPathwayService, 
			GeoLayerService featureLayerService,
			QuerydslSpatialPredicates spatialPredicates) {
		super(
				COPPERCABLE_LAYERID, 
				copperCableService, 
				featureLayerService, 
				QCopperCable.copperCable.id, 
				QCopperCable.copperCable.name,
				QCopperCable.copperCable.versionId);
		
		
		this.cableFromOspPathwayGeometryProvider = new CableFromOspPathwayGeometryProvider(
				entityViewService,
				spatialPredicates,
				QCopperCable.copperCable,
				QCopperCable.copperCable.id,
				QCopperCable.copperCable.versionId,
				
				QCopperCableToOspPathwayMapping.copperCableToOspPathwayMapping,
				QCopperCableToOspPathwayMapping.copperCableToOspPathwayMapping.copperCable,
				QCopperCableToOspPathwayMapping.copperCableToOspPathwayMapping.ospPathway,
				QCopperCableToOspPathwayMapping.copperCableToOspPathwayMapping.index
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
