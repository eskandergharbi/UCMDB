package com.nettom.ace.ucmdb.domain.model.networkservice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.networkservice.enums.NetworkServiceTechnology;

@Entity(name = "NETWORK_SERVICE_INFO")
public class NetworkServiceInfo extends Followed{

	private static final long serialVersionUID = -2428940895712458669L;

	private Long workOrderNb;
	private NetworkServiceTechnology technology;
	private String serviceName;
	private String serviceTypeId;
	private String serviceTypeName;
	private String backConnection;
	private String serviceAccount;
	private String serviceAccountNumber;
	private String customer;
	private String customerName;
	private String externalCircuitId;
	private String externalBearerId;
	private String remark;
	private String bandwidthId;
	private String bandwidthName;
	private String siteId;
	private String siteName;
	private String versionId;
	private String serviceRequest;
	private String siteComment;
	private LocalDateTime woCreationDate;
	private String nmsStatus;
	private String nmsRemark;
	private Boolean isDeleted;
	private String deletedBy;
	private LocalDateTime deletionDate;
	private String restoredBy;
	private LocalDateTime restoreDate;
	
	public NetworkServiceInfo() {
		
	}
	
	public NetworkServiceInfo(String id,String serviceName,String serviceTypeId, String serviceTypeName) {
		this.id = id;
		this.serviceName = serviceName;
		this.serviceTypeId = serviceTypeId;
		this.serviceTypeName=serviceTypeName;
	}
	
	@Id
	@Column(name = "ID")
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Enumerated(EnumType.STRING)
	@Column(name = "TECHNOLOGY")
	public NetworkServiceTechnology getTechnology() {
		return technology;
	}
	public void setTechnology(NetworkServiceTechnology technology) {
		this.technology = technology;
	}
	
	@Column(name = "SERVICE_NAME")
	public String getServiceName() {
		return serviceName;
	}
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	
	@Column(name = "SERVICE_TYPE_ID")
	public String getServiceTypeId() {
		return serviceTypeId;
	}

	public void setServiceTypeId(String serviceTypeId) {
		this.serviceTypeId = serviceTypeId;
	}
	@Column(name = "SERVICE_TYPE_NAME")
	public String getServiceTypeName() {
		return serviceTypeName;
	}

	public void setServiceTypeName(String serviceTypeName) {
		this.serviceTypeName = serviceTypeName;
	}

	@Column(name = "BACK_CONNECTION_ID")
	public String getBackConnection() {
		return backConnection;
	}
	public void setBackConnection(String backConnection) {
		this.backConnection = backConnection;
	}
	
	@Column(name = "SERVICE_ACCOUNT_ID")
	public String getServiceAccount() {
		return serviceAccount;
	}
	public void setServiceAccount(String serviceAccount) {
		this.serviceAccount = serviceAccount;
	}

	@Column(name = "CUSTOMER_ID")
	public String getCustomer() {
		return customer;
	}
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	
	@Column(name = "EXTENAL_CIRCUIT_ID")
	public String getExternalCircuitId() {
		return externalCircuitId;
	}
	public void setExternalCircuitId(String externalCircuitId) {
		this.externalCircuitId = externalCircuitId;
	}
	
	@Column(name = "EXTENAL_BEARER_ID")
	public String getExternalBearerId() {
		return externalBearerId;
	}
	public void setExternalBearerId(String externalBearerId) {
		this.externalBearerId = externalBearerId;
	}
	
	@Column(name = "REMARK")
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	
	@Column(name = "SERVICE_BANDWIDTH_ID")
	public String getBandwidthId() {
		return bandwidthId;
	}

	public void setBandwidthId(String bandwidthId) {
		this.bandwidthId = bandwidthId;
	}
	
	@Column(name = "SERVICE_BANDWIDTH_NAME")
	public String getBandwidthName() {
		return bandwidthName;
	}

	public void setBandwidthName(String bandwidthName) {
		this.bandwidthName = bandwidthName;
	}
	
	@Column(name = "SITE_ID")
	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}
	
	@Column(name="SITE_NAME")
	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	@Column(name = "VERSION_ID")
	public String getVersionId() {
		return versionId;
	}
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Column(name = "NETWORK_SERVICE_REQUEST_ID")
	public String getServiceRequest() {
		return serviceRequest;
	}
	public void setServiceRequest(String serviceRequest) {
		this.serviceRequest = serviceRequest;
	}
	
	@Column(name = "SITE_COMMENT")
	public String getSiteComment() {
		return siteComment;
	}
	public void setSiteComment(String siteComment) {
		this.siteComment = siteComment;
	}
	
	@Column(name = "WORK_ORDER_CREATION_DATE")
	public LocalDateTime getWoCreationDate() {
		return woCreationDate;
	}
	public void setWoCreationDate(LocalDateTime woCreationDate) {
		this.woCreationDate = woCreationDate;
	}
	
	@Column(name = "NMS_STATUS")
	public String getNmsStatus() {
		return nmsStatus;
	}
	public void setNmsStatus(String nmsStatus) {
		this.nmsStatus = nmsStatus;
	}
	
	@Column(name = "NMS_REMARK")
	public String getNmsRemark() {
		return nmsRemark;
	}
	public void setNmsRemark(String nmsRemark) {
		this.nmsRemark = nmsRemark;
	}
	
	@Column(name = "WORK_ORDER_NUMBER")
	public Long getWorkOrderNb() {
		return workOrderNb;
	}
	@Transient
	public String getWorkOrderNbKey() {
		if(technology!=null && workOrderNb!=null)
			return workOrderNb+technology.toString();
		return null;
	}
	
	public void setWorkOrderNb(Long workOrderNb) {
		this.workOrderNb = workOrderNb;
	}

	@Column(name = "IS_DELETED")
	public Boolean getIsDeleted() {
		if(isDeleted==null)
			return false;
		return isDeleted;
	}

	public void setIsDeleted(Boolean isDeleted) {
		this.isDeleted = isDeleted;
	}
	
	@Column(name = "DELETED_BY")
	public String getDeletedBy() {
		return deletedBy;
	}

	public void setDeletedBy(String deletedBy) {
		this.deletedBy = deletedBy;
	}

	@Column(name = "DELETION_DATE")
	public LocalDateTime getDeletionDate() {
		return deletionDate;
	}

	public void setDeletionDate(LocalDateTime deletionDate) {
		this.deletionDate = deletionDate;
	}
	
	@Column(name = "RESTORED_BY")
	public String getRestoredBy() {
		return restoredBy;
	}

	public void setRestoredBy(String restoredBy) {
		this.restoredBy = restoredBy;
	}
	
	@Column(name = "RESTORATION_DATE")
	public LocalDateTime getRestoreDate() {
		return restoreDate;
	}

	public void setRestoreDate(LocalDateTime restoreDate) {
		this.restoreDate = restoreDate;
	}
	
	@Column(name = "SERVICE_ACCOUNT_NUMBER")
	public String getServiceAccountNumber() {
		return serviceAccountNumber;
	}

	public void setServiceAccountNumber(String serviceAccountNumber) {
		this.serviceAccountNumber = serviceAccountNumber;
	}
	@Column(name = "CUSTOMER_NAME")
	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	@Transient
	public static Map<String,NetworkServiceInfo> getNetworkServicesById(List<NetworkServiceInfo> networkServiceInfos){
		Map<String,NetworkServiceInfo> res = new HashMap<>();
		if(networkServiceInfos!=null && !networkServiceInfos.isEmpty()){
			for (NetworkServiceInfo networkServiceInfo : networkServiceInfos) {
				if(networkServiceInfo.getId()!=null)
					res.put(networkServiceInfo.getId(), networkServiceInfo);
			}
		}
		return res;
	}
	
	@Transient
	public static Map<String,NetworkServiceInfo> getNetworkServicesByUpperName(List<NetworkServiceInfo> networkServiceInfos){
		Map<String,NetworkServiceInfo> res = new HashMap<>();
		if(networkServiceInfos!=null && !networkServiceInfos.isEmpty()){
			for (NetworkServiceInfo networkServiceInfo : networkServiceInfos) {
				if(networkServiceInfo.getServiceName()!=null)
					res.put(networkServiceInfo.getServiceName().toUpperCase(), networkServiceInfo);
			}
		}
		return res;
	}
	
	@Transient
	public static Map<String,NetworkServiceInfo> getNetworkServicessByWoNbKey(List<NetworkServiceInfo> networkServiceInfos){
		Map<String,NetworkServiceInfo> res = new HashMap<>();
		if(networkServiceInfos!=null && !networkServiceInfos.isEmpty()){
			for (NetworkServiceInfo networkServiceInfo : networkServiceInfos) {
				if(networkServiceInfo.getWorkOrderNbKey()!=null)
					res.put(networkServiceInfo.getWorkOrderNbKey(), networkServiceInfo);
			}
		}
		return res;
	}
	
}