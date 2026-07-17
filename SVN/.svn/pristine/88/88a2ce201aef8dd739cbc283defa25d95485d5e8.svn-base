package com.nettom.ace.ucmdb.domain.model.vlan;

import java.time.LocalDateTime;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.Followed;
@Entity(name = "QINQ_MPLS_VLAN")
public class QinQMplsVlan extends Followed {

	private static final long serialVersionUID = 6901898171622076150L;

	private String customerVlan;
	private Integer innerVlan;
	private String siteId;
	private String versionId;
	private String siteComment;
	private String serviceAccount;
	private String exchange;
	private String bandwidth;
	private String bandwidthStatus;
	private String remark;
	private ActivationStatus vlanStatus;
	private String connectionType;
	private LocalDateTime vlanCreateDate;

	public QinQMplsVlan() {

	}

	public QinQMplsVlan(String id, String customerVlan, Integer innerVlan, String siteId, String versionId,
			String siteComment, String serviceAccount, String exchange, String bandwidth, String bandwidthStatus,
			String remark, ActivationStatus vlanStatus, String connectionType, String netStatus,
			LocalDateTime vlanCreateDate) {
		this.id = id;
		this.customerVlan = customerVlan;
		this.innerVlan = innerVlan;
		this.siteId = siteId;
		this.versionId = versionId;
		this.siteComment = siteComment;
		this.serviceAccount = serviceAccount;
		this.exchange = exchange;
		this.bandwidth = bandwidth;
		this.bandwidthStatus = bandwidthStatus;
		this.remark = remark;
		this.vlanStatus = vlanStatus;
		this.netStatus = netStatus;
		this.connectionType = connectionType;
		this.vlanCreateDate = vlanCreateDate;
	}

	@Id
	@Column(name = "ID")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "CUSTOMER_VLAN_ID")
	public String getCustomerVlan() {
		return customerVlan;
	}

	public void setCustomerVlan(String customerVlan) {
		this.customerVlan = customerVlan;
	}

	@Column(name = "INNER_VLAN")
	public Integer getInnerVlan() {
		return innerVlan;
	}

	public void setInnerVlan(Integer innerVlan) {
		this.innerVlan = innerVlan;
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

	@Column(name = "SITE_COMMENT")
	public String getSiteComment() {
		return siteComment;
	}

	public void setSiteComment(String siteComment) {
		this.siteComment = siteComment;
	}

	@Column(name = "SERVICE_ACCOUNT_ID")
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

	@Column(name = "SERVICE_BANDWIDTH_ID")
	public String getBandwidth() {
		return bandwidth;
	}

	public void setBandwidth(String bandwidth) {
		this.bandwidth = bandwidth;
	}

	@Column(name = "SERVICE_BANDWIDTH_STATUS")
	public String getBandwidthStatus() {
		return bandwidthStatus;
	}

	public void setBandwidthStatus(String bandwidthStatus) {
		this.bandwidthStatus = bandwidthStatus;
	}

	@Column(name = "REMARK")
	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	@Column(name = "ACTIVATION_STATUS")
	@Enumerated(EnumType.STRING)
	public ActivationStatus getVlanStatus() {
		return vlanStatus;
	}

	public void setVlanStatus(ActivationStatus vlanStatus) {
		this.vlanStatus = vlanStatus;
	}

	@Column(name = "CONNECTION_TYPE")
	public String getConnectionType() {
		return connectionType;
	}

	public void setConnectionType(String connectionType) {
		this.connectionType = connectionType;
	}

	@Column(name = "VLAN_CREATE_DATE")
	public LocalDateTime getVlanCreateDate() {
		return vlanCreateDate;
	}

	public void setVlanCreateDate(LocalDateTime vlanCreateDate) {
		this.vlanCreateDate = vlanCreateDate;
	}

}
