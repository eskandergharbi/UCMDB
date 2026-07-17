package com.nettom.ace.ucmdb.ui.gis.layers;

import java.util.List;

import org.locationtech.jts.geom.Envelope;
import org.springframework.stereotype.Service;

import com.nettom.ace.gis.spi.layer.GeoLayerService;
import com.nettom.ace.gis.spi.service.AbstractEntityFeatureService;
import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.support.common.GeoQuery;
import com.nettom.ace.gis.support.geojson.Feature;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QRnc;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Rnc;
import com.nettom.ace.ucmdb.domain.service.RncService;
import com.nettom.ace.ucmdb.ui.gis.NodeOnSiteGeometryProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

@Service
public class RncLayerService extends AbstractEntityFeatureService<Rnc> {

	public static final String RNC_LAYERID = "RNC";
	protected final NodeOnSiteGeometryProvider nodeOnSiteGeometryProvider;
	
	static final QRnc node = QRnc.rnc;
	
	public RncLayerService(RncService invRncService, GeoLayerService layerService, QuerydslSpatialPredicates spatialPredicates) {
		super(
				RNC_LAYERID,
				invRncService, 
				layerService, 
				node.id, 
				node.name,
				node.versionId
			);
		
		this.nodeOnSiteGeometryProvider = new NodeOnSiteGeometryProvider(invRncService, spatialPredicates,  
				node.id, 
				node.site, 
				node.versionId);
	}
	
	@Override
	public List<Feature> fetchGeometries(GeoQuery geoQuery, Predicate filter, Expression<?>... properties) {
		return nodeOnSiteGeometryProvider.fetchGeometries(geoQuery, filter, properties);
	}
	
	@Override
	public Envelope fetchBounds(Predicate filter) {
		return nodeOnSiteGeometryProvider.fetchBounds(filter);
	}

}
