package com.nettom.ace.ucmdb.domain.dto;


import java.util.List;

import com.nettom.ace.ucmdb.domain.model.serviceType.LightServiceTrail;


public class CheckGponTrailFeasibilityDtoRequest {
	private Double siteLat;
	private Double siteLong;
	private Double maxApDistanceInMeters;
	private String serviceTypeName;
	private Integer numberOfTrails;
	private List<LightServiceTrail> reservedServiceTrailList;
	private String versionName;

	public CheckGponTrailFeasibilityDtoRequest() {
		super();
	}

	public CheckGponTrailFeasibilityDtoRequest(Double siteLat, Double siteLong, Double maxApDistanceInMeters,
			String serviceTypeName, Integer numberOfTrails, List<LightServiceTrail> reservedServiceTrailList,
			String versionName) {
		super();
		this.siteLat = siteLat;
		this.siteLong = siteLong;
		this.maxApDistanceInMeters = maxApDistanceInMeters;
		this.serviceTypeName = serviceTypeName;
		this.numberOfTrails = numberOfTrails;
		this.reservedServiceTrailList = reservedServiceTrailList;
		this.versionName = versionName;
	}

	public Double getSiteLat() {
		return siteLat;
	}

	public void setSiteLat(Double siteLat) {
		this.siteLat = siteLat;
	}

	public Double getSiteLong() {
		return siteLong;
	}

	public void setSiteLong(Double siteLong) {
		this.siteLong = siteLong;
	}

	public Double getMaxApDistanceInMeters() {
		return maxApDistanceInMeters;
	}

	public void setMaxApDistanceInMeters(Double maxApDistanceInMeters) {
		this.maxApDistanceInMeters = maxApDistanceInMeters;
	}

	public String getServiceTypeName() {
		return serviceTypeName;
	}

	public void setServiceTypeName(String serviceTypeName) {
		this.serviceTypeName = serviceTypeName;
	}

	public Integer getNumberOfTrails() {
		return numberOfTrails;
	}

	public void setNumberOfTrails(Integer numberOfTrails) {
		this.numberOfTrails = numberOfTrails;
	}

	public List<LightServiceTrail> getReservedServiceTrailList() {
		return reservedServiceTrailList;
	}

	public void setReservedServiceTrailList(List<LightServiceTrail> reservedServiceTrailList) {
		this.reservedServiceTrailList = reservedServiceTrailList;
	}

	public String getVersionName() {
		return versionName;
	}

	public void setVersionName(String versionName) {
		this.versionName = versionName;
	}

}
