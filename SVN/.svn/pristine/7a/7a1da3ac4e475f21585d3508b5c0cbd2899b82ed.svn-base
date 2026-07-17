package com.nettom.ace.ucmdb.domain.model.ipManagement;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "NGOOSS_IPMANAGEMENT")
public class NgoossIpManagement extends Followed {

	private static final long serialVersionUID = -3301675939157026144L;

	private String ripePrefix;
	private String omanTelPrefix;
	private String subnetsAssignment;
	private String detailSubnet;
	private SubnetStatus subnetStatus;
	private ServiceCategory serviceCategory;
	private String device;
	private IpType ipType;
	private String nodeDetails;
	private BandwidthUnit bandwidthUnit;
	private Integer adslNumber;
	private String siteId;
	private String customerAccountNo;
	private String customerName;
	private Integer bandwidth;
	private String customerEmail;
	private String msanName;
	private String msanManagementIp;
	private String msanPort;
	private Integer serviceVlan;
	private Integer innerVlan;
	private String interfaceType;
	private String remark1;
	private String remark2;
	private LocalDateTime updateDate;
	private String assignedBy;
	private String siteObjectId;

	public NgoossIpManagement() {
		super();
	}

	public NgoossIpManagement(String ripePrefix, String id, String insertBy, LocalDateTime insertdate, String changedby,
			LocalDateTime changedate, SubnetStatus subnetStatus, ServiceCategory serviceCategory, String device,
			IpType ipType, String nodeDetails, Integer adslNumber, String siteId, String siteObjectId,
			String subnetsAssignment, String customerAccountNo, String customerName, Integer bandwidth,
			String omanTelPrefix, String customerEmail, String msanName, String msanManagementIp, String msanPort,
			Integer serviceVlan, Integer innerVlan, String interfaceType, String remark1, String remark2,
			LocalDateTime updateDate, String assignedBy, String detailSubnet) {
		super(id, insertBy, insertdate, changedby, changedate);
		this.ripePrefix = ripePrefix;
		this.omanTelPrefix = omanTelPrefix;
		this.subnetsAssignment = subnetsAssignment;
		this.detailSubnet = detailSubnet;
		this.subnetStatus = subnetStatus;
		this.serviceCategory = serviceCategory;
		this.device = device;
		this.ipType = ipType;
		this.nodeDetails = nodeDetails;
		this.adslNumber = adslNumber;
		this.siteId = siteId;
		this.customerAccountNo = customerAccountNo;
		this.customerName = customerName;
		this.bandwidth = bandwidth;
		this.customerEmail = customerEmail;
		this.msanName = msanName;
		this.msanManagementIp = msanManagementIp;
		this.msanPort = msanPort;
		this.serviceVlan = serviceVlan;
		this.innerVlan = innerVlan;
		this.interfaceType = interfaceType;
		this.remark1 = remark1;
		this.remark2 = remark2;
		this.updateDate = updateDate;
		this.assignedBy = assignedBy;
		this.siteObjectId = siteObjectId;
	}

	@Id
	public String getId() {
		return id;
	}

	@Column(name = "RIPE_PREFIX")
	public String getRipePrefix() {
		return ripePrefix;
	}

	public void setRipePrefix(String ripePrefix) {
		this.ripePrefix = ripePrefix;
	}

	@Column(name = "OMANTEL_PREFIX")
	public String getOmanTelPrefix() {
		return omanTelPrefix;
	}

	public void setOmanTelPrefix(String omanTelPrefix) {
		this.omanTelPrefix = omanTelPrefix;
	}

	@Column(name = "SUBNET_ASSIGNMENT")
	public String getSubnetsAssignment() {
		return subnetsAssignment;
	}

	public void setSubnetsAssignment(String subnetsAssignment) {
		this.subnetsAssignment = subnetsAssignment;
	}

	@Column(name = "SUBNET_DETAIL")
	public String getDetailSubnet() {
		return detailSubnet;
	}

	public void setDetailSubnet(String detailSubnet) {
		this.detailSubnet = detailSubnet;
	}

	@Column(name = "BANDWIDTH_UNIT")
	@Enumerated(EnumType.STRING)
	public BandwidthUnit getBandwidthUnit() {
		return bandwidthUnit;
	}

	public void setBandwidthUnit(BandwidthUnit bandwidthUnit) {
		this.bandwidthUnit = bandwidthUnit;
	}

	@Column(name = "SUBNET_STATUS")
	@Enumerated(EnumType.STRING)
	public SubnetStatus getSubnetStatus() {
		return subnetStatus;
	}

	public void setSubnetStatus(SubnetStatus subnetStatus) {
		this.subnetStatus = subnetStatus;
	}

	@Column(name = "SERVICE_CATEGORY")
	@Enumerated(EnumType.STRING)
	public ServiceCategory getServiceCategory() {
		return serviceCategory;
	}

	public void setServiceCategory(ServiceCategory serviceCategory) {
		this.serviceCategory = serviceCategory;
	}

	@Column(name = "DEVICE")
	public String getDevice() {
		return device;
	}

	public void setDevice(String device) {
		this.device = device;
	}

	@Column(name = "IP_TYPE")
	@Enumerated(EnumType.STRING)
	public IpType getIpType() {
		return ipType;
	}

	public void setIpType(IpType ipType) {
		this.ipType = ipType;
	}

	@Column(name = "NODE_DETAILS")
	public String getNodeDetails() {
		return nodeDetails;
	}

	public void setNodeDetails(String nodeDetails) {
		this.nodeDetails = nodeDetails;
	}

	@Column(name = "ADSL_NUMBER")
	public Integer getAdslNumber() {
		return adslNumber;
	}

	public void setAdslNumber(Integer adslNumber) {
		this.adslNumber = adslNumber;
	}

	@Column(name = "SITE_ID")
	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}

	@Column(name = "CUSTOMER_ACCOUNT_NO")
	public String getCustomerAccountNo() {
		return customerAccountNo;
	}

	public void setCustomerAccountNo(String customerAccountNo) {
		this.customerAccountNo = customerAccountNo;
	}

	@Column(name = "CUSTOMER_NAME")
	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	@Column(name = "BANDWIDTH")
	public Integer getBandwidth() {
		return bandwidth;
	}

	public void setBandwidth(Integer bandwidth) {
		this.bandwidth = bandwidth;
	}

	@Column(name = "CUSTOMER_EMAIL")
	public String getCustomerEmail() {
		return customerEmail;
	}

	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}

	@Column(name = "MSAN_NAME")
	public String getMsanName() {
		return msanName;
	}

	public void setMsanName(String msanName) {
		this.msanName = msanName;
	}

	@Column(name = "MSAN_MANAGEMENT_IP")
	public String getMsanManagementIp() {
		return msanManagementIp;
	}

	public void setMsanManagementIp(String msanManagementIp) {
		this.msanManagementIp = msanManagementIp;
	}

	@Column(name = "MSAN_PORT")
	public String getMsanPort() {
		return msanPort;
	}

	public void setMsanPort(String msanPort) {
		this.msanPort = msanPort;
	}

	@Column(name = "SERVICE_VLAN")
	public Integer getServiceVlan() {
		return serviceVlan;
	}

	public void setServiceVlan(Integer serviceVlan) {
		this.serviceVlan = serviceVlan;
	}

	@Column(name = "INNER_VLAN")
	public Integer getInnerVlan() {
		return innerVlan;
	}

	public void setInnerVlan(Integer innerVlan) {
		this.innerVlan = innerVlan;
	}

	@Column(name = "INTERFACE_TYPE")
	public String getInterfaceType() {
		return interfaceType;
	}

	public void setInterfaceType(String interfaceType) {
		this.interfaceType = interfaceType;
	}

	@Column(name = "REMARK1")
	public String getRemark1() {
		return remark1;
	}

	public void setRemark1(String remark1) {
		this.remark1 = remark1;
	}

	@Column(name = "REMARK2")
	public String getRemark2() {
		return remark2;
	}

	public void setRemark2(String remark2) {
		this.remark2 = remark2;
	}

	@Column(name = "UPDATE_DATE")
	public LocalDateTime getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(LocalDateTime updateDate) {
		this.updateDate = updateDate;
	}

	@Column(name = "ASSIGNED_BY")
	public String getAssignedBy() {
		return assignedBy;
	}

	public void setAssignedBy(String assignedBy) {
		this.assignedBy = assignedBy;
	}

	@Column(name = "SITE_OBJECT_ID")
	public String getSiteObjectId() {
		return siteObjectId;
	}

	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}

}
