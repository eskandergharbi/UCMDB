package com.nettom.ace.ucmdb.spatial;

import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;

import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.support.types.LatLngBounds;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.core.types.dsl.NumberExpression;

public class OracleSpatialPredicates implements QuerydslSpatialPredicates {

	@Override
	public String dialect() {
		return ORACLE;
	}

	/** primary (fast) spatial filter */
	@Override
	public BooleanExpression windowFilter(Expression<?> geomColumn, LatLngBounds bbox) {
		Expression<Object> bboxExpr = OracleSpatialPredicates.bboxExpr(bbox);
		return Expressions.booleanTemplate("SDO_FILTER({0}, {1}, 'querytype=window') = 'TRUE'", geomColumn, bboxExpr);
	}

	/** Specific global envelope over ALL rows in the current query. */
	@Override
	public Expression<Envelope> bboxGlobal(Expression<?> geomExpr) {

		// minX
		NumberExpression<Double> minX = Expressions.numberTemplate(Double.class,
				"function('MDSYS.SDO_GEOM.SDO_MIN_MBR_ORDINATE', " + "function('MDSYS.SDO_AGGR_MBR', {0}), 1)",
				geomExpr);

		// maxX
		NumberExpression<Double> maxX = Expressions.numberTemplate(Double.class,
				"function('MDSYS.SDO_GEOM.SDO_MAX_MBR_ORDINATE', " + "function('MDSYS.SDO_AGGR_MBR', {0}), 1)",
				geomExpr);

		// minY
		NumberExpression<Double> minY = Expressions.numberTemplate(Double.class,
				"function('MDSYS.SDO_GEOM.SDO_MIN_MBR_ORDINATE', " + "function('MDSYS.SDO_AGGR_MBR', {0}), 2)",
				geomExpr);

		// maxY
		NumberExpression<Double> maxY = Expressions.numberTemplate(Double.class,
				"function('MDSYS.SDO_GEOM.SDO_MAX_MBR_ORDINATE', " + "function('MDSYS.SDO_AGGR_MBR', {0}), 2)",
				geomExpr);

		// Envelope(double x1, double x2, double y1, double y2)
		return Projections.constructor(Envelope.class, minX, maxX, minY, maxY);
	}

	/** bbox SDO_GEOMETRY window (rectangle) */
	private static Expression<Object> bboxExpr(LatLngBounds b) {
		return Expressions.template(Object.class,
				"MDSYS.SDO_GEOMETRY(" + "2003, {4}, NULL, " + "MDSYS.SDO_ELEM_INFO_ARRAY(1,1003,3), "
						+ "MDSYS.SDO_ORDINATE_ARRAY({0},{1},{2},{3})" + ")",
				b.getMinX(), b.getMinY(), b.getMaxX(), b.getMaxY(), b.getSrid());
	}

}