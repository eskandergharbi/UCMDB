package com.nettom.ace.ucmdb.ui.gis;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.MultiLineString;

import com.mobinets.nep.client.backend.service.FiltrableEntityService;
import com.nettom.ace.gis.spi.geometries.GeometryProvider;
import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.support.common.GeoQuery;
import com.nettom.ace.gis.support.geojson.Feature;
import com.nettom.ace.gis.support.geojson.querydsl.PropertiesExpression;
import com.nettom.ace.gis.support.types.LatLngBounds;
import com.nettom.ace.gis.support.util.JtsGeometry;
import com.nettom.ace.ucmdb.domain.model.dwdm.QOspPathway;
import com.querydsl.core.types.EntityPath;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.ExpressionUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.NumberPath;
import com.querydsl.core.types.dsl.StringPath;
import com.querydsl.jpa.JPAExpressions;

import elemental.json.JsonObject;

public class CableFromOspPathwayGeometryProvider implements GeometryProvider{
	
	protected final FiltrableEntityService<?> entityViewService;
	protected final QuerydslSpatialPredicates spatialPredicates;
	
	protected final EntityPath<?> cable;
	protected final StringPath cableId;
	protected final StringPath cableVersionId;
	
	protected final EntityPath<?> mapping;
	protected final StringPath mappingCableId;
	protected final StringPath mappingOspPathwayId;
	protected final NumberPath<Integer> mappingIndex;
	
	public CableFromOspPathwayGeometryProvider(
			FiltrableEntityService<?> entityViewService,
			QuerydslSpatialPredicates spatialPredicates,
			EntityPath<?> cable,
			StringPath cableId,
			StringPath cableVersionId,
			
			EntityPath<?> mapping,
			StringPath mappingCableId,
			StringPath mappingOspPathwayId,
			NumberPath<Integer> mappingIndex) {
		
		this.entityViewService = entityViewService;
		this.spatialPredicates = spatialPredicates;
		
		
		this.cable = cable;
		this.cableId = cableId;
		this.cableVersionId =cableVersionId;
		
		this.mapping = mapping;
		this.mappingCableId =  mappingCableId;
		this.mappingOspPathwayId = mappingOspPathwayId;
		this.mappingIndex =  mappingIndex;
		
	}
	
	@Override
	public List<Feature> fetchGeometries(GeoQuery geoQuery, Predicate filter, Expression<?>... properties) {
		QOspPathway ospPathway = QOspPathway.ospPathway;
		
		List<CableSegRow> cableSegments = entityViewService.executeQuery(qf -> {
			
			Predicate combined = filter;
			if(geoQuery != null && geoQuery.getBbox() != null) {
				LatLngBounds bbox = geoQuery.getBbox();
				combined = ExpressionUtils.allOf(spatialPredicates.windowFilter(ospPathway.geometry, bbox), filter);
			}
			return qf.select(Projections.constructor(
			          CableSegRow.class,
			          cableId, 
			          ospPathway.id,
			          mappingIndex,          // <-- your ordering column
			          ospPathway.geometry,
			          PropertiesExpression.properties(properties)
			      ))
			      .from(ospPathway)
			      .join(mapping).on(mappingOspPathwayId.eq(ospPathway.id))
			      .join(cable).on(
			          cableId.eq(mappingCableId),
			          cableVersionId.eq(ospPathway.versionId)
			      )
			      .where(
			          ospPathway.geometry.isNotNull(),
			          combined
			      )
			      .orderBy(cableId.asc(), mappingIndex.asc(), ospPathway.id.asc()) // stable ordering
			      .fetch();
		});

		return buildCableRows(cableSegments);
	}
	
	private List<Feature> buildCableRows(List<CableSegRow> cableSegments) {
		  Map<String, List<CableSegRow>> byCable = cableSegments.stream()
		      .filter(r -> r.geom != null)
		      .collect(Collectors.groupingBy(r -> r.cableId, LinkedHashMap::new, Collectors.toList()));

		  List<Feature> out = new ArrayList<>();

		  for (Map.Entry<String, List<CableSegRow>> e : byCable.entrySet()) {
		    List<CableSegRow> rows = e.getValue();
		    String cableId = e.getKey();
		    JsonObject cableProps = rows.get(0).cableProps;

		    // Ensure correct order by idx (even if query changes)
		    rows.sort(Comparator
		        .comparing((CableSegRow r) -> r.idx == null ? Integer.MAX_VALUE : r.idx)
		        .thenComparing(r -> r.pathwayId));

		    // De-dup by idx (idx defines the position). If idx can repeat, switch to de-dup by pathwayId.
		    LinkedHashMap<Integer, LineString> ordered = new LinkedHashMap<>();
		    for (CableSegRow r : rows) {
		      if (r.idx == null) continue;
		      ordered.putIfAbsent(r.idx, r.geom);
		    }

		    LineString[] arr = ordered.values().toArray(new LineString[0]);
		    MultiLineString cableGeom = JtsGeometry.createMultiLineString(arr);

		    out.add(new Feature(cableId, cableGeom, cableProps));
		  }

		  return out;
	}
	
	@Override
	public Envelope fetchBounds(Predicate filter) {
		QOspPathway ospPathway = QOspPathway.ospPathway;
		
		return entityViewService.executeQuery(qf -> {
			BooleanExpression usedByCableInSameVersion =
				      JPAExpressions.selectOne()
				        .from(mapping)
				        .join(cable).on(cableId.eq(mappingCableId))
				        .where(
				        	mappingOspPathwayId.eq(ospPathway.id),
				            cableVersionId.eq(ospPathway.versionId)   // mapping has no version -> enforce consistency
				        )
				        .exists();

			Expression<Envelope> bboxExpr = spatialPredicates.bboxGlobal(ospPathway.geometry);

			return qf.select(bboxExpr)
					.from(ospPathway)
					.where(
							ospPathway.geometry.isNotNull(),
							usedByCableInSameVersion
							)
					.fetchOne();
		});
	}
	
	
	public static class CableSegRow {
		public final String cableId;
		public final String pathwayId;
		public final Integer idx; // ordering column from mapping
		public final LineString geom;
		public final JsonObject cableProps;

		public CableSegRow(String cableId, String pathwayId, Integer idx, LineString pathwayGeom, JsonObject properties) {
			this.cableId = cableId;
			this.pathwayId = pathwayId;
			this.idx = idx;
			this.geom = pathwayGeom;
			this.cableProps = properties;
		}
	}

}
