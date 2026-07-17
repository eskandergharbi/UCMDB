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
import com.nettom.ace.ucmdb.domain.model.vlan.VlanServiceType;

@Entity
@Table(name = "UCMDB_DOT1Q_VLAN_VW")
public class InvDot1QVlan extends Followed {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Integer customerVlan;
	private VlanServiceType serviceType;
	private String customerName;
	private String customerId;
	private String customerUniqId;
	private String exchange;
	private ActivationStatus activationStatus;
	private String connectionType;
	private LocalDateTime vlanCreatedDate;
	private String remark;
	private String bwName;
	private String serviceAccountId;
	private String serviceAccountNumber;
	private String netStatusName;
	private String bwId;
	@Id
	@Column(name = "ID")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "CUSTOMER_VLAN")
	@PropertyUI(displayName = "Customer Vlan", order = 3)
	public Integer getCustomerVlan() {
		return customerVlan;
	}

	public void setCustomerVlan(Integer customerVlan) {
		this.customerVlan = customerVlan;
	}

	@Column(name = "CUSTOMER_NAME")
	@PropertyUI(displayName = "Customer Name", order = 1)
	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	@Column(name = "CUSTOMER_ID")
	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	
	@Column(name = "CUSTOMER_UNIQ_ID")
	public String getCustomerUniqId() {
		return customerUniqId;
	}

	public void setCustomerUniqId(String customerUniqId) {
		this.customerUniqId = customerUniqId;
	}

	@Column(name = "EXCHANGE")
	@PropertyUI(displayName = "Exchange", order = 7)
	public String getExchange() {
		return exchange;
	}

	public void setExchange(String exchange) {
		this.exchange = exchange;
	}

	@Column(name = "VLAN_SERVICE_STATUS")
	@PropertyUI(displayName = "VLAN Status", order = 4)
	@Enumerated(EnumType.STRING)
	public ActivationStatus getActivationStatus() {
		return activationStatus;
	}

	public void setActivationStatus(ActivationStatus activationStatus) {
		this.activationStatus = activationStatus;
	}

	@Column(name = "CONNECTION_TYPE")
	@PropertyUI(displayName = "Connection Type", order = 6)
	public String getConnectionType() {
		return connectionType;
	}

	public void setConnectionType(String connectionType) {
		this.connectionType = connectionType;
	}

	@Column(name = "VLAN_CREATE_DATE")
	public LocalDateTime getVlanCreatedDate() {
		return vlanCreatedDate;
	}

	public void setVlanCreatedDate(LocalDateTime vlanCreatedDate) {
		this.vlanCreatedDate = vlanCreatedDate;
	}

	@Column(name = "REMARK")
	@PropertyUI(displayName = "Remark", order = 8)
	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	@Override
	@Column(name = "INSERTEDBY")
	@PropertyUI(displayName = "Inserted By", order = 9)
	public String getInsertBy() {
		return super.getInsertBy();
	}

	@Override
	@Column(name = "CHANGEDBY")
	@PropertyUI(displayName = "Last Changed By", order = 10)
	public String getChangedby() {
		return super.getChangedby();
	}

	@Override
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {

		return super.getInsertdate();
	}

	@Override
	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}

	@Override
	@Column(name = "NET_STATUS")
	public String getNetStatus() {
		return super.getNetStatus();
	}

	@Override
	@Column(name = "SUBNETSTATUS")
	public String getSubNetStatus() {
		return super.getSubNetStatus();
	}

	@Override
	@Column(name = "EXTERNAL_CODE")
	public String getExternalCode() {
		return super.getExternalCode();
	}
	public void setNetStatusName(String netStatusName) {
		this.netStatusName = netStatusName;
	}
	@Column(name = "SERVICE_TYPE")
	@PropertyUI(displayName = "Service Type", order = 0)
	@Enumerated(EnumType.STRING)
	public VlanServiceType getServiceType() {
		return serviceType;
	}

	public void setServiceType(VlanServiceType serviceType) {
		this.serviceType = serviceType;
	}

	@Column(name = "BW_NAME")
	@PropertyUI(displayName = "BandWidth", order = 5)
	public String getBwName() {
		return bwName;
	}

	public void setBwName(String bwName) {
		this.bwName = bwName;
	}
	@Column(name = "BANDWIDTH_ID")
	public String getBwId() {
		return bwId;
	}

	public void setBwId(String bwId) {
		this.bwId = bwId;
	}

	@Column(name = "SERVICE_ACCT_ID")
	public String getServiceAccountId() {
		return serviceAccountId;
	}

	public void setServiceAccountId(String serviceAccountId) {
		this.serviceAccountId = serviceAccountId;
	}
	@Column(name = "ACCOUNT_NUMBER")
	@PropertyUI(displayName = "Service Account No.", order = 2)
	public String getServiceAccountNumber() {
		return serviceAccountNumber;
	}
	@Column(name = "STATUS_NAME")
	@PropertyUI(displayName = "Status", order=14)
	public String getStatusName() {
		return netStatusName;
	}

	public void setStatusName(String netStatusName) {
		this.netStatusName = netStatusName;
	}
	public void setServiceAccountNumber(String serviceAccountNumber) {
		this.serviceAccountNumber = serviceAccountNumber;
	}

	@Transient
    public InvCustomer getInvCustomer() {
		if(getCustomerId()==null)
			return null;
		InvCustomer invCustomer = new InvCustomer();
		invCustomer.setId(getCustomerId());
		invCustomer.setCustomerId(getCustomerUniqId());
		invCustomer.setCustomerName(getCustomerName());
		return invCustomer;
	}
	  public void setInvCustomer(InvCustomer invCustomer) {
		  if (invCustomer != null) {
			setCustomerId(invCustomer.getId());
			setCustomerUniqId(invCustomer.getCustomerId());
			setCustomerName(invCustomer.getCustomerName());
			
	  }
		}
		@Transient
	    public InvServiceAccount getInvServiceAccount() {
			if(getServiceAccountId()==null)
				return null;
			InvServiceAccount invServiceAccount = new InvServiceAccount();
			invServiceAccount.setId(getServiceAccountId());
			invServiceAccount.setAccountNumber(getServiceAccountNumber());
			return invServiceAccount;
		}
		  public void setInvServiceAccount(InvServiceAccount invServiceAccount) {
				if (invServiceAccount != null) {
				setServiceAccountId(invServiceAccount.getId());
				setServiceAccountNumber(invServiceAccount.getAccountNumber());
				}
			}
		  
		  @Transient
			public NetStatus getInvNetStatus() {
				if(getNetStatus()==null) return null;
				NetStatus netStatus = new NetStatus();
				netStatus.setId(getNetStatus());
				netStatus.setName(getStatusName());
				return netStatus;
			}

			public void setInvNetStatus(NetStatus netStatus) {
				if (netStatus != null) {
					setNetStatus(netStatus.getId());
					setNetStatusName(netStatus.getName());
				}
			}
			
			@Transient
			public InvServiceBandwidth getInvServiceBandwidth() {
				if(getBwId()==null) 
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
}
