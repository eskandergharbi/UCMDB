package com.nettom.ace.ucmdb.domain.dto;

import java.util.Date;
import java.util.Set;

public class SiteSearchInput extends SiteSearchModel{

	private static final long serialVersionUID = 5023335638327408592L;
	
	private Set <String> managedBys;
	private Set<String> sitePriorities;
	private Set <String> siteCategories;
	private Set<String> statuses;
	
	public SiteSearchInput(String objectId, String name, Double longitude,Double latitude,
			String address, String city, String willayah, String governorate, String country,
			Boolean isHubSite, String parentHubSiteId, Set <String> managedBys, Set<String> sitePriorities,
			Date insertDate, Date updateDate, Date onAirDate, Set <String> siteCategories, Set<String> statuses) {
		
		super(null,objectId,name, address, longitude, latitude, city, willayah, governorate, country, isHubSite, parentHubSiteId, insertDate, updateDate, onAirDate);
		this.managedBys = managedBys;
		this.sitePriorities = sitePriorities;
		this.siteCategories = siteCategories;
		this.statuses = statuses;
	}
	
	public Set <String> getManagedBys() {
		return managedBys;
	}

	public void setManagedBys(Set <String> managedBys) {
		this.managedBys = managedBys;
	}

	public Set<String> getSitePriorities() {
		return sitePriorities;
	}

	public void setSitePriorities(Set<String> sitePriorities) {
		this.sitePriorities = sitePriorities;
	}

	public Set <String> getSiteCategories() {
		return siteCategories;
	}

	public void setSiteCategories(Set <String> siteCategories) {
		this.siteCategories = siteCategories;
	}

	public Set<String> getStatuses() {
		return statuses;
	}

	public void setStatuses(Set<String> statuses) {
		this.statuses = statuses;
	}

}