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
import com.nettom.ace.ucmdb.domain.model.vlan.OuterVlanType;
import com.nettom.ace.ucmdb.domain.model.vlan.QinQServiceOuterVlan;

@Entity
@Table(name = "UCMDB_QINQ_P2P_ILL_VLAN_VW")
public class InvQinQP2PIllVlan extends Followed {
	
	private String customer;
	private String serviceVlan;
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
	private String accountNbId;
	private String netStatusName;
	private String bwId;
	private String serviceOuterId;
	private OuterVlanType serviceType;
	private Integer outerVlan;

	@Id
	@Column(name = "ID")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "SERVICEVLAN")
	@PropertyUI(displayName = "Service VLAN", order = 0)
	public String getServiceVlan() {
		return serviceVlan;
	}

	public void setServiceVlan(String serviceVlan) {
		this.serviceVlan = serviceVlan;
	}
	
	@Column(name = "CUSTOMER_ID")
	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}
	
	@Column(name = "EXCHANGE")
	@PropertyUI(displayName = "Exchange", order = 4)
	public String getExchange() {
		return exchange;
	}

	public void setExchange(String exchange) {
		this.exchange = exchange;
	}
	
	@Column(name = "ACCOUNT_NUMBER")
	@PropertyUI(displayName = "Service Account No.", order = 3)
	public String getAccountNb() {
		return accNb;
	}

	public void setAccountNb(String accNb) {
		this.accNb = accNb;
	}

	@Column(name = "INNER_VLAN")
	@PropertyUI(displayName = "Inner-Vlan", order = 1)
	public Integer getInnerVlan() {
		return innerVlan;
	}

	public void setInnerVlan(Integer innerVlan) {
		this.innerVlan = innerVlan;
	}
	
	@Column(name = "CREATE_DATE")
	@PropertyUI(displayName = "Created Date", order = 9)
	public LocalDateTime getVlanCreatedDate() {
		return createdDate;
	}

	public void setVlanCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}
	
	@Column(name = "CONNECTION_TYPE")
	@PropertyUI(displayName = "Connection Type", order = 8)
	public String getConnectionType() {
		return connectionType;
	}

	public void setConnectionType(String connectionType) {
		this.connectionType = connectionType;
	}
	
	@Column(name = "ACTIVATION_STATUS")
	@PropertyUI(displayName = "Activation Status", order = 6)
	@Enumerated(EnumType.STRING)
	public ActivationStatus getActivationStatus() {
		return activationStatus;
	}

	public void setActivationStatus(ActivationStatus activationStatus) {
		this.activationStatus = activationStatus;
	}
	
	@Column(name = "CUSTOMER_NAME")
	@PropertyUI(displayName = "Customer Name", order = 2)
	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	
	@Column(name = "REMARK")
	@PropertyUI(displayName = "Remark", order = 10)
	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}
	
	@Column(name = "BW_NAME")
	@PropertyUI(displayName = "Bancwidth", order =5)
	public String getBwName() {
		return bwName;
	}

	public void setBwName(String bwName) {
		this.bwName = bwName;
	}
	
	@Column(name = "SERVICE_ACCOUNT_ID")
	public String getServiceAccount() {
		return serviceAccount;
	}

	public void setServiceAccount(String serviceAccount) {
		this.serviceAccount = serviceAccount;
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
	
	@Column(name = "IMPORTED_DATE")
	public LocalDateTime getImportDate() {
		return importDate;
	}

	public void setImportDate(LocalDateTime importDate) {
		this.importDate = importDate;
	}

	@Override
	@Column(name = "INSERTEDBY")
	@PropertyUI(displayName = "Inserted By", order = 11)
	public String getInsertBy() {
		return super.getInsertBy();
	}

	@Override
	@Column(name = "CHANGEDBY")
	@PropertyUI(displayName = "Last Changed By", order = 13)
	public String getChangedby() {
		return super.getChangedby();
	}

	@Override
	@Column(name = "INSERTDATE")
	@PropertyUI(displayName = "Insert Date", order = 12)
	public LocalDateTime getInsertdate() {

		return super.getInsertdate();
	}

	@Override
	@Column(name = "CHANGEDATE")
	@PropertyUI(displayName = "Last Change Date", order = 14)
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}

	@Override
	@Column(name = "EXTERNAL_CODE")
	public String getExternalCode() {
		return super.getExternalCode();
	}

	@Override
	@Column(name = "NET_STATUS")
	@PropertyUI(displayName = "Provisioning Status", order = 7)
	public String getNetStatus() {
		return super.getNetStatus();
	}
	
	@Override
	@Column(name = "SUBNETSTATUS")
	public String getSubNetStatus() {
		return super.getSubNetStatus();
	}
	
	@Column(name = "BANDWIDTH_ID")
	public String getBwId() {
		return bwId;
	}

	public void setBwId(String bwId) {
		this.bwId = bwId;
	}
	
	
	public void setNetStatus(String netStatusName) {
		this.netStatusName = netStatusName;
	}
	
	public void setNetStatusName(String netStatusName) {
		this.netStatusName = netStatusName;
	}
	
	@Column(name="SERVICE_OUTER_VLAN_ID")
	public String getServiceOuterId() {
		return serviceOuterId;
	}
	public void setServiceOuterId(String serviceOuterId) {
		this.serviceOuterId = serviceOuterId;
	}
	
	
	@Column(name="SERVICE_TYPE")
	@Enumerated(EnumType.STRING)
	public OuterVlanType getServiceType() {
		return serviceType;
	}

	public void setServiceType(OuterVlanType serviceType) {
		this.serviceType = serviceType;
	}
	@Column(name="OUTER_VLAN")
	public Integer getOuterVlan() {
		return outerVlan;
	}

	public void setOuterVlan(Integer outerVlan) {
		this.outerVlan = outerVlan;
	}

	@Column(name="ACCOUNT_NUMBER_ID")
	public String getAccountNbId() {
		return accountNbId;
	}

	public void setAccountNbId(String accountNbId) {
		this.accountNbId = accountNbId;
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
		netStatus.setName(getNetStatus());
		return netStatus;
	}

	public void setInvNetStatus(NetStatus netStatus) {
		if (netStatus != null) {
			setNetStatus(netStatus.getId());
			setNetStatusName(netStatus.getName());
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
	public QinQServiceOuterVlan getServiceVlanVW() {
		QinQServiceOuterVlan qinqService = new QinQServiceOuterVlan();
		qinqService.setId(getServiceOuterId());
		qinqService.setOuterVlan(getOuterVlan());
		qinqService.setServiceType(getServiceType());
		return qinqService;
	}
	
	public void setServiceVlanVW(QinQServiceOuterVlan qinqService) {
		if (qinqService != null) {
			setServiceOuterId(qinqService.getId());
			setOuterVlan(qinqService.getOuterVlan());
			setServiceType(qinqService.getServiceType());
		}
	}
	
}