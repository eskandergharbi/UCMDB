package com.nettom.ace.ucmdb.domain.dto;


import java.io.Serializable;
import java.time.LocalDateTime;

import com.nettom.ace.ucmdb.domain.model.CustomNeDetails;
import com.nettom.ace.ucmdb.domain.model.CustomNeProbeDetails;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.WOStatus;

public class TransferredHqCeRelation implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 4771624588139419882L;
	
	private String id;
	private CustomNeDetails hqNe;
	private CustomNeDetails ceNe;
	private String hqLoopBackIp;
	private String ceLoopBackIp;
	private String ceWanIp;
	private String description;
	private NetStatus status;
	private CustomNeInterfaceDetails ceInterfaceDetails;
	private CustomNeProbeDetails customNeProbeDetails;
	private String versionName;
	private LightCustomer ceCustomer;
	private LightCustomer hqCustomer;

	
	//for the request
	private String requestId;
	private WOStatus woStatusDescription;
	private String submitter;
	private LocalDateTime createDate;
	private LocalDateTime lastModifiedDate;
	private String lastModifiedBy;
	
	
	public TransferredHqCeRelation() {
		
	}
	
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	public CustomNeDetails getHqNe() {
		return hqNe;
	}
	
	public void setHqNe(CustomNeDetails hqNe) {
		this.hqNe = hqNe;
	}
	
	public CustomNeDetails getCeNe() {
		return ceNe;
	}
	
	public void setCeNe(CustomNeDetails ceNe) {
		this.ceNe = ceNe;
	}
	
	
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	public NetStatus getStatus() {
		return status;
	}
	
	public void setStatus(NetStatus status) {
		this.status = status;
	}
	
	public CustomNeInterfaceDetails getCeInterfaceDetails() {
		return ceInterfaceDetails;
	}
	
	public void setCeInterfaceDetails(CustomNeInterfaceDetails ceInterfaceDetails) {
		this.ceInterfaceDetails = ceInterfaceDetails;
	}

	public String getHqLoopBackIp() {
		return hqLoopBackIp;
	}

	public void setHqLoopBackIp(String hqLoopBackIp) {
		this.hqLoopBackIp = hqLoopBackIp;
	}

	public String getCeLoopBackIp() {
		return ceLoopBackIp;
	}

	public void setCeLoopBackIp(String ceLoopBackIp) {
		this.ceLoopBackIp = ceLoopBackIp;
	}

	public String getCeWanIp() {
		return ceWanIp;
	}

	public void setCeWanIp(String ceWanIp) {
		this.ceWanIp = ceWanIp;
	}

	public CustomNeProbeDetails getCustomNeProbeDetails() {
		return customNeProbeDetails;
	}

	public void setCustomNeProbeDetails(CustomNeProbeDetails customNeProbeDetails) {
		this.customNeProbeDetails = customNeProbeDetails;
	}

	public String getVersionName() {
		return versionName;
	}

	public void setVersionName(String versionName) {
		this.versionName = versionName;
	}

	public LightCustomer getCeCustomer() {
		return ceCustomer;
	}

	public void setCeCustomer(LightCustomer ceCustomer) {
		this.ceCustomer = ceCustomer;
	}

	public LightCustomer getHqCustomer() {
		return hqCustomer;
	}

	public void setHqCustomer(LightCustomer hqCustomer) {
		this.hqCustomer = hqCustomer;
	}

	public String getRequestId() {
		return requestId;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public WOStatus getWoStatusDescription() {
		return woStatusDescription;
	}

	public void setWoStatusDescription(WOStatus woStatusDescription) {
		this.woStatusDescription = woStatusDescription;
	}

	public String getSubmitter() {
		return submitter;
	}

	public void setSubmitter(String submitter) {
		this.submitter = submitter;
	}



	public LocalDateTime getCreateDate() {
		return createDate;
	}

	public void setCreateDate(LocalDateTime createDate) {
		this.createDate = createDate;
	}

	public LocalDateTime getLastModifiedDate() {
		return lastModifiedDate;
	}

	public void setLastModifiedDate(LocalDateTime lastModifiedDate) {
		this.lastModifiedDate = lastModifiedDate;
	}

	public String getLastModifiedBy() {
		return lastModifiedBy;
	}

	public void setLastModifiedBy(String lastModifiedBy) {
		this.lastModifiedBy = lastModifiedBy;
	}	
}