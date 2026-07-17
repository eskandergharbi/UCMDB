package com.nettom.ace.ucmdb.domain.model.dto;

public class SiteOverlappingDto {

	private String siteId;
	private String siteName1;
	private String siteName2;
	private String siteObjectId1;
	private String siteObjectId2;
	private String distance;

	public SiteOverlappingDto() {
		super();
	}
	
	public SiteOverlappingDto(String siteId) {
		super();
		this.siteId = siteId;
	}

	public SiteOverlappingDto(String siteId, String siteName1, String siteName2, String siteObjectId1, String siteObjectId2,
			String distance) {
		super();
		this.siteId = siteId;
		this.siteName1 = siteName1;
		this.siteName2 = siteName2;
		this.siteObjectId1 = siteObjectId1;
		this.siteObjectId2 = siteObjectId2;
		this.distance = distance;
	}

	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}

	public String getSiteName1() {
		return siteName1;
	}

	public void setSiteName1(String siteName1) {
		this.siteName1 = siteName1;
	}

	public String getSiteName2() {
		return siteName2;
	}

	public void setSiteName2(String siteName2) {
		this.siteName2 = siteName2;
	}

	public String getSiteObjectId1() {
		return siteObjectId1;
	}

	public void setSiteObjectId1(String siteObjectId1) {
		this.siteObjectId1 = siteObjectId1;
	}

	public String getSiteObjectId2() {
		return siteObjectId2;
	}

	public void setSiteObjectId2(String siteObjectId2) {
		this.siteObjectId2 = siteObjectId2;
	}

	public String getDistance() {
		return distance;
	}

	public void setDistance(String distance) {
		this.distance = distance;
	}
}
