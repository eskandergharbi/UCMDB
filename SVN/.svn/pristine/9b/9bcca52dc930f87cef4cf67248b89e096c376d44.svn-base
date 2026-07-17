package com.nettom.ace.ucmdb.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public abstract class NepSite extends FollowedVersioned {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	protected String name;
	protected Double longitude;
	protected Double latitude;
	protected String npszone;
	protected String zoneId;
	
	// Microwave fields
	protected String a1="0";
	protected String comment1;
	protected LocalDateTime d1;
	protected LocalDateTime d2;
	protected String elementtype;
	protected String locowner;
	protected String s2;
	protected String towerHeight;
	protected String s4;
	protected String buildingHeight;
	protected BigDecimal terrainused=new BigDecimal(0);
	protected String type;
	protected String regionType;
	protected BigDecimal hopsNumber;
	
	// Capacity fields
	protected String versionId;
	protected String objectId;
	protected Boolean canHostDxxOrAtmSwitch;
	protected String address;
	protected Boolean isHubSite;
	protected Double distance;
	
	/** Default Constructor */
	public NepSite() {
		super();
	}
	
	/** Minimal Constructor */
	public NepSite(String id) {
		this.id = id;
	}
	
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	public String getName() {
		return this.name;
	}
	
	public void setName(String name) {
		this.name = name;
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
	
//	@XmlTransient
//	public NpsZone getZone() {
//		return npszone;
//	}
//	
//	public void setZone(NpsZone zone) {
//		this.npszone = zone;
//	}
	
	
	
	public String getZoneId() {
		return zoneId;
	}
	
	public void setZoneId(String zoneId) {
		this.zoneId = zoneId;
	}

}