package com.nettom.ace.ucmdb.ui.gis.layers;

import java.util.List;

import org.locationtech.jts.geom.Envelope;
import org.springframework.stereotype.Service;

import com.nettom.ace.gis.spi.layer.GeoLayerService;
import com.nettom.ace.gis.spi.service.AbstractEntityFeatureService;
import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.support.common.GeoQuery;
import com.nettom.ace.gis.support.geojson.Feature;
import com.nettom.ace.ucmdb.domain.model.network.fiveg.GNodeB;
import com.nettom.ace.ucmdb.domain.model.network.fiveg.QGNodeB;
import com.nettom.ace.ucmdb.domain.service.GNodeBService;
import com.nettom.ace.ucmdb.ui.gis.NodeOnSiteGeometryProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

@Service
public class GNodeBLayerService extends AbstractEntityFeatureService<GNodeB> {

	public static final String GNODEB_LAYERID = "GNODEB";
	protected final NodeOnSiteGeometryProvider nodeOnSiteGeometryProvider;
	
	static final QGNodeB node = QGNodeB.gNodeB;
	
	public GNodeBLayerService(GNodeBService invGNodeBService, GeoLayerService layerService, QuerydslSpatialPredicates spatialPredicates) {
		super(
				GNODEB_LAYERID,
				invGNodeBService, 
				layerService, 
				node.id,
				node.name,
				node.versionId
			);
		
		this.nodeOnSiteGeometryProvider = new NodeOnSiteGeometryProvider(invGNodeBService, spatialPredicates,  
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
