package com.nettom.ace.ucmdb.ui.gis.layers;

import java.util.List;

import org.locationtech.jts.geom.Envelope;
import org.springframework.stereotype.Service;

import com.nettom.ace.gis.spi.layer.GeoLayerService;
import com.nettom.ace.gis.spi.service.AbstractEntityFeatureService;
import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.support.common.GeoQuery;
import com.nettom.ace.gis.support.geojson.Feature;
import com.nettom.ace.ucmdb.domain.model.network.Ggsn;
import com.nettom.ace.ucmdb.domain.model.network.QGgsn;
import com.nettom.ace.ucmdb.domain.service.GgsnService;
import com.nettom.ace.ucmdb.ui.gis.NodeOnSiteGeometryProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

@Service
public class GgsnLayerService extends AbstractEntityFeatureService<Ggsn> {

	public static final String GGSN_LAYERID = "GGSN";
	protected final NodeOnSiteGeometryProvider nodeOnSiteGeometryProvider;
	
	static final QGgsn node = QGgsn.ggsn;
	
	public GgsnLayerService(GgsnService invGgsnService, GeoLayerService layerService, QuerydslSpatialPredicates spatialPredicates) {
		super(
				GGSN_LAYERID,
				invGgsnService, 
				layerService, 
				node.id,
				node.name,
				node.versionId
			);
		
		this.nodeOnSiteGeometryProvider = new NodeOnSiteGeometryProvider(invGgsnService, spatialPredicates,  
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
