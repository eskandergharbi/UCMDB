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
import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.catalog.InvServiceBandwidth;
import com.nettom.ace.ucmdb.domain.model.customer.InvCustomer;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.InvServiceAccount;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.model.vlan.QinQCustomerVlan;

@Entity
@Table(name = "UCMDB_QINQ_MPLS_VLAN_VW")
public class InvQinQMplsVlan extends Followed {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String customer;
	private Integer serviceVlan;
	private String bwName;
	private String serviceAccount;
	private String serviceBandwidthStatus;
	private String serviceBandwidth;
	private Integer innerVlan;
	private String remark;
	private ActivationStatus activationStatus;
	private String connectionType;
	private String customerName;
	private String exchange;
	private String importedBy;
	private LocalDateTime importDate;
	private LocalDateTime createdDate;
	private String accNb;
	private String siteId;
	private String siteComment;
	private String versionId;
	private String bwId;
//	private String netStatusName;
	private String siteName;

	@Id
	@Column(name = "ID")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "CUSTOMER_VLAN_ID")
	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	@Column(name = "SERVICE_VLAN")
	@PropertyUI(displayName = "Service Vlan", order = 0)
	public Integer getServiceVlan() {
		return serviceVlan;
	}

	public void setServiceVlan(Integer serviceVlan) {
		this.serviceVlan = serviceVlan;
	}
	
	@Column(name = "CUSTOMER_NAME")
	@PropertyUI(displayName = "Customer Name", order = 1)
	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	@Column(name = "INNER_VLAN")
	@PropertyUI(displayName = "Inner-Vlan", order = 2)
	public Integer getInnerVlan() {
		return innerVlan;
	}

	public void setInnerVlan(Integer innerVlan) {
		this.innerVlan = innerVlan;
	}

	@Column(name = "SITE_NAME")
	@PropertyUI(displayName = "Site Name", order = 3)
	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}
	
	@Column(name = "SITE_COMMENT")
	@PropertyUI(displayName = "Site Comment", order = 4)
	public String getSiteComment() {
		return siteComment;
	}

	public void setSiteComment(String siteComment) {
		this.siteComment = siteComment;
	}

	@Column(name = "ACCOUNT_NUMBER")
	@PropertyUI(displayName = "Service Acc no.", order = 5)
	public String getAccountNb() {
		return accNb;
	}

	public void setAccountNb(String accNb) {
		this.accNb = accNb;
	}
	
	@Column(name = "EXCHANGE")
	@PropertyUI(displayName = "Exchange", order = 6)
	public String getExchange() {
		return exchange;
	}

	public void setExchange(String exchange) {
		this.exchange = exchange;
	}

	@Column(name = "BW_NAME")
	@PropertyUI(displayName = "Bancwidth", order = 7)
	public String getBwName() {
		return bwName;
	}

	public void setBwName(String bwName) {
		this.bwName = bwName;
	}
	

	@Column(name = "REMARK")
	@PropertyUI(displayName = "Remark", order = 8)
	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	@Column(name = "ACTIVATION_STATUS")
	@PropertyUI(displayName = "VLAN Status", order = 9)
	@Enumerated(EnumType.STRING)
	public ActivationStatus getActivationStatus() {
		return activationStatus;
	}

	public void setActivationStatus(ActivationStatus activationStatus) {
		this.activationStatus = activationStatus;
	}

	@Override
	@Column(name = "NET_STATUS")
	@PropertyUI(displayName = "Nep Status", order = 10)
	public String getNetStatus() {
		return super.getNetStatus();
	}

	@Column(name = "CONNECTION_TYPE")
	@PropertyUI(displayName = "Connection Type", order = 11)
	public String getConnectionType() {
		return connectionType;
	}

	public void setConnectionType(String connectionType) {
		this.connectionType = connectionType;
	}

	
	@Column(name = "VLAN_CREATE_DATE")
	@PropertyUI(displayName = "VLAN Created Date", order = 12)
	public LocalDateTime getVlanCreatedDate() {
		return createdDate;
	}

	public void setVlanCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}

	@Override
	@Column(name = "INSERTEDBY")
	@PropertyUI(displayName = "Inserted By", order = 13)
	public String getInsertBy() {
		return super.getInsertBy();
	}

	@Override
	@Column(name = "INSERTDATE")
	@PropertyUI(displayName = "Insert Date", order = 14)
	public LocalDateTime getInsertdate() {

		return super.getInsertdate();
	}
	
	@Column(name = "SERVICE_ACCOUNT_ID")
	public String getServiceAccount() {
		return serviceAccount;
	}

	public void setServiceAccount(String serviceAccount) {
		this.serviceAccount = serviceAccount;
	}

	@Override
	@Column(name = "CHANGEDBY")
	@PropertyUI(displayName = "Last Changed By", order = 15)
	public String getChangedby() {
		return super.getChangedby();
	}

	

	@Override
	@Column(name = "CHANGEDATE")
	@PropertyUI(displayName = "Last Change Date", order = 16)
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}
	@Column(name = "SERVICE_BANDWIDTH_STATUS")
	public String getServiceBandwidthStatus() {
		return serviceBandwidthStatus;
	}

	public void setServiceBandwidthStatus(String serviceBandwidthStatus) {
		this.serviceBandwidthStatus = serviceBandwidthStatus;
	}

	@Column(name = "SERVICE_BANDWIDTH_ID")
	public String getServiceBandwidth() {
		return serviceBandwidth;
	}

	public void setServiceBandwidth(String serviceBandwidth) {
		this.serviceBandwidth = serviceBandwidth;
	}

	@Column(name = "IMPORTED_BY")
	public String getImportedBy() {
		return importedBy;
	}

	public void setImportedBy(String importedBy) {
		this.importedBy = importedBy;
	}

	@Column(name = "IMPORT_DATE")
	public LocalDateTime getImportDate() {
		return importDate;
	}

	public void setImportDate(LocalDateTime importDate) {
		this.importDate = importDate;
	}

	
	

	@Override
	@Column(name = "EXTERNAL_CODE")
	public String getExternalCode() {
		return super.getExternalCode();
	}

	
	@Override
	@Column(name = "SUBNETSTATUS")
	public String getSubNetStatus() {
		return super.getSubNetStatus();
	}

	@Column(name = "SITE_ID")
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

	

	@Column(name = "BANDWIDTH_ID")
	public String getBwId() {
		return bwId;
	}

	public void setBwId(String bwId) {
		this.bwId = bwId;
	}
	
//	public String getNetStatusName() {
//		return netStatusName;
//	}
//
//	public void setNetStatus(String netStatusName) {
//		this.netStatusName = netStatusName;
//	}
//
//	public void setNetStatusName(String netStatusName) {
//		this.netStatusName = netStatusName;
//	}

	

	@Transient
	public InvServiceBandwidth getInvServiceBandwidth() {
		if (getBwId() == null)
			return null;
		InvServiceBandwidth InvServiceBandwidth = new InvServiceBandwidth();
		InvServiceBandwidth.setId(getBwId());
		InvServiceBandwidth.setBwName(getBwName());
		return InvServiceBandwidth;

	}

	public void setInvServiceBandwidth(InvServiceBandwidth InvServiceBandwidth) {

		if (InvServiceBandwidth != null) {
			setBwId(InvServiceBandwidth.getId());
			setBwName(InvServiceBandwidth.getBwName());
		}
	}

	@Transient
	public NetStatus getInvNetStatus() {
		if (getNetStatus() == null)
			return null;
		NetStatus netStatus = new NetStatus();
		netStatus.setId(getNetStatus());
		return netStatus;
	}

	public void setInvNetStatus(NetStatus netStatus) {
		if (netStatus != null) {
			setNetStatus(netStatus.getId());
		}
	}
	
	@Transient
	public InvSite getSiteVW() {
		if(getSiteId() ==null) return null;
		InvSite invSite = new InvSite();
		invSite.setId(getSiteId());
		invSite.setName(getSiteName());
		return invSite;
	}
	
	public void setSiteVW(InvSite invSite) {
		if(invSite != null) {
			setSiteId(invSite.getId());
			setSiteName(invSite.getName());
		}
	}
	
	@Transient
	public QinQCustomerVlan getServiceVlanVW() {
		QinQCustomerVlan qinqService = new QinQCustomerVlan();
		qinqService.setId(getCustomer());
		qinqService.setServiceVlan(getServiceVlan());
		qinqService.setCustomer(getCustomerName());
		return qinqService;
	}
	
	public void setServiceVlanVW(QinQCustomerVlan qinqService) {
		if (qinqService != null) {
			setCustomer(qinqService.getId());
			setServiceVlan(qinqService.getServiceVlan());
			setCustomerName(qinqService.getCustomer());
		}
	}
	
	@Transient
	public InvServiceAccount getServiceAccountNb() {
		if(getServiceAccount() ==null) return null;
			InvServiceAccount serviceAcc = new InvServiceAccount();
			serviceAcc.setId(getServiceAccount());
			serviceAcc.setAccountNumber(getAccountNb());
			serviceAcc.setCustomerId(getCustomer());
			return serviceAcc;
	}
	
	public void setServiceAccountNb(InvServiceAccount serviceAcc) {
		if(serviceAcc != null) {
			setServiceAccount(serviceAcc.getId());
			setAccountNb(serviceAcc.getAccountNumber());
			setCustomer(serviceAcc.getCustomerId());
		}
	}
	
	@Transient
	public InvCustomer getInvCustomer() {
		if (getCustomer() == null)
			return null;
		InvCustomer invCustomer = new InvCustomer();
		invCustomer.setId(getCustomer());
		invCustomer.setCustomerName(getCustomerName());
		return invCustomer;
	}

	public void setInvCustomer(InvCustomer invCustomer) {
		if (invCustomer != null) {
			setCustomer(invCustomer.getId());
			setCustomerName(invCustomer.getCustomerName());

		}
	}
}
