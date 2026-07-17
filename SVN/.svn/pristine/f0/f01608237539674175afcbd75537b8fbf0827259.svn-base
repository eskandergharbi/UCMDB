package com.nettom.ace.ucmdb.domain.dto;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.networkservice.enums.NetworkServiceTechnology;

public class LightNetworkServiceInfo implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -7094858007026290992L;
	
	private String id;
	private Long workorderNumber;
	private NetworkServiceTechnology technology;
	private String serviceName;
	private String serviceTypeId;
	private String serviceTypeName;
	
	public LightNetworkServiceInfo() {
		
	}
	
	public LightNetworkServiceInfo(String id,Long workorderNumber,NetworkServiceTechnology technology,String serviceName,String serviceTypeId,String serviceTypeName){
		this.id = id;
		this.workorderNumber = workorderNumber;
		this.technology = technology;
		this.serviceName = serviceName;
		this.serviceTypeId=serviceTypeId;
		this.serviceTypeName=serviceTypeName;
	}
	
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Long getWorkorderNumber() {
		return workorderNumber;
	}

	public void setWorkorderNumber(Long workorderNumber) {
		this.workorderNumber = workorderNumber;
	}

	public NetworkServiceTechnology getTechnology() {
		return technology;
	}

	public void setTechnology(NetworkServiceTechnology technology) {
		this.technology = technology;
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	
	public String getServiceTypeId() {
		return serviceTypeId;
	}

	public void setServiceTypeId(String serviceTypeId) {
		this.serviceTypeId = serviceTypeId;
	}

	public String getServiceTypeName() {
		return serviceTypeName;
	}

	public void setServiceTypeName(String serviceTypeName) {
		this.serviceTypeName = serviceTypeName;
	}

}
