package com.nettom.ace.ucmdb.domain.model.failure;

import java.io.Serializable;

public class FailedNeResource implements Serializable {

	private static final long serialVersionUID = 5360219019942373916L;
	
	private String resourceName;
	private String resourceType;
	
	public FailedNeResource(String resourceName, String resourceType) {
		super();
		this.resourceName = resourceName;
		this.resourceType = resourceType;
	}
	
	
	public String getResourceName() {
		return resourceName;
	}
	public void setResourceName(String resourceName) {
		this.resourceName = resourceName;
	}
	public String getResourceType() {
		return resourceType;
	}
	public void setResourceType(String resourceType) {
		this.resourceType = resourceType;
	}
}
