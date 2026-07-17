package com.nettom.ace.ucmdb.domain.model.view.site;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.Immutable;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.ElementState;
import com.nettom.ace.ucmdb.domain.model.bo.UCMDBEntityException;
import com.nettom.ace.ucmdb.domain.model.catalog.DemarcationTypeView;
import com.nettom.ace.ucmdb.domain.model.catalog.SiteCategory;
import com.nettom.ace.ucmdb.domain.model.catalog.SiteManager;
import com.nettom.ace.ucmdb.domain.model.catalog.SitePriority;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.utils.Pair;
import com.nettom.ace.ucmdb.domain.model.view.warehouse.InvWarehouseView;

@Entity
@Table(name = "INV_SITE_VW")
@Immutable
public class InvSite extends Followed {
	private static final long serialVersionUID = 1667217635619186814L;

	static final double M_PI = 3.14159265358979323846;
	static final double M_PI_4 = 0.78539816339744830962;

	public final static String SITE = "site";
	public final static String ID_DUMMY_SITE = "-1";
	public final static String DEFAULT_SITE = "Default Site";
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
	private String spliceModuleName;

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
	// Constructors

	private boolean isMw=false;

	/** default constructor */
	public InvSite() {
		super();
		this.setDataset("*");
		this.setS2("false");
		this.setElementtype("Ground Base");
		this.setType("2G");
	}

	/** minimal constructor */
	public InvSite(String id) {
		super(id);
		this.setDataset("*");
		this.setS2("false");
		this.setElementtype("Ground Base");
		this.setType("2G");
	}
	public InvSite(String id, String objectId,String name,String versionId) {
		this(null);
	 	setId(id);
		setObjectId(objectId);
		setName(name);
		setVersionId(versionId);
	}
	public InvSite(double longitude, double latitude) {
		this(null);
		// setLocations(null);
		setTerrainused(null);
		setLatitude(latitude);
		setLongitude(longitude);
		setLatitude(latitude);
	}

	// Property accessors
	@Override
	@Id
	@Column(name = "SiteID", nullable = false)
	public String getId() {
		return this.id;
	}

	@Override
	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "Name", length = 100)
	@PropertyUI(displayName = "Name", order=1)
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "ObjectID", length = 100)
	@PropertyUI(displayName = "Site ID", order=0)
	public String getObjectId() {
		return this.objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "Longitude", nullable = false)
	@PropertyUI(displayName = "Longitude", order=2)
	public Double getLongitude() {
		return this.longitude;
	}

	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}

	@Column(name = "Latitude", nullable = false)
	@PropertyUI(displayName = "Latitude", order=3)
	public Double getLatitude() {
		return this.latitude;
	}

	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}

	@Column(name = "CanHostDxxOrAtmSwitch")
	public Boolean getCanHostDxxOrAtmSwitch() {
		return canHostDxxOrAtmSwitch;
	}

	public void setCanHostDxxOrAtmSwitch(Boolean canHostDxxOrAtmSwitch) {
		this.canHostDxxOrAtmSwitch = canHostDxxOrAtmSwitch;
	}

	@Column(name = "ZONE_ID")
	public String getZoneId() {
		if (zoneId != null)
			return zoneId;
		return "";
	}

	public void setZoneId(String zoneId) {
		this.zoneId = zoneId;
	}

	@Column(name = "AREA_ID")
	public String getAreaId() {
		if (areaId != null)
			return areaId;
		return "";
	}

	public void setAreaId(String areaId) {
		this.areaId = areaId;
	}
	/*public void setZone(String zone) {
		this.npszone = zone;
		if (zone != null)
			setZoneId(zone);
		else
			setZoneId(null);
	}*/

	@Column(name = "Address")
	@PropertyUI(displayName = "Address", order=4)
	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Column(name = "parentHubSiteId")
	public String getParentHubSiteID() {
		return parentHubSiteId;
	}

	public void setParentHubSiteID(String parentHubSiteId) {
		this.parentHubSiteId = parentHubSiteId;
	}

	@Column(name = "managedBy")
	public String getManagedBy() {
		return this.managedById;
	}

	public void setManagedBy(String managedById) {
		this.managedById = managedById;
	}

	@Column(name = "priority")
	public String getSitePriority() {
		return this.sitePriorityId;
	}

	public void setSitePriority(String sitePriorityId) {
		this.sitePriorityId = sitePriorityId;
	}

	@Column(name = "onAirDate")
	@PropertyUI(displayName = "On Air Date", order=17)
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

	@Column(name = "isHubSite")
	@PropertyUI(displayName = "Is Hub Site", order=9)
	public Boolean isHubSite() {
		if (isHubSite == null)
			return false;
		return isHubSite;
	}

	public void setHubSite(Boolean isHubSite) {
		this.isHubSite = isHubSite;
	}

	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

	@Override
	public void setProvisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}

	@Column(name = "ALTITUDE", length = 24)
	public String getA1() {
		return this.a1;
	}

	public void setA1(String a1) {
		this.a1 = a1;
	}

	@Column(name = "PUTONSERVICEDATE", length = 7)
	public LocalDateTime getD1() {
		return this.d1;
	}

	public void setD1(LocalDateTime d1) {
		this.d1 = d1;
	}

	@Column(name = "COMMENT1")
	public String getComment1() {
		return this.comment1;
	}

	public void setComment1(String comment1) {
		this.comment1 = comment1;
	}

	@Column(name = "UPGRADEDDATE", length = 7)
	public LocalDateTime getD2() {
		return this.d2;
	}

	public void setD2(LocalDateTime d2) {
		this.d2 = d2;
	}

	@Column(name = "HOPSNUMBER", precision = 10, scale = 0)
	public BigDecimal getHopsNumber() {
		return hopsNumber;
	}

	public void setHopsNumber(BigDecimal hopsNumber) {
		this.hopsNumber = hopsNumber;
	}

	@Column(name = "ELEMENTTYPE", length = 24)
	public String getElementtype() {
		return this.elementtype;
	}

	public void setElementtype(String elementtype) {
		this.elementtype = elementtype;
	}

	@Column(name = "REGIONTYPE", length = 20)
	public String getRegionType() {
		return regionType;
	}

	public void setRegionType(String regionType) {
		this.regionType = regionType;
	}

	@Column(name = "PMP", length = 24)
	public String getS2() {
		return this.s2;
	}

	public void setS2(String s2) {
		this.s2 = s2;
	}

	@Column(name = "TOWERHEIGHT", length = 24)
	public String getTowerHeight() {
		return this.towerHeight;
	}

	public void setTowerHeight(String towerHeight) {
		this.towerHeight = towerHeight;
	}

	@Column(name = "EXISTANTHEIGHT", length = 24)
	public String getS4() {
		return this.s4;
	}

	public void setS4(String s4) {
		this.s4 = s4;
	}

	@Column(name = "BUILDINGHEIGHT", length = 24)
	public String getBuildingHeight() {
		return this.buildingHeight;
	}

	public void setBuildingHeight(String buildingHeight) {
		this.buildingHeight = buildingHeight;
	}

	@Column(name = "TERRAINUSED", precision = 22, scale = 0)
	public BigDecimal getTerrainused() {
		return this.terrainused;
	}

	public void setTerrainused(BigDecimal terrainused) {
		this.terrainused = terrainused;
	}

	@Column(name = "TYPE", length = 16)
	public String getType() {
		return this.type;
	}

	public void setType(String type) {
		this.type = type;
	}

	@Column(name = "LOCOWNER", length = 40)
	public String getLocowner() {
		return this.locowner;
	}

	public void setLocowner(String locowner) {
		this.locowner = locowner;
	}

	@Column(name = "VERSION", length = 16)
	public String getVersion() {
		return this.version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	@Column(name = "OWNER", length = 16)
	public String getOwner() {
		return this.owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	@Column(name = "DATASET", length = 8)
	public String getDataset() {
		return this.dataset;
	}

	public void setDataset(String dataset) {
		this.dataset = dataset;
	}

	@Column(name = "ANTHEIGHT", precision = 22, scale = 0)
	public BigDecimal getAntheight() {
		return this.antheight;
	}

	public void setAntheight(BigDecimal antheight) {
		this.antheight = antheight;
	}

	public void setSiteCategory(String siteCategoryId) {
		this.siteCategoryId = siteCategoryId;
	}


	@Override
	public String toString() {
		return getName();
	}

	@Column(name = "ELEMENTSTATE")
	@Enumerated(EnumType.STRING)
	public ElementState getElementState() {
		return elementState;
	}

	public void setElementState(ElementState elementState) {
		this.elementState = elementState;
	}

	@Column(name = "ElementNodeId", length = 100)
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

	@Column(name = "CATEGORYID")
	public String getSiteCategory() {
		return siteCategoryId;
	}

	public Site copy() {

		Site newInstance = new Site(getId());
		newInstance.setLatitude(getLatitude());
		newInstance.setLongitude(getLongitude());
		newInstance.setAddress(getAddress());
		newInstance.setName(getName());
		newInstance.setExternalCode(getExternalCode());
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

	@Column(name = "EXC_CODE", length = 100)
	@PropertyUI(displayName = "Exchange Code", order=15)
	public String getExchangeCode() {
		return exchangeCode;
	}

	public void setExchangeCode(String exchangeCode) {
		this.exchangeCode = exchangeCode;
	}


	@Override
	@Column(name = "EXTERNAL_CODE", length = 16)
	public String getExternalCode() {
		return externalCode;
	}

	@Override
	public void setExternalCode(String externalCode) {
		this.externalCode = externalCode;
	}

	@Override
	@Column(name = "NET_STATUS")
	public String getNetStatus() {
		return netStatus;
	}

	@Override
	public void setNetStatus(String netStatus) {
		this.netStatus = netStatus;
	}

	@Override
	@Column(name = "SUBNETSTATUS")
	public String getSubNetStatus() {
		return subNetStatus;
	}

	@Override
	public void setSubNetStatus(String subNetStatus) {
		this.subNetStatus = subNetStatus;
	}

	@Column(name = "STATUS_NAME")
	@PropertyUI(displayName = "Status", order=14)
	public String getStatusName() {
		return netStatusName;
	}

	public void setStatusName(String netStatusName) {
		this.netStatusName = netStatusName;
	}
	@Column(name = "SUB_STATUS_NAME")
	public String getSubNetStatusName() {
		return subNetStatusName;
	}

	public void setSubNetStatusName(String subNetStatusName) {
		this.subNetStatusName = subNetStatusName;
	}

	public void setNetStatusName(String netStatusName) {
		this.netStatusName = netStatusName;
	}

	@Transient
	public NetStatus getInvNetStatus() {
		if(getNetStatus()==null) return null;
		NetStatus netStatus = new NetStatus();
		netStatus.setId(getNetStatus());
		netStatus.setName(getStatusName());
		return netStatus;
	}

	public void setInvNetStatus(NetStatus netStatus) {
		if (netStatus != null) {
			setNetStatus(netStatus.getId());
			setNetStatusName(netStatus.getName());
		}
	}
	@Transient
	public SubNetStatus getInvSubNetStatus() {
		if(getSubNetStatus()==null) return null;
		SubNetStatus subNetStatus = new SubNetStatus();
		subNetStatus.setId(getSubNetStatus());
		subNetStatus.setName(getSubNetStatusName());
		return subNetStatus;
	}

	public void setInvSubNetStatus(SubNetStatus subNetStatus) {
		if (subNetStatus != null) {
			setSubNetStatus(subNetStatus.getId());
			setSubNetStatusName(subNetStatus.getName());
		}
	}
	@Column(name = "SITE_MANAGER_NAME")
	@PropertyUI(displayName = "ManagedBy", order=11)
	public String getManagedByName() {
		return managedByName;
	}

	public void setManagedByName(String managedByName) {
		this.managedByName = managedByName;
	}

	@Column(name = "CATEGORY_NAME")
	@PropertyUI(displayName = "Site Category", order=13)
	public String getSiteCategoryName() {
		return siteCategoryName;
	}

	public void setSiteCategoryName(String siteCategoryName) {
		this.siteCategoryName = siteCategoryName;
	}

	@Column(name = "PRIORITY_NAME")
	@PropertyUI(displayName = "Site Priority", order=12)
	public String getSitePriorityName() {
		return sitePriorityName;
	}

	public void setSitePriorityName(String sitePriorityName) {
		this.sitePriorityName = sitePriorityName;
	}

	@Transient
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

	@Transient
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

	@Transient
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

	@Column(name = "parentHubSiteName")
	@PropertyUI(displayName = "parent Hub Site", order = 10)
	public String getParentHubSiteName() {
		return parentHubSiteName;
	}

	public void setParentHubSiteName(String parentHubSiteName) {
		this.parentHubSiteName = parentHubSiteName;
	}

	@Column(name = "parentHubSiteObjectId")
	public String getParentHubSiteObjectId() {
		return parentHubSiteObjectId;
	}

	public void setParentHubSiteObjectId(String parentHubSiteObjectId) {
		this.parentHubSiteObjectId = parentHubSiteObjectId;
	}

	@Transient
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
	@PropertyUI(displayName = "Associated warehouse", order=8)
	public String getWarehouseName() {
		return warehouseName;
	}

	public void setWarehouseName(String warehouseName) {
		this.warehouseName = warehouseName;
	}

	@Transient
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
		}else {
			setWarehouseObjectId(null);
			setWarehouseName(null);
		}
	}
	@Override
	public void setInsertdate(LocalDateTime insertdate) {
		super.setInsertdate(insertdate);
	}

	@Override
	public void setInsertBy(String insertBy) {
		this.insertBy = insertBy;
	}

	@Override
	public void setChangedby(String changedby) {
		this.changedby = changedby;
	}

	@Override
	public void setChangedate(LocalDateTime changedate) {
		super.setChangedate(changedate);
	}
	@Transient
	public NpsZone getZone() {
		if(getZoneId()!=null) {
			NpsZone npsZone = new NpsZone();
			npsZone.setId(getZoneId());
			npsZone.setName(getNpsZoneName());
			npsZone.setArea(getAreaId());
			return npsZone;
		}
		return null;
	}
	public void setZone(NpsZone zone) {
		if(zone!=null) {
			setZoneId(zone.getId());
			setNpsZoneName(zone.getName());
		}

		else {
			setZoneId(null);
			setNpsZoneName(null);
		}

	}
	@Column(name = "npsZoneName")
	@PropertyUI(displayName = "City", order=7)
	public String getNpsZoneName() {
		return npsZoneName;
	}

	public void setNpsZoneName(String npsZoneName) {
		this.npsZoneName = npsZoneName;
	}

	@Column(name = "wilayah")
	@PropertyUI(displayName = "Wilayah", order=6)

	public String getWilayah() {
		return wilayah;
	}

	public void setWilayah(String wilayah) {
		this.wilayah = wilayah;
	}

	@Column(name = "Governorate")
	@PropertyUI(displayName = "Governorate", order=5)
	public String getGovernorate() {
		return governorate;
	}

	public void setGovernorate(String governorate) {
		this.governorate = governorate;
	}
	@Column(name = "DEMARCATIONTYPEID")
	public String getDemarcationTypeId() {
		return demarcationTypeId;
	}

	public void setDemarcationTypeId(String demarcationTypeId) {
		this.demarcationTypeId = demarcationTypeId;
	}
	@Column(name = "DEMARCATIONTYPENAME")
	public String getDemarcationTypeName() {
		return demarcationTypeName;
	}

	public void setDemarcationTypeName(String demarcationTypeName) {
		this.demarcationTypeName = demarcationTypeName;
	}
	@Transient
	public DemarcationTypeView getDemarcationType() {
		if(getDemarcationTypeId()!=null) {
			DemarcationTypeView dTv = new DemarcationTypeView();
			dTv.setId(getDemarcationTypeId());
			dTv.setName(getDemarcationTypeName());
			return dTv;
		}
		return null;
	}
	@Transient
	public void setDemarcationType(DemarcationTypeView dTv) {
		if(dTv!=null) {
			setDemarcationTypeId(dTv.getId());
			setDemarcationTypeName(dTv.getName());
		}

	}
	@Transient
	public boolean isMw() {
		return isMw;
	}
	
	public void toSite(Site entity) {
		entity.setId(this.getId());
		entity.setVersionId(this.getVersionId());
		entity.setName(this.getName());
		entity.setObjectId(this.getObjectId());
		entity.setLongitude(this.getLongitude());
		entity.setLatitude(this.getLatitude());
		entity.setCanHostDxxOrAtmSwitch(this.getCanHostDxxOrAtmSwitch());
		entity.setZoneId(this.getZoneId());
		entity.setAddress(this.getAddress());
		entity.setParentHubSiteID(this.getParentHubSiteID());
		entity.setManagedBy(this.getManagedBy());
		entity.setSitePriority(this.getSitePriority());
		entity.setOnAirDate(this.getOnAirDate());
		entity.setAntheight(this.getAntheight());
		entity.setSiteCategory(this.getSiteCategory());
		entity.setElementState(this.getElementState());
	    entity.setElementNodeId(this.getElementNodeId());
	    entity.setExchangeCode(this.getExchangeCode());
	    entity.setName(this.getName());
	    entity.setLongitude(this.getLongitude());
	    entity.setLatitude(this.getLatitude());
	    entity.setZoneId(this.getZoneId());

	    // Microwave fields
	    entity.setA1(this.getA1());
	    entity.setComment1(this.getComment1());
	    entity.setD1(this.getD1());
	    entity.setD2(this.getD2());
	    entity.setElementtype(this.getElementtype());
	    entity.setLocowner(this.getLocowner());
	    entity.setS2(this.getS2());
	    entity.setTowerHeight(this.getTowerHeight());
	    entity.setS4(this.getS4());
	    entity.setBuildingHeight(this.getBuildingHeight());
	    entity.setTerrainused(this.getTerrainused());
	    entity.setType(this.getType());
	    entity.setRegionType(this.getRegionType());
	    entity.setHopsNumber(this.getHopsNumber());

	    // Capacity fields
	    entity.setVersionId(this.getVersionId());
	    entity.setCanHostDxxOrAtmSwitch(this.getCanHostDxxOrAtmSwitch());
	    entity.setAddress(this.getAddress());
	    entity.setDataset(this.getDataset());

	    entity.setOwner(this.getOwner());
	    entity.setVersion(this.getVersion());
	    entity.setSubNetStatus(this.getSubNetStatusName());
	}

	
	public InvSite(String id,String parentHubSiteId, String name, Double longitude,
			Double latitude, String npsZoneName,String objectId) {
		super(id);
		this.parentHubSiteId = parentHubSiteId;
		this.name = name;
		this.longitude = longitude;
		this.latitude = latitude;
		this.npsZoneName = npsZoneName;
		this.objectId = objectId;
	}

	@Transient
	public String getSpliceModuleName() {
		return spliceModuleName;
	}

	public void setSpliceModuleName(String spliceModuleName) {
		this.spliceModuleName = spliceModuleName;
	}
	@Transient
	public String getCoordinateSystem() {
		return coordinateSystem;
	}
	@Override
	public boolean equals(Object obj) {

		if (obj == null)
			return false;

		else if (obj == this)
			return true;

		else if (obj instanceof InvSite) {
			InvSite npsObject = (InvSite) obj;

			if (npsObject.getId() != null)
				return npsObject.getId().equals(getId());
			else if (getId() == null)
				return super.equals(obj);
			else
				return false;
		} else
			return false;
	}
	@Override
	public int hashCode() {

		if (getId() == null)
			return 0;
		return getId().hashCode();
	}

	

	public void validateEntity() throws UCMDBEntityException {

	}

}
