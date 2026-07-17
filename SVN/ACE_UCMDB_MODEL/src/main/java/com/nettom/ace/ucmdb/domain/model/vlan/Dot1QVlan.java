package com.nettom.ace.ucmdb.domain.model.vlan;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;

import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity(name = "DOT1Q_VLAN")
public class Dot1QVlan extends Followed {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2036938499780876765L;

	private VlanServiceType serviceType;
	private Integer customerVlan;
	private String customer;
	private String serviceAccount;
	private String exchange;
	private String bandwidth;
	private ActivationStatus activationStatus;
	private String connectionType;
	private LocalDateTime vlanCreatedDate;
	private String remark;

	/**
	 * Default Constructor
	 */
	public Dot1QVlan() {

	}
	
	

	public Dot1QVlan(String bandwidth) {
		this.bandwidth = bandwidth;
	}

	public Dot1QVlan(String id, VlanServiceType serviceType, Integer customerVlan, String customer,
			String serviceAccount, String exchange, String bandwidth, ActivationStatus activationStatus,
			String connectionType, String netStatus, LocalDateTime vlanCreatedDate, String remark) {
		this.id = id;
		this.serviceType = serviceType;
		this.customerVlan = customerVlan;
		this.customer = customer;
		this.serviceAccount = serviceAccount;
		this.exchange = exchange;
		this.bandwidth = bandwidth;
		this.activationStatus = activationStatus;
		this.connectionType = connectionType;
		this.netStatus = netStatus;
		this.vlanCreatedDate = vlanCreatedDate;
		this.remark = remark;
	}

	@Id
	@Column(name = "ID")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "SERVICE_TYPE")
	@Enumerated(EnumType.STRING)
	public VlanServiceType getServiceType() {
		return serviceType;
	}

	public void setServiceType(VlanServiceType serviceType) {
		this.serviceType = serviceType;
	}

	@Column(name = "CUSTOMER_VLAN")
	public Integer getCustomerVlan() {
		return customerVlan;
	}

	public void setCustomerVlan(Integer customerVlan) {
		this.customerVlan = customerVlan;
	}

	@Column(name = "CUSTOMER_ID")
	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	@Column(name = "SERVICE_ACCT_ID")
	public String getServiceAccount() {
		return serviceAccount;
	}

	public void setServiceAccount(String serviceAccount) {
		this.serviceAccount = serviceAccount;
	}

	@Column(name = "EXCHANGE")
	public String getExchange() {
		return exchange;
	}

	public void setExchange(String exchange) {
		this.exchange = exchange;
	}

	@Column(name = "BANDWIDTH_ID")
	public String getBandwidth() {
		return bandwidth;
	}

	public void setBandwidth(String bandwidth) {
		this.bandwidth = bandwidth;
	}

	@Column(name = "VLAN_SERVICE_STATUS")
	@Enumerated(EnumType.STRING)
	public ActivationStatus getActivationStatus() {
		return activationStatus;
	}

	public void setActivationStatus(ActivationStatus activationStatus) {
		this.activationStatus = activationStatus;
	}

	@Column(name = "CONNECTION_TYPE")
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
	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

}