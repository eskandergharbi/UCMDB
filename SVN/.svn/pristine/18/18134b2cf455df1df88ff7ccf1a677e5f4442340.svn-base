package com.nettom.ace.ucmdb.ui.gis.layers;

import java.util.List;

import org.locationtech.jts.geom.Envelope;
import org.springframework.stereotype.Service;

import com.nettom.ace.gis.spi.layer.GeoLayerService;
import com.nettom.ace.gis.spi.service.AbstractEntityFeatureService;
import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.support.common.GeoQuery;
import com.nettom.ace.gis.support.geojson.Feature;
import com.nettom.ace.ucmdb.domain.model.network.Ipclk;
import com.nettom.ace.ucmdb.domain.model.network.QIpclk;
import com.nettom.ace.ucmdb.domain.service.network.IpclkService;
import com.nettom.ace.ucmdb.ui.gis.NodeOnSiteGeometryProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

@Service
public class IpclkLayerService extends AbstractEntityFeatureService<Ipclk> {

	public static final String IPCLK_LAYERID = "IPCLK";
	protected final NodeOnSiteGeometryProvider nodeOnSiteGeometryProvider;
	
	static final QIpclk node = QIpclk.ipclk;
	
	public IpclkLayerService(IpclkService invIpclkService, GeoLayerService layerService, QuerydslSpatialPredicates spatialPredicates) {
		super(
				IPCLK_LAYERID,
				invIpclkService, 
				layerService, 
				node.id,
				node.name,
				node.versionId
			);
		
		this.nodeOnSiteGeometryProvider = new NodeOnSiteGeometryProvider(invIpclkService, spatialPredicates,  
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
