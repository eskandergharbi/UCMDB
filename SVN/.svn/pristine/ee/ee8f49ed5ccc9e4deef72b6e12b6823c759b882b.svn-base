package com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration;

import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.Where;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModelCabinetType;
import com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance.INodeCabinet;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNepObject;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;

@Entity
@Table(name = "UCMDB_PHYSICAL_CONFIGURATION_VW")
@Where(clause = "ASSET_TYPE = 'Cabinet'")
public class InvNodeCabinet extends InvNepObject implements INodeCabinet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String cabinetTypeId;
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
	private Integer numberRu;
	private Integer height;
	private Integer width;
	private String cabinetTypeCode;
	private String siteObjectId;
	private String siteName;

	@Transient
	private String cabinetType;
	private String nodeId;

	@Transient
	private TransientCabinet transientCabinet = new TransientCabinet();

	public InvNodeCabinet() {
		super();
	}

	public InvNodeCabinet(InvNode node, String cabinetIndex, EquipmentModelCabinetType cabinetType) {
		super();
		init(node, cabinetIndex, cabinetType);
	}

	public InvNodeCabinet(String id,String cabinetTypeId, String cabinetTypeCode, Integer numberRu, Integer height, Integer width,
			String versionId, String objectId, String nodeIndex, String nodeName, String typeCategory,
			String nodeType) {
		this.id=id;
		this.cabinetTypeId = cabinetTypeId;
		this.cabinetTypeCode = cabinetTypeCode;
		this.numberRu = numberRu;
		this.height = height;
		this.width = width;
		this.versionId = versionId;
		this.objectId = objectId;
		this.nodeIndex = nodeIndex;
		this.nodeName = nodeName;
		this.typeCategory = typeCategory;
		this.nodeType = nodeType;
	}

	public InvNodeCabinet init(InvNode node, String cabinetIndex, EquipmentModelCabinetType cabinetType) {
//		setShelfBeanMap(new TreeMap<String, ShelfBean>());
//		setCartRidgeBeanMap(new TreeMap<String, CartRidgeBean>());
		setNode(node);
		this.nodeIndex = cabinetIndex;
		this.cabinetType = cabinetType.getCabinetTypeCode();

		setNodeIndex(cabinetIndex.toString());
		setCabinetType(cabinetType.getCabinetTypeCode());
		if (node != null) {
			setNodeType(node.getNodeType().toString());
			setNodeId(node.getId());
			setCabinetTypeId(cabinetType.getCabinetTypeId());
			setHeight(cabinetType.getHeight());
			setWidth(cabinetType.getWidth());
			setCabinetTypeCode(this.cabinetType);

		}
		return this;
	}

	public void setNode(InvNode node) {
		transientCabinet.setNode(node);
	}
	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	
	@Column(name = "cabinettypeid", nullable = false)
	public String getCabinetTypeId() {
		return cabinetTypeId;
	}

	public void setCabinetTypeId(String cabinetTypeId) {
		this.cabinetTypeId = cabinetTypeId;
	}

	@Column(name = "NUMBERRU")
	public Integer getNumberRu() {
		return numberRu;
	}

	public void setNumberRu(Integer numberRu) {
		this.numberRu = numberRu;
	}

	@Column(name = "height")
	public Integer getHeight() {
		return height;
	}

	public void setHeight(Integer height) {
		this.height = height;
	}

	@Column(name = "width")
	public Integer getWidth() {
		return width;
	}

	public void setWidth(Integer width) {
		this.width = width;
	}

	@Column(name = "node_id", insertable = false, updatable = false)
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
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

	@PropertyUI(displayName = "Cabinet Description", order = 3)
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@PropertyUI(displayName = "Cabinet", order = 4)
	@Column(name = "NODE_INDEX")
	public String getNodeIndex() {
		return nodeIndex;
	}

	public void setNodeIndex(String nodeIndex) {
		this.nodeIndex = nodeIndex;
	}

	@PropertyUI(displayName = "Cabinet Type", order = 5)
	@Column(name = "NODE_TYPE")
	public String getNodeType() {
		return nodeType;
	}

	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}

	@PropertyUI(displayName = "Cabinet Manufacturer", order = 6)
	@Column(name = "VENDOR_NAME")
	public String getManufacturer() {
		return manufacturer;
	}

	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}

	@PropertyUI(displayName = "Cabinet Manufacturing Date", order = 7)
	@Column(name = "MANUFACTURE_DATE")
	public String getManufacturerDate() {
		return manufacturerDate;
	}

	public void setManufacturerDate(String manufacturerDate) {
		this.manufacturerDate = manufacturerDate;
	}

	@PropertyUI(displayName = "Cabinet Part Number", order = 8)
	@Column(name = "PART_NUMBER")
	public String getPartNumber() {
		return partNumber;
	}

	public void setPartNumber(String partNumber) {
		this.partNumber = partNumber;
	}

	@PropertyUI(displayName = "Cabinet SN", order = 9)
	@Column(name = "SERIAL_NUMBER")
	public String getSerialNumber() {
		return serialNumber;
	}

	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}

	@PropertyUI(displayName = "Cabinet Issue Number", order = 10)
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

	@Column(name = "versionid")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "CABINETTYPECODE")
	public String getCabinetTypeCode() {
		return cabinetTypeCode;
	}

	public void setCabinetTypeCode(String cabinetTypeCode) {
		this.cabinetTypeCode = cabinetTypeCode;
	}

	@Transient
	public String getCabinetType() {
		return cabinetType;
	}

	public void setCabinetType(String cabinetType) {
		this.cabinetType = cabinetType;
	}

	@Transient
	public TransientCabinet getTransientCabinet() {
		return transientCabinet;
	}

	public void setTransientCabinet(TransientCabinet transientCabinet) {
		this.transientCabinet = transientCabinet;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || getClass() != o.getClass())
			return false;
		InvNodeCabinet that = (InvNodeCabinet) o;
		return Objects.equals(id, that.id) && Objects.equals(cabinetTypeId, that.cabinetTypeId)
				&& Objects.equals(versionId, that.versionId);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, cabinetTypeId, versionId);
	}

	@Transient
	public String getKey() {
		return nodeIndex + "";
	}

//	@Override
//	public <T extends INodeShelf> Map<String, T> getNodeShelfs() {
//		// TODO Auto-generated method stub
//		return null;
//	}

	@Override
	@Transient
	public Integer getCabinetIndex() {
		// TODO Auto-generated method stub
		return Integer.parseInt(nodeIndex);
	}

	public void setCabinetIndex(Integer index) {

	}

	@Override
	@Transient
	public String getDimensionsAndWeight() {
		// TODO Auto-generated method stub
		return "";
	}

	public void setDimensionsAndWeight(String index) {

	}

	@Override
	@Transient
	public String getPowerConsumption() {
		// TODO Auto-generated method stub
		return "";
	}

	public void setPowerConsumption(String power) {

	}

	@Column(name = "SITE_ID")
	public String getSiteObjectId() {
		return siteObjectId;
	}

	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}
	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	
//	@Column(name = "XPERCENTAGE")
//	public Float getXPercentage() {
//	    return xPercentage;
//	}
//
//	public void setXPercentage(Float xPercentage) {
//	    this.xPercentage = xPercentage;
//	}
//
//	@Column(name = "YPERCENTAGE")
//	public Float getYPercentage() {
//	    return yPercentage;
//	}
//
//	public void setYPercentage(Float yPercentage) {
//	    this.yPercentage = yPercentage;
//	}
//
//	@Column(name = "WIDTHPERCENTAGE")
//	public Float getWidthPercentage() {
//	    return widthPercentage;
//	}
//
//	public void setWidthPercentage(Float widthPercentage) {
//	    this.widthPercentage = widthPercentage;
//	}
//
//	@Column(name = "HEIGHTPERCENTAGE")
//	public Float getHeightPercentage() {
//	    return heightPercentage;
//	}
//
//	public void setHeightPercentage(Float heightPercentage) {
//	    this.heightPercentage = heightPercentage;
//	}
//
//	@Column(name = "FROMRU")
//	public Integer getFromRu() {
//	    return fromRu;
//	}
//
//	public void setFromRu(Integer fromRu) {
//	    this.fromRu = fromRu;
//	}
//
//	@Column(name = "TORU")
//	public Integer getToRu() {
//	    return toRu;
//	}
//
//	public void setToRu(Integer toRu) {
//	    this.toRu = toRu;
//	}
//
//	@Column(name = "CAPTION")
//	public String getCaption() {
//	    return caption;
//	}
//
//	public void setCaption(String caption) {
//	    this.caption = caption;
//	}
//
//	@Column(name = "NUMBERRU", insertable = false, updatable = false)
//	public Integer getNumRuCabinetType() {
//	    return numRuCabinetType;
//	}
//
//	public void setNumRuCabinetType(Integer numRuCabinetType) {
//	    this.numRuCabinetType = numRuCabinetType;
//	}
//
//	@Column(name = "STARTRUINDEX")
//	public Integer getStartRuIndex() {
//	    return startRuIndex;
//	}
//
//	public void setStartRuIndex(Integer startRuIndex) {
//	    this.startRuIndex = startRuIndex;
//	}
	
	

}
