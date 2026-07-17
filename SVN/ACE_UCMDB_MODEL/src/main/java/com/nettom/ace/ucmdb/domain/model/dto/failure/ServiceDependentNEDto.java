package com.nettom.ace.ucmdb.domain.model.dto.failure;

public class ServiceDependentNEDto {
	// catalog type or model in case of misc traffic
	private String type; 
	// network element type
	private String neType;
	// network element name
	private String neName;
	// ne site name
	private String siteName;
	
	public ServiceDependentNEDto() {
	}

	public ServiceDependentNEDto(String type, String neType, String neName, String siteName) {
		super();
		this.type = type;
		this.neType = neType;
		this.neName = neName;
		this.siteName = siteName;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getNeType() {
		return neType;
	}

	public void setNeType(String neType) {
		this.neType = neType;
	}

	public String getNeName() {
		return neName;
	}

	public void setNeName(String neName) {
		this.neName = neName;
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}
}
