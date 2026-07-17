package com.nettom.ace.ucmdb.domain.model.service.model;


import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.anpo.Path;


public class IPCoreResult implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -1080231941197604574L;
	private String accessSiteId;
	private String routerId;
	private List<Path> corePaths = new ArrayList<>();
	
	public IPCoreResult() {
		super();
	}

	public IPCoreResult(String accessSiteId, String routerId)
	{
		this.accessSiteId = accessSiteId;
		this.routerId = routerId;
	}
	
	public String getAccessSiteId() {
		return accessSiteId;
	}

	public void setAccessSiteId(String accessSiteId) {
		this.accessSiteId = accessSiteId;
	}

	public String getRouterId() {
		return routerId;
	}

	public void setRouterId(String routerId) {
		this.routerId = routerId;
	}

	public List<Path> getCorePaths() {
		return corePaths;
	}
	public void setCorePaths(List<Path> corePaths) {
		this.corePaths = corePaths;
	}
	
	
	
	
	
	
}
