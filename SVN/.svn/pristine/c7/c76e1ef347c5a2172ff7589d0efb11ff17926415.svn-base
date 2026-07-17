package com.nettom.ace.ucmdb.domain.model.vlan;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;

import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity(name = "QINQ_P2P_ILL_VLAN")
public class QinQP2PIllVlan extends Followed {

	private static final long serialVersionUID = 4512803902198636968L;

	private String serviceVlan;
	private Integer innerVlan;
	private String customer;
	private String serviceAccount;
	private String serviceBandwidth;
	private String serviceBandwidthStatus;
	private String exchange;
	private String remark;
	private ActivationStatus activationStatus;
	private String connectionType;
	private LocalDateTime createdDate;

	public QinQP2PIllVlan() {

	}

	public QinQP2PIllVlan(String id, String serviceVlan, Integer innerVlan, String customer, String serviceAccount,
			String serviceBandwidth, String serviceBandwidthStatus, String exchange, String remark,
			ActivationStatus activationStatus, String connectionType, String netStatus, LocalDateTime createdDate) {
		this.id = id;
		this.serviceVlan = serviceVlan;
		this.innerVlan = innerVlan;
		this.customer = customer;
		this.serviceAccount = serviceAccount;
		this.serviceBandwidth = serviceBandwidth;
		this.serviceBandwidthStatus = serviceBandwidthStatus;
		this.exchange = exchange;
		this.remark = remark;
		this.activationStatus = activationStatus;
		this.connectionType = connectionType;
		this.netStatus = netStatus;
		this.createdDate = createdDate;
	}

	@Id
	@Column(name = "ID")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "SERVICE_OUTER_VLAN_ID")
	public String getServiceVlan() {
		return serviceVlan;
	}

	public void setServiceVlan(String serviceVlan) {
		this.serviceVlan = serviceVlan;
	}

	@Column(name = "INNER_VLAN")
	public Integer getInnerVlan() {
		return innerVlan;
	}

	public void setInnerVlan(Integer innerVlan) {
		this.innerVlan = innerVlan;
	}

	@Column(name = "CUSTOMER_ID")
	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	@Column(name = "SERVICE_ACCOUNT_ID")
	public String getServiceAccount() {
		return serviceAccount;
	}

	public void setServiceAccount(String serviceAccount) {
		this.serviceAccount = serviceAccount;
	}

	@Column(name = "SERVICE_BANDWIDTH_ID")
	public String getServiceBandwidth() {
		return serviceBandwidth;
	}

	public void setServiceBandwidth(String serviceBandwidth) {
		this.serviceBandwidth = serviceBandwidth;
	}

	@Column(name = "SERVICE_BANDWIDTH_Status")
	public String getServiceBandwidthStatus() {
		return serviceBandwidthStatus;
	}

	public void setServiceBandwidthStatus(String serviceBandwidthStatus) {
		this.serviceBandwidthStatus = serviceBandwidthStatus;
	}

	@Column(name = "EXCHANGE")
	public String getExchange() {
		return exchange;
	}

	public void setExchange(String exchange) {
		this.exchange = exchange;
	}

	@Column(name = "Remark")
	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	@Column(name = "ACTIVATION_STATUS")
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

	@Column(name = "CREATE_DATE")
	public LocalDateTime getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}

}
