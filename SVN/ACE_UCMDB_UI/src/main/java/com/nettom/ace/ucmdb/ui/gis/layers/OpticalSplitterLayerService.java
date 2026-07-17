package com.nettom.ace.ucmdb.ui.gis.layers;

import java.util.List;

import org.locationtech.jts.geom.Envelope;
import org.springframework.stereotype.Service;

import com.nettom.ace.gis.spi.layer.GeoLayerService;
import com.nettom.ace.gis.spi.service.AbstractEntityFeatureService;
import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.support.common.GeoQuery;
import com.nettom.ace.gis.support.geojson.Feature;
import com.nettom.ace.ucmdb.domain.model.network.OpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.network.QOpticalSplitter;
import com.nettom.ace.ucmdb.domain.service.network.OpticalSplitterService;
import com.nettom.ace.ucmdb.ui.gis.NodeOnSiteGeometryProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

@Service
public class OpticalSplitterLayerService extends AbstractEntityFeatureService<OpticalSplitter> {

	public static final String OpticalSplitter_LAYERID = "OpticalSplitter";
	protected final NodeOnSiteGeometryProvider nodeOnSiteGeometryProvider;
	
	static final QOpticalSplitter node = QOpticalSplitter.opticalSplitter;
	
	public OpticalSplitterLayerService(OpticalSplitterService invOpticalSplitterService, GeoLayerService layerService, QuerydslSpatialPredicates spatialPredicates) {
		super(
				OpticalSplitter_LAYERID,
				invOpticalSplitterService, 
				layerService, 
				node.id,
				node.name,
				node.versionId
			);
		
		this.nodeOnSiteGeometryProvider = new NodeOnSiteGeometryProvider(invOpticalSplitterService, spatialPredicates,  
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
