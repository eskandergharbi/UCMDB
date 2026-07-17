package com.nettom.ace.ucmdb.spatial;

import org.locationtech.jts.geom.Envelope;

import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.support.types.LatLngBounds;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.core.types.dsl.NumberExpression;

public class MySqlSpatialPredicates implements QuerydslSpatialPredicates {

	@Override
	public String dialect() {
		return MYSQL;
	}

	/** primary (fast) spatial filter */
	@Override
	public BooleanExpression windowFilter(Expression<?> geomColumn, LatLngBounds bbox) {
		Expression<Object> bboxExpr = MySqlSpatialPredicates.bboxExpr(bbox);

		// keep indexed geometry column as first arg
		return Expressions.booleanTemplate("MBRIntersects({0}, {1})", geomColumn, bboxExpr);

	}

	/** Specific global envelope over ALL rows in the current query. */
	@Override
	public Expression<Envelope> bboxGlobal(Expression<?> geomExpr) {

		// For POINT columns: extract X/Y then use SQL MIN/MAX aggregates.
		NumberExpression<Double> x = Expressions.numberTemplate(Double.class, "ST_X({0})", geomExpr);
		NumberExpression<Double> y = Expressions.numberTemplate(Double.class, "ST_Y({0})", geomExpr);

		return Projections.constructor(Envelope.class, x.min(), x.max(), y.min(), y.max());

	}

	private static Expression<Object> bboxExpr(LatLngBounds b) {

		// ST_MakeEnvelope(Point(min), Point(max)) with SRID
		return Expressions.template(Object.class,
				"ST_MakeEnvelope(" + "ST_SRID(Point({0},{1}), {4}), " + "ST_SRID(Point({2},{3}), {4})" + ")",
				b.getMinX(), b.getMinY(), b.getMaxX(), b.getMaxY(), b.getSrid());
	}

}