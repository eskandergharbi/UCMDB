package com.nettom.ace.ucmdb.domain.model.network;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.nettom.ace.ucmdb.domain.model.Followed;
import javax.persistence.Transient;

public class UcmdbSiteComponent extends Followed implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -8447702988991062817L;
	
	private String idNpt; 
	private String nodeName;
	private String nodeType;
	private String nodeId;
	private String neType;
	private String parentNode;
	private String siteId;
	private String siteName;
	private String area;
	private String wilayat;
	private String region;
	private String vendor;
	private String nodeTypeModel;
	private String nodeTypeCategory;
	private String family;
	private String parentHubSiteName;
	private String managedBy;
	private String sitePriority;
	private String onAirDate;
	private String siteStatus;
	private String nepNeAvailability;
	private String deletedBy;
	private LocalDateTime deletedDate;
	private String versionId;
	private String physicalId;
	private String comments;
	private String technology;
	private String domain;
	private String TXmedium;
	private String northBoundTxType;
	private String totalNumberofPhysicalSitesConnected;
	private String totalNumberofLinks;
	private String farEndSiteIDs;
	private String noOf1Plus1Links;
	private String ringDetails;
	private String northBound;
	private String coLocated;
	private String MSANGPONID;
	private String RANID;
	private String powerType;
	private String batteryBackupStatus;
	private String engineer;
	private Double latitude;
	private Double longitude;
	private String sitetype;
	private String towerType;
	private String towerHeight;
	private String colocOtherOperator;
	private String indoorOutdoor;
	private String access;
	private String keyRequired;
	private String keyLocation;
	private String remarks;
	private String KMfromHublocation;
	private String dataOwner;
	private String siteClassification;
	private UcmdbSiteComponentType nepSiteComponentType;
	
	public UcmdbSiteComponent() {
		super();
	}
	
	public String getIdNpt() {
		return idNpt;
	}
	public void setIdNpt(String idNpt) {
		this.idNpt = idNpt;
	}
	public String getNodeName() {
		return nodeName;
	}
	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}
	public String getNodeType() {
		return nodeType;
	}
	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}
	public String getNodeId() {
		return nodeId;
	}
	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}
	public String getNeType() {
		return neType;
	}
	public void setNeType(String neType) {
		this.neType = neType;
	}
	public String getParentNode() {
		return parentNode;
	}
	public void setParentNode(String parentNode) {
		this.parentNode = parentNode;
	}
	public String getSiteId() {
		return siteId;
	}
	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}
	public String getSiteName() {
		return siteName;
	}
	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}
	public String getArea() {
		return area;
	}
	public void setArea(String area) {
		this.area = area;
	}
	public String getWilayat() {
		return wilayat;
	}
	public void setWilayat(String wilayat) {
		this.wilayat = wilayat;
	}
	public String getRegion() {
		return region;
	}
	public void setRegion(String region) {
		this.region = region;
	}
	public String getVendor() {
		return vendor;
	}
	public void setVendor(String vendor) {
		this.vendor = vendor;
	}
	public String getNodeTypeModel() {
		return nodeTypeModel;
	}
	public void setNodeTypeModel(String nodeTypeModel) {
		this.nodeTypeModel = nodeTypeModel;
	}
	public String getNodeTypeCategory() {
		return nodeTypeCategory;
	}
	public void setNodeTypeCategory(String nodeTypeCategory) {
		this.nodeTypeCategory = nodeTypeCategory;
	}
	public String getFamily() {
		return family;
	}
	public void setFamily(String family) {
		this.family = family;
	}
	public String getParentHubSiteName() {
		return parentHubSiteName;
	}
	public void setParentHubSiteName(String parentHubSiteName) {
		this.parentHubSiteName = parentHubSiteName;
	}
	public String getManagedBy() {
		return managedBy;
	}
	public void setManagedBy(String managedBy) {
		this.managedBy = managedBy;
	}
	public String getSitePriority() {
		return sitePriority;
	}
	public void setSitePriority(String sitePriority) {
		this.sitePriority = sitePriority;
	}
	public String getOnAirDate() {
		return onAirDate;
	}
	public void setOnAirDate(String onAirDate) {
		this.onAirDate = onAirDate;
	}
	public String getSiteStatus() {
		return siteStatus;
	}
	public void setSiteStatus(String siteStatus) {
		this.siteStatus = siteStatus;
	}
	public String getNepNeAvailability() {
		return nepNeAvailability;
	}
	public void setNepNeAvailability(String nepNeAvailability) {
		this.nepNeAvailability = nepNeAvailability;
	}
	public String getDeletedBy() {
		return deletedBy;
	}
	public void setDeletedBy(String deletedBy) {
		this.deletedBy = deletedBy;
	}
	public LocalDateTime getDeletedDate() {
		return deletedDate;
	}
	public void setDeletedDate(LocalDateTime deletedDate) {
		this.deletedDate = deletedDate;
	}
	public String getVersionId() {
		return versionId;
	}
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	public String getPhysicalId() {
		return physicalId;
	}
	public void setPhysicalId(String physicalId) {
		this.physicalId = physicalId;
	}
	public String getComments() {
		return comments;
	}
	public void setComments(String comments) {
		this.comments = comments;
	}
	public String getTechnology() {
		return technology;
	}
	public void setTechnology(String technology) {
		this.technology = technology;
	}
	public String getDomain() {
		return domain;
	}
	public void setDomain(String domain) {
		this.domain = domain;
	}
	public String getTXmedium() {
		return TXmedium;
	}
	public void setTXmedium(String tXmedium) {
		TXmedium = tXmedium;
	}
	public String getNorthBoundTxType() {
		return northBoundTxType;
	}
	public void setNorthBoundTxType(String northBoundTxType) {
		this.northBoundTxType = northBoundTxType;
	}
	public String getTotalNumberofPhysicalSitesConnected() {
		return totalNumberofPhysicalSitesConnected;
	}
	public void setTotalNumberofPhysicalSitesConnected(String totalNumberofPhysicalSitesConnected) {
		this.totalNumberofPhysicalSitesConnected = totalNumberofPhysicalSitesConnected;
	}
	public String getTotalNumberofLinks() {
		return totalNumberofLinks;
	}
	public void setTotalNumberofLinks(String totalNumberofLinks) {
		this.totalNumberofLinks = totalNumberofLinks;
	}
	public String getFarEndSiteIDs() {
		return farEndSiteIDs;
	}
	public void setFarEndSiteIDs(String farEndSiteIDs) {
		this.farEndSiteIDs = farEndSiteIDs;
	}
	public String getNoOf1Plus1Links() {
		return noOf1Plus1Links;
	}
	public void setNoOf1Plus1Links(String noOf1Plus1Links) {
		this.noOf1Plus1Links = noOf1Plus1Links;
	}
	public String getRingDetails() {
		return ringDetails;
	}
	public void setRingDetails(String ringDetails) {
		this.ringDetails = ringDetails;
	}
	public String getNorthBound() {
		return northBound;
	}
	public void setNorthBound(String northBound) {
		this.northBound = northBound;
	}
	public String getCoLocated() {
		return coLocated;
	}
	public void setCoLocated(String coLocated) {
		this.coLocated = coLocated;
	}
	public String getMSANGPONID() {
		return MSANGPONID;
	}
	public void setMSANGPONID(String mSANGPONID) {
		MSANGPONID = mSANGPONID;
	}
	public String getRANID() {
		return RANID;
	}
	public void setRANID(String rANID) {
		RANID = rANID;
	}
	public String getPowerType() {
		return powerType;
	}
	public void setPowerType(String powerType) {
		this.powerType = powerType;
	}
	public String getBatteryBackupStatus() {
		return batteryBackupStatus;
	}
	public void setBatteryBackupStatus(String batteryBackupStatus) {
		this.batteryBackupStatus = batteryBackupStatus;
	}
	public String getEngineer() {
		return engineer;
	}
	public void setEngineer(String engineer) {
		this.engineer = engineer;
	}
	public Double getLatitude() {
		return latitude;
	}
	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}
	public Double getLongitude() {
		return longitude;
	}
	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}
	public String getSitetype() {
		return sitetype;
	}
	public void setSitetype(String sitetype) {
		this.sitetype = sitetype;
	}
	public String getTowerType() {
		return towerType;
	}
	public void setTowerType(String towerType) {
		this.towerType = towerType;
	}
	public String getTowerHeight() {
		return towerHeight;
	}
	public void setTowerHeight(String towerHeight) {
		this.towerHeight = towerHeight;
	}
	public String getColocOtherOperator() {
		return colocOtherOperator;
	}
	public void setColocOtherOperator(String colocOtherOperator) {
		this.colocOtherOperator = colocOtherOperator;
	}
	public String getIndoorOutdoor() {
		return indoorOutdoor;
	}
	public void setIndoorOutdoor(String indoorOutdoor) {
		this.indoorOutdoor = indoorOutdoor;
	}
	public String getAccess() {
		return access;
	}
	public void setAccess(String access) {
		this.access = access;
	}
	public String getKeyRequired() {
		return keyRequired;
	}
	public void setKeyRequired(String keyRequired) {
		this.keyRequired = keyRequired;
	}
	public String getKeyLocation() {
		return keyLocation;
	}
	public void setKeyLocation(String keyLocation) {
		this.keyLocation = keyLocation;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getKMfromHublocation() {
		return KMfromHublocation;
	}
	public void setKMfromHublocation(String kMfromHublocation) {
		KMfromHublocation = kMfromHublocation;
	}
	public String getDataOwner() {
		return dataOwner;
	}
	public void setDataOwner(String dataOwner) {
		this.dataOwner = dataOwner;
	}
	public String getSiteClassification() {
		return siteClassification;
	}
	public void setSiteClassification(String siteClassification) {
		this.siteClassification = siteClassification;
	}
	@Transient
	public String getKey() {
		return nodeType + "_" + nodeId + "_" + nodeName;
	}
	
	public enum NepNeAvailability{
		Available, NotAvailable;
		public String toString() {
			if(this == Available)
				return "Available";
			return "Not Available";
		}
	}
	
	public enum UcmdbSiteComponentType {
		TelecomNodeBean, PassiveNode, NptObject, Deleted;
		public String toString() {
			return this.name();
		}
	}
	
	public UcmdbSiteComponentType getNepSiteComponentType() {
		return nepSiteComponentType;
	}

	public void setUcmdbSiteComponentType(UcmdbSiteComponentType nepSiteComponentType) {
		this.nepSiteComponentType = nepSiteComponentType;
	}

}
