package com.nettom.ace.ucmdb.ui.gis.layers;

import java.util.List;

import org.locationtech.jts.geom.Envelope;
import org.springframework.stereotype.Service;

import com.nettom.ace.gis.spi.layer.GeoLayerService;
import com.nettom.ace.gis.spi.service.AbstractEntityFeatureService;
import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.support.common.GeoQuery;
import com.nettom.ace.gis.support.geojson.Feature;
import com.nettom.ace.ucmdb.domain.model.network.QSmartExtension;
import com.nettom.ace.ucmdb.domain.model.network.SmartExtension;
import com.nettom.ace.ucmdb.domain.service.SmartExtensionService;
import com.nettom.ace.ucmdb.ui.gis.NodeOnSiteGeometryProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

@Service
public class SmartExtensionLayerService extends AbstractEntityFeatureService<SmartExtension> {

	public static final String SmartExtension_LAYERID = "SmartExtension";
	protected final NodeOnSiteGeometryProvider nodeOnSiteGeometryProvider;
	
	static final QSmartExtension node = QSmartExtension.smartExtension;
	
	public SmartExtensionLayerService(SmartExtensionService invSmartExtensionService, GeoLayerService layerService, QuerydslSpatialPredicates spatialPredicates) {
		super(
				SmartExtension_LAYERID,
				invSmartExtensionService, 
				layerService, 
				node.id,
				node.name,
				node.versionId
			);
		
		this.nodeOnSiteGeometryProvider = new NodeOnSiteGeometryProvider(invSmartExtensionService, spatialPredicates,  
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
