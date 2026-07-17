package com.nettom.ace.ucmdb.ui.gis;

import java.util.List;

import org.locationtech.jts.geom.Envelope;

import com.mobinets.nep.client.backend.service.FiltrableEntityService;
import com.nettom.ace.gis.spi.geometries.GeometryProvider;
import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.support.common.GeoQuery;
import com.nettom.ace.gis.support.geojson.Feature;
import com.nettom.ace.gis.support.geojson.querydsl.FeatureExpression;
import com.nettom.ace.gis.support.types.LatLngBounds;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.querydsl.core.types.EntityPath;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.ExpressionUtils;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.StringPath;
import com.querydsl.jpa.JPAExpressions;



public class NodeOnSiteGeometryProvider implements GeometryProvider{
	
	protected final FiltrableEntityService<?> entityViewService;
	protected final  QuerydslSpatialPredicates spatialPredicates;
	protected final EntityPath<?> node;
	protected final Path<?> nodeId;
	protected final StringPath nodeSite;
	protected final StringPath nodeVersionId;
	
	public NodeOnSiteGeometryProvider(
			FiltrableEntityService<?> entityViewService,
			QuerydslSpatialPredicates spatialPredicates,
			Path<?> nodeId,
			StringPath nodeSite,
			StringPath nodeVersionId) {
		
		this.entityViewService = entityViewService;
		this.spatialPredicates = spatialPredicates;
		this.node = entityViewService.getEntityPath();
		this.nodeId = nodeId;
		this.nodeSite = nodeSite;
		this.nodeVersionId = nodeVersionId;
		
		
	}
	
	
	@Override
	public List<Feature> fetchGeometries(GeoQuery geoQuery, Predicate filter, Expression<?>... properties) {
		QSite site = QSite.site;
		
		List<Feature> raw = entityViewService.executeQuery(qf -> {
			Predicate combined = filter;
			if(geoQuery != null && geoQuery.getBbox() != null) {
				LatLngBounds bbox = geoQuery.getBbox();
				combined = ExpressionUtils.allOf(spatialPredicates.windowFilter(site.geometry, bbox), filter);
			}
			
			Expression<Feature> featureExp = FeatureExpression.feature(nodeId, site.geometry, properties);
			
			return qf.select(featureExp)
					.from(site)
					.join(node).on(nodeSite.eq(site.id), nodeVersionId.eq(site.versionId))
					.where(combined)
					.fetch();

		});
		
		return raw;
	}
	
	
	
	@Override
	public Envelope fetchBounds(Predicate filter) {
		QSite site = QSite.site;
		
		return entityViewService.executeQuery(qf -> {
			// sites that have at least one Node in the same version
			BooleanExpression hasNode = JPAExpressions.selectOne().from(node)
					.where(nodeSite.eq(site.id), nodeVersionId.eq(site.versionId)).exists();

			Expression<Envelope> bboxExpr = spatialPredicates.bboxGlobal(site.geometry);

			return qf.select(bboxExpr).from(site).where(filter, site.geometry.isNotNull(), hasNode).fetchOne();
		});
	}

}
