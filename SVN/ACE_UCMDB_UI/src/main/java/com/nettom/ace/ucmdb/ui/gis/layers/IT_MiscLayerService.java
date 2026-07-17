package com.nettom.ace.ucmdb.ui.gis.layers;

import java.util.List;

import org.locationtech.jts.geom.Envelope;
import org.springframework.stereotype.Service;

import com.nettom.ace.gis.spi.layer.GeoLayerService;
import com.nettom.ace.gis.spi.service.AbstractEntityFeatureService;
import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.support.common.GeoQuery;
import com.nettom.ace.gis.support.geojson.Feature;
import com.nettom.ace.ucmdb.domain.model.network.MiscTraffic;
import com.nettom.ace.ucmdb.domain.model.network.QMiscTraffic;
import com.nettom.ace.ucmdb.domain.service.network.MiscTrafficService;
import com.nettom.ace.ucmdb.ui.gis.NodeOnSiteGeometryProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

@Service
public class IT_MiscLayerService extends AbstractEntityFeatureService<MiscTraffic> {

	public static final String IT_Misc_LAYERID = "IT_Misc";
	protected final NodeOnSiteGeometryProvider nodeOnSiteGeometryProvider;
	
	static final QMiscTraffic node = QMiscTraffic.miscTraffic;
	
	public IT_MiscLayerService(MiscTrafficService invMiscTrafficService, GeoLayerService layerService, QuerydslSpatialPredicates spatialPredicates) {
		super(
				IT_Misc_LAYERID,
				invMiscTrafficService, 
				layerService, 
				node.id,
				node.name,
				node.versionId
			);
		this.nodeOnSiteGeometryProvider = new NodeOnSiteGeometryProvider(invMiscTrafficService, spatialPredicates,  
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
