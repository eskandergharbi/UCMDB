package com.nettom.ace.ucmdb.domain.model;


import javax.persistence.Column;
import javax.persistence.Transient;


/**
 * Area entity.
 * 
 * @author radhami
 */
public abstract class Zone extends Followed {
	

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	public static final String DEFAULT_ZONE_LABEL_SEPERATOR="-";
		
	protected String name;
	protected String displayName;
	protected String area;
	//protected NpsNetwork network;
	protected String networkId;
	
	
	
	public Zone() {
		super();		
	}
	
	public Zone(String zoneid) {
		super(zoneid);		
	}
	
	public Zone(String zonename,String displayName, String area) {
		this();
		this.name = zonename;
		this.area = area;
		this.displayName=displayName;
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	@Column(name="area_id")
	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	public String getNetworkId() {
		return networkId;
	}
	
	public void setNetworkId(String networkId) {
		this.networkId = networkId;
	}
	
	public String getDisplayName() {
		return displayName;
	}

	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}

	@Transient
	public static String appendZoneLabel(String zoneLabel,String suffix , String seperator){
		if(zoneLabel!=null && suffix!=null && !suffix.isEmpty() && seperator!=null && !seperator.isEmpty()){
			return zoneLabel+seperator+suffix;
		}
		return zoneLabel;
	} 
	
	@Transient
	public static String getFormatedDisplayName(Zone zone) {
		if(zone==null)
			return "";
		if(zone.getDisplayName()!=null && !zone.getDisplayName().isEmpty())
			return zone.getDisplayName();
		return zone.getName();
	}	
	
}
