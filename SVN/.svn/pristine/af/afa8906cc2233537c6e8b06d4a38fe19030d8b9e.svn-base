package com.nettom.ace.ucmdb.db.migration;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.gis.spi.geometries.EmbeddedLatLngGeometryProvider;
import com.nettom.ace.gis.spi.geometries.EntityGeometryProvider;
import com.nettom.ace.gis.spi.geometries.LineStringGeometryProvider;
import com.nettom.ace.gis.spi.geometries.PolygonGeometryProvider;
import com.nettom.ace.gis.spi.support.GeoEntityType;
import com.nettom.ace.gis.support.geojson.Feature;
import com.nettom.ace.gis.support.geojson.querydsl.LatLngGeometryExpression;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspPathway;
import com.nettom.ace.ucmdb.domain.model.dwdm.QOspPathway;
import com.nettom.ace.ucmdb.domain.model.dwdm.QOspPathwayPoint;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.network.zone.QNpsZone;
import com.nettom.ace.ucmdb.domain.model.network.zone.QZonePoint;
import com.nettom.ace.ucmdb.domain.service.NpsZoneService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.ZonePointService;
import com.nettom.ace.ucmdb.domain.service.dwdm.OspPathwayPointService;
import com.nettom.ace.ucmdb.domain.service.dwdm.OspPathwayService;



@Component
@ConditionalOnProperty(
	    prefix = "ace.db.geometry.migration",
	    name = {"enabled"},
	    havingValue = "true",
	    matchIfMissing = false
)
@Order(5)
public class GeometryDbMigration implements CommandLineRunner, HasLogger{
   
	@Autowired
	NpsZoneService zoneService;
	
	@Autowired
	ZonePointService zonePointService;
	
	@Autowired
	OspPathwayService ospPathwayService;
	
	@Autowired
	OspPathwayPointService ospPathwayPointService;
	
	@Autowired
	SiteService siteService;
	
	@Override
	public void run(String... args) throws Exception {		
		getLogger().info(">>> START Geometry DB Migration...");
		
		getLogger().info(">>> Process Site DB Migration...");
		processSiteMigration();
		getLogger().info(">>> END Process Site DB Migration...");
		
		getLogger().info(">>> Process Zone DB Migration...");
		processZoneMigration();
		getLogger().info(">>> END Process Zone DB Migration...");
		
		getLogger().info(">>> Process OspPathway DB Migration...");
		processOspPathwayMigration();
		getLogger().info(">>> END Process OspPathway DB Migration...");
		
		getLogger().info(">>> END Geometry DB Migration.");
	}
	
	
	private void processSiteMigration() {
		QSite siteExp = QSite.site;
		GeoEntityType geoType = new GeoEntityType(Site.class);
		
		
		
		EntityGeometryProvider entityGeometryProvider = new EmbeddedLatLngGeometryProvider(
				siteExp.id, 
				LatLngGeometryExpression.point(siteExp.latitude, siteExp.longitude), 
				siteService);
		
		

		List<Feature> features = entityGeometryProvider.fetchGeometries(null, null);
		
		long count = 0;
		for (Feature feature : features) {
			try {
				
				if (feature.hasUsableGeometry()) {
					
					 long c = siteService.executeUpdate(updateClause -> {
		                    updateClause
		                        .where(
		                            siteExp.id.eq(feature.getId())
		                                // extra safety: skip rows that already got a geometry
		                                .and(siteExp.geometry.isNull())
		                        )
		                        .set(siteExp.geometry, feature.getPoint());
		                });
					
					count += c;
				}
			} catch (Exception ex) {
				ex.printStackTrace();
			}
		}
		getLogger().info(">>> Site Update Count: {}", count);
		
		
	}
	
	private void processZoneMigration() {
		QNpsZone zoneExp  = QNpsZone.npsZone;
		QZonePoint zonePointExp = QZonePoint.zonePoint;
		GeoEntityType geoType = new GeoEntityType(NpsZone.class);
		
		EntityGeometryProvider entityGeometryProvider = new PolygonGeometryProvider(
				zoneExp.id, 
				zoneService, 
				zonePointExp, 
				zonePointExp.zone, 
				LatLngGeometryExpression.pointOrdered(zonePointExp.vertexY, zonePointExp.vertexX, zonePointExp.pointOrder), 
				zonePointService);
		

		List<Feature> features = entityGeometryProvider.fetchGeometries(null, null);
		
		long count = 0;
		for (Feature feature : features) {
			try {
				if (feature.hasUsableGeometry()) {
					
					long c = zoneService.executeUpdate(updateClause -> {
						
						 updateClause
	                        .where(
	                        		zoneExp.id.eq(feature.getId())
	                                // extra safety: skip rows that already got a geometry
	                                .and(zoneExp.geometry.isNull())
	                        )
	                        .set(zoneExp.geometry, feature.getPolygon());
						 
					});
					
					count += c;
				}
			} catch (Exception ex) {
				ex.printStackTrace();
			}
		}
		getLogger().info(">>> Zone Update Count: {}", count);
		
		
	}
	
	
	private void processOspPathwayMigration() {
		QOspPathway ospPathwayExp = QOspPathway.ospPathway;
		QOspPathwayPoint ospPathwayPointExp = QOspPathwayPoint.ospPathwayPoint;
		GeoEntityType geoType = new GeoEntityType(OspPathway.class);
		
		
		EntityGeometryProvider entityGeometryProvider = new LineStringGeometryProvider(
				ospPathwayExp.id, 
				ospPathwayService, 
				ospPathwayPointExp, 
				ospPathwayPointExp.ospPathway, 
				LatLngGeometryExpression.pointOrdered(ospPathwayPointExp.y, ospPathwayPointExp.x, ospPathwayPointExp.index), 
				ospPathwayPointService);
		
		List<Feature> features = entityGeometryProvider.fetchGeometries(null, null);
		
		long count = 0;
		for (Feature feature : features) {
			try {
				long c = 0;
				if (feature.hasUsableGeometry()) {
					
					c = ospPathwayService.executeUpdate(updateClause -> {
						 updateClause
	                        .where(
	                        		ospPathwayExp.id.eq(feature.getId())
	                                // extra safety: skip rows that already got a geometry
	                                .and(ospPathwayExp.geometry.isNull())
	                        )
	                        .set(ospPathwayExp.geometry, feature.getLineString());
						 
					});
					
					count += c;
				}
			} catch (Exception ex) {
				ex.printStackTrace();
			}
		}
		getLogger().info(">>> OspPathway Update Count: {}", count);
		
	}
	

	
	
	
}
