package com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.Immutable;
import org.hibernate.annotations.Where;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNepObject;

@Entity
@Table(name = "UCMDB_PHYSICAL_CONFIGURATION_VW")
@Where(clause = "ASSET_TYPE = 'Shelf'")
@Immutable
public class InvNodeShelf extends InvNepObject{

	/**
	 * 
	 */
	private static final long serialVersionUID = 8750823476425000226L;
	private String versionId;
	private String objectId;
	private String nodeName;
	private String assetType;
	private String description;
	private String nodeIndex;
	private String nodeType;
	private String manufacturer;
	private String manufacturerDate;
	private String partNumber;
	private String serialNumber;
	private Long issueNumber;
	private String typeCategory;
	private int startRu;
	private int cabinetIndex;
	private String nodeId;
	private Integer shelfIndex;
	private String shelfTypeCode;
	private String siteObjectId;
	
	

	@Id
	@Column(name = "id", nullable = false)
	@Override
	public String getId() {
		return super.getId();
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@PropertyUI(displayName = "Node Name", order = 0)
	@Column(name = "NODE_NAME")
	public String getNodeName() {
		return nodeName;
	}

	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}
	
	@PropertyUI(displayName = "Object ID", order = 1)
	@Column(name = "NODE_OBJECT_ID")
	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	

	@PropertyUI(displayName = "Asset Type", order = 2)
	@Column(name = "ASSET_TYPE")
	public String getAssetType() {
		return assetType;
	}

	public void setAssetType(String assetType) {
		this.assetType = assetType;
	}

	@PropertyUI(displayName = "Shelf Description", order = 3)
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@PropertyUI(displayName = "Cabinet", order = 4)
	public int getCabinetIndex() {
		return cabinetIndex;
	}

	public void setCabinetIndex(int cabinetIndex) {
		this.cabinetIndex = cabinetIndex;
	}

	@PropertyUI(displayName = "Shelf", order = 5)
	@Column(name = "NODE_INDEX")
	public String getNodeIndex() {
		return nodeIndex;
	}

	public void setNodeIndex(String nodeIndex) {
		this.nodeIndex = nodeIndex;
	}

	@PropertyUI(displayName = "Shelf Type", order = 6)
	@Column(name = "NODE_TYPE")
	public String getNodeType() {
		return nodeType;
	}

	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}

	@PropertyUI(displayName = "RU Index", order = 7)
	public int getStartRu() {
		return startRu;
	}

	public void setStartRu(int startRu) {
		this.startRu = startRu;
	}

	@PropertyUI(displayName = "Shelf Manufacturer", order = 8)
	@Column(name = "VENDOR_NAME")
	public String getManufacturer() {
		return manufacturer;
	}

	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}

	@PropertyUI(displayName = "Shelf Manufacturing Date", order = 9)
	@Column(name = "MANUFACTURE_DATE")
	public String getManufacturerDate() {
		return manufacturerDate;
	}

	public void setManufacturerDate(String manufacturerDate) {
		this.manufacturerDate = manufacturerDate;
	}

	@PropertyUI(displayName = "Shelf Part Number", order = 10)
	@Column(name = "PART_NUMBER")
	public String getPartNumber() {
		return partNumber;
	}

	public void setPartNumber(String partNumber) {
		this.partNumber = partNumber;
	}

	@PropertyUI(displayName = "Shelf SN", order = 11)
	@Column(name = "SERIAL_NUMBER")
	public String getSerialNumber() {
		return serialNumber;
	}

	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}

	@PropertyUI(displayName = "Shelf Issue Number", order = 12)
	public Long getIssueNumber() {
		return issueNumber;
	}

	public void setIssueNumber(Long issueNumber) {
		this.issueNumber = issueNumber;
	}

	@PropertyUI(displayName = "Type Category", order = 13)
	@Column(name = "TYPE_CATEGORY")
	public String getTypeCategory() {
		return typeCategory;
	}

	public void setTypeCategory(String typeCategory) {
		this.typeCategory = typeCategory;
	}
	@Column(name = "NODE_ID")
	public String getNodeId() {
		return nodeId;
	}
	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "SHELFINDEX")
	public Integer getShelfIndex() {
		return shelfIndex;
	}

	public void setShelfIndex(Integer shelfIndex) {
		this.shelfIndex = shelfIndex;
	}

	@Column(name = "MODEL_IDENTIFIER")
	public String getShelfTypeCode() {
		return shelfTypeCode;
	}

	public void setShelfTypeCode(String shelfTypeCode) {
		this.shelfTypeCode = shelfTypeCode;
	}

	@Column(name = "SITE_ID")
	public String getSiteObjectId() {
		return siteObjectId;
	}

	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}

	@Transient
	public String getElementAdditionalInfoKey() {
		return "";
	}
	public void setElementAdditionalInfoKey(String x) {
	}
}
