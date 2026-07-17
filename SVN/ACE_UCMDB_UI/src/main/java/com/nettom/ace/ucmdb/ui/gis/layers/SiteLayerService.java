package com.nettom.ace.ucmdb.ui.gis.layers;

import java.util.List;

import org.locationtech.jts.geom.Envelope;
import org.springframework.stereotype.Service;

import com.nettom.ace.gis.spi.layer.GeoLayerService;
import com.nettom.ace.gis.spi.service.AbstractEntityFeatureService;
import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.support.common.GeoQuery;
import com.nettom.ace.gis.support.geojson.Feature;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.ui.gis.HasSpatialGeometryColumnProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

@Service
public class SiteLayerService extends AbstractEntityFeatureService<Site> {

	public static final String SITE_LAYERID = "SITE";
	protected final HasSpatialGeometryColumnProvider hasSpatialGeometryColumnProvider;
	
	protected static final QSite entity = QSite.site;

	public SiteLayerService(SiteService siteService, GeoLayerService featureLayerService,
			QuerydslSpatialPredicates spatialPredicates) {
		super(SITE_LAYERID, siteService, featureLayerService, 
				entity.id, 
				entity.name, 
				entity.versionId);

		this.hasSpatialGeometryColumnProvider = new HasSpatialGeometryColumnProvider(siteService, spatialPredicates, 
				entity.id, 
				entity.geometry);

	}

	@Override
	public List<Feature> fetchGeometries(GeoQuery geoQuery, Predicate filter, Expression<?>... properties) {
		return hasSpatialGeometryColumnProvider.fetchGeometries(geoQuery, filter, properties);
	}

	@Override
	public Envelope fetchBounds(Predicate filter) {
		return hasSpatialGeometryColumnProvider.fetchBounds(filter);
	}

}
