package com.nettom.ace.ucmdb.domain.dto;

import java.util.Date;

public class SiteSearchResult extends SiteSearchModel {

	private static final long serialVersionUID = 7693316435338175506L;

	private String managedBy;
	private String sitePriority;
	private String siteCategory;
	private String status;

	public SiteSearchResult(String id, String objectId, String name, Double longitude, Double latitude, String address,
			String city, String willayah, String governorate, String country, Boolean isHubSite, String parentHubSiteId,
			String managedBy, String sitePriority, Date insertDate, Date updateDate, Date onAirDate,
			String siteCategory, String status) {
		super(id, objectId, name, address, longitude, latitude, city, willayah, governorate, country, isHubSite,
				parentHubSiteId, insertDate, updateDate, onAirDate);
		this.managedBy = managedBy;
		this.sitePriority = sitePriority;
		this.siteCategory = siteCategory;
		this.status = status;
	}

	public String getManagedBy() {
		return managedBy;
	}

	public void setManagedBy(String managedBy) {
		this.managedBy = managedBy;
	}

	public String getSitePriority() {
		return sitePriority;
	}

	public void setSitePriority(String sitePriority) {
		this.sitePriority = sitePriority;
	}

	public String getSiteCategory() {
		return siteCategory;
	}

	public void setSiteCategory(String siteCategory) {
		this.siteCategory = siteCategory;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}