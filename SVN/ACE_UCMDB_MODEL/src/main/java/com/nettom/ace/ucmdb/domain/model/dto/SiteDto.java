package com.nettom.ace.ucmdb.domain.model.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

import com.nettom.ace.ucmdb.domain.model.UserTypes.ElementState;
import com.nettom.ace.ucmdb.domain.model.catalog.DemarcationTypeView;
import com.nettom.ace.ucmdb.domain.model.catalog.SiteCategory;
import com.nettom.ace.ucmdb.domain.model.catalog.SiteManager;
import com.nettom.ace.ucmdb.domain.model.catalog.SitePriority;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.model.view.warehouse.InvWarehouseView;
import com.nettom.ace.ucmdb.domain.utils.Pair;

public class SiteDto {

	static final double M_PI = 3.14159265358979323846;
	static final double M_PI_4 = 0.78539816339744830962;

	public final static String SITE = "site";
	public final static String ID_DUMMY_SITE = "-1";
	public final static String DEFAULT_SITE = "Default Site";

	private String id;
	private String regionName;
	private String siteName;
	private String siteObjectId;
	private String formattedName;
	private String attributeEAI;
	private LocalDateTime insertSiteDate;
	private String arabicName;
	private String phase;
	private String last_900_site;
	private String last_1800_site;
	private String last_2100_site;
	private LocalDateTime last_900_date;
	private LocalDateTime last_1800_date;
	private LocalDateTime last_2100_date;

	private String parentHubSiteId;
	private String parentHubSiteName;
	private String parentHubSiteObjectId;
	private String managedById;
	private String managedByName;
	private String sitePriorityId;
	private String sitePriorityName;
	private Date onAirDate;

	private BigDecimal antheight;
	private String siteCategoryId;
	private String siteCategoryName;
	private ElementState elementState = ElementState.NONE;// Default value
	private String elementNodeId;

	private String coordinateSystem;

	private String exchangeCode;
	private String name;
	private Double longitude;
	private Double latitude;
	private String npsZoneName;
	private String zoneId;
	private String areaId;
	private String wilayah;
	private String governorate;

	// Microwave fields
	private String a1 = "0";
	private String comment1;
	private LocalDateTime d1;
	private LocalDateTime d2;
	private String elementtype;
	private String locowner;
	private String s2;
	private String towerHeight;
	private String s4;
	private String buildingHeight;
	private BigDecimal terrainused = new BigDecimal(0);
	private String type;
	private String regionType;
	private BigDecimal hopsNumber;

	// Capacity fields
	private String versionId;
	private String objectId;
	private Boolean canHostDxxOrAtmSwitch;
	private String address;
	private Boolean isHubSite;
	private Double distance;
	private String dataset;

	private String owner;
	private String version;
	private String WarehouseObjectId;
	private String warehouseName;
	private String netStatusName;
	private String subNetStatusName;
	private String demarcationTypeId;
	private String demarcationTypeName;
	private boolean isMw = false;

	public SiteDto(String id, String regionName, NpsZone npsZone, String siteName, String arabicName,
			String siteObjectId, LocalDateTime insertSiteDate, String phase, String last_900_site,
			String last_1800_site, String last_2100_site/*, LocalDateTime last_900_date, LocalDateTime last_1800_date,
			LocalDateTime last_2100_date*/) {
		super();
		this.id = id;
		this.regionName = regionName;
		this.formattedName = getFormatedDisplayName(npsZone);
		this.siteName = siteName;
		this.arabicName = arabicName;
		this.siteObjectId = siteObjectId;
		this.insertSiteDate = insertSiteDate;
		this.phase = phase;
		this.last_900_site = last_900_site;
		this.last_1800_site = last_1800_site;
		this.last_2100_site = last_2100_site;
//		this.last_900_date = last_900_date;
//		this.last_1800_date = last_1800_date;
//		this.last_2100_date = last_2100_date;
	}

	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getObjectId() {
		return this.objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	public Double getLongitude() {
		return this.longitude;
	}

	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}

	public Double getLatitude() {
		return this.latitude;
	}

	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}

	public Boolean getCanHostDxxOrAtmSwitch() {
		return canHostDxxOrAtmSwitch;
	}

	public void setCanHostDxxOrAtmSwitch(Boolean canHostDxxOrAtmSwitch) {
		this.canHostDxxOrAtmSwitch = canHostDxxOrAtmSwitch;
	}

	public String getZoneId() {
		if (zoneId != null)
			return zoneId;
		return "";
	}

	public void setZoneId(String zoneId) {
		this.zoneId = zoneId;
	}

	public String getAreaId() {
		if (areaId != null)
			return areaId;
		return "";
	}

	public void setAreaId(String areaId) {
		this.areaId = areaId;
	}
	/*
	 * public void setZone(String zone) { this.npszone = zone; if (zone != null)
	 * setZoneId(zone); else setZoneId(null); }
	 */

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getParentHubSiteID() {
		return parentHubSiteId;
	}

	public void setParentHubSiteID(String parentHubSiteId) {
		this.parentHubSiteId = parentHubSiteId;
	}

	public String getManagedBy() {
		return this.managedById;
	}

	public void setManagedBy(String managedById) {
		this.managedById = managedById;
	}

	public String getSitePriority() {
		return this.sitePriorityId;
	}

	public void setSitePriority(String sitePriorityId) {
		this.sitePriorityId = sitePriorityId;
	}

	public Date getOnAirDate() {
		return this.onAirDate;
	}

	public void setOnAirDate(Date onAirDate) {
		this.onAirDate = onAirDate;
	}

	public void setDistance(Double distance) {
		this.distance = distance;
	}

	public boolean compare(Site site) {

		if (site == null) {
			return false;
		}
		if (id.equals(site.getId())) {
			return true;
		} else if (site.getObjectId() != null && objectId != null && objectId.equals(site.getObjectId())) {
			return true;
		} else if (site.getName() != null && name != null && name.equals(site.getName())) {
			return true;
		}
		return false;
	}

	public Boolean isHubSite() {
		if (isHubSite == null)
			return false;
		return isHubSite;
	}

	public void setHubSite(Boolean isHubSite) {
		this.isHubSite = isHubSite;
	}

//		public LocalDateTime getProvisionedDate() {
//			return provisionedDate;
//		}
//
//		public void setProvisionedDate(LocalDateTime provisionedDate) {
//			super.setProvisionedDate(provisionedDate);
//		}

	public String getA1() {
		return this.a1;
	}

	public void setA1(String a1) {
		this.a1 = a1;
	}

	public LocalDateTime getD1() {
		return this.d1;
	}

	public void setD1(LocalDateTime d1) {
		this.d1 = d1;
	}

	public String getComment1() {
		return this.comment1;
	}

	public void setComment1(String comment1) {
		this.comment1 = comment1;
	}

	public LocalDateTime getD2() {
		return this.d2;
	}

	public void setD2(LocalDateTime d2) {
		this.d2 = d2;
	}

	public BigDecimal getHopsNumber() {
		return hopsNumber;
	}

	public void setHopsNumber(BigDecimal hopsNumber) {
		this.hopsNumber = hopsNumber;
	}

	public String getElementtype() {
		return this.elementtype;
	}

	public void setElementtype(String elementtype) {
		this.elementtype = elementtype;
	}

	public String getRegionType() {
		return regionType;
	}

	public void setRegionType(String regionType) {
		this.regionType = regionType;
	}

	public String getS2() {
		return this.s2;
	}

	public void setS2(String s2) {
		this.s2 = s2;
	}

	public String getTowerHeight() {
		return this.towerHeight;
	}

	public void setTowerHeight(String towerHeight) {
		this.towerHeight = towerHeight;
	}

	public String getS4() {
		return this.s4;
	}

	public void setS4(String s4) {
		this.s4 = s4;
	}

	public String getBuildingHeight() {
		return this.buildingHeight;
	}

	public void setBuildingHeight(String buildingHeight) {
		this.buildingHeight = buildingHeight;
	}

	public BigDecimal getTerrainused() {
		return this.terrainused;
	}

	public void setTerrainused(BigDecimal terrainused) {
		this.terrainused = terrainused;
	}

	public String getType() {
		return this.type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getLocowner() {
		return this.locowner;
	}

	public void setLocowner(String locowner) {
		this.locowner = locowner;
	}

	public String getVersion() {
		return this.version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	public String getOwner() {
		return this.owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public String getDataset() {
		return this.dataset;
	}

	public void setDataset(String dataset) {
		this.dataset = dataset;
	}

	public BigDecimal getAntheight() {
		return this.antheight;
	}

	public void setAntheight(BigDecimal antheight) {
		this.antheight = antheight;
	}

	public void setSiteCategory(String siteCategoryId) {
		this.siteCategoryId = siteCategoryId;
	}

	public String toString() {
		return getName();
	}

	public ElementState getElementState() {
		return elementState;
	}

	public void setElementState(ElementState elementState) {
		this.elementState = elementState;
	}

	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	public void setCoordinateSystem(String coordinateSystem) {
		this.coordinateSystem = coordinateSystem;
	}

	private boolean hasDummyId() {
		return ID_DUMMY_SITE.equals(getId());
	}

	public String getSiteCategory() {
		return siteCategoryId;
	}

	public Site copy() {

		Site newInstance = new Site(getId());
		newInstance.setLatitude(getLatitude());
		newInstance.setLongitude(getLongitude());
		newInstance.setAddress(getAddress());
		newInstance.setName(getName());
//			newInstance.setExternalCode(getExternalCode());
		newInstance.setVersionId(getVersionId());
		newInstance.setZoneId(getZoneId());
		newInstance.setParentHubSiteID(getParentHubSiteID());
		newInstance.setManagedBy(getManagedBy());
		newInstance.setSitePriority(getSitePriority());
		newInstance.setSiteCategory(getSiteCategory());
		newInstance.setOnAirDate(getOnAirDate());
		newInstance.setExchangeCode(getExchangeCode());

		if (getObjectId() != null)
			newInstance.setObjectId(getObjectId());

		newInstance.setVersionId(getVersionId());

		return newInstance;
	}

	public static Pair<Integer, Integer> fillCartesianCoordinates(double longitude, double latitude) {

		Pair<Integer, Integer> result = new Pair<Integer, Integer>(0, 0);

		// double phi = RAD(47,03,28.95659233);
		double phi = RAD(latitude, 0, 0);
		// double lambda = RAD(8,29,11.11127154);
		double lambda = RAD(longitude, 0, 0);

		double a = 6378245;// 6377397.155;//try 6378245;//
		double E = Math.sqrt(0.006674372230614);
		double phi0 = RAD(46, 57, 8.66);
		double lambda0 = RAD(7, 26, 22.50);
		double R = (a * Math.sqrt(1 - E * E)) / (1 - E * E * Math.sin(phi0) * Math.sin(phi0));
		double alpha = Math.sqrt(1 + ((E * E) / (1 - E * E)) * Math.pow(Math.cos(phi0), 4));
		double b0 = Math.asin(Math.sin(phi0) / alpha);
		double K = Math.log(Math.tan(M_PI_4 + b0 / 2)) - alpha * Math.log(Math.tan(M_PI_4 + phi0 / 2))
				+ alpha * E / 2.0 * Math.log((1 + E * Math.sin(phi0)) / (1 - E * Math.sin(phi0)));
		double S = -alpha * Math.log(Math.tan(M_PI_4 - phi / 2))
				- alpha * E / 2.0 * Math.log((1 + E * Math.sin(phi)) / (1 - E * Math.sin(phi))) + K;
		double b = 2 * (Math.atan(Math.exp(S)) - M_PI_4);
		double I = alpha * (lambda - lambda0);
		double I_bar = Math.atan(Math.sin(I) / (Math.sin(b0) * Math.tan(b) + Math.cos(b0) * Math.cos(I)));
		double b_bar = Math.asin(Math.cos(b0) * Math.sin(b) - Math.sin(b0) * Math.cos(b) * Math.cos(I));
		int Y = (-(int) (10 * (R * I_bar / 1000)));// multiplied by 10
		int X = ((int) (10 * (R / 2.0 * Math.log((1 + Math.sin(b_bar)) / (1 - Math.sin(b_bar))) / 1000)));// multiplied

		result.fst = X;
		result.snd = Y;
		return result;
		//
	}

	private static double RAD(double x, double y, double z) {
		return ((x + y / 60.0 + z / 3600.0) * M_PI / 180.0);
		/* Deg. -> Radians */
	}

	public void setSiteManager(String siteManager) {
		setManagedBy(siteManager);
	}

	public String getExchangeCode() {
		return exchangeCode;
	}

	public void setExchangeCode(String exchangeCode) {
		this.exchangeCode = exchangeCode;
	}

//		public String getExternalCode() {
//			return externalCode;
//		}
//
//		public void setExternalCode(String externalCode) {
//			this.externalCode = externalCode;
//		}
//
//		public String getNetStatus() {
//			return netStatus;
//		}
//
//		public void setNetStatus(String netStatus) {
//			this.netStatus = netStatus;
//		}
//
//		public String getSubNetStatus() {
//			return subNetStatus;
//		}
//
//		public void setSubNetStatus(String subNetStatus) {
//			this.subNetStatus = subNetStatus;
//		}

	public String getStatusName() {
		return netStatusName;
	}

	public void setStatusName(String netStatusName) {
		this.netStatusName = netStatusName;
	}

	public String getSubNetStatusName() {
		return subNetStatusName;
	}

	public void setSubNetStatusName(String subNetStatusName) {
		this.subNetStatusName = subNetStatusName;
	}

	public void setNetStatusName(String netStatusName) {
		this.netStatusName = netStatusName;
	}

	public String getManagedByName() {
		return managedByName;
	}

	public void setManagedByName(String managedByName) {
		this.managedByName = managedByName;
	}

	public String getSiteCategoryName() {
		return siteCategoryName;
	}

	public void setSiteCategoryName(String siteCategoryName) {
		this.siteCategoryName = siteCategoryName;
	}

	public String getSitePriorityName() {
		return sitePriorityName;
	}

	public void setSitePriorityName(String sitePriorityName) {
		this.sitePriorityName = sitePriorityName;
	}

	public SiteManager getInvSiteManager() {
		SiteManager siteManager = new SiteManager();
		siteManager.setId(getManagedBy());
		siteManager.setName(getManagedByName());
		return siteManager;
	}

	public void setInvSiteManager(SiteManager siteManager) {
		if (siteManager != null) {
			setManagedBy(siteManager.getId());
			setManagedByName(siteManager.getName());

		} else {
			setManagedBy(null);
			setManagedByName(null);
		}
	}

	public SiteCategory getInvSiteCategory() {
		SiteCategory siteCategory = new SiteCategory();
		siteCategory.setId(getSiteCategory());
		siteCategory.setName(getSiteCategoryName());
		return siteCategory;
	}

	public void setInvSiteCategory(SiteCategory siteCategory) {
		if (siteCategory != null) {
			setSiteCategory(siteCategory.getId());
			setSiteCategoryName(siteCategory.getName());

		} else {
			setSiteCategory(null);
			setSiteCategoryName(null);
		}

	}

	public SitePriority getInvSitePriority() {
		SitePriority sitePriority = new SitePriority();
		sitePriority.setId(getSitePriority());
		sitePriority.setName(getSitePriorityName());
		return sitePriority;
	}

	public void setInvSitePriority(SitePriority sitePriority) {
		if (sitePriority != null) {
			setSitePriority(sitePriority.getId());
			setSitePriorityName(sitePriority.getName());

		} else {
			setSitePriority(null);
			setSitePriorityName(null);
		}
	}

	public String getParentHubSiteName() {
		return parentHubSiteName;
	}

	public void setParentHubSiteName(String parentHubSiteName) {
		this.parentHubSiteName = parentHubSiteName;
	}

	public String getParentHubSiteObjectId() {
		return parentHubSiteObjectId;
	}

	public void setParentHubSiteObjectId(String parentHubSiteObjectId) {
		this.parentHubSiteObjectId = parentHubSiteObjectId;
	}

	public InvSite getInvParentHubSite() {
		InvSite invSite = new InvSite();
		invSite.setId(getParentHubSiteID());
		invSite.setName(getParentHubSiteName());
		invSite.setObjectId(getParentHubSiteObjectId());
		return invSite;

	}

	public void setInvParentHubSite(InvSite invSite) {
		if (invSite != null) {
			setParentHubSiteID(invSite.getId());
			setParentHubSiteName(invSite.getParentHubSiteName());
			setParentHubSiteObjectId(invSite.getParentHubSiteObjectId());
		} else {
			setParentHubSiteID(null);
			setParentHubSiteName(null);
			setParentHubSiteObjectId(null);
		}
	}

	public String getWarehouseObjectId() {
		return WarehouseObjectId;
	}

	public void setWarehouseObjectId(String warehouseObjectId) {
		WarehouseObjectId = warehouseObjectId;
	}

	public String getWarehouseName() {
		return warehouseName;
	}

	public void setWarehouseName(String warehouseName) {
		this.warehouseName = warehouseName;
	}

	public InvWarehouseView getInvWarehouseView() {
		InvWarehouseView invWarehouseView = new InvWarehouseView();
		invWarehouseView.setWarehouseId(getWarehouseObjectId());
		invWarehouseView.setWarehouseName(getWarehouseName());
		return invWarehouseView;
	}

	public void setInvWarehouseView(InvWarehouseView invWarehouseView) {
		if (invWarehouseView != null) {
			setWarehouseObjectId(invWarehouseView.getWarehouseId());
			setWarehouseName(invWarehouseView.getWarehouseName());
		} else {
			setWarehouseObjectId(null);
			setWarehouseName(null);
		}
	}

//		public void setInsertdate(LocalDateTime insertdate) {
//			setInsertdate(insertdate);
//		}
//
//		public void setInsertBy(String insertBy) {
//			this.insertBy = insertBy;
//		}
//
//		public void setChangedby(String changedby) {
//			this.changedby = changedby;
//		}
//
//		public void setChangedate(LocalDateTime changedate) {
//			super.setChangedate(changedate);
//		}
	public NpsZone getZone() {
		if (getZoneId() != null) {
			NpsZone npsZone = new NpsZone();
			npsZone.setId(getZoneId());
			npsZone.setName(getNpsZoneName());
			npsZone.setArea(getAreaId());
			return npsZone;
		}
		return null;
	}

	public void setZone(NpsZone zone) {
		if (zone != null) {
			setZoneId(zone.getId());
			setNpsZoneName(zone.getName());
		}

		else {
			setZoneId(null);
			setNpsZoneName(null);
		}

	}

	public String getNpsZoneName() {
		return npsZoneName;
	}

	public void setNpsZoneName(String npsZoneName) {
		this.npsZoneName = npsZoneName;
	}

	public String getWilayah() {
		return wilayah;
	}

	public void setWilayah(String wilayah) {
		this.wilayah = wilayah;
	}

	public String getGovernorate() {
		return governorate;
	}

	public void setGovernorate(String governorate) {
		this.governorate = governorate;
	}

	public String getDemarcationTypeId() {
		return demarcationTypeId;
	}

	public void setDemarcationTypeId(String demarcationTypeId) {
		this.demarcationTypeId = demarcationTypeId;
	}

	public String getDemarcationTypeName() {
		return demarcationTypeName;
	}

	public void setDemarcationTypeName(String demarcationTypeName) {
		this.demarcationTypeName = demarcationTypeName;
	}

	public DemarcationTypeView getDemarcationType() {
		if (getDemarcationTypeId() != null) {
			DemarcationTypeView dTv = new DemarcationTypeView();
			dTv.setId(getDemarcationTypeId());
			dTv.setName(getDemarcationTypeName());
			return dTv;
		}
		return null;
	}

	public void setDemarcationType(DemarcationTypeView dTv) {
		if (dTv != null) {
			setDemarcationTypeId(dTv.getId());
			setDemarcationTypeName(dTv.getName());
		}

	}

	public boolean isMw() {
		return isMw;
	}

	public String getRegionName() {
		return regionName;
	}

	public void setRegionName(String regionName) {
		this.regionName = regionName;
	}

	public static String getFormatedDisplayName(NpsZone zone) {
		if (zone == null)
			return "";
		if (zone.getDisplayName() != null && !zone.getDisplayName().isEmpty())
			return zone.getDisplayName();
		return zone.getName();
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public String getSiteObjectId() {
		return siteObjectId;
	}

	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}

	public String getFormattedName() {
		return formattedName;
	}

	public void setFormattedName(String formattedName) {
		this.formattedName = formattedName;
	}

	public String getAttributeEAI() {
		return attributeEAI;
	}

	public void setAttributeEAI(String attributeEAI) {
		this.attributeEAI = attributeEAI;
	}

	public LocalDateTime getInsertSiteDate() {
		return insertSiteDate;
	}

	public void setInsertSiteDate(LocalDateTime insertSiteDate) {
		this.insertSiteDate = insertSiteDate;
	}

	public String getArabicName() {
		return arabicName;
	}

	public void setArabicName(String arabicName) {
		this.arabicName = arabicName;
	}

	public String getPhase() {
		return phase;
	}

	public void setPhase(String phase) {
		this.phase = phase;
	}

	public String getLast_900_site() {
		return last_900_site;
	}

	public void setLast_900_site(String last_900_site) {
		this.last_900_site = last_900_site;
	}

	public String getLast_1800_site() {
		return last_1800_site;
	}

	public void setLast_1800_site(String last_1800_site) {
		this.last_1800_site = last_1800_site;
	}

	public String getLast_2100_site() {
		return last_2100_site;
	}

	public void setLast_2100_site(String last_2100_site) {
		this.last_2100_site = last_2100_site;
	}

	public LocalDateTime getLast_900_date() {
		return last_900_date;
	}

	public void setLast_900_date(LocalDateTime last_900_date) {
		this.last_900_date = last_900_date;
	}

	public LocalDateTime getLast_1800_date() {
		return last_1800_date;
	}

	public void setLast_1800_date(LocalDateTime last_1800_date) {
		this.last_1800_date = last_1800_date;
	}

	public LocalDateTime getLast_2100_date() {
		return last_2100_date;
	}

	public void setLast_2100_date(LocalDateTime last_2100_date) {
		this.last_2100_date = last_2100_date;
	}
}
