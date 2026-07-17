package com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNepObject;

@Entity
@Table(name = "UCMDB_NODE_BOARD_VW")
public class InvBoard extends InvNepObject{

	/**
	 *
	 */
	private static final long serialVersionUID = -7049394293460296461L;

	private String versionId;
	private String objectId;
	private String nodeId;
	private String nodeName;
	private String assetType;
	private String description;
	private String nodeIndex;
	private String nodeType;
	private String manufacturer;
	private String manufacturerDate;
	private String serialNumber;
	private Long issueNumber;
	private String typeCategory;
	private String boardCaption;
	private String xpicBoardId;
	private String protectionBoardId;
	private boolean supportPmp = false;
	private String boardTypeCode;
	private String boardTypeId;
	private String terminalId;
	private int cabinetIndex;
	private int slotIndex;
	private String caption;
	private String farEndId;
	private String model;
	private String partNumber;
	private int shelfIndex;
	private Integer boardIndexOnSlot;
	private String dumpsSerialNumber;
	
	

	@Override
	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return this.id;
	}

	@Override
	public void setId(String id) {
		this.id = id;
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

	@PropertyUI(displayName = "Board Description", order = 3)
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@PropertyUI(displayName = "Board", order = 4)
	@Column(name = "NODE_INDEX")
	public String getNodeIndex() {
		return nodeIndex;
	}

	public void setNodeIndex(String nodeIndex) {
		this.nodeIndex = nodeIndex;
	}

	@PropertyUI(displayName = "Board Type", order = 5)
	@Column(name = "NODE_TYPE")
	public String getNodeType() {
		return nodeType;
	}

	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}

	@PropertyUI(displayName = "Board Manufacturer", order = 6)
	@Column(name = "VENDOR_NAME")
	public String getManufacturer() {
		return manufacturer;
	}

	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}

	@PropertyUI(displayName = "Board Manufacturing Date", order = 7)
	@Column(name = "MANUFACTURE_DATE")
	public String getManufacturerDate() {
		return manufacturerDate;
	}

	public void setManufacturerDate(String manufacturerDate) {
		this.manufacturerDate = manufacturerDate;
	}


	@PropertyUI(displayName = "Board SN", order = 9)
	@Column(name = "SERIAL_NUMBER")
	public String getSerialNumber() {
		return serialNumber;
	}

	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}

	@PropertyUI(displayName = "Board Issue Number", order = 10)
	public Long getIssueNumber() {
		return issueNumber;
	}

	public void setIssueNumber(Long issueNumber) {
		this.issueNumber = issueNumber;
	}

	@PropertyUI(displayName = "Type Category", order = 11)
	@Column(name = "TYPE_CATEGORY")
	public String getTypeCategory() {
		return typeCategory;
	}

	public void setTypeCategory(String typeCategory) {
		this.typeCategory = typeCategory;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	@Column(name = "NODE_ID")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "BOARD_CAPTION")
	public String getBoardCaption() {
		return boardCaption;
	}

	public void setBoardCaption(String boardCaption) {
		this.boardCaption = boardCaption;
	}
	@Column(name = "xpicboardId")
	public String getXpicBoardId() {
		return xpicBoardId;
	}

	public void setXpicBoardId(String xpicBoardId) {
		this.xpicBoardId = xpicBoardId;
	}
	@Column(name = "protectionboardId")
	public String getProtectionBoardId() {
		return protectionBoardId;
	}

	public void setProtectionBoardId(String protectionBoardId) {
		this.protectionBoardId = protectionBoardId;
	}
	@Column(name="ispmp")
	public boolean isSupportPmp() {
		return supportPmp;
	}

	public void setSupportPmp(boolean isPMP) {
		this.supportPmp = isPMP;
	}
	@Column(name="model_identifier")
	public String getBoardTypeCode() {
		return boardTypeCode;
	}

	public void setBoardTypeCode(String boardTypeCode) {
		this.boardTypeCode = boardTypeCode;
	}
	@Column(name="model_identifier_id")
	public String getBoardTypeId() {
		return boardTypeId;
	}

	public void setBoardTypeId(String boardTypeId) {
		this.boardTypeId = boardTypeId;
	}

	@Column(name = "TerminalId")
	public String getTerminalId() {
		return terminalId;
	}

	public void setTerminalId(String terminalId) {
		this.terminalId = terminalId;
	}

	@Column(name = "CABINETINDEX")
	public int getCabinetIndex() {
		return cabinetIndex;
	}

	public void setCabinetIndex(int cabinetIndex) {
		this.cabinetIndex = cabinetIndex;
	}

	@Column(name = "SLOTINDEX")
	public int getSlotIndex() {
		return slotIndex;
	}

	public void setSlotIndex(int slotIndex) {
		this.slotIndex = slotIndex;
	}

	@Column(name = "CAPTION")
	public String getCaption() {
		return caption;
	}

	public void setCaption(String caption) {
		this.caption = caption;
	}

	@Column(name = "FARENDID")
	public String getFarEndId() {
		return farEndId;
	}

	public void setFarEndId(String farEndId) {
		this.farEndId = farEndId;
	}

	@Column(name = "MODEL")
	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	@Column(name = "PART_NUMBER")
	public String getPartNumber() {
		return partNumber;
	}

	public void setPartNumber(String partNumber) {
		this.partNumber = partNumber;
	}

	@Column(name = "SHELFINDEX")
	public int getShelfIndex() {
		return shelfIndex;
	}

	public void setShelfIndex(int shelfIndex) {
		this.shelfIndex = shelfIndex;
	}

	@Column(name = "BOARDINDEXONSLOT")
	public Integer getBoardIndexOnSlot() {
		return boardIndexOnSlot;
	}

	public void setBoardIndexOnSlot(Integer boardIndexOnSlot) {
		this.boardIndexOnSlot = boardIndexOnSlot;
	}

	@Column(name = "DUMPS_SERIAL_NUMBER")
	public String getDumpsSerialNumber() {
		return dumpsSerialNumber;
	}
	
	public void setDumpsSerialNumber(String dumpsSerialNumber) {
		this.dumpsSerialNumber = dumpsSerialNumber;
	}
}
