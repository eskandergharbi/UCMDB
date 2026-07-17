package com.nettom.ace.ucmdb.domain.model.dto.failure;

public class SiteImpactDto {
	private String siteName;
	private String failureLevel;
	
	public SiteImpactDto() {
	}

	public SiteImpactDto(String siteName, String failureLevel) {
		super();
		this.setSiteName(siteName);
		this.setFailureLevel(failureLevel);
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public String getFailureLevel() {
		return failureLevel;
	}

	public void setFailureLevel(String failureLevel) {
		this.failureLevel = failureLevel;
	}
}
