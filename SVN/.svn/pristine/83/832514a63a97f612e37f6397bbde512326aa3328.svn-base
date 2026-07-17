package com.nettom.ace.ucmdb.ui.gis.layers;

import java.util.List;

import org.locationtech.jts.geom.Envelope;
import org.springframework.stereotype.Service;

import com.nettom.ace.gis.spi.layer.GeoLayerService;
import com.nettom.ace.gis.spi.service.AbstractEntityFeatureService;
import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.support.common.GeoQuery;
import com.nettom.ace.gis.support.geojson.Feature;
import com.nettom.ace.ucmdb.domain.model.network.QRanBsNode;
import com.nettom.ace.ucmdb.domain.model.network.RanBsNode;
import com.nettom.ace.ucmdb.domain.service.RanBsNodeService;
import com.nettom.ace.ucmdb.ui.gis.NodeOnSiteGeometryProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

@Service
public class RanBsLayerService extends AbstractEntityFeatureService<RanBsNode> {

	public static final String RANBS_LAYERID = "RANBS";
	protected final NodeOnSiteGeometryProvider nodeOnSiteGeometryProvider;
	
	static final QRanBsNode node = QRanBsNode.ranBsNode;
	
	public RanBsLayerService(RanBsNodeService invRanBsNodeService, GeoLayerService layerService, QuerydslSpatialPredicates spatialPredicates) {
		super(
				RANBS_LAYERID,
				invRanBsNodeService, 
				layerService, 
				node.id,
				node.name,
				node.versionId
			);
		this.nodeOnSiteGeometryProvider = new NodeOnSiteGeometryProvider(invRanBsNodeService, spatialPredicates,  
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
