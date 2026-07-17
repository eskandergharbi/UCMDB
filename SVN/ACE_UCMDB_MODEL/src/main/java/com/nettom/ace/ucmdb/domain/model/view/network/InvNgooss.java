package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus;
import com.nettom.ace.ucmdb.domain.model.ipManagement.BandwidthUnit;
import com.nettom.ace.ucmdb.domain.model.ipManagement.IpType;
import com.nettom.ace.ucmdb.domain.model.ipManagement.ServiceCategory;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.InvServiceAccount;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;

@Entity
@Table(name = "UCMDB_NGOOSS_VW")
public class InvNgooss extends Followed {

	private static final long serialVersionUID = 499348021851666603L;

	private String ripePrefix;
	private String omanTelPrefix;
	private String subnetsAssignment;
	private String detailSubnets;
	private ServiceCategory servicecategory;
	private String device;
	private IpType iptype;
	private String nodedetails;
	private Integer adslNumber;
	private String site;
	private String customeraccountnumber;
	private String customername;
	private String customeremail;
	private Integer bandwidth;
	private BandwidthUnit bandwidthUnit;
	private String msanname;
	private String msanmanagip;
	private String msanport;
	private Integer servicevlan;
	private Integer innervlan;
	private String interfacee;
	private String remark1;
	private String remark2;
	private LocalDateTime update;
	private String assignedby;
	private String serviceAccountId;
	private String accountNumber;
	private String siteName;
	private String siteId;
	private String siteObjectId;

	@Id
	@Column(name = "ID")
	@Override
	public String getId() {
		return super.getId();
	}

	@Column(name = "RIPE_PREFIX")
	@PropertyUI(displayName = "Ripe Prefix", order = 0)
	public String getRipePrefix() {
		return ripePrefix;
	}

	public void setRipePrefix(String ripePrefix) {
		this.ripePrefix = ripePrefix;
	}

	@Column(name = "OMANTEL_PREFIX")
	@PropertyUI(displayName = "OmanTel Prefix", order = 1)
	public String getOmanTelPrefix() {
		return omanTelPrefix;
	}

	public void setOmanTelPrefix(String omanTelPrefix) {
		this.omanTelPrefix = omanTelPrefix;
	}

	@Column(name = "SUBNET_ASSIGNMENT")
	@PropertyUI(displayName = "Subnets Assignment", order = 2)
	public String getSubnetsAssignment() {
		return subnetsAssignment;
	}

	public void setSubnetsAssignment(String subnetsAssignment) {
		this.subnetsAssignment = subnetsAssignment;
	}

	@Column(name = "SUBNET_DETAIL")
	@PropertyUI(displayName = "Detail Subnets", order = 3)
	public String getDetailSubnets() {
		return detailSubnets;
	}

	public void setDetailSubnets(String detailSubnets) {
		this.detailSubnets = detailSubnets;
	}

	@Override
	@Column(name = "SUBNETSTATUS")
	@PropertyUI(displayName = "Subnet Status", order = 4)
	public String getSubNetStatus() {
		return super.getSubNetStatus();
	}

	@Column(name = "SERVICE_CATEGORY")
	@PropertyUI(displayName = "Service Category", order = 5)
	@Enumerated(EnumType.STRING)
	public ServiceCategory getServicecategory() {
		return servicecategory;
	}

	public void setServicecategory(ServiceCategory servicecategory) {
		this.servicecategory = servicecategory;
	}

	@Column(name = "DEVICE")
	@PropertyUI(displayName = "Device", order = 6)
	public String getDevice() {
		return device;
	}

	public void setDevice(String device) {
		this.device = device;
	}

	@Column(name = "IP_TYPE")
	@PropertyUI(displayName = "IP Type", order = 7)
	@Enumerated(EnumType.STRING)
	public IpType getIptype() {
		return iptype;
	}

	public void setIptype(IpType iptype) {
		this.iptype = iptype;
	}

	@Column(name = "NODE_DETAILS")
	@PropertyUI(displayName = "Node Details", order = 8)
	public String getNodedetails() {
		return nodedetails;
	}

	public void setNodedetails(String nodedetails) {
		this.nodedetails = nodedetails;
	}

	@Column(name = "ADSL_NUMBER")
	@PropertyUI(displayName = "Static ADSL Number", order = 9)
	public Integer getAdslNumber() {
		return adslNumber;
	}

	public void setAdslNumber(Integer adslNumber) {
		this.adslNumber = adslNumber;
	}

	@Column(name = "SITE_ID")
	public String getSite() {
		return site;
	}

	public void setSite(String site) {
		this.site = site;
	}

	@Column(name = "CUSTOMER_ACCOUNT_NO")
	@PropertyUI(displayName = "Customer Account Number", order = 11)
	public String getCustomeraccountnumber() {
		return customeraccountnumber;
	}

	public void setCustomeraccountnumber(String customeraccountnumber) {
		this.customeraccountnumber = customeraccountnumber;
	}

	@Column(name = "CUSTOMER_NAME")
	@PropertyUI(displayName = "Customer Name", order = 12)
	public String getCustomername() {
		return customername;
	}

	public void setCustomername(String customername) {
		this.customername = customername;
	}

	@Column(name = "CUSTOMER_EMAIL")
	@PropertyUI(displayName = "Customer Email", order = 13)
	public String getCustomeremail() {
		return customeremail;
	}

	public void setCustomeremail(String customeremail) {
		this.customeremail = customeremail;
	}

	@Column(name = "BANDWIDTH")
	@PropertyUI(displayName = "Bandwidth", order = 14)
	public Integer getBandwidth() {
		return bandwidth;
	}

	public void setBandwidth(Integer bandwidth) {
		this.bandwidth = bandwidth;
	}

	@Column(name = "BANDWIDTH_UNIT")
	@PropertyUI(displayName = "Bandwidth Unit", order = 15)
	@Enumerated(EnumType.STRING)
	public BandwidthUnit getBandwidthUnit() {
		return bandwidthUnit;
	}

	public void setBandwidthUnit(BandwidthUnit bandwidthUnit) {
		this.bandwidthUnit = bandwidthUnit;
	}

	@Column(name = "MSAN_NAME")
	@PropertyUI(displayName = "MSAN Name", order = 16)
	public String getMsanname() {
		return msanname;
	}

	public void setMsanname(String msanname) {
		this.msanname = msanname;
	}

	@Column(name = "MSAN_MANAGEMENT_IP")
	@PropertyUI(displayName = "MSAN Management IP", order = 17)
	public String getMsanmanagip() {
		return msanmanagip;
	}

	public void setMsanmanagip(String msanmanagip) {
		this.msanmanagip = msanmanagip;
	}

	@Column(name = "MSAN_PORT")
	@PropertyUI(displayName = "MSAN Port", order = 18)
	public String getMsanport() {
		return msanport;
	}

	public void setMsanport(String msanport) {
		this.msanport = msanport;
	}

	@Column(name = "SERVICE_VLAN")
	@PropertyUI(displayName = "Service VLAN", order = 19)
	public Integer getServicevlan() {
		return servicevlan;
	}

	public void setServicevlan(Integer servicevlan) {
		this.servicevlan = servicevlan;
	}

	@Column(name = "INNER_VLAN")
	@PropertyUI(displayName = "Inner VLAN", order = 20)
	public Integer getInnervlan() {
		return innervlan;
	}

	public void setInnervlan(Integer innervlan) {
		this.innervlan = innervlan;
	}

	@Column(name = "INTERFACE_TYPE")
	@PropertyUI(displayName = "Interface", order = 21)
	public String getInterfacee() {
		return interfacee;
	}

	public void setInterfacee(String interfacee) {
		this.interfacee = interfacee;
	}

	@Column(name = "REMARK1")
	@PropertyUI(displayName = "Remark 1", order = 22)
	public String getRemark1() {
		return remark1;
	}

	public void setRemark1(String remark1) {
		this.remark1 = remark1;
	}

	@Column(name = "REMARK2")
	@PropertyUI(displayName = "Remark 2", order = 23)
	public String getRemark2() {
		return remark2;
	}

	public void setRemark2(String remark2) {
		this.remark2 = remark2;
	}

	@Column(name = "UPDATE_DATE")
	public LocalDateTime getUpdate() {
		return update;
	}

	public void setUpdate(LocalDateTime update) {
		this.update = update;
	}

	@Column(name = "ASSIGNED_BY")
	@PropertyUI(displayName = "Assigned By", order = 25)
	public String getAssignedby() {
		return assignedby;
	}

	public void setAssignedby(String assignedby) {
		this.assignedby = assignedby;
	}

	@Column(name = "ACCOUNT_NUMBER_ID")
	public String getServiceAccountId() {
		return serviceAccountId;
	}

	public void setServiceAccountId(String serviceAccountId) {
		this.serviceAccountId = serviceAccountId;
	}

	@Column(name = "ACCOUNT_NUMBER")
	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	@Transient
	public InvServiceAccount getInvServiceAccount() {
		if (getServiceAccountId() == null)
			return null;
		InvServiceAccount invServiceAccount = new InvServiceAccount();
		invServiceAccount.setId(getServiceAccountId());
		invServiceAccount.setAccountNumber(getAccountNumber());
		invServiceAccount.setCustomerName(getCustomername());
		return invServiceAccount;
	}

	public void setInvServiceAccount(InvServiceAccount invServiceAccount) {
		setServiceAccountId(invServiceAccount.getId());
		setAccountNumber(invServiceAccount.getAccountNumber());
		setCustomername(invServiceAccount.getCustomerName());
	}

	@Column(name = "SITEID")
	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}

	@Column(name = "SITE_OBJECTID")
	public String getSiteObjectId() {
		return siteObjectId;
	}

	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}

	@Column(name = "SITE_NAME")
	@PropertyUI(displayName = "Site", order = 10)
	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	@Transient
	public InvSite getInvSite() {
		InvSite invSite = new InvSite();
		invSite.setId(getSiteId());
		invSite.setObjectId(getSiteObjectId());
		invSite.setName(getSiteName());
		return invSite;
	}

	public void setInvSite(InvSite invSite) {
		if (invSite != null) {
			setSiteId(invSite.getId());
			setSiteObjectId(invSite.getObjectId());
			setSiteName(invSite.getName());
		}
	}

}
