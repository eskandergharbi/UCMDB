package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "NE_VIEW")
public class InvNetworkElement extends NepObject {

	private static final long serialVersionUID = -3363949279594896058L;
	private String versionId;
	private String nodeName;
	private PossibleNodeType nodeType;
	private String objectId;
	private String siteObjectId;
	private String siteName;
	private String model;
	private String siteId;
	private Double latitude;
	private Double longitude;
	private String defaultBoardType;
	private String typeName;
    private String manufacturer;
    private String netStatusName;
    private String typeCategory;
    
    private String zoneName;
    
	private String exchangeCode;
	private String typeId;
	private String parentnode;
    
    public InvNetworkElement() {
 	}
	public InvNetworkElement(String name, PossibleNodeType nodeType) {
		this.nodeName=name;
		this.nodeType=nodeType ;
 	}

	@Id
	@Column(name = "NODE_ID")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "Node Name", order = 0)
	@Column(name = "NAME")
	public String getNodeName() {
		return nodeName;
	}

	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}

	@PropertyUI(displayName = "Node Type", order = 1)
	@Column(name = "NODE_TYPE")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	@PropertyUI(displayName = "Node ID", order = 2)
	public String getObjectId() {
		return objectId;
	}

	@PropertyUI(displayName = "Site ID", order = 3)
	@Column(name = "SITE_OBJECTID")
	public String getSiteObjectId() {
		return siteObjectId;
	}

	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}

	@PropertyUI(displayName = "Site Name", order = 4)
	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "MODEL")
	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	@Column(name = "SITEID")
	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}

	@Column(name = "LATITUDE")
	public Double getLatitude() {
		return latitude;
	}

	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}

	@Column(name = "LONGITUDE")
	public Double getLongitude() {
		return longitude;
	}

	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}

	@Column(name = "DEFAULTBOARDTYPE")
	public String getDefaultBoardType() {
		return defaultBoardType;
	}

	public void setDefaultBoardType(String defaultBoardType) {
		this.defaultBoardType = defaultBoardType;
	}

	@Column(name = "TYPE_NAME")
	public String getTypeName() {
 		return typeName;
	}
	public void setTypeName(String catalogTypeName) {
		this.typeName = catalogTypeName;
	}
	
	@Column(name = "MANUFACTURER")
	public String getManufacturer() {
		return manufacturer;
	}
	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}
	@Column(name = "STATUS_NAME")
	public String getNetStatusName() {
		return netStatusName;
	}
	public void setNetStatusName(String netStatusName) {
		this.netStatusName = netStatusName;
	}
	
	@Column(name = "ZONE_NAME")
	public String getZoneName() {
		return zoneName;
	}
	public void setZoneName(String zoneName) {
		this.zoneName = zoneName;
	}
	
	@Column(name = "TYPECATEGORY")
	public String getTypeCategory() {
		return typeCategory;
	}
	public void setTypeCategory(String typeCategory) {
		this.typeCategory = typeCategory;
	}
	@Column(name = "EXC_CODE")
	public String getExchangeCode() {
 		return exchangeCode;
	}
	public void setExchangeCode(String exchangeCode) {
		this.exchangeCode = exchangeCode;
	}
	public InvNode  toInvNode() {
		
		InvNode invNode=new InvNode();
		invNode.setName(getNodeName());
		invNode.setObjectId(getObjectId());
		invNode.setNodeType(getNodeType());
		invNode.setId(getId());
		invNode.setTypeName(getTypeName());
		invNode.setSiteId(getSiteId());
		invNode.setSiteName(getSiteName());
		invNode.setSiteObjectId(getSiteObjectId());
		return invNode;
	}
	
	@Override
	public String toString() {
		return getNodeName();
	}
	@Column(name = "TYPEID")
	public String getTypeId() {
		return typeId;
	}
	public void setTypeId(String typeId) {
		this.typeId = typeId;
	}
	@Column(name = "PARENTNODE")
	public String getParentnode() {
		return parentnode;
	}
	public void setParentnode(String parentnode) {
		this.parentnode = parentnode;
	}
	
}
