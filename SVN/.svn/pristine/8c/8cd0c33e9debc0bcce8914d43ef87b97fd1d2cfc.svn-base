package com.nettom.ace.ucmdb.ui.gis.layers;

import java.util.List;

import org.locationtech.jts.geom.Envelope;
import org.springframework.stereotype.Service;

import com.nettom.ace.gis.spi.layer.GeoLayerService;
import com.nettom.ace.gis.spi.service.AbstractEntityFeatureService;
import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.support.common.GeoQuery;
import com.nettom.ace.gis.support.geojson.Feature;
import com.nettom.ace.ucmdb.domain.model.network.Mgw;
import com.nettom.ace.ucmdb.domain.model.network.QMgw;
import com.nettom.ace.ucmdb.domain.service.MgwService;
import com.nettom.ace.ucmdb.ui.gis.NodeOnSiteGeometryProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

@Service
public class MgwLayerService extends AbstractEntityFeatureService<Mgw> {

	public static final String MGW_LAYERID = "MGW";
	protected final NodeOnSiteGeometryProvider nodeOnSiteGeometryProvider;
	
	static final QMgw node = QMgw.mgw;
	
	public MgwLayerService(MgwService invMgwService, GeoLayerService layerService, QuerydslSpatialPredicates spatialPredicates) {
		super(
				MGW_LAYERID,
				invMgwService, 
				layerService, 
				node.id,
				node.name,
				node.versionId
			);
		this.nodeOnSiteGeometryProvider = new NodeOnSiteGeometryProvider(invMgwService, spatialPredicates,  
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
