package com.nettom.ace.ucmdb.domain.jasperreports;


import java.io.Serializable;

public class SiteInfo implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -1988983215462540316L;
	private String siteNeId;
	private String siteId;
	private String siteName;
	private String longitude;
	private String latitude;
	private String requester;
	private String managedBy;
	
	public SiteInfo() {
		
	}
	
	public String getSiteNeId() {
		return siteNeId;
	}
	
	public void setSiteNeId(String siteNeId) {
		this.siteNeId = siteNeId;
	}
	
	public String getSiteId() {
		return siteId;
	}
	
	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}
	
	public String getSiteName() {
		return siteName;
	}
	
	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}
	
	public String getLongitude() {
		return longitude;
	}
	
	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}
	
	public String getLatitude() {
		return latitude;
	}
	
	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}
	
	public String getRequester() {
		return requester;
	}
	
	public void setRequester(String requester) {
		this.requester = requester;
	}
	
	public String getManagedBy() {
		return managedBy;
	}
	
	public void setManagedBy(String managedBy) {
		this.managedBy = managedBy;
	}
}