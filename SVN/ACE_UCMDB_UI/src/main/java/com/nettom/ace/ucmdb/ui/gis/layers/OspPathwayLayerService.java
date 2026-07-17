package com.nettom.ace.ucmdb.ui.gis.layers;

import java.util.List;

import org.locationtech.jts.geom.Envelope;
import org.springframework.stereotype.Service;

import com.nettom.ace.gis.spi.layer.GeoLayerService;
import com.nettom.ace.gis.spi.service.AbstractEntityFeatureService;
import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.support.common.GeoQuery;
import com.nettom.ace.gis.support.geojson.Feature;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspPathway;
import com.nettom.ace.ucmdb.domain.model.dwdm.QOspPathway;
import com.nettom.ace.ucmdb.domain.service.dwdm.OspPathwayService;
import com.nettom.ace.ucmdb.ui.gis.HasSpatialGeometryColumnProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;


@Service
public class OspPathwayLayerService extends AbstractEntityFeatureService<OspPathway> {

	public static final String OSP_PATHWAY_LAYERID = "OspPathway";
	protected final HasSpatialGeometryColumnProvider hasSpatialGeometryColumnProvider;
	
	protected static final QOspPathway entity = QOspPathway.ospPathway;
	
	public OspPathwayLayerService(OspPathwayService ospPathwayService, 
			GeoLayerService featureLayerService, QuerydslSpatialPredicates spatialPredicates) {
		super(
				OSP_PATHWAY_LAYERID, 
				ospPathwayService, 
				featureLayerService,
				entity.id, 
				entity.name,
				null
			);
		
		this.hasSpatialGeometryColumnProvider = new HasSpatialGeometryColumnProvider(ospPathwayService, spatialPredicates, 
				entity.id, 
				entity.geometry);
		
	}
	
	@Override
	public List<Feature> fetchGeometries(GeoQuery geoQuery, Predicate filter, Expression<?>... properties) {
		return hasSpatialGeometryColumnProvider.fetchGeometries(geoQuery, filter, properties);

	}

	@Override
	public Envelope fetchBounds(Predicate filter) {
		return hasSpatialGeometryColumnProvider.fetchBounds(filter);
	}

}
