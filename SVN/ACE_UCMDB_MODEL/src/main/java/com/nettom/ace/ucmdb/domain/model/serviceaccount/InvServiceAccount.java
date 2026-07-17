package com.nettom.ace.ucmdb.domain.model.serviceaccount;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.dto.LightCustomer;
import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.slaconfiguration.InvSlaConfiguration;
import com.nettom.ace.ucmdb.domain.model.view.CustomerCategory;

@Entity
@Table(name = "UCMDB_SERVICE_ACCOUNT_VW")
public class InvServiceAccount extends Followed {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3188381017067202467L;
	private String accountNumber;
	private String customerId;
	private String customer_Id;
	private ActivationStatus activationStatus;
	private String bandwidth;
	private String customerName;
	private String externalId;
	private CustomerCategory customerCategory;
	private String serviceType;
	private String serviceTypeId;
	private String slaCategory;
	private String slaId;
	private String serviceTypeSlaId;
	private String description;

	@Id
	@Column(name = "ID")
	@Override
	public String getId() {
		return super.getId();
	}

	@Column(name = "ACCOUNT_NUMBER")
	@PropertyUI(displayName = "Service Account NO", order = 0)
	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	@Column(name = "CUSTOMERID")
	@PropertyUI(displayName = "Customer ID", order = 3)
	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	@Column(name = "CUSTOMER_ID")
	public String getCustomersId() {
		return customer_Id;
	}

	public void setCustomersId(String customer_Id) {
		this.customer_Id = customer_Id;
	}

	@Column(name = "activation_status")
	@PropertyUI(displayName = "Status", order = 8)
	@Enumerated(EnumType.STRING)
	public ActivationStatus getActivationStatus() {
		return activationStatus;
	}

	public void setActivationStatus(ActivationStatus activationStatus) {
		this.activationStatus = activationStatus;
	}

	@Column(name = "bandwidth")
	@PropertyUI(displayName = "Bandwidth", order = 10)
	public String getBandwidth() {
		return bandwidth;
	}

	public void setBandwidth(String bandwidth) {
		this.bandwidth = bandwidth;
	}

	@Column(name = "CUSTOMER_NAME")
	@PropertyUI(displayName = "Customer Name", order = 2)
	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	@Override
	@Column(name = "INSERTEDBY")
	public String getInsertBy() {
		return super.getInsertBy();
	}

	@Override
	@Column(name = "CHANGEDBY")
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

	@Column(name = "EXTERNAL_ID")
	@PropertyUI(displayName = "External ID", order = 1)
	public String getExternalId() {
		return externalId;
	}

	public void setExternalId(String externalId) {
		this.externalId = externalId;
	}

	@Column(name = "CUSTOMER_CATEGORY")
	@PropertyUI(displayName = "Customer Category", order = 4)
	@Enumerated(EnumType.STRING)
	public CustomerCategory getCustomerCategory() {
		return customerCategory;
	}

	public void setCustomerCategory(CustomerCategory customerCategory) {
		this.customerCategory = customerCategory;
	}

	@Column(name = "SERVICE_TYPE")
	@PropertyUI(displayName = "Service Type", order = 5)
	public String getServiceType() {
		return serviceType;
	}

	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

	@Column(name="SERVICE_TYPE_CONFIGURATION_ID")
	public String getServiceTypeId() {
		return serviceTypeId;
	}
	public void setServiceTypeId(String serviceTypeId) {
		this.serviceTypeId=serviceTypeId;
	}

	@Column(name = "SLA_CATEGORY")
	@PropertyUI(displayName = "SLA Configuration", order = 6)
	public String getSlaCategory() {
		return slaCategory;
	}

	public void setSlaCategory(String slaCategory) {
		this.slaCategory = slaCategory;
	}
	
	@Column(name = "SLA_CONFIGURATION_ID")
	public String getSlaId() {
		return slaId;
	}

	public void setSlaId(String slaId) {
		this.slaId = slaId;
	}
	@Column(name="SERVICE_TYPE_SLAIDS")
	public String getServiceTypeSlaId() {
		return serviceTypeSlaId;
	}

	public void setServiceTypeSlaId(String serviceTypeSlaId) {
		this.serviceTypeSlaId = serviceTypeSlaId;
	}
	

	@Column(name = "DESCRIPTION")
	@PropertyUI(displayName = "Description", order = 7)
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Transient
	public LightCustomer getInvCustomer() {
		if (getCustomersId() == null)
			return null;
		LightCustomer invCustomer = new LightCustomer();
		invCustomer.setId(getCustomersId());
		invCustomer.setCustomerName(getCustomerName());
		return invCustomer;
	}

	public void setInvCustomer(LightCustomer invCustomer) {
		if (invCustomer != null) {
			setCustomersId(invCustomer.getId());
			setCustomerName(invCustomer.getCustomerName());
		}
	}

	@Transient
	public ServiceTypeConfiguration getInvServiceType() {
		if (getServiceTypeId() == null)
			return null;
		ServiceTypeConfiguration serviceType = new ServiceTypeConfiguration();
		serviceType.setId(getServiceTypeId());
		serviceType.setServiceType(getServiceType());
		serviceType.setSlaConfigurationIds(getServiceTypeSlaId());
		return serviceType;
	}

	public void setInvServiceType(ServiceTypeConfiguration serviceType) {
		if (serviceType != null) {
			setServiceTypeId(serviceType.getId());
			setServiceType(serviceType.getServiceType());
		}
	}
	
	@Transient
	public InvSlaConfiguration getSlaConfiguration() {
		if(getSlaCategory()== null) return null;
		InvSlaConfiguration slaConfig = new InvSlaConfiguration();
		slaConfig.setId(getSlaId());
		slaConfig.setName(getSlaCategory());
		return slaConfig;
	}
	
	public void setSlaConfiguration(InvSlaConfiguration slaConfig) {
		if (slaConfig != null) {
			setSlaId(slaConfig.getId());
			setSlaCategory(slaConfig.getName());
		}
	}
	
}
