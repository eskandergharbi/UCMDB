package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.ZoneType;
import com.nettom.ace.ucmdb.domain.model.network.zone.AreaBoundaryTypes;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.network.zone.QZonePoint;
import com.nettom.ace.ucmdb.domain.model.network.zone.ZoneCategory;
import com.nettom.ace.ucmdb.domain.model.network.zone.ZonePoint;
import com.nettom.ace.ucmdb.domain.service.NpsZoneService;
import com.nettom.ace.ucmdb.domain.service.ZonePointService;
import com.nettom.ace.ucmdb.domain.service.catalog.ZoneTypeService;

public class ZoneServerCsvHandler extends ServerCsvHandler {

	private static final Log log = LogFactory.getLog(ZoneServerCsvHandler.class);

	private Map<List<Object>, LinkedHashSet<ZonePoint>> zones = new HashMap<List<Object>, LinkedHashSet<ZonePoint>>();

	private ZoneTypeService zoneTypeService;
	private NpsZoneService npsZoneService;
	private ZonePointService zonePointService;

	public ZoneServerCsvHandler(Attribute[] attribute, String versionId, ZoneTypeService zoneTypeService,
			NpsZoneService npsZoneService, ZonePointService zonePointService) {
		super(attribute, versionId);
		this.zoneTypeService = zoneTypeService;
		this.npsZoneService = npsZoneService;
		this.zonePointService = zonePointService;
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {

		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				String zoneId = valueTab[0];
				String name = valueTab[1];
				String type = valueTab[2];
				String parentZoneId = valueTab[3];
				String parentZoneName = valueTab[4];
				String areaInM = valueTab[5];
				String x = valueTab[6];
				String y = valueTab[7];
				String order = valueTab[8];
				String boundaryType = valueTab[9];
				String zoneCategory = valueTab[10];

				boolean result = true;
				ZoneType zoneTypeBean = null;
				if (type != null && !type.isEmpty()) {
					zoneTypeBean = zoneTypeService.findByName(type);
					if (zoneTypeBean == null)
						addError("ucmdb.conf.import.region.name", Category.MISSING_TYPE, _lineNumber, type);
				}

				double verticvesX = -1;
				if (x != null && !x.isEmpty()) {
					try {
						verticvesX = Double.parseDouble(x);
					} catch (Exception ex) {
						result = false;
						addError("ucmdb.error.handler.zone.coordination", Category.INVALID_COORDINATION, _lineNumber,
								type);
					}
				}
				double verticvesY = -1;
				if (!y.isEmpty()) {
					try {
						verticvesY = Double.parseDouble(y);
					} catch (Exception ex) {
						result = false;
						addError("ucmdb.error.handler.zone.coordination", Category.INVALID_COORDINATION, _lineNumber,
								type);
					}
				}
				if (x == null || y == null || (x.isEmpty() && !y.isEmpty()) || (!x.isEmpty() && y.isEmpty())) {
					result = false;
					addError("ucmdb.error.handler.zone.missingCoordination", Category.INVALID_COORDINATION, _lineNumber,
							type);
				}
				if (x != null && y != null && !x.isEmpty() && !y.isEmpty() && order.isEmpty()) {
					result = false;
					addError("ucmdb.error.handler.zone.missingCoordination", Category.INVALID_COORDINATION, _lineNumber,
							type);
				}

				int pointOrder = 0;
				if (!order.isEmpty()) {
					try {
						pointOrder = Integer.parseInt(order);
					} catch (Exception ex) {
						result = false;
						addError("ucmdb.error.handler.zone.order", Category.INVALID_COORDINATION, _lineNumber, type);
					}
				}

				if (zoneCategory != null) {
					ZoneCategory zoneCategoryValue = null;
					try {
						zoneCategoryValue = ZoneCategory.fromString(zoneCategory);

					} catch (Exception ex) {
						result = false;
						addError("ucmdb.error.handler.zone.category", Category.INVALID_ZONE_CATEGORY, _lineNumber,
								name);
					}

					if (zoneId == null || zoneId.isEmpty()) {
						result = false;
						addError("ucmdb.error.handler.zone.id", Category.INVALID_ZONE_ID, _lineNumber, name);
					}

					if (parentZoneName != null && !parentZoneName.isEmpty() && parentZoneName != null) {
						NpsZone zoneBean = null;
						if (zoneCategoryValue != null)
							zoneBean = npsZoneService.findByZoneCategoryAndName(
									zoneCategoryValue.getParentZoneCategory(), parentZoneName);
						else
							zoneBean = npsZoneService.findByName(parentZoneName);

						if (zoneBean == null) {
//							addError("ucmdb.error.handler.zone.parent", Category.INVALID_PARENT_ID, _lineNumber, name);
							parentZoneId = null;
						}
					}

					if (areaInM != null) {
//						try {
						Double area = Double.valueOf(areaInM);
//						} catch (Exception ex) {
//							areaInM = null;
//							addError("ucmdb.error.handler.zone.area.value", Category.INVALID_ZONE_AREA_VALUE,
//									_lineNumber, areaInM);
//						}
					}
				}

				if (result) {
					List<Object> row = new ArrayList<Object>();
					row.add(zoneId);
					row.add(name);
					row.add(zoneTypeBean);
					row.add(parentZoneId);
					row.add(parentZoneName);
					row.add(areaInM);
					row.add(boundaryType != null ? boundaryType.toString() : null);
					row.add(zoneCategory != null ? zoneCategory.toString() : null);
					LinkedHashSet<ZonePoint> points = zones.get(row);
					
					if (points == null) {
						points = new LinkedHashSet<ZonePoint>();
						zones.put(row, points);
					}

					if (!x.isEmpty() && !y.isEmpty() && !order.isEmpty()) {
						ZonePoint point = new ZonePoint();
						point.setVertexX(verticvesX);
						point.setVertexY(verticvesY);
						point.setPointOrder(pointOrder);
						points.add(point);
					}
				}
			} catch (Exception e) {
				log.error(e);
			}
		}
	}

	@Override
	public void endDocument() {

		if (zones.size() != 0) {
			for (List<Object> zone : zones.keySet()) {
				try {
					ZoneType zoneTypeBean = null;
					AreaBoundaryTypes boundaryTypes = null;
					ZoneCategory zoneCategory = null;
					// Attributes
					String objectId = zone.get(0) != null ? zone.get(0).toString() : null;
					String name = zone.get(1) != null ? zone.get(1).toString() : null;
					String boundarype = zone.get(6) != null ? zone.get(6).toString() : null;

					if (zone.get(2) != null)
						zoneTypeBean = zoneTypeService.loadById(((ZoneType) zone.get(2)).getId());

					String parentZoneId = zone.get(3) != null ? zone.get(3).toString() : null;
					String parentZoneName = zone.get(4) != null ? zone.get(4).toString() : null;
					Double areaInM = zone.get(5) != null ? Double.valueOf(zone.get(5).toString()) : null;
					boundaryTypes = boundarype != null ? AreaBoundaryTypes.fromString(boundarype) : null;
					zoneCategory = zone.get(7).toString() != null ? ZoneCategory.fromString(zone.get(7).toString())
							: null;

					if (boundaryTypes == null) {
						if (zoneCategory == ZoneCategory.CABINET_AREA_BOUNDARY)
							boundaryTypes = AreaBoundaryTypes.FIBER_CABINET;
						else if (zoneCategory == ZoneCategory.DP_AREA_BOUNDARY)
							boundaryTypes = AreaBoundaryTypes.DP;
					}

					NpsZone zoneBean = npsZoneService.findByName(zone.get(1).toString());
					if (zoneBean == null) {

						zoneBean = new NpsZone();
						zoneBean.setName(name);
						zoneBean.setObjectId(objectId);
						zoneBean.setZoneType(zoneTypeBean.getId());
						zoneBean.setParentZone(parentZoneName);
						zoneBean.setAreaM(areaInM);
						zoneBean.setBoundaryType(boundaryTypes);
						zoneBean.setZoneCategory(zoneCategory);

						npsZoneService.save(zoneBean, versionId);

//						costModelUpdateService.createZone(addService.generateId(), objectId, name, zoneTypeBean,
//								parentZoneName, areaInM, boundaryTypes, zoneCategory, name);
						continue;
					}
//					NepServices.getCostModelPersistenceService().delete(zoneBean.getZonePoints());

					List<ZonePoint> zonePoints = zonePointService
							.findAnyMatching(QZonePoint.zonePoint.zone.eq(zoneBean.getId()));

					for (ZonePoint point : zonePoints)
						zonePointService.delete(point);

					zoneBean.setName(name);
					// zoneBean.setNetworkId(networkId);
					zoneBean.setZoneType(zoneTypeBean.getId());
//					zoneBean.setZonePoints(zones.get(zone));
					zoneBean.setBoundaryType(boundaryTypes);
					if (zone.size() > 4) {
						zoneBean.setObjectId(objectId);
						zoneBean.setZoneCategory(zoneCategory);
						if (parentZoneId != null) {
							NpsZone parentzone = npsZoneService.findByName(parentZoneName);
							if (parentzone != null)
								zoneBean.setParentZone(parentzone.getId());
						}
						if (areaInM != null)
							zoneBean.setAreaM(areaInM);
					}
					npsZoneService.save(zoneBean, versionId);
				} catch (Exception e) {
//					buffer.append(e.getMessage());
					addError(e.getMessage(), Category.UNKNOWN_CATEGORY);
				}
			}
		}

		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

}