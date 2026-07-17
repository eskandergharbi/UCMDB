package com.nettom.ace.ucmdb.ui.gis.layers;

import java.util.List;

import org.locationtech.jts.geom.Envelope;
import org.springframework.stereotype.Service;

import com.nettom.ace.gis.spi.layer.GeoLayerService;
import com.nettom.ace.gis.spi.service.AbstractEntityFeatureService;
import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.support.common.GeoQuery;
import com.nettom.ace.gis.support.geojson.Feature;
import com.nettom.ace.ucmdb.domain.model.network.threeg.NodeB;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QNodeB;
import com.nettom.ace.ucmdb.domain.service.NodeBService;
import com.nettom.ace.ucmdb.ui.gis.NodeOnSiteGeometryProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

@Service
public class NodeBLayerService extends AbstractEntityFeatureService<NodeB> {

	public static final String NODEB_LAYERID = "NODEB";
	protected final NodeOnSiteGeometryProvider nodeOnSiteGeometryProvider;
	
	static final QNodeB node = QNodeB.nodeB;
	
	public NodeBLayerService(NodeBService invNodeBService, GeoLayerService layerService, QuerydslSpatialPredicates spatialPredicates) {
		super(
				NODEB_LAYERID,
				invNodeBService, 
				layerService, 
				node.id,
				node.name,
				node.versionId
			);
		
		this.nodeOnSiteGeometryProvider = new NodeOnSiteGeometryProvider(invNodeBService, spatialPredicates,  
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
