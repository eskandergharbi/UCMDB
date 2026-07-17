package com.nettom.ace.ucmdb.domain.model.view.networkservice;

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

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.dto.LightCustomer;
import com.nettom.ace.ucmdb.domain.dto.LightNetworkServiceInfo;
import com.nettom.ace.ucmdb.domain.dto.LightNetworkServiceTrafficPlan;
import com.nettom.ace.ucmdb.domain.dto.LightNode;
import com.nettom.ace.ucmdb.domain.dto.LightNodeInterface;
import com.nettom.ace.ucmdb.domain.dto.LightServiceAccount;
import com.nettom.ace.ucmdb.domain.dto.LightShelf;
import com.nettom.ace.ucmdb.domain.dto.LightSlot;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.CircuitTransMode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.CircuitType;
import com.nettom.ace.ucmdb.domain.model.catalog.preferences.ServiceBandwidth;
import com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.networkservice.NetworkServiceInfo;
import com.nettom.ace.ucmdb.domain.model.networkservice.NetworkServiceRequest;
import com.nettom.ace.ucmdb.domain.model.networkservice.NetworkServiceTrafficPlan;
import com.nettom.ace.ucmdb.domain.model.networkservice.enums.NetworkServiceTechnology;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;

@Entity(name = "UCMDB_NETWORK_SERVICE_PROVISIONNING_VW")
public class InvNetworkServiceProvisionning extends Followed {

	private static final long serialVersionUID = -2428940895712458669L;
	public final static String CANCELED_NET_STATUS="Canceled";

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

	private String refNo;
	private LocalDateTime requestDate;
	private String letterRegNb;
	private String subject;
	private String requester;
	private PossibleNodeType aEndNeType;
	private String aEndVendorMdfPortDesc;
	private String aEndMainMdfPortDesc;
	private String aEndVendorMdfPort;
	private String aEndMdfPort;
	private String aEndAggKlm;
	private String aEndAggPortCustomDesc;
	private String aEndAggPortKey;
	private String aEndUserSideDesc;
	private String aEndPortCustomDesc;
	private String aEndKlm;
	private String aEndTribNoKey;
	private String aEndPortKey;
	private String aEndNeName;
	private String aEndNeId;
	private String zEndNeId;
	private String zEndNeName;
	private String zEndPortKey;
	private String zEndTribNoKey;
	private String zEndKlm;
	private String zEndPortCustomDesc;
	private String zEndUserSideDesc;
	private String zEndAggPortKey;
	private String zEndAggPortCustomDesc;
	private String zEndAggKlm;
	private String zEndMdfPort;
	private String zEndVendorMdfPort;
	private String zEndMainMdfPortDesc;
	private String zEndVendorMdfPortDesc;
	private PossibleNodeType zEndNeType;
	private String parentServiceName;
	private Integer zEndShelfIndex;
	private Integer zEndSlotIndex;
	private Integer aEndShelfIndex;
	private Integer aEndSlotIndex;
	private String aEndOchPhotonicW;
	private String aEndOchPhotonicP;
	private String aEndOperatorOdfPort;
	private String requestVia;
	private String networkVendor;
	private String nstpId;
	private  CircuitTransMode nstpTransmissionMode;
	private String zEndPortcaption;
	private String aEndPortCaption;
	private NeInterfaceType aEndPortKind;
	private Integer aEndPortIndex;
	private NodeInterfaceType aEndPortInterfaceType;
	private String aEndTribNoCaption;
	private NeInterfaceType aEndTribNoKind;
	private NodeInterfaceType aEndTribNoInterfaceType;
	private Integer aEndTribNoIndex;
	private String aEndAggPortCaption;
	private NeInterfaceType aEndAggPortKind;
	private Integer aEndAggPortIndex;
	private String aEndVendorOdfPort;
	private String zEndAggPortCaption;
	private String zEndOchPhotonicP;
	private String zEndOchPhotonicW;
	private String zEndOperatorOdfPort;
	private String zEndOperatorOdfDesc;
	private String zEndVendorOdfPort;
	private String endVendorOdfDesc;
	private Integer endAggPortIndex;
	private NeInterfaceType zEndPortKind;
	private NeInterfaceType zEndAggPortKind;
	private NodeInterfaceType zEndPortInterfaceType;
	private Integer zEndPortIndex;
	private String zEndTribNoCaption;
	private NeInterfaceType zEndTribNoKind;
	private NodeInterfaceType zEndTribNoInterfaceType;
	private Integer zEndTribNoIndex;
	private String aEndOperatorOdfPortDesc;
	private String aEndVendorOdfPortDesc;  
	private String nsrNetstatusName;        
	private String zEndPortCaption;
	
	public InvNetworkServiceProvisionning() {

	}

	public InvNetworkServiceProvisionning(NetworkServiceInfo networkServiceInfo, NetworkServiceRequest networkServiceRequest,NetworkServiceTrafficPlan networkServiceTrafficPlan) {
		super();
		 
	}
	public InvNetworkServiceProvisionning(String id, String serviceName, String serviceTypeId, String serviceTypeName) {
		this.id = id;
		this.serviceName = serviceName;
		this.serviceTypeId = serviceTypeId;
		this.serviceTypeName = serviceTypeName;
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
	@Column(name = "NSR_TECHNOLOGY")
	@PropertyUI(displayName = "Technology", order = 1)
	public NetworkServiceTechnology getTechnology() {
		return technology;
	}

	public void setTechnology(NetworkServiceTechnology technology) {
		this.technology = technology;
	}

	@Column(name = "SERVICE_TYPE_ID")
	public String getServiceTypeId() {
		return serviceTypeId;
	}

	public void setServiceTypeId(String serviceTypeId) {
		this.serviceTypeId = serviceTypeId;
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

	@Column(name = "CUST_ID")
	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	@Column(name = "SERVICE_BANDWIDTH_ID")
	public String getBandwidthId() {
		return bandwidthId;
	}

	public void setBandwidthId(String bandwidthId) {
		this.bandwidthId = bandwidthId;
	}

	@Column(name = "NSI_SITE_ID")
	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}

	@Column(name = "VERSION_ID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "NSR_ID")
	public String getServiceRequest() {
		return serviceRequest;
	}

	public void setServiceRequest(String serviceRequest) {
		this.serviceRequest = serviceRequest;
	}

	@Column(name = "NSR_WORK_ORDER_NUMBER")
	@PropertyUI(displayName = "WONO", order = 0)
	public Long getWorkOrderNb() {
		return workOrderNb;
	}

	
	@Transient
	public Double getWorkOrderNbD() {
		if(getWorkOrderNb()==null) return null;
		return getWorkOrderNb().doubleValue();
	}
	
	@Transient
	public void setWorkOrderNbD(Double workOrderNb) {
		if(workOrderNb != null)
		setWorkOrderNb(workOrderNb.longValue());
	}
	@Transient
	public String getWorkOrderNbKey() {
		if (technology != null && workOrderNb != null)
			return workOrderNb + technology.toString();
		return null;
	}

	public void setWorkOrderNb(Long workOrderNb) {
		this.workOrderNb = workOrderNb;
	}

	@Column(name = "IS_DELETED")
	public Boolean getIsDeleted() {
		if (isDeleted == null)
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

	@PropertyUI(displayName = "Request Form", order = 2)
	@Column(name = "NSR_REQUESTER")
	public String getRequester() {
		return requester;
	}

	public void setRequester(String requester) {
		this.requester = requester;
	}

	@PropertyUI(displayName = "Ref No", order = 3)
	@Column(name = "NSR_REF_NO")
	public String getRefNo() {
		return refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}

	@Column(name = "NSR_REQUEST_DATE")
	public LocalDateTime getRequestDate() {
		return requestDate;
	}

	public void setRequestDate(LocalDateTime requestDate) {
		this.requestDate = requestDate;
	}
	
	@PropertyUI(displayName = "Letter Reg No", order = 5)
	@Column(name = "NSR_LETTER_REG_NO")
	public String getLetterRegNb() {
		return letterRegNb;
	}

	public void setLetterRegNb(String letterRegNb) {
		this.letterRegNb = letterRegNb;
	}
	
	@PropertyUI(displayName = "Subject", order = 6)
	@Column(name = "NSR_SUBJECT")
	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}
	
	@Column(name = "NSR_NETSTATUS_ID")
	public String getNetStatus() {
		return this.netStatus;
	}

	public void setNetStatus(String netStatus) {
		this.netStatus = netStatus;
	}
	
	@PropertyUI(displayName = "WO Status", order = 7)
	@Column(name = "NSR_NETSTATUS_NAME")
	public String getNsrNetstatusName() {
		return nsrNetstatusName;
	}

	public void setNsrNetstatusName(String nsrNetstatusName) {
		this.nsrNetstatusName = nsrNetstatusName;
	}
	
	@Column(name = "SERVICE_NAME")
	@PropertyUI(displayName = "Service Name", order = 8)
	public String getServiceName() {
		return serviceName;
	}


	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	
	@Column(name = "SERVICE_TYPE_NAME")
	@PropertyUI(displayName = "Service Type", order = 9)
	public String getServiceTypeName() {
		return serviceTypeName;
	}
	
	public void setServiceTypeName(String serviceTypeName) {
		this.serviceTypeName = serviceTypeName;
	}
	
	@Column(name = "PARENT_NSI_SERVICE_NAME")
	@PropertyUI(displayName = "Back-to-Back Connection", order = 10)
	public String getParentServiceName() {
		return parentServiceName;
	}

	public void setParentServiceName(String parentServiceName) {
		this.parentServiceName = parentServiceName;
	}
	
	@PropertyUI(displayName = "Service Account No", order = 11)
	@Column(name = "NSI_ACCOUNT_NUMBER")
	public String getServiceAccountNumber() {
		return serviceAccountNumber;
	}

	public void setServiceAccountNumber(String serviceAccountNumber) {
		this.serviceAccountNumber = serviceAccountNumber;
	}
	
	@Column(name = "EXTENAL_CIRCUIT_ID")
	@PropertyUI(displayName = "External Circuit Id", order = 12)
	public String getExternalCircuitId() {
		return externalCircuitId;
	}

	public void setExternalCircuitId(String externalCircuitId) {
		this.externalCircuitId = externalCircuitId;
	}

	@Column(name = "EXTENAL_BEARER_ID")
	@PropertyUI(displayName = "External Bearer Id", order = 13)
	public String getExternalBearerId() {
		return externalBearerId;
	}

	public void setExternalBearerId(String externalBearerId) {
		this.externalBearerId = externalBearerId;
	}

	@Column(name = "REMARK")
	@PropertyUI(displayName = "Remark", order = 14)
	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}
	
	@Column(name = "CUST_NAME")
	@PropertyUI(displayName = "Customer Name", order = 15)
	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	
	@Column(name = "SERVICE_BANDWIDTH_NAME")
	@PropertyUI(displayName = "Bandwidth", order = 16)
	public String getBandwidthName() {
		return bandwidthName;
	}

	public void setBandwidthName(String bandwidthName) {
		this.bandwidthName = bandwidthName;
	}
	
	@Column(name = "NSI_SITE_NAME")
	@PropertyUI(displayName = "Site Name", order = 17)
	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}
	
	@Column(name = "SITE_COMMENT")
	@PropertyUI(displayName = "Site Comment", order = 18)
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
	@PropertyUI(displayName = "NMS Status", order = 20)
	public String getNmsStatus() {
		return nmsStatus;
	}

	public void setNmsStatus(String nmsStatus) {
		this.nmsStatus = nmsStatus;
	}

	@Column(name = "NMS_REMARK")
	@PropertyUI(displayName = "NMS Remark", order = 21)
	public String getNmsRemark() {
		return nmsRemark;
	}

	public void setNmsRemark(String nmsRemark) {
		this.nmsRemark = nmsRemark;
	}

	@PropertyUI(displayName = "A End NE", order = 22)
	@Column(name = "NSTP_A_END_NE_NAME")
	public String getaEndNeName() {
		return aEndNeName;
	}

	public void setaEndNeName(String aEndNeName) {
		this.aEndNeName = aEndNeName;
	}
	
	@PropertyUI(displayName = "A End Port", order = 23)
	@Column(name = "NSTP_A_END_PORT_KEY")
	public String getaEndPortKey() {
		return aEndPortKey;
	}

	public void setaEndPortKey(String aEndPortKey) {
		this.aEndPortKey = aEndPortKey;
	}
	
	@PropertyUI(displayName = "A End Trib Port", order = 24)
	@Column(name = "NSTP_A_END_TRIB_NO_KEY")
	public String getaEndTribNoKey() {
		return aEndTribNoKey;
	}

	public void setaEndTribNoKey(String aEndTribNoKey) {
		this.aEndTribNoKey = aEndTribNoKey;
	}
	
	@PropertyUI(displayName = "A End KLM", order = 25)
	@Column(name="NSTP_A_END_KLM")
	public String getaEndKlm() {
		return aEndKlm;
	}

	public void setaEndKlm(String aEndKlm) {
		this.aEndKlm = aEndKlm;
	}
	
	@PropertyUI(displayName = "A End Port Description", order = 26)
	@Column(name="NSTP_A_END_PORT_CUSTOM_DESC")
	public String getaEndPortCustomDesc() {
		return aEndPortCustomDesc;
	}

	public void setaEndPortCustomDesc(String aEndPortCustomDesc) {
		this.aEndPortCustomDesc = aEndPortCustomDesc;
	}
	
	@PropertyUI(displayName = "A End USER SIDE Description", order = 27)
	@Column(name = "NSTP_A_END_USER_SIDE_DESC")
	public String getaEndUserSideDesc() {
		return aEndUserSideDesc;
	}

	public void setaEndUserSideDesc(String aEndUserSideDesc) {
		this.aEndUserSideDesc = aEndUserSideDesc;
	}
	
	@PropertyUI(displayName = "A End Aggregation Port", order = 28)
	@Column(name = "NSTP_A_END_AGG_PORT_KEY")
	public String getaEndAggPortKey() {
		return aEndAggPortKey;
	}

	public void setaEndAggPortKey(String aEndAggPortKey) {
		this.aEndAggPortKey = aEndAggPortKey;
	}
	
	@PropertyUI(displayName = "A End Aggregation Port Description", order = 29)
	@Column(name="NSTP_A_END_AGG_PORT_CUSTOM_DESC")
	public String getaEndAggPortCustomDesc() {
		return aEndAggPortCustomDesc;
	}

	public void setaEndAggPortCustomDesc(String aEndAggPortCustomDesc) {
		this.aEndAggPortCustomDesc = aEndAggPortCustomDesc;
	}
	
	@PropertyUI(displayName = "A End Aggregation KLM", order = 30)
	@Column(name="NSTP_A_END_AGG_KLM")
	public String getaEndAggKlm() {
		return aEndAggKlm;
	}

	public void setaEndAggKlm(String aEndAggKlm) {
		this.aEndAggKlm = aEndAggKlm;
	}
	
	@PropertyUI(displayName = "A End Main DDF", order = 31)
	@Column(name="NSTP_A_END_MDF_PORT")
	public String getaEndMdfPort() {
		return aEndMdfPort;
	}

	public void setaEndMdfPort(String aEndMdfPort) {
		this.aEndMdfPort = aEndMdfPort;
	}
	
	@PropertyUI(displayName = "A End Vendor DDF", order = 32)
	@Column(name="NSTP_A_END_VENDOR_MDF")
	public String getaEndVendorMdfPort() {
		return aEndVendorMdfPort;
	}

	public void setaEndVendorMdfPort(String aEndVendorMdfPort) {
		this.aEndVendorMdfPort = aEndVendorMdfPort;
	}
	
	@PropertyUI(displayName = "A End Main DDF Port Description", order = 33)
	@Column(name = "NSTP_A_END_MAIN_MDF_DESC")
	public String getaEndMainMdfPortDesc() {
		return aEndMainMdfPortDesc;
	}

	public void setaEndMainMdfPortDesc(String aEndMainMdfPortDesc) {
		this.aEndMainMdfPortDesc = aEndMainMdfPortDesc;
	}
	
	@PropertyUI(displayName = "A End Vendor DDF Port Description", order = 34)
	@Column(name = "NSTP_A_END_VENDOR_MDF_DESC")
	public String getaEndVendorMdfPortDesc() {
		return aEndVendorMdfPortDesc;
	}

	public void setaEndVendorMdfPortDesc(String aEndVendorMdfPortDesc) {
		this.aEndVendorMdfPortDesc = aEndVendorMdfPortDesc;
	}
	
	@PropertyUI(displayName = "A-NE Type", order = 35)
	@Enumerated(EnumType.STRING)
	@Column(name = "NSTP_A_END_NE_TYPE")
	public PossibleNodeType getaEndNeType() {
		return aEndNeType;
	}

	public void setaEndNeType(PossibleNodeType aEndNeType) {
		this.aEndNeType = aEndNeType;
	}
	
	@PropertyUI(displayName = "Z End NE", order = 42)
	@Column(name = "NSTP_Z_END_NE_NAME")
	public String getzEndNeName() {
		return zEndNeName;
	}

	public void setzEndNeName(String zEndNeName) {
		this.zEndNeName = zEndNeName;
	}
	
	@PropertyUI(displayName = "Z End Port", order = 43)
	@Column(name = "NSTP_Z_END_PORT_KEY")
	public String getzEndPortKey() {
		return zEndPortKey;
	}

	public void setzEndPortKey(String zEndPortKey) {
		this.zEndPortKey = zEndPortKey;
	}
	
	@PropertyUI(displayName = "Z End Trib Port", order = 44)
	@Column(name = "NSTP_Z_END_TRIB_NO_KEY")
	public String getzEndTribNoKey() {
		return zEndTribNoKey;
	}

	public void setzEndTribNoKey(String zEndTribNoKey) {
		this.zEndTribNoKey = zEndTribNoKey;
	}
	
	@PropertyUI(displayName = "Z End KLM", order = 45)
	@Column(name="NSTP_Z_END_KLM")
	public String getzEndKlm() {
		return zEndKlm;
	}

	public void setzEndKlm(String zEndKlm) {
		this.zEndKlm = zEndKlm;
	}
	
	@PropertyUI(displayName = "Z End Port Description", order = 46)
	@Column(name="NSTP_Z_END_PORT_CUSTOM_DESC")
	public String getzEndPortCustomDesc() {
		return zEndPortCustomDesc;
	}

	public void setzEndPortCustomDesc(String zEndPortCustomDesc) {
		this.zEndPortCustomDesc = zEndPortCustomDesc;
	}
	
	@PropertyUI(displayName = "Z End USER SIDE Description", order = 47)
	@Column(name = "NSTP_Z_END_USER_SIDE_DESC")
	public String getzEndUserSideDesc() {
		return zEndUserSideDesc;
	}

	public void setzEndUserSideDesc(String zEndUserSideDesc) {
		this.zEndUserSideDesc = zEndUserSideDesc;
	}
	
	@PropertyUI(displayName = "Z End Aggregation Port", order = 48)
	@Column(name = "NSTP_Z_END_AGG_PORT_KEY")
	public String getzEndAggPortKey() {
		return zEndAggPortKey;
	}

	public void setzEndAggPortKey(String zEndAggPortKey) {
		this.zEndAggPortKey = zEndAggPortKey;
	}
	
	@PropertyUI(displayName = "Z End Aggregation Port Description", order = 49)
	@Column(name="NSTP_Z_END_AGG_PORT_CUSTOM_DESC")
	public String getzEndAggPortCustomDesc() {
		return zEndAggPortCustomDesc;
	}

	public void setzEndAggPortCustomDesc(String zEndAggPortCustomDesc) {
		this.zEndAggPortCustomDesc = zEndAggPortCustomDesc;
	}
	
	@PropertyUI(displayName = "Z End Aggregation KLM", order = 50)
	@Column(name="NSTP_Z_END_AGG_KLM")
	public String getzEndAggKlm() {
		return zEndAggKlm;
	}

	public void setzEndAggKlm(String zEndAggKlm) {
		this.zEndAggKlm = zEndAggKlm;
	}
	
	@PropertyUI(displayName = "Z End Main DDF", order = 51)
	@Column(name="NSTP_Z_END_MDF_PORT")
	public String getzEndMdfPort() {
		return zEndMdfPort;
	}

	public void setzEndMdfPort(String zEndMdfPort) {
		this.zEndMdfPort = zEndMdfPort;
	}

	@PropertyUI(displayName = "Z End Vendor DDF", order = 52)
	@Column(name="NSTP_Z_END_VENDOR_MDF_PORT")
	public String getzEndVendorMdfPort() {
		return zEndVendorMdfPort;
	}

	public void setzEndVendorMdfPort(String zEndVendorMdfPort) {
		this.zEndVendorMdfPort = zEndVendorMdfPort;
	}
	
	@PropertyUI(displayName = "Z End Main DDF Port Description", order = 53)
	@Column(name = "NSTP_Z_END_MAIN_MDF_DESC")
	public String getzEndMainMdfPortDesc() {
		return zEndMainMdfPortDesc;
	}

	public void setzEndMainMdfPortDesc(String zEndMainMdfPortDesc) {
		this.zEndMainMdfPortDesc = zEndMainMdfPortDesc;
	}

	@PropertyUI(displayName = "Z End Vendor DDF Port Description", order = 54)
	@Column(name = "NSTP_Z_END_VENDOR_MDF_DESC")
	public String getzEndVendorMdfPortDesc() {
		return zEndVendorMdfPortDesc;
	}

	public void setzEndVendorMdfPortDesc(String zEndVendorMdfPortDesc) {
		this.zEndVendorMdfPortDesc = zEndVendorMdfPortDesc;
	}
	
	@PropertyUI(displayName = "Z-NE Type", order = 55)
	@Enumerated(EnumType.STRING)
	@Column(name = "NSTP_Z_END_NE_TYPE")
	public PossibleNodeType getzEndNeType() {
		return zEndNeType;
	}

	public void setzEndNeType(PossibleNodeType zEndNeType) {
		this.zEndNeType = zEndNeType;
	}
	
	@Column(name = "NSTP_A_END_NE_ID")
	public String getaEndNeId() {
		return aEndNeId;
	}

	public void setaEndNeId(String aEndNeId) {
		this.aEndNeId = aEndNeId;
	}
	
	@Column(name = "NSTP_Z_END_NE_ID")
	public String getzEndNeId() {
		return zEndNeId;
	}

	public void setzEndNeId(String zEndNeId) {
		this.zEndNeId = zEndNeId;
	}

	@Column(name = "nstp_z_end_shelf_index")
	public Integer getzEndShelfIndex() {
		return zEndShelfIndex;
	}

	public void setzEndShelfIndex(Integer zEndShelfIndex) {
		this.zEndShelfIndex = zEndShelfIndex;
	}

	@Column(name = "nstp_z_end_slot_index")
	public Integer getzEndSlotIndex() {
		return zEndSlotIndex;
	}

	public void setzEndSlotIndex(Integer zEndSlotIndex) {
		this.zEndSlotIndex = zEndSlotIndex;
	}

	@Column(name = "nstp_a_end_shelf_index")
	public Integer getaEndShelfIndex() {
		return aEndShelfIndex;
	}

	public void setaEndShelfIndex(Integer aEndShelfIndex) {
		this.aEndShelfIndex = aEndShelfIndex;
	}

	@Column(name = "nstp_a_end_slot_index")
	public Integer getaEndSlotIndex() {
		return aEndSlotIndex;
	}

	public void setaEndSlotIndex(Integer aEndSlotIndex) {
		this.aEndSlotIndex = aEndSlotIndex;
	}

	
	@Column(name = "A_END_OCH_PHOTONIC_W")
	public String getaEndOchPhotonicW() {
		return aEndOchPhotonicW;
	}

	public void setaEndOchPhotonicW(String aEndOchPhotonicW) {
		this.aEndOchPhotonicW = aEndOchPhotonicW;
	}

	@Column(name = "A_END_OCH_PHOTONIC_P")
	public String getaEndOchPhotonicP() {
		return aEndOchPhotonicP;
	}

	public void setaEndOchPhotonicP(String aEndOchPhotonicP) {
		this.aEndOchPhotonicP = aEndOchPhotonicP;
	}

	@Column(name = "A_END_OPERATOR_ODF_PORT")
	public String getaEndOperatorOdfPort() {
		return aEndOperatorOdfPort;
	}

	public void setaEndOperatorOdfPort(String aEndOperatorOdfPort) {
		this.aEndOperatorOdfPort = aEndOperatorOdfPort;
	}

	@Column(name = "NSR_REQUESTVIA")
	public String getRequestVia() {
		return requestVia;
	}

	public void setRequestVia(String requestVia) {
		this.requestVia = requestVia;
	}

	@Column(name = "NSR_NETWORK_VENDOR")
	public String getNetworkVendor() {
		return networkVendor;
	}

	public void setNetworkVendor(String networkVendor) {
		this.networkVendor = networkVendor;
	}

	@Column(name = "NSTP_ID")
	public String getNstpId() {
		return nstpId;
	}

	public void setNstpId(String nstpId) {
		this.nstpId = nstpId;
	}

	@Column(name = "NSTP_TRANSMISSION_MODE")
	@Enumerated(EnumType.STRING)
	public CircuitTransMode getNstpTransmissionMode() {
		return nstpTransmissionMode;
	}

	public void setNstpTransmissionMode(CircuitTransMode nstpTransmissionMode) {
		this.nstpTransmissionMode = nstpTransmissionMode;
	}

	@Column(name = "NSTP_Z_END_PORT_CAPTION")
	public String getzEndPortcaption() {
		return zEndPortcaption;
	}

	public void setzEndPortcaption(String zEndPortcaption) {
		this.zEndPortcaption = zEndPortcaption;
	}

	
	@Column(name = "NSTP_A_END_PORT_CAPTION")
	public String getaEndPortCaption() {
		return aEndPortCaption;
	}

	public void setaEndPortCaption(String aEndPortCaption) {
		this.aEndPortCaption = aEndPortCaption;
	}
	
	@Enumerated(EnumType.STRING)
	@Column(name = "NSTP_A_END_PORT_KIND")
	public NeInterfaceType getaEndPortKind() {
		return aEndPortKind;
	}

	public void setaEndPortKind(NeInterfaceType aEndPortKind) {
		this.aEndPortKind = aEndPortKind;
	}

	@Column(name = "NSTP_A_END_PORT_INDEX")
	public Integer getaEndPortIndex() {
		return aEndPortIndex;
	}

	public void setaEndPortIndex(Integer aEndPortIndex) {
		this.aEndPortIndex = aEndPortIndex;
	}

	
	@Enumerated(EnumType.STRING)
	@Column(name = "NSTP_A_END_PORT_INTERFACE_TYPE")
	public NodeInterfaceType getaEndPortInterfaceType() {
		return aEndPortInterfaceType;
	}
	public void setaEndPortInterfaceType(NodeInterfaceType aEndPortInterfaceType) {
		this.aEndPortInterfaceType = aEndPortInterfaceType;
	}

	@Column(name = "NSTP_A_END_TRIB_NO_CAPTION")
	public String getaEndTribNoCaption() {
		return aEndTribNoCaption;
	}

	public void setaEndTribNoCaption(String aEndTribNoCaption) {
		this.aEndTribNoCaption = aEndTribNoCaption;
	}
	
	@Enumerated(EnumType.STRING)
	@Column(name = "NSTP_A_END_TRIB_NO_KIND")
	public NeInterfaceType getaEndTribNoKind() {
		return aEndTribNoKind;
	}

	public void setaEndTribNoKind(NeInterfaceType aEndTribNoKind) {
		this.aEndTribNoKind = aEndTribNoKind;
	}

	@Enumerated(EnumType.STRING)
	@Column(name = "NSTP_A_END_TRIB_NO_INTERFACE_TYPE")
	public NodeInterfaceType getaEndTribNoInterfaceType() {
		return aEndTribNoInterfaceType;
	}

	public void setaEndTribNoInterfaceType(NodeInterfaceType aEndTribNoInterfaceType) {
		this.aEndTribNoInterfaceType = aEndTribNoInterfaceType;
	}
	
	@Column(name = "NSTP_A_END_TRIB_NO_INDEX")
	public Integer getaEndTribNoIndex() {
		return aEndTribNoIndex;
	}

	public void setaEndTribNoIndex(Integer aEndTribNoIndex) {
		this.aEndTribNoIndex = aEndTribNoIndex;
	}

	@Column(name = "NSTP_A_END_AGG_PORT_CAPTION")
	public String getaEndAggPortCaption() {
		return aEndAggPortCaption;
	}

	public void setaEndAggPortCaption(String aEndAggPortCaption) {
		this.aEndAggPortCaption = aEndAggPortCaption;
	}
	
	@Enumerated(EnumType.STRING)
	@Column(name = "NSTP_A_END_AGG_PORT_KIND")
	public NeInterfaceType getaEndAggPortKind() {
		return aEndAggPortKind;
	}

	public void setaEndAggPortKind(NeInterfaceType aEndAggPortKind) {
		this.aEndAggPortKind = aEndAggPortKind;
	}

	@Column(name = "NSTP_A_END_AGG_PORT_INDEX")
	public Integer getaEndAggPortIndex() {
		return aEndAggPortIndex;
	}

	public void setaEndAggPortIndex(Integer aEndAggPortIndex) {
		this.aEndAggPortIndex = aEndAggPortIndex;
	}

	@Column(name = "NSTP_Z_END_AGG_PORT_KIND")
	@Enumerated(EnumType.STRING)
	public NeInterfaceType getzEndAggPortKind() {
		return zEndAggPortKind;
	}

	public void setzEndAggPortKind(NeInterfaceType zEndAggPortKind) {
		this.zEndAggPortKind = zEndAggPortKind;
	}

	

	@Column(name = "NSTP_A_END_VENDOR_ODF_PORT")
	public String getaEndVendorOdfPort() {
		return aEndVendorOdfPort;
	}

	public void setaEndVendorOdfPort(String aEndVendorOdfPort) {
		this.aEndVendorOdfPort = aEndVendorOdfPort;
	}


	@Column(name = "NSTP_Z_END_AGG_PORT_CAPTION")
	public String getzEndAggPortCaption() {
		return zEndAggPortCaption;
	}

	public void setzEndAggPortCaption(String zEndAggPortCaption) {
		this.zEndAggPortCaption = zEndAggPortCaption;
	}

	@Column(name = "NSTP_Z_END_OCH_PHOTONIC_P")
	public String getzEndOchPhotonicP() {
		return zEndOchPhotonicP;
	}

	public void setzEndOchPhotonicP(String zEndOchPhotonicP) {
		this.zEndOchPhotonicP = zEndOchPhotonicP;
	}

	@Column(name = "NSTP_Z_END_OCH_PHOTONIC_W")
	public String getzEndOchPhotonicW() {
		return zEndOchPhotonicW;
	}

	public void setzEndOchPhotonicW(String zEndOchPhotonicW) {
		this.zEndOchPhotonicW = zEndOchPhotonicW;
	}

	@Column(name = "NSTP_Z_END_OPERATOR_ODF_PORT")
	public String getzEndOperatorOdfPort() {
		return zEndOperatorOdfPort;
	}

	public void setzEndOperatorOdfPort(String zEndOperatorOdfPort) {
		this.zEndOperatorOdfPort = zEndOperatorOdfPort;
	}

	@Column(name = "NSTP_Z_END_OPERATOR_ODF_DESC")
	public String getzEndOperatorOdfDesc() {
		return zEndOperatorOdfDesc;
	}

	public void setzEndOperatorOdfDesc(String zEndOperatorOdfDesc) {
		this.zEndOperatorOdfDesc = zEndOperatorOdfDesc;
	}

	@Column(name = "NSTP_Z_END_VENDOR_ODF_PORT")
	public String getzEndVendorOdfPort() {
		return zEndVendorOdfPort;
	}

	public void setzEndVendorOdfPort(String zEndVendorOdfPort) {
		this.zEndVendorOdfPort = zEndVendorOdfPort;
	}
	
	@Column(name = "NSTP_Z_END_VENDOR_ODF_DESC")
	public String getEndVendorOdfDesc() {
		return endVendorOdfDesc;
	}

	public void setEndVendorOdfDesc(String endVendorOdfDesc) {
		this.endVendorOdfDesc = endVendorOdfDesc;
	}

	
	@Column(name = "NSTP_Z_END_AGG_PORT_INDEX")
	public Integer getEndAggPortIndex() {
		return endAggPortIndex;
	}

	public void setEndAggPortIndex(Integer endAggPortIndex) {
		this.endAggPortIndex = endAggPortIndex;
	}
	@Enumerated(EnumType.STRING)
	@Column(name = "NSTP_Z_END_PORT_KIND")
	public NeInterfaceType getzEndPortKind() {
		return zEndPortKind;
	}

	public void setzEndPortKind(NeInterfaceType zEndPortKind) {
		this.zEndPortKind = zEndPortKind;
	}

	@Enumerated(EnumType.STRING)
	@Column(name="NSTP_Z_END_PORT_INTERFACE_TYPE")
	public NodeInterfaceType getzEndPortInterfaceType() {
		return zEndPortInterfaceType;
	}

	public void setzEndPortInterfaceType(NodeInterfaceType zEndPortInterfaceType) {
		this.zEndPortInterfaceType = zEndPortInterfaceType;
	}

	@Column(name="NSTP_Z_END_PORT_INDEX")
	public Integer getzEndPortIndex() {
		return zEndPortIndex;
	}

	public void setzEndPortIndex(Integer zEndPortIndex) {
		this.zEndPortIndex = zEndPortIndex;
	}

	@Column(name = "NSTP_Z_END_TRIB_NO_CAPTION")
	public String getzEndTribNoCaption() {
		return zEndTribNoCaption;
	}

	public void setzEndTribNoCaption(String zEndTribNoCaption) {
		this.zEndTribNoCaption = zEndTribNoCaption;
	}

	@Column(name = "NSTP_Z_END_TRIB_NO_KIND")
	@Enumerated(EnumType.STRING)
	public NeInterfaceType getzEndTribNoKind() {
		return zEndTribNoKind;
	}

	public void setzEndTribNoKind(NeInterfaceType zEndTribNoKind) {
		this.zEndTribNoKind = zEndTribNoKind;
	}

	@Enumerated(EnumType.STRING)
	@Column(name="NSTP_Z_END_TRIB_NO_INTERFACE_TYPE")
	public NodeInterfaceType getzEndTribNoInterfaceType() {
		return zEndTribNoInterfaceType;
	}

	public void setzEndTribNoInterfaceType(NodeInterfaceType zEndTribNoInterfaceType) {
		this.zEndTribNoInterfaceType = zEndTribNoInterfaceType;
	}

	@Column(name="NSTP_Z_END_TRIB_NO_INDEX")
	public Integer getzEndTribNoIndex() {
		return zEndTribNoIndex;
	}

	public void setzEndTribNoIndex(Integer zEndTribNoIndex) {
		this.zEndTribNoIndex = zEndTribNoIndex;
	}

	@Column(name="NSTP_A_END_OPERATOR_ODF_DESC")
	public String getaEndOperatorOdfPortDesc() {
		return aEndOperatorOdfPortDesc;
	}

	public void setaEndOperatorOdfPortDesc(String aEndOperatorOdfPortDesc) {
		this.aEndOperatorOdfPortDesc = aEndOperatorOdfPortDesc;
	}
	
	@Column(name="NSTP_A_END_VENDOR_ODF_DESC")
	public String getaEndVendorOdfPortDesc() {
		return aEndVendorOdfPortDesc;
	}

	public void setaEndVendorOdfPortDesc(String aEndVendorOdfPortDesc) {
		this.aEndVendorOdfPortDesc = aEndVendorOdfPortDesc;
	}
	@Transient
	public LightNodeInterface getInvZEndNode() {
		if(getzEndAggPortKey() == null) return null;
		LightNodeInterface  lightNodeInterface = new  LightNodeInterface();
		lightNodeInterface.setNodeId(getzEndAggPortKey());
		lightNodeInterface.setPortCaption(getzEndAggPortCaption());
		return lightNodeInterface;
	}
	@Transient
	public void setInvZEndNode(LightNodeInterface lightNodeInterface) {
		if(lightNodeInterface!=null) {
			setzEndAggPortKey(lightNodeInterface.getNodeId());
			setzEndAggPortCaption(lightNodeInterface.getPortCaption());
		}
	}
	@Transient
	public LightNodeInterface getInvAEndNode() {
		if(getaEndAggPortKey() == null) return null;
		LightNodeInterface  lightNodeInterface = new  LightNodeInterface();
		lightNodeInterface.setNodeId(getaEndAggPortKey());
		lightNodeInterface.setPortCaption(getaEndAggPortCaption());
		return lightNodeInterface;
	}
	@Transient
	public void setInvAEndNode(LightNodeInterface lightNodeInterface) {
		if(lightNodeInterface != null) {
			setaEndAggPortKey(lightNodeInterface.getNodeId());
			setaEndAggPortCaption(lightNodeInterface.getPortCaption());
		}
	}
	
	@Transient
	public LightNodeInterface getInvAIPEndNode() {
		if(getaEndPortKey() == null) return null;
		LightNodeInterface  lightNodeInterface = new  LightNodeInterface();
		lightNodeInterface.setNodeId(getaEndPortKey());
		lightNodeInterface.setPortCaption(getaEndPortCaption());
		return lightNodeInterface;
	}
	@Transient
	public void setInvAIPEndNode(LightNodeInterface lightNodeInterface) {
		
		if(lightNodeInterface != null) {
			setaEndPortKey(lightNodeInterface.getNodeId());
			setaEndPortCaption(lightNodeInterface.getPortCaption());
		}
		
	}
	
	@Transient
	public LightNodeInterface getInvZIPEndNode() {
		if(getzEndPortKey() == null) return null;
		LightNodeInterface  lightNodeInterface = new  LightNodeInterface();
		lightNodeInterface.setNodeId(getzEndPortKey());
		lightNodeInterface.setPortCaption(getzEndPortcaption());
		return lightNodeInterface;
	}
	@Transient
	public void setInvZIPEndNode(LightNodeInterface lightNodeInterface) {
		if(lightNodeInterface!=null) {
			setzEndPortKey(lightNodeInterface.getNodeId());
			setzEndPortcaption(lightNodeInterface.getPortCaption());
		}
	}
	
	@Transient
	public LightNodeInterface getInvAEndKlm() {
		LightNodeInterface lightNodeInterface = new  LightNodeInterface();
		lightNodeInterface.setNodeId(getaEndKlm());
		lightNodeInterface.setPortCaption(getaEndAggPortCaption());
		
		return lightNodeInterface;
		
	}
	@Transient
	public void setInvAEndKlm(LightNodeInterface lightNodeInterface) {
		if(lightNodeInterface != null) {
			setaEndKlm(lightNodeInterface.getNodeId());
			setaEndAggPortCaption(lightNodeInterface.getPortCaption());
		}
	}
	
	@Transient
	public LightNodeInterface getInvZEndKlm() {
		LightNodeInterface lightNodeInterface = new  LightNodeInterface();
		lightNodeInterface.setNodeId(getzEndKlm());
		lightNodeInterface.setPortCaption(getzEndAggPortCaption());
		
		return lightNodeInterface;
		
	}
	@Transient
	public void setInvZEndKlm(LightNodeInterface lightNodeInterface) {
		if(lightNodeInterface != null) {
			setzEndKlm(lightNodeInterface.getNodeId());
			setzEndAggPortCaption(lightNodeInterface.getPortCaption());
		}
	}
	
	@Transient
	public LightShelf getInvAEndShelfIndex() {
		if(getaEndShelfIndex() == null) return null;
		LightShelf lightShelf = new LightShelf();
		lightShelf.setShelfIndex(getaEndShelfIndex());
		return lightShelf;
	}
	
	
	@Transient
	public void setInvAEndShelfIndex(LightShelf lightShelf) {
		if(lightShelf != null) {
			setaEndShelfIndex(lightShelf.getShelfIndex());
		}
	}
	
	@Transient
	public LightShelf getInvZEndShelfIndex() {
		if(getzEndShelfIndex() == null) return null;
		LightShelf lightShelf = new LightShelf();
		lightShelf.setShelfIndex(getzEndShelfIndex());
		return lightShelf;
	}
	
	
	@Transient
	public void setInvZEndShelfIndex(LightShelf lightShelf) {
		if(lightShelf != null) {
			setzEndShelfIndex(lightShelf.getShelfIndex());
		}
	}
	
	@Transient
	public LightSlot getInvAEndSlotIndex() {
		if(getaEndSlotIndex() == null) return null;
		LightSlot lightSlot = new LightSlot();
		lightSlot.setSlotIndex(getaEndSlotIndex());
		return lightSlot;
	}
	
	
	@Transient
	public void setInvAEndSlotIndex(LightSlot lightSlot) {
		if(lightSlot != null) {
			setaEndSlotIndex(lightSlot.getSlotIndex());
		}
	}
	
	
	@Transient
	public LightSlot getInvZEndSlotIndex() {
		if(getzEndSlotIndex() == null) return null;
		LightSlot lightSlot = new LightSlot();
		lightSlot.setSlotIndex(getzEndSlotIndex());
		return lightSlot;
	}
	
	
	@Transient
	public void setInvZEndSlotIndex(LightSlot lightSlot) {
		if(lightSlot != null) {
			setzEndSlotIndex(lightSlot.getSlotIndex());
		}
	}
	
	@Transient
	public static Map<String, NetworkServiceInfo> getNetworkServicesById(List<NetworkServiceInfo> networkServiceInfos) {
		Map<String, NetworkServiceInfo> res = new HashMap<>();
		if (networkServiceInfos != null && !networkServiceInfos.isEmpty()) {
			for (NetworkServiceInfo networkServiceInfo : networkServiceInfos) {
				if (networkServiceInfo.getId() != null)
					res.put(networkServiceInfo.getId(), networkServiceInfo);
			}
		}
		return res;
	}

	@Transient
	public static Map<String, NetworkServiceInfo> getNetworkServicesByUpperName(
			List<NetworkServiceInfo> networkServiceInfos) {
		Map<String, NetworkServiceInfo> res = new HashMap<>();
		if (networkServiceInfos != null && !networkServiceInfos.isEmpty()) {
			for (NetworkServiceInfo networkServiceInfo : networkServiceInfos) {
				if (networkServiceInfo.getServiceName() != null)
					res.put(networkServiceInfo.getServiceName().toUpperCase(), networkServiceInfo);
			}
		}
		return res;
	}

	@Transient
	public static Map<String, NetworkServiceInfo> getNetworkServicessByWoNbKey(
			List<NetworkServiceInfo> networkServiceInfos) {
		Map<String, NetworkServiceInfo> res = new HashMap<>();
		if (networkServiceInfos != null && !networkServiceInfos.isEmpty()) {
			for (NetworkServiceInfo networkServiceInfo : networkServiceInfos) {
				if (networkServiceInfo.getWorkOrderNbKey() != null)
					res.put(networkServiceInfo.getWorkOrderNbKey(), networkServiceInfo);
			}
		}
		return res;
	}

	@Transient
	public NetStatus getWOStatus() {
		 
		NetStatus netStatus = new NetStatus();
		netStatus.setId(getNetStatus());
		netStatus.setName(getNsrNetstatusName());
		return netStatus;
	}

	public void setWOStatus(NetStatus netStatus) {
		if (netStatus != null) {
			setNetStatus(netStatus.getId());
			setNsrNetstatusName(netStatus.getName());
		}
	}
	
	@Transient
	public CircuitType getCircuitType() {
		CircuitType circuitType = new CircuitType();
		circuitType.setId(getServiceTypeId());
		circuitType.setName(getServiceTypeName());
		return circuitType;
	}

	public void setCircuitType(CircuitType circuitType) {
		if (circuitType != null) {
			setServiceTypeId(circuitType.getId());
			setServiceTypeName(circuitType.getName());
		}
	}
	
	
	@Transient
	public LightNode getAEndNetworkElement() {
		if(getaEndNeName()==null) return null;
		LightNode invNetworkElement = new LightNode();
		invNetworkElement.setId(getaEndNeId());
		invNetworkElement.setName(getaEndNeName());
		invNetworkElement.setNodeType(getaEndNeType());
		return invNetworkElement;
	}

	public void setAEndNetworkElement(LightNode invNetworkElement) {
		if (invNetworkElement != null) {
			setaEndNeId(invNetworkElement.getId());
			setaEndNeName(invNetworkElement.getName());
			setaEndNeType(invNetworkElement.getNodeType());
		}
	}
	
	@Transient
	public LightNetworkServiceTrafficPlan getAEndVendorMdfPortTrafficPlan() {
		LightNetworkServiceTrafficPlan lightNetworkServiceTrafficPlan = new LightNetworkServiceTrafficPlan();
		lightNetworkServiceTrafficPlan.setaEndVendorMdfPort(getaEndVendorMdfPort());
		return lightNetworkServiceTrafficPlan;
	}
	
	public void setAEndVendorMdfPortTrafficPlan(LightNetworkServiceTrafficPlan lightNetworkServiceTrafficPlan) {
		if(lightNetworkServiceTrafficPlan != null) {
			setaEndVendorMdfPort(lightNetworkServiceTrafficPlan.getaEndVendorMdfPort());
		}
	}
	
	@Transient
	public LightNetworkServiceTrafficPlan getZEndVendorMdfPortTrafficPlan() {
		LightNetworkServiceTrafficPlan lightNetworkServiceTrafficPlan = new LightNetworkServiceTrafficPlan();
		lightNetworkServiceTrafficPlan.setzEndVendorMdfPort(getzEndVendorMdfPort());
		return lightNetworkServiceTrafficPlan;
	}
	
	public void setZEndVendorMdfPortTrafficPlan(LightNetworkServiceTrafficPlan lightNetworkServiceTrafficPlan) {
		if(lightNetworkServiceTrafficPlan != null) {
			setzEndVendorMdfPort(lightNetworkServiceTrafficPlan.getzEndVendorMdfPort());
		}
	}
	
	@Transient
	public LightNetworkServiceTrafficPlan getAEndOperatorOdfPortTrafficPlan() {
		LightNetworkServiceTrafficPlan lightNetworkServiceTrafficPlan = new LightNetworkServiceTrafficPlan();
		lightNetworkServiceTrafficPlan.setaEndMdfPort(getaEndMdfPort());
		return lightNetworkServiceTrafficPlan;
	}
	
	public void setAEndOperatorOdfPortTrafficPlan(LightNetworkServiceTrafficPlan lightNetworkServiceTrafficPlan) {
		if(lightNetworkServiceTrafficPlan != null) {
			setaEndMdfPort(lightNetworkServiceTrafficPlan.getaEndMdfPort());
		}
	}
	
	
	@Transient
	public LightNetworkServiceTrafficPlan getZEndOperatorOdfPortTrafficPlan() {
		LightNetworkServiceTrafficPlan lightNetworkServiceTrafficPlan = new LightNetworkServiceTrafficPlan();
		lightNetworkServiceTrafficPlan.setzEndMdfPort(getzEndMdfPort());
		return lightNetworkServiceTrafficPlan;
	}
	
	public void setZEndOperatorOdfPortTrafficPlan(LightNetworkServiceTrafficPlan lightNetworkServiceTrafficPlan) {
		if(lightNetworkServiceTrafficPlan != null) {
			setzEndMdfPort(lightNetworkServiceTrafficPlan.getzEndMdfPort());
		}
	}
	
	
	@Transient
	public LightNodeInterface getATribPort() {
		LightNodeInterface lightNodeInterface = new LightNodeInterface();
		lightNodeInterface.setNodeId(getaEndTribNoKey());
		lightNodeInterface.setPortCaption(getaEndTribNoCaption());
		
		return lightNodeInterface;
	}
	
	
	public void setATribPort(LightNodeInterface lightNodeInterface) {
		if(lightNodeInterface != null) {
			setaEndTribNoKey(lightNodeInterface.getNodeId());
			setaEndTribNoCaption(lightNodeInterface.getPortCaption());
		}
	}
	
	@Transient
	public LightNodeInterface getZTribPort() {
		LightNodeInterface lightNodeInterface = new LightNodeInterface();
		lightNodeInterface.setNodeId(getzEndTribNoKey());
		lightNodeInterface.setPortCaption(getzEndTribNoCaption());
		
		return lightNodeInterface;
	}
	
	
	public void setZTribPort(LightNodeInterface lightNodeInterface) {
		if(lightNodeInterface != null) {
			setzEndTribNoKey(lightNodeInterface.getNodeId());
			setzEndTribNoCaption(lightNodeInterface.getPortCaption());
		}
	}
	
	@Transient
	public LightNode getZEndNetworkElement() {
		if(getaEndNeName()==null) return null;
		LightNode invNetworkElement = new LightNode();
		invNetworkElement.setId(getzEndNeId());
		invNetworkElement.setName(getzEndNeName());
		invNetworkElement.setNodeType(getzEndNeType());
		return invNetworkElement;
	}

	public void setZEndNetworkElement(LightNode invNetworkElement) {
		if (invNetworkElement != null) {
			setzEndNeId(invNetworkElement.getId());
			setzEndNeName(invNetworkElement.getName());
			setzEndNeType(invNetworkElement.getNodeType());
		}
	}
	
	@Transient
	public LightNetworkServiceInfo getLightNetworkServiceInfo() {
		if(getParentServiceName()==null) return null;
		LightNetworkServiceInfo lightNetworkServiceInfo = new LightNetworkServiceInfo();
		lightNetworkServiceInfo.setId(getBackConnection());
		lightNetworkServiceInfo.setServiceName(getParentServiceName());
		return lightNetworkServiceInfo;
	}

	public void setLightNetworkServiceInfo(LightNetworkServiceInfo lightNetworkServiceInfo) {
		if (lightNetworkServiceInfo != null) {
			setBackConnection(lightNetworkServiceInfo.getId());
			setParentServiceName(lightNetworkServiceInfo.getServiceName());
		}
	}
	
	@Transient
	public ServiceBandwidth getServiceBandwidth() {
		if(getBandwidthName()==null) return null;
		ServiceBandwidth serviceBandwidth = new ServiceBandwidth();
		serviceBandwidth.setId(getBandwidthId());
		serviceBandwidth.setBwName(getBandwidthName());
		return serviceBandwidth;
	}

	public void setServiceBandwidth(ServiceBandwidth serviceBandwidth) {
		if (serviceBandwidth != null) {
			setBandwidthId(serviceBandwidth.getId());
			setBandwidthName(serviceBandwidth.getBwName());
		}
	}
	
	@Transient
	public LightCustomer getCustomers() {
		LightCustomer customer = new LightCustomer();
		customer.setId(getCustomer());
		customer.setCustomerName(getCustomerName());
		return customer;
	}

	public void setCustomers(LightCustomer customer) {
		if (customer != null) {
			setCustomer(customer.getId());
			setCustomerName(customer.getCustomerName());
		}
	}
	
	@Transient
	public LightServiceAccount getLightServiceAccount() {
		if(getServiceAccount()==null) return null;
		LightServiceAccount lightServiceAccount = new LightServiceAccount();
		lightServiceAccount.setId(getServiceAccount());
		lightServiceAccount.setAccountNumber(getServiceAccountNumber());
		return lightServiceAccount;
	}

	public void setLightServiceAccount(LightServiceAccount lightServiceAccount) {
		if (lightServiceAccount != null) {
			setServiceAccount(lightServiceAccount.getId());
			setServiceAccountNumber(lightServiceAccount.getAccountNumber());
		}
	}
	
	@Transient
	public Site getSite() {
		if(getSiteId()==null) return null;
		Site site = new Site();
		site.setId(getSiteId());
		site.setName(getSiteName());
		return site;
	}

	public void setSite(Site site) {
		if (site != null) {
			setSiteId(site.getId());
			setSiteName(site.getName());
		}
	}
	
	@Transient
	public NetworkServiceInfo getNetworkServiceInfo(){
 		NetworkServiceInfo networkServiceInfo = new NetworkServiceInfo();
		networkServiceInfo.setId(getId());
		networkServiceInfo.setServiceName(getServiceName());
		networkServiceInfo.setIsDeleted(getIsDeleted());
		networkServiceInfo.setDeletionDate(getDeletionDate());
		networkServiceInfo.setDeletedBy(getDeletedBy());
		networkServiceInfo.setTechnology(getTechnology());
		networkServiceInfo.setWorkOrderNb(getWorkOrderNb());
		networkServiceInfo.setTechnology(getTechnology());
		networkServiceInfo.setServiceTypeId(getServiceTypeId());
		networkServiceInfo.setServiceTypeName(getServiceTypeName());
		networkServiceInfo.setBackConnection(getBackConnection());
		networkServiceInfo.setServiceAccount(getServiceAccount());
		networkServiceInfo.setServiceAccountNumber(getServiceAccountNumber());
		networkServiceInfo.setCustomer(getCustomer());
		networkServiceInfo.setCustomerName(getCustomerName());
		networkServiceInfo.setExternalCircuitId(getExternalCircuitId());
		networkServiceInfo.setExternalBearerId(getExternalBearerId());
		networkServiceInfo.setRemark(getRemark());
		networkServiceInfo.setBandwidthId(getBandwidthId());
		networkServiceInfo.setBandwidthName(getBandwidthName());
		networkServiceInfo.setSiteId(getSiteId());
		networkServiceInfo.setSiteName(getSiteName());
		networkServiceInfo.setVersionId(getVersionId());
		networkServiceInfo.setServiceRequest(getServiceRequest());
		networkServiceInfo.setSiteComment(getSiteComment());
		networkServiceInfo.setWoCreationDate(getWoCreationDate());
		networkServiceInfo.setNmsStatus(getNmsStatus());
		networkServiceInfo.setNmsRemark(getNmsRemark());
		networkServiceInfo.setRestoredBy(getRestoredBy());
		networkServiceInfo.setRestoreDate(getRestoreDate());
		networkServiceInfo.setVersionId(getVersionId());
		
		return networkServiceInfo;
	}
	
	@Transient
	public NetworkServiceRequest getNetworkServiceRequest() {
 		NetworkServiceRequest networkServiceRequest = new NetworkServiceRequest();
		networkServiceRequest.setId(getServiceRequest());
		networkServiceRequest.setWorkOrderNb(getWorkOrderNb());
		networkServiceRequest.setSubject(getSubject());
		networkServiceRequest.setRequestDate(getRequestDate());
		networkServiceRequest.setNetStatus(getNetStatus());
		networkServiceRequest.setSubject(getSubject());
		networkServiceRequest.setRefNb(getRefNo());
		networkServiceRequest.setRequester(getRequester());
		networkServiceRequest.setLetterRegNb(getLetterRegNb());
		networkServiceRequest.setRequestVia(getRequestVia());
		networkServiceRequest.setNetworkVendor(getNetworkVendor());
		networkServiceRequest.setIsDeleted(getIsDeleted());
		networkServiceRequest.setDeletionDate(getDeletionDate());
		networkServiceRequest.setDeletedBy(getDeletedBy());
		networkServiceRequest.setTechnology(getTechnology());
		networkServiceRequest.setRequester(getRequester());
		networkServiceRequest.setVersionId(getVersionId());
		networkServiceRequest.setRestoreDate(getRestoreDate());
		networkServiceRequest.setRestoredBy(getRestoredBy());
		networkServiceRequest.setRequestVia(requester);
		networkServiceRequest.setVersionId(getVersionId());
		return networkServiceRequest;
	}
	
	@Transient
	public NetworkServiceTrafficPlan getNetworkServiceTrafficPlan() {
		
		NetworkServiceTrafficPlan networkServiceTrafficPlan = new NetworkServiceTrafficPlan();
		networkServiceTrafficPlan.setId(getNstpId());
		networkServiceTrafficPlan.setNetworkServiceInfo(getId());
		networkServiceTrafficPlan.setNetworkServiceTechnology(getTechnology());
		networkServiceTrafficPlan.setWorkOrderNumber(getWorkOrderNb());
		networkServiceTrafficPlan.setTransmissionMode(getNstpTransmissionMode());
		networkServiceTrafficPlan.setIsDeleted(getIsDeleted());
		networkServiceTrafficPlan.setVersionId(getVersionId());
		networkServiceTrafficPlan.setaEndNeId(getaEndNeId());
		networkServiceTrafficPlan.setaEndNeType(getaEndNeType());
		networkServiceTrafficPlan.setaEndNeName(getaEndNeName());
		
		networkServiceTrafficPlan.setaEndPortKey(getaEndPortKey());
		networkServiceTrafficPlan.setaEndPortCaption(getaEndPortCaption());
		networkServiceTrafficPlan.setaEndPortKind(getaEndPortKind());
		networkServiceTrafficPlan.setaEndPortIndex(getaEndPortIndex());		
		networkServiceTrafficPlan.setaEndPortInterfaceType(getaEndPortInterfaceType());
		networkServiceTrafficPlan.setaEndTribNoKey(getaEndTribNoKey());
		networkServiceTrafficPlan.setaEndTribNoCaption(getaEndTribNoCaption());
		networkServiceTrafficPlan.setaEndTribNoKind(getaEndTribNoKind());
		networkServiceTrafficPlan.setaEndTribNoInterfaceType(getaEndTribNoInterfaceType());
		networkServiceTrafficPlan.setaEndTribNoIndex(getaEndTribNoIndex());
		
		networkServiceTrafficPlan.setaEndKlm(aEndKlm);
		networkServiceTrafficPlan.setaEndPortCustomDesc(aEndPortCustomDesc);
		networkServiceTrafficPlan.setaEndUserSideDesc(aEndUserSideDesc);
		networkServiceTrafficPlan.setaEndAggPortKey(getaEndAggPortKey());
		networkServiceTrafficPlan.setaEndAggPortCaption(getaEndAggPortCaption());
		networkServiceTrafficPlan.setaEndAggPortKind(getaEndAggPortKind());
		networkServiceTrafficPlan.setaEndAggPortIndex(getaEndAggPortIndex());
		networkServiceTrafficPlan.setaEndAggKlm(aEndAggKlm);
		networkServiceTrafficPlan.setaEndAggPortCustomDesc(aEndAggPortCustomDesc);	
		networkServiceTrafficPlan.setaEndMdfPort(getaEndMdfPort());
		networkServiceTrafficPlan.setaEndMainMdfPortDesc(aEndMainMdfPortDesc);
		networkServiceTrafficPlan.setaEndVendorMdfPort(aEndVendorMdfPort);
		networkServiceTrafficPlan.setaEndVendorMdfPortDesc(aEndVendorMdfPortDesc);	
		networkServiceTrafficPlan.setaEndOchPhotonicP(aEndOchPhotonicP);
		networkServiceTrafficPlan.setaEndOchPhotonicW(aEndOchPhotonicW);
		networkServiceTrafficPlan.setaEndOperatorOdfPort(aEndOperatorOdfPort);
		networkServiceTrafficPlan.setaEndOperatorOdfPortDesc(aEndOperatorOdfPortDesc);
		networkServiceTrafficPlan.setaEndVendorOdfPort(aEndVendorOdfPort);
		networkServiceTrafficPlan.setaEndVendorOdfPortDesc(aEndVendorOdfPortDesc);
		networkServiceTrafficPlan.setaEndShelfIndex(getaEndShelfIndex());
		networkServiceTrafficPlan.setaEndSlotIndex(getaEndSlotIndex());
		
		networkServiceTrafficPlan.setzEndNeId(getzEndNeId());
		networkServiceTrafficPlan.setzEndNeType(getzEndNeType());
		networkServiceTrafficPlan.setzEndNeName(getzEndNeName());
		
		networkServiceTrafficPlan.setzEndPortKey(getzEndPortKey());
		networkServiceTrafficPlan.setzEndPortCaption(getzEndPortcaption());
		networkServiceTrafficPlan.setzEndPortKind(getzEndPortKind());
		networkServiceTrafficPlan.setzEndPortInterfaceType(getzEndPortInterfaceType());
		networkServiceTrafficPlan.setzEndPortIndex(getzEndPortIndex());		
		networkServiceTrafficPlan.setzEndTribNoKey(getzEndTribNoKey());
		networkServiceTrafficPlan.setzEndTribNoCaption(getzEndTribNoCaption());
		networkServiceTrafficPlan.setzEndTribNoKind(getzEndTribNoKind());
		networkServiceTrafficPlan.setzEndTribNoInterfaceType(getzEndTribNoInterfaceType());
		networkServiceTrafficPlan.setzEndTribNoIndex(getzEndTribNoIndex());
		
		networkServiceTrafficPlan.setzEndKlm(zEndKlm);
		networkServiceTrafficPlan.setzEndPortCustomDesc(zEndPortCustomDesc);
		networkServiceTrafficPlan.setzEndUserSideDesc(zEndUserSideDesc);
		networkServiceTrafficPlan.setzEndAggPortKey(getzEndAggPortKey());
		networkServiceTrafficPlan.setzEndAggPortCaption(getzEndAggPortCaption());
		networkServiceTrafficPlan.setzEndAggPortKind(getzEndAggPortKind());
		networkServiceTrafficPlan.setzEndAggPortIndex(getEndAggPortIndex());
		networkServiceTrafficPlan.setzEndAggKlm(zEndAggKlm);
		networkServiceTrafficPlan.setzEndAggPortCustomDesc(zEndAggPortCustomDesc);
		networkServiceTrafficPlan.setzEndMdfPort(getzEndMdfPort());
		networkServiceTrafficPlan.setzEndMainMdfPortDesc(zEndMainMdfPortDesc);
		networkServiceTrafficPlan.setzEndVendorMdfPort(zEndVendorMdfPort);
		networkServiceTrafficPlan.setzEndVendorMdfPortDesc(zEndVendorMdfPortDesc);	

		networkServiceTrafficPlan.setzEndOchPhotonicP(getzEndOchPhotonicP());
		networkServiceTrafficPlan.setzEndOchPhotonicW(zEndOchPhotonicW);
		networkServiceTrafficPlan.setzEndOperatorOdfPort(getzEndOperatorOdfPort());
		networkServiceTrafficPlan.setzEndOperatorOdfPort(zEndOperatorOdfPort);
		networkServiceTrafficPlan.setzEndOperatorOdfPortDesc(getzEndOperatorOdfDesc());
		networkServiceTrafficPlan.setzEndVendorOdfPort(zEndVendorOdfPort);
		networkServiceTrafficPlan.setzEndVendorOdfPortDesc(getEndVendorOdfDesc());
		
		networkServiceTrafficPlan.setzEndShelfIndex(zEndShelfIndex);
		networkServiceTrafficPlan.setzEndSlotIndex(zEndSlotIndex);
		networkServiceTrafficPlan.setDeletionDate(getDeletionDate());
		networkServiceTrafficPlan.setDeletedBy(getDeletedBy());
		
		networkServiceTrafficPlan.setVersionId(getVersionId());
		
		return networkServiceTrafficPlan;
		
	}	
	
}