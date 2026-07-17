package com.nettom.ace.ucmdb.domain.model.view.ipmpls;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNepObject;

@Entity
@Table(name = "UCMDB_VLAN_VW")
public class InvVlan extends InvNepObject{

	/**
	 * 
	 */
	private static final long serialVersionUID = 6466930613574324438L;

	private String nodeId;
	private String objectId;
	private String name;
	private String nodeType;
	private String vlanLevel;
	private Integer subinterfaceIndex;
	private String encapsulationType;
	private String cvLan;
	private String sVlan;
	private String description;
	private String ipAddress;
	private String mask;
	private String versionId;
	private String siteObjectId;
	
	
	@Id
	public String getId() {
		return this.id;
	}

	@Column(name = "NODE_ID")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}
	@PropertyUI(displayName = "Object ID", order = 0)
	@Column(name = "OBJECTID")
	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@PropertyUI(displayName = "Object Name", order = 1)
	@Column(name = "NAME")
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}

	@PropertyUI(displayName = "Node Type", order = 2)
	@Column(name = "NODE_TYPE")
	public String getNodeType() {
		return nodeType;
	}

	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}

	@PropertyUI(displayName = "Vlan Level", order = 3)
	@Column(name = "VLANLEVEL")
	public String getVlanLevel() {
		return vlanLevel;
	}

	public void setVlanLevel(String vlanLevel) {
		this.vlanLevel = vlanLevel;
	}

	@PropertyUI(displayName = "Subinterface Index", order = 4)
	@Column(name = "SUBINTERFACEINDEX")
	public Integer getSubinterfaceIndex() {
		return subinterfaceIndex;
	}

	public void setSubinterfaceIndex(Integer subinterfaceIndex) {
		this.subinterfaceIndex = subinterfaceIndex;
	}

	@PropertyUI(displayName = "Encapsulation Type", order = 5)
	@Column(name = "ENCAPSULATIONTYPE")
	public String getEncapsulationType() {
		return encapsulationType;
	}

	public void setEncapsulationType(String encapsulationType) {
		this.encapsulationType = encapsulationType;
	}

	@Column(name = "CVLAN")
	public String getCvLan() {
		return cvLan;
	}

	public void setCvLan(String cvLan) {
		this.cvLan = cvLan;
	}

	@PropertyUI(displayName = "Description", order = 6)
	@Column(name = "DUMP_DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@PropertyUI(displayName = "IP Address", order = 7)
	@Column(name = "IPADDRESS")
	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	@PropertyUI(displayName = "Mask", order = 8)
	@Column(name = "MASK")
	public String getMask() {
		return mask;
	}

	public void setMask(String mask) {
		this.mask = mask;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@PropertyUI(displayName = "Site", order = 9)
	@Column(name = "SITE_OBJECTID")
	public String getSiteObjectId() {
		return siteObjectId;
	}

	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}

	@PropertyUI(displayName = "SVLAN")
	@Column(name = "SVLAN")
	public String getsVlan() {
		return sVlan;
	}
	public void setsVlan(String sVlan) {
		this.sVlan = sVlan;
	}

}
