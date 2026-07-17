package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;

@Entity
@Table(name = "SITE_COMPONENT_VW")
public class InvSiteComponent extends InvNode{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1759269136408083301L;
	private String manufacturer;
	private String priority;
	private String versionId;
	private String nodeTypeCategory;
	private Float longitude;
	private Float latitude;
	private String area;
	private String model;
	private String areaWilayat;
	private String region;
	private LocalDateTime onAirDate;
	private String neType;
	private String parentLocIdx;
	private String managedBy;
	private String family;
	private String domain;
	private String technology;
	private String status;
	private String deletedBy;
	private LocalDateTime deletedDate;
	private String coLocated;
	private String availability;
	private String objectId;
	private String siteId;
	private String siteObjectId;
	private String siteName;
	

	@Id
	@Column(name = "node_id")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "Node Name", order = 2)
	@Column(name = "NODE_NAME")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@PropertyUI(displayName = "Node Type", order = 3)
	@Column(name = "NODE_TYPE")
	public String getTypeName() {
		return typeName;
	}

	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}
	
	@PropertyUI(displayName = "Node ID", order = 4)
	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	
	@PropertyUI(displayName = "Ne Type", order = 5)
	@Column(name = "NE_TYPE")
	public String getNeType() {
		return neType;
	}

	public void setNeType(String neType) {
		this.neType = neType;
	}

	@PropertyUI(displayName = "Parent Node", order = 6)
	@Column(name = "PARENT_NODE")
	public String getParentNodeObjectId() {
		return parentNodeObjectId;
	}
	
	public void setParentNodeObjectId(String objId) {
		this.parentNodeObjectId = objId;
	}
	@Column(name = "SITE_ID")
	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}
	
	@PropertyUI(displayName = "Site Id", order = 0)
	@Column(name = "SITE_OBJECTID")
	public String getSiteObjectId() {
		return siteObjectId;
	}

	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}
	
	@PropertyUI(displayName = "Site Name", order = 1)
	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public void setArea(String area) {
		this.area = area;
	}
	

	@PropertyUI(displayName = "Area", order = 7)
	public String getArea() {
		return area;
	}
	
	@PropertyUI(displayName = "Wilayat", order = 8)
	@Column(name = "AREA_WILAYAT")
	public String getAreaWilayat() {
		return areaWilayat;
	}
	
	@PropertyUI(displayName = "Region", order = 9)
	public String getRegion() {
		return region;
	}


	public void setAreaWilayat(String areaWilayat) {
		this.areaWilayat = areaWilayat;
	}

	public void setRegion(String region) {
		this.region = region;
	}

	@PropertyUI(displayName = "Vendor", order = 10)
	@Column(name = "VENDOR")
	public String getManufacturer() {
		return manufacturer;
	}
	
	@PropertyUI(displayName = "Node Type Model", order = 11)
	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}
	
	@PropertyUI(displayName = "Type Category", order = 12)
	@Column(name = "TYPE_CATEGORY")
	public String getNodeTypeCategory() {
		return nodeTypeCategory;
	}
	
	@PropertyUI(displayName = "Family", order = 13)
	public String getFamily() {
		return family;
	}

	public void setFamily(String family) {
		this.family = family;
	}

	@PropertyUI(displayName = "Parent Hub Site", order = 14)
	@Column(name = "PARENT_HUB_SITE")
	public String getParentLocIdx() {
		return parentLocIdx;
	}

	public void setParentLocIdx(String parentLocIdx) {
		this.parentLocIdx = parentLocIdx;
	}

	@PropertyUI(displayName = "Managed By", order = 15)
	@Column(name = "SITE_MANAGEDBY")
	public String getManagedBy() {
		return managedBy;
	}

	public void setManagedBy(String managedBy) {
		this.managedBy = managedBy;
	}

	@PropertyUI(displayName = "Site Priority", order = 23)
	@Column(name = "SITE_PRIORITY")
	public String getPriority() {
		return priority;
	}

	@PropertyUI(displayName = "On Aucmdb.view.tab.site1ir Date", order = 22)
	@Column(name = "SITE_ON_AIR_DATE")
	public LocalDateTime getOnAirDate() {
		return onAirDate;
	}

	public void setOnAirDate(LocalDateTime onAirDate) {
		this.onAirDate = onAirDate;
	}
	
	@PropertyUI(displayName = "Node Status", order = 16)
	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@PropertyUI(displayName = "Technology", order = 17)
	public String getTechnology() {
		return technology;
	}

	public void setTechnology(String technology) {
		this.technology = technology;
	}
	
	@PropertyUI(displayName = "Domain", order = 18)
	public String getDomain() {
		return domain;
	}

	public void setDomain(String domain) {
		this.domain = domain;
	}

	@PropertyUI(displayName = "Longitude", order = 24)
	@Column(name = "SITE_LONGITUDE")
	public Float getLongitude() {
		return longitude;
	}

	public void setLongitude(Float longitude) {
		this.longitude = longitude;
	}

	@PropertyUI(displayName = "Latitude", order = 25)
	@Column(name = "SITE_LATITUDE")
	public Float getLatitude() {
		return latitude;
	}

	@PropertyUI(displayName = "Deleted By", order = 19)
	@Column(name = "DELETED_BY")
	public String getDeletedBy() {
		return deletedBy;
	}

	public void setDeletedBy(String deletedBy) {
		this.deletedBy = deletedBy;
	}

	@PropertyUI(displayName = "Co-Located", order = 20)
	@Column(name = "CO_LOCATED")
	public String getCoLocated() {
		return coLocated;
	}

	public void setCoLocated(String coLocated) {
		this.coLocated = coLocated;
	}

	@PropertyUI(displayName = "Nep Ne Availability", order = 21)
	@Column(name = "NEP_NE_AVAILABILITY" )
	public String getAvailability() {
		return availability;
	}

	public void setAvailability(String availability) {
		this.availability = availability;
	}

	@PropertyUI(displayName = "Deleted Date", order = 26)
	@Column(name = "DELETED_DATE")
	public LocalDateTime getDeletedDate() {
		return deletedDate;
	}

	public void setDeletedDate(LocalDateTime deletedDate) {
		this.deletedDate = deletedDate;
	}
	
	public void setLatitude(Float latitude) {
		this.latitude = latitude;
	}


	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}


	public void setNodeTypeCategory(String nodeTypeCategory) {
		this.nodeTypeCategory = nodeTypeCategory;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Override
	public String getSubNetStatus() {
		// TODO Auto-generated method stub
		return super.getSubNetStatus();
	}
	
	@Column(name = "SITE_NET_STATUS")
	@Override
	public String getNetStatus() {
		// TODO Auto-generated method stub
		return super.getNetStatus();
	}
	
}
