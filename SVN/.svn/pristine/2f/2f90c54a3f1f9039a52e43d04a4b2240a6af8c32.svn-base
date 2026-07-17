package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.InvServiceAccount;

@Entity
@Table(name = "UCMDB_ILL_VW")
public class InvIll extends Followed {

	/**
	 * 
	 */
	private static final long serialVersionUID = 499348021851666603L;
	private String customerName;
	private String omanTelIP;
	private String customerIP;
	private String networkRouted;
	private String accountNumber;
	private LocalDateTime dateOfService;
	private String fullName;
	private String remark;
	private String serviceAccountId;
	private String omanTelIPAddress;
	private String omanTelIPPrefix;
	private String customerIPAddress;
	private String customerIPPrefix;
	
	@Id
	@Column(name = "ID")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "Customer Name", order = 0)
	@Column(name = "CUSTOMER_NAME")
	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	@PropertyUI(displayName = "Omantel IP", order = 1)
	@Column(name = "OMANTEL_IP")
	public String getOmanTelIP() {
		return omanTelIP;
	}

	public void setOmanTelIP(String omanTelIP) {
		this.omanTelIP = omanTelIP;
	}

	@PropertyUI(displayName = "Customer IP (WAN)", order = 2)
	@Column(name = "CUSTOMER_IP")
	public String getCustomerIP() {
		return customerIP;
	}

	public void setCustomerIP(String customerIP) {
		this.customerIP = customerIP;
	}

	@PropertyUI(displayName = "Network Routed", order = 3)
	@Column(name = "NETWORK_ROUTED")
	public String getNetworkRouted() {
		return networkRouted;
	}

	public void setNetworkRouted(String networkRouted) {
		this.networkRouted = networkRouted;
	}

	@PropertyUI(displayName = "Account Number", order = 4)
	@Column(name = "ACCOUNT_NUMBER")
	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	@Column(name = "DATE_OF_SERVICE")
	public LocalDateTime getDateOfService() {
		return dateOfService;
	}

	public void setDateOfService(LocalDateTime dateOfService) {
		this.dateOfService = dateOfService;
	}

	@PropertyUI(displayName = "Full Name", order = 6)
	@Column(name = "FULL_NAME")
	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	@PropertyUI(displayName = "Remark", order = 7)
	@Column(name = "REMARK")
	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}
	
	@Column(name = "ACCOUNT_NUMBER_ID")
	public String getServiceAccountId() {
		return serviceAccountId;
	}

	public void setServiceAccountId(String serviceAccountId) {
		this.serviceAccountId = serviceAccountId;
	}
	
	@Transient
    public InvServiceAccount getInvServiceAccount() {
		if(getServiceAccountId()==null)
			return null;
		InvServiceAccount invServiceAccount = new InvServiceAccount();
		invServiceAccount.setId(getServiceAccountId());
		invServiceAccount.setAccountNumber(getAccountNumber());
		invServiceAccount.setCustomerName(getCustomerName());
		return invServiceAccount;
	}
	  public void setInvServiceAccount(InvServiceAccount invServiceAccount) {
			setServiceAccountId(invServiceAccount.getId());
			setAccountNumber(invServiceAccount.getAccountNumber());
			setCustomerName(invServiceAccount.getCustomerName());
		}
	  
	  
	  @Column(name = "OMANTEL_IPADDRESS")
		public String getOmanTelIPAddress() {
		    if (omanTelIPAddress == null && omanTelIP != null && omanTelIP.contains("/")) {
		        omanTelIPAddress = omanTelIP.split("/")[0]; 
		    }
		    return omanTelIPAddress;  
		}
		
		public void setOmanTelIPAddress(String omanTelIPAddress) {
			this.omanTelIPAddress = omanTelIPAddress;
		}

		@Column(name = "OMANTEL_IPPREFIX")
		public String getOmanTelIPPrefix() {
		   return omanTelIPPrefix;
		}
		
		public void setOmanTelIPPrefix(String omanTelIPPrefix) {
			this.omanTelIPPrefix = omanTelIPPrefix;
		}
		
		@Column(name = "CUSTOMER_IPADDRESS")
		public String getCustomerIpAddress() {
		    if (customerIPAddress == null && customerIP != null && customerIP.contains("/")) {
		    	customerIPAddress = customerIP.split("/")[0]; 
		    }
		    return customerIPAddress;  
		}
		
		public void setCustomerIpAddress(String customerIPAddress) {
			this.customerIPAddress = customerIPAddress;
		}

		@Column(name = "CUSTOMER_IPPREFIX")
		public String getCustomerIpPrefix() {
		   return customerIPPrefix;
		}
		
		public void setCustomerIpPrefix(String customerIPPrefix) {
			this.customerIPPrefix = customerIPPrefix;
		}

}
