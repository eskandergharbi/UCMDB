package com.nettom.ace.ucmdb.domain.model.network;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.PrecisionModel;

import com.nettom.ace.ucmdb.domain.model.NepSite;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.ElementState;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.utils.Pair;

@Entity
@Table(name = "SITE")
public class Site extends NepSite implements NptObject<Site>, IElementWithAdditionalInfo, EntryWithObjectId {

	private static final long serialVersionUID = 1667217635619186814L;
	
	  /**
     * Shared JTS factory; SRID 4326 for WGS84 lon/lat.
     */
    private static final GeometryFactory GEOMETRY_FACTORY =
            new GeometryFactory(new PrecisionModel(), 4326);

	static final double M_PI = 3.14159265358979323846;
	static final double M_PI_4 = 0.78539816339744830962;

	public final static String SITE = "site";
	public final static String ID_DUMMY_SITE = "-1";
	public final static String DEFAULT_SITE = "Default Site";

	private String parentHubSiteId;
	private String managedById;
	private String sitePriorityId;
	private Date onAirDate;

	private BigDecimal antheight;
	private String siteCategoryId;

	private ElementState elementState = ElementState.NONE;// Default value
	private String elementNodeId;

	private String coordinateSystem;

	private String exchangeCode;
	private String demarcationType;
	
	
	private List<Integer> componentsIndexes = new ArrayList<Integer>();
	private int greatestUsedIndex = 0;
	
	
	private Point geometry;

	// Constructors

	/** default constructor */
	public Site() {
		super();
		this.setDataset("*");
		this.setS2("false");
		this.setElementtype("Ground Base");
		this.setType("2G");
	}

	/** minimal constructor */
	public Site(String id) {
		super(id);
		this.setDataset("*");
		this.setS2("false");
		this.setElementtype("Ground Base");
		this.setType("2G");
	}

	public Site(double longitude, double latitude) {
		this(null);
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

	@Override
	@Column(name = "Name", length = 100)
	public String getName() {
		return this.name;
	}

	@Override
	public void setName(String name) {
		this.name = name;
	}

	@Override
	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return this.objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Override
	@Column(name = "Longitude", nullable = false)
	public Double getLongitude() {
		return this.longitude;
	}

	@Override
	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}

	@Override
	@Column(name = "Latitude", nullable = false)
	public Double getLatitude() {
		return this.latitude;
	}

	@Override
	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}
	
	@Column(name = "GEOM_NATIVE")
	public Point getGeometry() { return geometry; } 
    public void setGeometry(Point geometry) { this.geometry = geometry; }
    
    
    /**
     * JPA lifecycle hook: keep GEOM_NATIVE in sync with Longitude/Latitude.
     * X = longitude, Y = latitude, SRID = 4326.
     */
    @PrePersist
    @PreUpdate
    private void saveGeometry() {
        if (longitude == null || latitude == null) {
            // No coordinates → no geometry
            this.geometry = null;
            return;
        }

        // Build a Point from (lon, lat)
        Coordinate coord = new Coordinate(longitude, latitude);
        Point point = GEOMETRY_FACTORY.createPoint(coord);

        this.geometry = point;
    }

	@Column(name = "CanHostDxxOrAtmSwitch")
	public Boolean getCanHostDxxOrAtmSwitch() {
		return canHostDxxOrAtmSwitch;
	}

	public void setCanHostDxxOrAtmSwitch(Boolean canHostDxxOrAtmSwitch) {
		this.canHostDxxOrAtmSwitch = canHostDxxOrAtmSwitch;
	}

	@Override
	@Column(name = "ZONE_ID")
	public String getZoneId() {
		if (zoneId != null)
			return zoneId;
		return "";
	}

	@Override
	public void setZoneId(String zoneId) {
		this.zoneId = zoneId;
	}

	//	@ManyToOne(fetch = FetchType.LAZY)
	//	@JoinColumn(name = "ZONE_ID")
	@Transient
	@XmlTransient
	public String getZone() {
		return npszone;
	}

	public void setZone(String zone) {
		this.npszone = zone;
		if (zone != null)
			setZoneId(zone);
		else
			setZoneId(null);
	}

	@Column(name = "Address")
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
	@XmlIDREF
	public String getManagedBy() {
		return this.managedById;
	}

	public void setManagedBy(String managedById) {
		this.managedById = managedById;
	}

	@Column(name = "priority")
	@XmlIDREF
	public String getSitePriority() {
		return this.sitePriorityId;
	}

	public void setSitePriority(String sitePriorityId) {
		this.sitePriorityId = sitePriorityId;
	}

	@Column(name = "onAirDate")
	public Date getOnAirDate() {
		return this.onAirDate;
	}

	public void setOnAirDate(Date onAirDate) {
		this.onAirDate = onAirDate;
	}

	@Transient
	public Double getDistance() {
		return distance;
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

	@Override
	@Column(name = "VERSION", length = 16)
	public String getVersion() {
		return this.version;
	}

	@Override
	public void setVersion(String version) {
		this.version = version;
	}

	@Override
	@Column(name = "OWNER", length = 16)
	public String getOwner() {
		return this.owner;
	}

	@Override
	public void setOwner(String owner) {
		this.owner = owner;
	}

	@Override
	@Column(name = "DATASET", length = 8)
	public String getDataset() {
		return this.dataset;
	}

	@Override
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

	@Column(name = "categoryId")
	@XmlIDREF
	public String getSiteCategory() {
		return siteCategoryId;
	}

	public void setSiteCategory(String siteCategoryId) {
		this.siteCategoryId = siteCategoryId;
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

	@Override
	public String toString() {
		return getName();
	}

	@Override
	@Transient
	public PointElementType getFollowedElmentType() {
		return PointElementType.Site;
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

	@Transient
	public String getCoordinateSystem() {
		return coordinateSystem;
	}

	public void setCoordinateSystem(String coordinateSystem) {
		this.coordinateSystem = coordinateSystem;
	}

	private boolean hasDummyId() {
		return ID_DUMMY_SITE.equals(getId());
	}

	@Transient
	@XmlTransient
	public boolean isCloudSite() {
		return hasDummyId();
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

	@Transient
	@XmlTransient
	public String getResumedName() {
		return getName().substring(3);
	}

	@Transient
	@XmlTransient
	public String getLocation() {
		if (getAddress() != null)
			return getAddress();
		return "";
	}

	@Override
	public int compareTo(Object o) {
		return toString().compareTo(o.toString());
	}

	@Override
	@Transient
	@XmlTransient
	public String getID_NPT() {
		return getId();
	}

	@Override
	@Transient
	@XmlTransient
	public Site getNptView() {
		return this;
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

	@Transient
	@XmlTransient
	public String getSiteManagerId() {
		return (managedById != null) ? managedById : "";
	}

	public void setSiteManagerId(String siteManagerId) {
		setSiteManager(siteManagerId);
	}

	public void setSiteManager(String siteManager) {
		setManagedBy(siteManager);
	}

	/*
	 * @Override
	 *
	 * @Transient
	 *
	 * @XmlTransient public String getMultiIndexPk() { return getId(); }
	 */

	@Override
	@Transient
	@XmlTransient
	public String getElementName() {
		return getName();
	}

	@Override
	@Transient
	@XmlTransient
	public String getElementId() {
		return getId();
	}

	@Override
	@Transient
	public String getEntryName() {
		return getName();
	}

	@Override
	@Transient
	public String getNptName() {
		return getName();
	}

	@Column(name = "EXC_CODE", length = 100)
	public String getExchangeCode() {
		return exchangeCode;
	}

	public void setExchangeCode(String exchangeCode) {
		this.exchangeCode = exchangeCode;
	}

	@Transient
	@XmlTransient
	public boolean isDefaultSite() {

		if ("Default Site".equals(getName()))
			return true;

		return false;
	}
	@Column(name = "DemarcationType")
	public String getDemarcationType() {
		return demarcationType;
	}
	public void setDemarcationType(String demarcationType) {
		this.demarcationType = demarcationType;
	}
	
public int reserveIndex() {
		
		synchronized (componentsIndexes)
		{
			if(componentsIndexes.size() == 0)
				addNewComponentsIndexes();
			
			int index = componentsIndexes.get(0);
			componentsIndexes.remove(0);
			Collections.sort(componentsIndexes);
			
			return index;
		}
	}
	
	public void releaseIndex(int indexOnSite) {
		
		synchronized (componentsIndexes)
		{
			componentsIndexes.add(indexOnSite);
			Collections.sort(componentsIndexes);
		}
	}
	
	private void addNewComponentsIndexes() {
		
		synchronized (componentsIndexes)
		{
			for (int i = 0; i < 10; i++)
				componentsIndexes.add(i + greatestUsedIndex);
			
			greatestUsedIndex += 10;
			Collections.sort(componentsIndexes);
		}
	}

}
