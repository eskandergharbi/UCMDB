package com.nettom.ace.ucmdb.ui.gis.layers;

import java.util.List;
import java.util.stream.Stream;

import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.Point;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.nettom.ace.gis.spi.layer.GeoLayerService;
import com.nettom.ace.gis.spi.service.AbstractEntityFeatureService;
import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.support.common.GeoQuery;
import com.nettom.ace.gis.support.geojson.Feature;
import com.nettom.ace.gis.support.geojson.querydsl.FeatureExpression;
import com.nettom.ace.gis.support.geojson.querydsl.SpatialGeometryExpression;
import com.nettom.ace.gis.support.types.LatLngBounds;
import com.nettom.ace.gis.support.util.JtsGeometry;
import com.nettom.ace.ucmdb.domain.model.network.QLevelXLink;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.QTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.service.TransmissionLinkService;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.ExpressionUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.JPAExpressions;
import com.querydsl.spatial.locationtech.jts.JTSPointExpression;

@Service
public class TransmissionLinkLayerService extends AbstractEntityFeatureService<TransmissionLink> {

public static final String TransmissionLink_LAYERID = "TransmissionLink";
	
	protected final QuerydslSpatialPredicates spatialPredicates;
	
	static final  QTransmissionLink entity = QTransmissionLink.transmissionLink;
	
	public TransmissionLinkLayerService(TransmissionLinkService transmissionLinkService, GeoLayerService layerService,
			QuerydslSpatialPredicates spatialPredicates) {
		super(
				TransmissionLink_LAYERID,
				transmissionLinkService, 
				layerService, 
				entity.id,
				entity.name,
				null
			);
	
		this.spatialPredicates = spatialPredicates;
	}
	
	
	
	@Override
	public List<Feature> fetchGeometries(GeoQuery geoQuery, Predicate filter, Expression<?>... properties) {
		
		QTransmissionLink tl = QTransmissionLink.transmissionLink;
		QLevelXLink lx       = QLevelXLink.levelXLink;

		QSite s1 = new QSite("s1");
		QSite s2 = new QSite("s2");
		
		List<Feature> raw = entityViewService.executeQuery(qf -> {
			Predicate combined = ExpressionUtils.allOf(tl.id.isNotNull(), filter);
			if (geoQuery != null && geoQuery.getBbox() != null) {
				LatLngBounds bbox = geoQuery.getBbox();
				BooleanExpression s1InView =  spatialPredicates.windowFilter(s1.geometry, bbox);
				BooleanExpression s2InView = spatialPredicates.windowFilter(s2.geometry, bbox);
				combined = ExpressionUtils.allOf(s1InView.or(s2InView), combined);
			}
			Expression<LineString> trLinkGeometry = new TrLinkGeoExpression(s1.geometry, s2.geometry);
			Expression<Feature> featureExp = FeatureExpression.feature(tl.id, trLinkGeometry, properties);
			
			
			return qf.select(featureExp)
					.from(tl)
				      .join(lx).on(lx.id.eq(tl.levelxlink))
				      .join(s1).on(
				        s1.id.eq(lx.site1id),
				        s1.versionId.eq(lx.versionId)
				      )
				      .join(s2).on(
				        s2.id.eq(lx.site2id),
				        s2.versionId.eq(lx.versionId)
				      )
				      .where(combined)
				      .fetch();
			
		});
		return raw;
	}
	
	
	@Override
	public Envelope fetchBounds(Predicate filter) {
		QSite s = QSite.site;
	    QLevelXLink lx = QLevelXLink.levelXLink;
	    QTransmissionLink tl = QTransmissionLink.transmissionLink;
	    
		return entityViewService.executeQuery(qf -> {
			// Site is an endpoint of a LevelXLink that is referenced by a TransmissionLink
		    BooleanExpression isEndpointSite = JPAExpressions
		        .selectOne()
		        .from(lx)
		        .join(tl).on(tl.levelxlink.eq(lx.id)) // tl.LXLINKID = lx.LXLINKID
		        .where(
		            lx.versionId.eq(s.versionId),
		            // s is either endpoint
		            lx.site1id.eq(s.id).or(lx.site2id.eq(s.id))
		        )
		        .exists();

		    Expression<Envelope> bboxExpr = spatialPredicates.bboxGlobal(s.geometry);

		    return qf
		        .select(bboxExpr)
		        .from(s)
		        .where(
		        	filter,
		            s.geometry.isNotNull(),
		            isEndpointSite
		        )
		        .fetchOne();
		});
	}
	
	@Override
	public int countFeatures(Predicate filter) {
		QTransmissionLink tl = QTransmissionLink.transmissionLink;
	    QLevelXLink lx = QLevelXLink.levelXLink;

	    Long cnt = entityViewService.executeQuery(qf -> {
	    	return qf.select(tl.id.count())
	        .from(tl)
	        .join(lx).on(lx.id.eq(tl.levelxlink))
	        .where(filter)
	        .fetchOne();
	    });

	    return cnt != null ? cnt.intValue() : 0;
	}
	
	@Override
	public List<Feature> findPropertyFeatures(int offset, int limit, Sort sortOrders, Predicate filter,
			Expression<?>... properties) {
		
		QTransmissionLink tl = QTransmissionLink.transmissionLink;
	    QLevelXLink lx = QLevelXLink.levelXLink;
	    
		Expression<?>[] merged = Stream
    	        .concat(Stream.of(properties), geoFeatureProperties.stream())
    	        .toArray(Expression[]::new);
    	Expression<Feature> qFeature = FeatureExpression.feature(idExp, merged);
    	
    	List<Feature> features = this.entityViewService.executeQuery(qf -> {
    		return qf.select(qFeature)
	        .from(tl)
	        .join(lx).on(lx.id.eq(tl.levelxlink))
	        .where(filter)
	        .fetch();
    	});
    	return features;
	}
	
	
	static class TrLinkGeoExpression extends SpatialGeometryExpression<LineString>{
		
		public TrLinkGeoExpression(JTSPointExpression<Point> site1, JTSPointExpression<Point> site2) {
			super(LineString.class, site1, site2);
		}
		
		@Override
		protected LineString doNewInstance(Object... args) {
			return JtsGeometry.createLineString((Point)args[0], (Point)args[1]);
			
		}
	}

}
