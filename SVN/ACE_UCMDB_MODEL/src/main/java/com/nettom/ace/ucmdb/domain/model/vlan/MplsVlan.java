package com.nettom.ace.ucmdb.domain.model.vlan;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;

import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.Followed;

/**
 * 
 * @author nsamman
 *
 */
@Entity(name="MPLS_VLAN")
public class MplsVlan extends Followed {


	
	/**
	 * 
	 */
	private static final long serialVersionUID = -3282954954025983017L;
	
	private Long serviceVlan;
	private String customerId;
	private Long innerVlan;
	private String siteName;
	private String siteComment;
	private String serviceAccountId;
	private String exchange;
	private String bandwidthId;
	private String remark;
	private ActivationStatus activationStatus;
	private String connectionType;
	private String versionName;
	
	
	/**
	 * Default Constructor
	 */
	public MplsVlan() {
		
	}
	
	/**
	 * Minimal Constructor
	 */
	public MplsVlan(String id) {
		this.id = id;
	}
	
	@Id
	@Column(name="ID")
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id  = id;
	}

	@Column(name="SERVICE_VLAN")
	public Long getServiceVlan() {
		return serviceVlan;
	}

	public void setServiceVlan(Long serviceVlan) {
		this.serviceVlan = serviceVlan;
	}

	@Column(name="CUSTOMER_ID")
	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	
	@Column(name="INNER_VLAN")
	public Long getInnerVlan() {
		return innerVlan;
	}

	public void setInnerVlan(Long innerVlan) {
		this.innerVlan = innerVlan;
	}

	@Column(name="SITE_NAME")
	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	@Column(name="SITE_COMMENT")
	public String getSiteComment() {
		return siteComment;
	}

	public void setSiteComment(String siteComment) {
		this.siteComment = siteComment;
	}

	@Column(name="SERVICE_ACCT_ID")
	public String getServiceAccountId() {
		return serviceAccountId;
	}

	public void setServiceAccountId(String serviceAccountId) {
		this.serviceAccountId = serviceAccountId;
	}

	@Column(name="EXCHANGE")
	public String getExchange() {
		return exchange;
	}

	public void setExchange(String exchange) {
		this.exchange = exchange;
	}

	@Column(name="BANDWIDTH_ID")
	public String getBandwidthId() {
		return bandwidthId;
	}

	public void setBandwidthId(String bandwidthId) {
		this.bandwidthId = bandwidthId;
	}

	@Column(name="REMARK")
	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	@Column(name="VLAN_STATUS")
	@Enumerated(EnumType.STRING)
	public ActivationStatus getActivationStatus() {
		return activationStatus;
	}

	public void setActivationStatus(ActivationStatus activationStatus) {
		this.activationStatus = activationStatus;
	}

	@Column(name="CONNECTION_TYPE")
	public String getConnectionType() {
		return connectionType;
	}

	public void setConnectionType(String connectionType) {
		this.connectionType = connectionType;
	}
	
	@Column(name="VERSION_NAME")
	public String getVersionName() {
		return versionName;
	}

	public void setVersionName(String versionName) {
		this.versionName = versionName;
	}
}
