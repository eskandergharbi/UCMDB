package com.nettom.ace.ucmdb.ui.gis;

import java.util.List;

import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;

import com.mobinets.nep.client.backend.service.FiltrableEntityService;
import com.nettom.ace.gis.spi.geometries.GeometryProvider;
import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.support.common.GeoQuery;
import com.nettom.ace.gis.support.geojson.Feature;
import com.nettom.ace.gis.support.geojson.querydsl.FeatureExpression;
import com.nettom.ace.gis.support.types.LatLngBounds;
import com.querydsl.core.types.EntityPath;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.ExpressionUtils;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.SimpleExpression;



public class HasSpatialGeometryColumnProvider implements GeometryProvider{
	
	protected final FiltrableEntityService<?> entityViewService;
	protected final  QuerydslSpatialPredicates spatialPredicates;
	protected final EntityPath<?> entity;
	protected final Path<?> entityId;
	protected final SimpleExpression<Geometry> entityGeometry;
	
	public HasSpatialGeometryColumnProvider(
			FiltrableEntityService<?> entityViewService,
			QuerydslSpatialPredicates spatialPredicates,
			Path<?> entityId,
			SimpleExpression<Geometry> entityGeometry) {
		
		this.entityViewService = entityViewService;
		this.spatialPredicates = spatialPredicates;
		
		this.entity = entityViewService.getEntityPath();
		this.entityId = entityId;
		this.entityGeometry = entityGeometry;
		
		
	}
	
	
	@Override
	public List<Feature> fetchGeometries(GeoQuery geoQuery, Predicate filter, Expression<?>... properties) {
		List<Feature> raw = entityViewService.executeQuery(qf -> {
			Predicate combined = filter;
			if (geoQuery != null && geoQuery.getBbox() != null) {
				LatLngBounds bbox = geoQuery.getBbox();
				combined = ExpressionUtils.allOf(spatialPredicates.windowFilter(this.entityGeometry, bbox), filter);
			}

			Expression<Feature> featureExp = FeatureExpression.feature(this.entityId, this.entityGeometry, properties);

			return qf.select(featureExp)
					.from(entity)
					.where(combined)
					.fetch();
		});

		return raw;
	}
	
	
	
	@Override
	public Envelope fetchBounds(Predicate filter) {
		return entityViewService.executeQuery(qf -> {
			Expression<Envelope> bbox = spatialPredicates.bboxGlobal(this.entityGeometry);

			
			return qf.select(bbox) 
					.from(this.entity)
					.where(
						filter, 
						this.entityGeometry.isNotNull()
					).fetchOne();
		});
	}

}
