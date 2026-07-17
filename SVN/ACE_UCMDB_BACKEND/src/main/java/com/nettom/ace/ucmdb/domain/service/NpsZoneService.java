package com.nettom.ace.ucmdb.domain.service;

import java.io.File;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.geotools.data.DataStore;
import org.geotools.data.simple.SimpleFeatureCollection;
import org.geotools.data.simple.SimpleFeatureIterator;
import org.geotools.data.simple.SimpleFeatureSource;
import org.geotools.filter.text.ecql.ECQL;
import org.geotools.referencing.CRS;
import org.geotools.referencing.crs.DefaultGeographicCRS;
import org.opengis.feature.simple.SimpleFeature;
import org.opengis.filter.Filter;
import org.opengis.referencing.crs.CoordinateReferenceSystem;
import org.opengis.referencing.operation.MathTransform;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mobinets.nep.client.backend.support.IterableUtil;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.catalog.ZoneType;
import com.nettom.ace.ucmdb.domain.model.gis.LayerInfo.GisLayerInfoMap;
import com.nettom.ace.ucmdb.domain.model.gis.LayerInfo.GisLayerInfoMapItems;
import com.nettom.ace.ucmdb.domain.model.gis.LayerInfo.GisLayerInfoMapValues;
import com.nettom.ace.ucmdb.domain.model.gis.LayerInfo.UserLayerInfoMapComponents;
import com.nettom.ace.ucmdb.domain.model.gis.LayerInfo.frame.BackgroundFileType;
import com.nettom.ace.ucmdb.domain.model.network.NpsNetwork;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.zone.AreaBoundaryTypes;
import com.nettom.ace.ucmdb.domain.model.network.zone.AreaLevel;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsArea;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.network.zone.QNpsZone;
import com.nettom.ace.ucmdb.domain.model.network.zone.QZonePoint;
import com.nettom.ace.ucmdb.domain.model.network.zone.ZoneCategory;
import com.nettom.ace.ucmdb.domain.model.network.zone.ZonePoint;
import com.nettom.ace.ucmdb.domain.model.preferences.NepGeneralPreferences;
import com.nettom.ace.ucmdb.domain.model.preferences.NepGeneralPreferences.PreferencesType;
import com.nettom.ace.ucmdb.domain.repository.zone.NpsZoneRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.ZoneTypeService;
import com.nettom.ace.ucmdb.domain.service.network.NpsNetworkService;
import com.nettom.ace.ucmdb.domain.service.zone.NpsAreaService;
import com.nettom.ace.ucmdb.domain.validation.BeanValidation;
import com.nettom.ace.ucmdb.utils.DocumentManagementUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class NpsZoneService extends UcmdbGenericEntityService<NpsZone, String, NpsZoneRepository> {
	@Autowired
	private NepGeneralPreferencesService nepGeneralPreferencesService;
	@Autowired
	private NpsAreaService areaService;
	@Autowired
	private GisLayerInfoMapService gisLayerInfoMapService;
	@Autowired
	private ZoneTypeService zoneTypeService;
	@Autowired
	private ZonePointService zonePointService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private NpsNetworkService npsNetworkService;

	public List<NpsZone> getZonesWithoutZonesCategory() {
		 
		return findAnyMatching(QNpsZone.npsZone.zoneCategory.isNull());
	}

	public NpsZone findByElementId(String elementId) {
		return getRepository().findById(elementId).orElse(null);
	}

	public List<NpsZone> getZonesByAreaIds(Set<String> areaIds) {
		return IterableUtil.toList(
				getRepository().findAll(QNpsZone.npsZone.area.isNotNull().and(QNpsZone.npsZone.area.in(areaIds))));
	}

	public NpsZone detectZone(double x, double y) throws UcmdbException {

		NpsZone npsZone = null;

		NepGeneralPreferences shapeLayerPref = nepGeneralPreferencesService
				.findByPreferencesType(PreferencesType.ShapeLayer);

		if (shapeLayerPref == null) {
			throw new UcmdbException(UcmdbI18nManager.getText("exception.npsZone.shapeLayerPref"));
		}

		String shapeName = shapeLayerPref.getPreferencesValue();
		if (shapeName == null || shapeName.isEmpty()) {
			throw new UcmdbException(UcmdbI18nManager.getText("exception.npsZone.shapeName"));
		}
		Set<String> shapeAttributes = new HashSet<>();

		String zoneAttribute = nepGeneralPreferencesService.findByPreferencesType(PreferencesType.ZoneAttribute)
				.getPreferencesValue();

		String zoneLbl = nepGeneralPreferencesService.getZoneLabelFromPreferences();

		if (zoneAttribute == null || zoneAttribute.isEmpty()) {
			throw new UcmdbException("exception.npsZone.zoneLabel");
		} else
			shapeAttributes.add(zoneAttribute);

		String areaAttribute = nepGeneralPreferencesService.findByPreferencesType(PreferencesType.AreaAttribute)
				.getPreferencesValue();
		if (areaAttribute == null || areaAttribute.isEmpty()) {
			throw new UcmdbException("exception.npsZone.areaAttribute");
		} else
			shapeAttributes.add(areaAttribute);

		String cityName = "";

		Map<String, String> attributeMap = new HashMap<>();
		try {
			attributeMap = getShapeLayer(x, y, shapeName, shapeAttributes);
		} catch (Exception e) {
			throw new UcmdbException(e.getMessage());
		}

		cityName = attributeMap.get(zoneAttribute) == null ? "" : "with name " + attributeMap.get(zoneAttribute);

		if (attributeMap.get(zoneAttribute) == null || attributeMap.get(areaAttribute) == null) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.npsZone.layer.detect", zoneLbl, shapeName));
		}
		List<NpsZone> allZone = getZonesByDisplayName(attributeMap.get(zoneAttribute));

		if (allZone != null && !allZone.isEmpty()) {
			if (allZone.size() > 1) {
				for (NpsZone zone : allZone) {
					if (areaService.loadById(zone.getArea()).getName().equals(attributeMap.get(areaAttribute))) {
						npsZone = zone;
						break;
					}
				}
			} else {
				npsZone = allZone.get(0);
			}
		}

		if (npsZone == null) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.npsZone.notFound", zoneLbl, cityName));
		}
		return npsZone;
	}

	public Map<String, String> getShapeLayer(double x, double y, String shapeName, Set<String> shapeAttributes)
			throws Exception {

		Map<String, String> layerMap = new HashMap<>();

		List<File> files = new ArrayList<>();

		DataStore store = getShapeDataStore(shapeName, files);
		if (store == null)
			return layerMap;

		String typeName = store.getTypeNames()[0];

		CoordinateReferenceSystem shapeCoordinateSys = store.getSchema(typeName).getCoordinateReferenceSystem();
		CoordinateReferenceSystem defaultSys = DefaultGeographicCRS.WGS84;
		MathTransform transform = CRS.findMathTransform(defaultSys, shapeCoordinateSys, true);

		double[] srcPt = new double[] { x, y, 0 };
		double[] dstPt = new double[3];
		transform.transform(srcPt, 0, dstPt, 0, 1);

		Filter filter = ECQL.toFilter(" CONTAINS (the_geom, POINT(" + dstPt[0] + " " + dstPt[1] + "))");
		SimpleFeatureSource simpleFeatureSource = store.getFeatureSource(typeName);
		SimpleFeatureCollection result = simpleFeatureSource.getFeatures(filter);
		SimpleFeatureIterator featureIterator = result.features();

		while (featureIterator.hasNext()) {
			SimpleFeature feature = featureIterator.next();

			shapeAttributes.forEach(att -> {
				Object o = feature.getAttribute(att);
				if (o != null)
					layerMap.put(att, o.toString());
			});
		}

		for (File file : files) {
			if (file.isDirectory())
				DocumentManagementUtils.deleteDirectory(file);
			else if (file.exists())
				file.delete();
		}

		return layerMap;
	}

	private DataStore getShapeDataStore(String shapeName, List<File> files) {

		// TODO: review the below code to check why this complexity while it's required
		// to right only temp files

		Map<String, Serializable> map = new HashMap<>();

		UserLayerInfoMapComponents vectorMapComponents = getGisLayerInfoMapsByUser("*");

		if (vectorMapComponents != null) {
			try {
				for (String type : vectorMapComponents.getLayerInfoMapItems().keySet()) {
					if (type.equals(BackgroundFileType.ESRI_SHAPE.toString())) {
						// ESRI SHAPE FILES
						Map<String, Boolean> layerVisibility = new HashMap<>();
						Map<String, List<File>> vectorMapFiles = new HashMap<String, List<File>>();
						GisLayerInfoMapItems items = vectorMapComponents.getLayerInfoMapItems().get(type);

						File temp = new File(
								System.getProperty("java.io.tmpdir") + File.separator + "shapefile" + getIdStatic());
						temp.mkdir();
						temp.deleteOnExit();
						files.add(temp);
						for (String name : items.getLayerInfoMapValues().keySet()) {
							if (shapeName.equalsIgnoreCase(name)) {
								vectorMapFiles.put(name, new ArrayList<File>());
								for (GisLayerInfoMap val : items.getLayerInfoMapValues().get(name).getLayerInfoMaps()
										.values()) {
									File tempFile = new File(temp, val.getId().getLayerName());
									Files.write(Paths.get(tempFile.getAbsolutePath()), val.getLayerData());
									vectorMapFiles.get(name).add(tempFile);
									layerVisibility.put(tempFile.getAbsolutePath(), val.getIsVisible());
									tempFile.deleteOnExit();
									files.add(tempFile);
								}
							} else
								continue;
						}

						for (String key : vectorMapFiles.keySet()) {
							File shapeFile = null;
							for (File tmp : vectorMapFiles.get(key)) {
								if (tmp.getAbsolutePath().toLowerCase().endsWith("shp")) {
									shapeFile = tmp;
									break;
								}
							}

							if (shapeFile != null)
								map.put("url", shapeFile.toURL());

						}
					}
				}
			} catch (Exception e) {
				// todo log.error("Error in opening vector map files :"+e.getMessage(), e);
			}
		}
		/**
		 * to do if(!map.isEmpty()) return DataStoreFinder.getDataStore(map);
		 **/
		return null;

	}

	public List<NpsZone> getZonesByDisplayName(String diplayName) {
		if (diplayName != null) {
			return IterableUtil
					.toList(getRepository().findAll(QNpsZone.npsZone.displayName.equalsIgnoreCase(diplayName)));

		}
		return null;
	}

	public UserLayerInfoMapComponents getGisLayerInfoMapsByUser(String userId) {
		List<GisLayerInfoMap> layerInfoMap = gisLayerInfoMapService.getUserLayerInfoMaps(userId);
		UserLayerInfoMapComponents userLayerMaps = new UserLayerInfoMapComponents(userId);

		for (GisLayerInfoMap info : layerInfoMap) {
			String type = info.getId().getLayerType();
			String name = info.getId().getLayerName();
			if (name.contains("."))
				name = name.substring(0, name.indexOf("."));

			if (userLayerMaps.getLayerInfoMapItems().get(type) == null)
				userLayerMaps.getLayerInfoMapItems().put(type, new GisLayerInfoMapItems(type));

			if (!userLayerMaps.getLayerInfoMapItems().get(type).getLayerInfoMapValues().containsKey(name))
				userLayerMaps.getLayerInfoMapItems().get(type).getLayerInfoMapValues().put(name,
						new GisLayerInfoMapValues(name));
			userLayerMaps.getLayerInfoMapItems().get(type).getLayerInfoMapValues().get(name).getLayerInfoMaps()
					.put(info.getId().getLayerName(), info);
		}
		return userLayerMaps;
	}

	public void testSiteRegions(String zone, String level1, String level2, List<AreaLevel> areaLevels)
			throws UcmdbException {
		StringBuffer message = new StringBuffer();
		NepGeneralPreferences zoneLabel = nepGeneralPreferencesService
				.findByPreferencesType(PreferencesType.zoneEntityLabel);
		NepGeneralPreferences mandatoryStatus = nepGeneralPreferencesService
				.findByPreferencesType(PreferencesType.setZoneMandatoryToSite);
		boolean isMandatory = false;
		if (mandatoryStatus != null)
			isMandatory = BeanValidation.toBoolean(mandatoryStatus.getPreferencesValue());
		if (isMandatory && (zone == null || zone.trim().isEmpty() || level1 == null || level1.trim().isEmpty()
				|| level2 == null || level2.trim().isEmpty())) {
			if (zone == null || zone.trim().isEmpty()) {
				message.append(zoneLabel != null ? zoneLabel.getPreferencesValue() : "Zone");
				message.append(",");
			}
			if (level1 == null || level1.trim().isEmpty())
				message.append(areaLevels != null ? areaLevels.get(0) : "Level 1");

			if ((level1 == null || level1.trim().isEmpty()) && (level2 == null || level2.trim().isEmpty()))
				message.append(",");

			if (level2 == null || level2.trim().isEmpty())
				message.append(areaLevels != null ? areaLevels.get(1) : "Level 2");

			message.append(" " + UcmdbI18nManager.getText("exception.site.shouldbe.selected"));

		}
		if (message.length() > 0) {
			throw new UcmdbException(message.toString());

		}
	}

	public NpsZone findByName(String zone) {
		return getRepository().findByNameIgnoreCase(zone);
	}

	public NpsZone getDefaultZone() {
		return findAnyMatching(QNpsZone.npsZone.defaultZone.isTrue()).stream().findAny().orElse(null);
	}

	public NpsZone save(NpsZone entity, String versionId) throws UcmdbException {
		NpsZone zone = validateNpsZone(entity, versionId, false);

		AreaBoundaryTypes cabinetType = null;
		if (entity.getBoundaryType() != null) {
			cabinetType = (AreaBoundaryTypes) entity.getBoundaryType();
			zone.setBoundaryType(cabinetType);
		}

		if (entity.getId() != null) {

			zone = versionService.getNpsZone(versionId, entity.getId());
			

			if (zone == null)
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("ucmdb.exception.existing.element.not.found", "Zone"));
		
			List<ZonePoint> lstPoint = zonePointService.findAnyMatching(QZonePoint.zonePoint.zone.eq(entity.getId()));

			if (lstPoint.size() > 0)
				for (ZonePoint oPoint : lstPoint) {
					ZonePoint newPoint = new ZonePoint(getIdStatic());
					newPoint.setVertexX(oPoint.getVertexX());
					newPoint.setVertexY(oPoint.getVertexY());
					newPoint.setPointOrder(oPoint.getPointOrder());
					newPoint.setZone(zone.getId());
				}
		} else {
			entity.setId(getIdStatic());
			zone.setObjectId(entity.getObjectId());
			zone.setName(entity.getName());

			if (entity.getZoneCategory() == null)
				zone = createZone();
			else {
				switch (entity.getZoneCategory()) {
				case CABINET_AREA_BOUNDARY:
					zone = createCabinetZone(cabinetType == null ? AreaBoundaryTypes.COPPER_CABINET : cabinetType);
					break;
				case DP_AREA_BOUNDARY:
					zone = createDpZone(cabinetType == null ? AreaBoundaryTypes.DP : cabinetType);
					break;
				case EXCHANGE_AREA_BOUNDARY:
					zone = createExchangeZone();
					break;
				default:
					break;
				}
			}
		}

		ZoneType aZoneTypeBean = null;
		if (entity.getZoneType() != null)
			aZoneTypeBean = zoneTypeService.loadById(entity.getZoneType());

		zone.setName(entity.getName());
		zone.setDisplayName(entity.getDisplayName());
		zone.setArea(entity.getArea());
//		zone.setNetworkId(entity.getNetworkId());
		zone.setObjectId(entity.getObjectId());
		zone.setZoneCategory(entity.getZoneCategory());
		zone.setNetStatus(entity.getNetStatus());
		zone.setAreaM(entity.getAreaM());
		zone.setParentZone(entity.getParentZone());
		zone.setBoundaryType(entity.getBoundaryType());
		if (aZoneTypeBean != null && aZoneTypeBean.getId() != null)
			zone.setZoneType(aZoneTypeBean.getId());
//		zone.setZonePoints((LinkedHashSet<ZonePoint>) entity.getZonePoints());
		zone.setCategory(entity.getCategory());
		zone.setBackGroundColorReal(entity.getBackGroundColorReal());
		zone.setBorderColorReal(entity.getBorderColorReal());

		return super.save(zone);
	}

	public NpsZone validateNpsZone(NpsZone entity, String versionId, boolean csImport) throws UcmdbException {
		if (entity != null) {
			if (!csImport) {
				NpsZone zone = getRepository().findByObjectIdAndName(entity.getObjectId(), entity.getName())
						.orElse(null);

				String message = "";

				if (zone != null && !zone.getId().equals(entity.getId()))
					message += UcmdbI18nManager.getText("exception.id.already.exist");

				if (message.length() > 0)
					throw new UcmdbException(message);
			}
		}
		return entity;
	}

	public void delete(String zoneId, String versionId) throws UcmdbException {
		NpsZone zone = versionService.getNpsZone(versionId, zoneId);
		if (zone != null) {
			List<ZonePoint> zonePointList = zonePointService.findAnyMatching(QZonePoint.zonePoint.zone.eq(zoneId));

			if (zonePointList.size() > 0)
				for (ZonePoint zonePoint : zonePointList)
					zoneTypeService.deleteById(zonePoint.getId());

			deleteById(zoneId);

			List<Site> sitesWithMatchingZone = siteService
					.findAnyMatching(QSite.site.versionId.eq(versionId).and(QSite.site.zoneId.eq(zoneId)));

			sitesWithMatchingZone.forEach(site -> {
				site.setZone(null);
				siteService.save(site);
			});

			for (NpsZone zone_ : findAnyMatching(QNpsZone.npsZone.parentZone.eq(zoneId)))
				if (zone_.getParentZone() != null && zone_.getParentZone().equals(zoneId)) {
					zone_.setParentZone(null);
					save(zone_);
				}

		} else
			UcmdbI18nManager.getText("exception.element.does.not.exist");
	}

	private NpsZone createZoneWithCategory(ZoneCategory zoneCategory, AreaBoundaryTypes boundaryTypes) {

		NpsZone zone = new NpsZone();
		zone.setId(getIdStatic());
		zone.setName((zoneCategory == null ? "Zone" : zoneCategory.toString()) + " " + System.currentTimeMillis());
		zone.setZoneCategory(zoneCategory);
		zone.setBoundaryType(boundaryTypes);

		NpsNetwork network = npsNetworkService.findAny();
		zone.setNetworkId(network != null ? network.getId() : null);
		NpsZone zoneBean = zone;
		zoneBean.setBoundaryType(boundaryTypes);
		return zoneBean;
	}

	public NpsZone createZone() {
		return createZoneWithCategory(null, null);
	}

	public NpsZone createExchangeZone() {
		return createZoneWithCategory(ZoneCategory.EXCHANGE_AREA_BOUNDARY, null);
	}

	public NpsZone createCabinetZone(AreaBoundaryTypes boundaryTypes) {
		return createZoneWithCategory(ZoneCategory.CABINET_AREA_BOUNDARY, boundaryTypes);
	}

	public NpsZone createDpZone(AreaBoundaryTypes boundaryTypes) {
		return createZoneWithCategory(ZoneCategory.DP_AREA_BOUNDARY, boundaryTypes);
	}
	
	public NpsZone findByZoneCategoryAndName(ZoneCategory category, String name) {
		return getRepository().findByZoneCategoryAndName(category, name).orElse(null);
	}
	public List<NpsZone> getZonesByWillayahAndCity(String wilayah, String city) throws UcmdbException {
		NpsArea npsArea= UcmdbServiceProvider.getInstance().getNpsAreaService().getAreaByNameIgnoreCase(wilayah);
		if(npsArea==null)
			throw new UcmdbException("Willayah :"+wilayah+ " do not exist anymore.");
		

		List <NpsZone> npsZones=findAnyMatching(QNpsZone.npsZone.area.eq(npsArea.getId()).and(QNpsZone.npsZone.displayName.eq(city)));
		
		if(npsZones.isEmpty()){
			throw new UcmdbException("Zone :  "+city+ " is not associated to Willayah : "+wilayah);
		}
		return npsZones;
	}
	
	
	public List<NpsZone> getZoneByNameContains(String zoneName) {
		return findAnyMatching( QNpsZone.npsZone.name.containsIgnoreCase(zoneName));
	}
	public String getRegion(String siteId, String versionId) throws UcmdbException {
		Site site = UcmdbServiceProvider.getInstance().getSiteService().loadById(siteId);
		Map<String, String[]> areasMap = getAreasMap();
		if(site != null)
		{
			if(site.getZoneId() != null)
			{
				try
				{
					String[] areas = areasMap.get(site.getZoneId());
					if(areas != null)
					{
						return areas[0];
					}
				}
				catch(Exception e)
				{
					//log.error(e.getMessage(), e);
				}
				
			}
		}
		return null;
		
	}
	private Map<String, String[]> getAreasMap() {
		//GeographicalDataService geoService = NepServices.getGeographicalDataService();
		//List<NpsZone> zones = geoService != null ? geoService.getAllZones() : null;
		List<NpsZone> zones=UcmdbServiceProvider.getInstance().getNpsZoneService().findAll();
		List<NpsArea> areas =UcmdbServiceProvider.getInstance().getNpsAreaService().findAll();
		Map<String, String[]> areasMapByZone = new HashMap<>();
		Map<String, NpsArea> allAreasMap = areas != null ? areas.stream().collect(Collectors.toMap(a -> a.getId(), a -> a)) : null;
		if(zones != null && !zones.isEmpty() && areas != null)
		{
			try
			{
				for (NpsZone zone : zones)
				{
					NpsArea currentArea = null;
					if(zone.getArea()!=null) {
						currentArea=UcmdbServiceProvider.getInstance().getNpsAreaService().loadById(zone.getArea());
					}
					if(currentArea != null)
					{
						String[] array = new String[3];
						for (int i = 0; i < 3; i++)
						{
							if(currentArea.getParentAreaId() != null && allAreasMap.containsKey((currentArea.getParentAreaId())))
							{
								array[0] = allAreasMap.get(currentArea.getParentAreaId()).getName();
								array[1] = currentArea.getName();
								array[2] = zone.getName();
								break;
							}
						}
						areasMapByZone.put(zone.getID_NPT(), array);
					}
				}
			}
			catch(Exception e)
			{
				//log.error(e.getMessage(), e);
			}
		}
		return areasMapByZone;
	}
	
}
