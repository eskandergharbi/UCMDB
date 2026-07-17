package com.nettom.ace.ucmdb.ui.gis.layers;

import java.util.List;

import org.locationtech.jts.geom.Envelope;
import org.springframework.stereotype.Service;

import com.nettom.ace.gis.spi.layer.GeoLayerService;
import com.nettom.ace.gis.spi.service.AbstractEntityFeatureService;
import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.support.common.GeoQuery;
import com.nettom.ace.gis.support.geojson.Feature;
import com.nettom.ace.ucmdb.domain.model.network.threeg.EthernetSwitch;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QEthernetSwitch;
import com.nettom.ace.ucmdb.domain.service.EthernetSwitchService;
import com.nettom.ace.ucmdb.ui.gis.NodeOnSiteGeometryProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

@Service
public class EthernetSwitchLayerService extends AbstractEntityFeatureService<EthernetSwitch> {

	public static final String EthernetSwitch_LAYERID = "EthernetSwitch";
	protected final NodeOnSiteGeometryProvider nodeOnSiteGeometryProvider;
	static final QEthernetSwitch node = QEthernetSwitch.ethernetSwitch;
	
	public EthernetSwitchLayerService(EthernetSwitchService invEthernetSwitchService, GeoLayerService layerService, QuerydslSpatialPredicates spatialPredicates) {
		super(
				EthernetSwitch_LAYERID,
				invEthernetSwitchService, 
				layerService, 
				node.id,
				node.name,
				node.versionId
			);
		
		this.nodeOnSiteGeometryProvider = new NodeOnSiteGeometryProvider(invEthernetSwitchService, spatialPredicates,  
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
