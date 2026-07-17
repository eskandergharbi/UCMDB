package com.nettom.ace.ucmdb.ui.gis.layers;

import java.util.List;

import org.locationtech.jts.geom.Envelope;
import org.springframework.stereotype.Service;

import com.nettom.ace.gis.spi.layer.GeoLayerService;
import com.nettom.ace.gis.spi.service.AbstractEntityFeatureService;
import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.support.common.GeoQuery;
import com.nettom.ace.gis.support.geojson.Feature;
import com.nettom.ace.ucmdb.domain.model.network.ONT;
import com.nettom.ace.ucmdb.domain.model.network.QONT;
import com.nettom.ace.ucmdb.domain.service.network.OntService;
import com.nettom.ace.ucmdb.ui.gis.NodeOnSiteGeometryProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

@Service
public class OntLayerService extends AbstractEntityFeatureService<ONT> {

	public static final String ONT_LAYERID = "ONT";
	protected final NodeOnSiteGeometryProvider nodeOnSiteGeometryProvider;
	
	static final QONT node = QONT.oNT;
	
	public OntLayerService(OntService invOntService, GeoLayerService layerService, QuerydslSpatialPredicates spatialPredicates) {
		super(
				ONT_LAYERID,
				invOntService, 
				layerService, 
				node.id,
				node.name,
				node.versionId
			);
		
		this.nodeOnSiteGeometryProvider = new NodeOnSiteGeometryProvider(invOntService, spatialPredicates,  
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
