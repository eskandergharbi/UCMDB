package com.nettom.ace.ucmdb.ui.gis.layers;

import java.util.List;

import org.locationtech.jts.geom.Envelope;
import org.springframework.stereotype.Service;

import com.nettom.ace.gis.spi.layer.GeoLayerService;
import com.nettom.ace.gis.spi.service.AbstractEntityFeatureService;
import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.support.common.GeoQuery;
import com.nettom.ace.gis.support.geojson.Feature;
import com.nettom.ace.ucmdb.domain.model.network.Hlr;
import com.nettom.ace.ucmdb.domain.model.network.QHlr;
import com.nettom.ace.ucmdb.domain.service.HlrService;
import com.nettom.ace.ucmdb.ui.gis.NodeOnSiteGeometryProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

@Service
public class HlrLayerService extends AbstractEntityFeatureService<Hlr> {

	public static final String HLR_LAYERID = "HLR";
	protected final NodeOnSiteGeometryProvider nodeOnSiteGeometryProvider;
	
	
	static final QHlr node = QHlr.hlr;
	
	public HlrLayerService(HlrService invHlrService, GeoLayerService layerService, QuerydslSpatialPredicates spatialPredicates) {
		super(
				HLR_LAYERID,
				invHlrService, 
				layerService, 
				node.id,
				node.name,
				node.versionId
			);
		
		this.nodeOnSiteGeometryProvider = new NodeOnSiteGeometryProvider(invHlrService, spatialPredicates,  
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
