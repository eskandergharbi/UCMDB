package com.nettom.ace.ucmdb.ui.gis.layers;

import java.util.List;

import org.locationtech.jts.geom.Envelope;
import org.springframework.stereotype.Service;

import com.nettom.ace.gis.spi.layer.GeoLayerService;
import com.nettom.ace.gis.spi.service.AbstractEntityFeatureService;
import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.support.common.GeoQuery;
import com.nettom.ace.gis.support.geojson.Feature;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.network.zone.QNpsZone;
import com.nettom.ace.ucmdb.domain.service.NpsZoneService;
import com.nettom.ace.ucmdb.ui.gis.HasSpatialGeometryColumnProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

@Service
public class ZoneLayerService extends AbstractEntityFeatureService<NpsZone> {

	public static final String ZONE_LAYERID = "Zone";
	
	protected final HasSpatialGeometryColumnProvider hasSpatialGeometryColumnProvider;
	
	protected static final QNpsZone entity = QNpsZone.npsZone;
	
	public ZoneLayerService(NpsZoneService zoneService, 
			GeoLayerService featureLayerService, QuerydslSpatialPredicates spatialPredicates) {
		super(
				ZONE_LAYERID, 
				zoneService, 
				featureLayerService,
				entity.id,
				entity.name,
				null,
				QNpsZone.npsZone.category
			);
		
		this.hasSpatialGeometryColumnProvider = new HasSpatialGeometryColumnProvider(zoneService, spatialPredicates, 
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
