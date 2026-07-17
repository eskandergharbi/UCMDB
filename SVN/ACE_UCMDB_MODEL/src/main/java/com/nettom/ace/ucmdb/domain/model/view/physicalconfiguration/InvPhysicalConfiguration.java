package com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNepObject;

@Entity
@Table(name = "UCMDB_PHYSICAL_CONFIGURATION_VW")
public class InvPhysicalConfiguration extends InvNepObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String nodeId;
	private String typeCategory;
	private String description;
	private String itemValue;
	private String modelIdentifier;
	private String nodeType;
	private String nodeName;
	private String nodeObjectId;
	private String nodeIndex;
	private String partNumber;
	private String serialNumber;
	private String softwareVersion;
	private String technology;
	private String vendorName;
	private String siteId;
	private String versionId;
	private String zoneName;
	private String assetType;
	private String poNumber;

	private Integer cabinetIndex;
	private Integer shelfindex;
	private Integer slot;
	private Integer slotIndex;
	private Integer interfaceIndex;
	private String interfaceType;
	private String nodeState;
	private String sfpDescription;
	private String adminStatus;
	private String interfaceStatus;

	@Column(name = "NODE_ID", nullable = false) public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@PropertyUI(displayName = "Node Id", order = 0)
	@Column(name = "NODE_OBJECT_ID", nullable = false)
	public String getNodeObjectId() {
		return nodeObjectId;
	}

	public void setNodeObjectId(String nodeObjectId) {
		this.nodeObjectId = nodeObjectId;
	}

	@PropertyUI(displayName = "Node Name", order = 1)
	@Column(name = "NODE_NAME")
	public String getNodeName() {
		return nodeName;
	}

	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}

	@Column(name = "NODE_TYPE")
	public String getNodeType() {
		return nodeType;
	}

	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}

	public void setNodeIndex(String nodeIndex) {
		this.nodeIndex = nodeIndex;
	}

	@PropertyUI(displayName = "Node Index", order = 3)
	@Column(name = "NODE_INDEX")
	public String getNodeIndex() {
		return nodeIndex;
	}

	@Column(name = "SITE_ID")
	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}

	@Column(name = "TYPE_CATEGORY")
	public String getTypeCategory() {
		return typeCategory;
	}

	public void setTypeCategory(String typeCategory) {
		this.typeCategory = typeCategory;
	}

	@PropertyUI(displayName = "Item Value", order = 6)
	@Column(name = "ITEM_VALUE")
	public String getItemValue() {
		return itemValue;
	}

	public void setItemValue(String itemValue) {
		this.itemValue = itemValue;
	}

	@PropertyUI(displayName = "Serial Number", order = 7)
	@Column(name = "SERIAL_NUMBER")
	public String getSerialNumber() {
		return serialNumber;
	}

	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@PropertyUI(displayName = "Model Identifier", order = 8)
	@Column(name = "MODEL_IDENTIFIER")
	public String getModelIdentifier() {
		return modelIdentifier;
	}

	public void setModelIdentifier(String modelIdentifier) {
		this.modelIdentifier = modelIdentifier;
	}

	@PropertyUI(displayName = "Software Version", order = 9)
	@Column(name = "SOFTWARE_VERSION")
	public String getSoftwareVersion() {
		return softwareVersion;
	}

	public void setSoftwareVersion(String softwareVersion) {
		this.softwareVersion = softwareVersion;
	}

	@PropertyUI(displayName = "Description", order = 10)
	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@PropertyUI(displayName = "Part Number", order = 11)
	@Column(name = "PART_NUMBER")
	public String getPartNumber() {
		return partNumber;
	}

	public void setPartNumber(String partNumber) {
		this.partNumber = partNumber;
	}

	@PropertyUI(displayName = "Technologie", order = 12)
	@Column(name = "TECHNOLOGY")
	public String getTechnology() {
		return technology;
	}

	public void setTechnology(String technology) {
		this.technology = technology;
	}

	@PropertyUI(displayName = "Vendor Name", order = 13)
	@Column(name = "VENDOR_NAME")
	public String getVendorName() {
		return vendorName;
	}

	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}

	@Column(name = "ZONE_NAME")
	public String getZoneName() {
		return zoneName;
	}

	public void setZoneName(String zoneName) {
		this.zoneName = zoneName;
	}

	@Id
	@Override

	public String getId() {

		return id;
	}

	@PropertyUI(displayName = "Asset Type", order = 0)
	@Column(name = "ASSET_TYPE")
	public String getAssetType() {
		return assetType;
	}

	public void setAssetType(String assetType) {
		this.assetType = assetType;
	}

	@Column(name = "PO_NUMBER")
	public String getPoNumber() {
		return poNumber;
	}

	public void setPoNumber(String poNumber) {
		this.poNumber = poNumber;
	}

	@Column(name = "CABINETINDEX")
	public Integer getCabinetIndex() {
		return cabinetIndex;
	}

	public void setCabinetIndex(Integer cabinetIndex) {
		this.cabinetIndex = cabinetIndex;
	}
	@Column(name = "SHELFINDEX")
	public Integer getShelfindex() {
		return shelfindex;
	}

	public void setShelfindex(Integer shelfindex) {
		this.shelfindex = shelfindex;
	}
	@Column(name = "SLOT")
	public Integer getSlot() {
		return slot;
	}

	public void setSlot(Integer slot) {
		this.slot = slot;
	}
	@Column(name = "SLOTINDEX")
	public Integer getSlotIndex() {
		return slotIndex;
	}

	public void setSlotIndex(Integer slotIndex) {
		this.slotIndex = slotIndex;
	}

	@Column(name = "INTERFACEINDEX")
	public Integer getInterfaceIndex() {
		return interfaceIndex;
	}

	public void setInterfaceIndex(Integer interfaceIndex) {
		this.interfaceIndex = interfaceIndex;
	}

	@Column(name = "INTERFACETYPE")
	public String getInterfaceType() {
		return interfaceType;
	}

	public void setInterfaceType(String interfaceType) {
		this.interfaceType = interfaceType;
	}

	@Column(name = "NODESTATE")
	public String getNodeState() {
		return nodeState;
	}

	public void setNodeState(String nodeState) {
		this.nodeState = nodeState;
	}

	@Column(name = "SFPDESCRIPTION")
	public String getSfpDescription() {
		return sfpDescription;
	}

	public void setSfpDescription(String sfpDescription) {
		this.sfpDescription = sfpDescription;
	}

	@Column(name = "ADMINSTATUS")
	public String getAdminStatus() {
		return adminStatus;
	}

	public void setAdminStatus(String adminStatus) {
		this.adminStatus = adminStatus;
	}

	@Column(name = "INTERFACESTATUS")
	public String getInterfaceStatus() {
		return interfaceStatus;
	}

	public void setInterfaceStatus(String interfaceStatus) {
		this.interfaceStatus = interfaceStatus;
	}

	
	
}
