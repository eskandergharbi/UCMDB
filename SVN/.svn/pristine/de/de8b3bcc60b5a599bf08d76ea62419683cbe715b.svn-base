package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "SITECOMPONENT")
public class SiteComponent extends Followed /** play the double role CacheEntity and PersistentEntity */
{

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private String nodeName;
	private String nodeType;
	private String nodeId;
	private String type;
	private String parentNode;
	private String siteId;
	private String siteName;
	private String zone;
	private String manufacturer;
	private String nodeTypeModel;
	private String parentHubSiteName;
	private String managedBy;
	private String sitePriority;
	private String onAirDate;
	private String nepStatus;
	private NepNeAvailability nepNeAvailability;
	private String deletedBy;
	private LocalDateTime deletedDate;
	private String versionId;
	private String nodeTypeCategory;
	private String family;

	public enum NepNeAvailability {
		Available, NotAvailable;

		public String toString() {
			if (this == Available)
				return "Available";
			return "Not Available";
		}
	}

	@Id
	@Column(name = "SiteComponentID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "NodeName")
	public String getNodeName() {
		return nodeName;
	}

	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}

	@Column(name = "NodeType")
	public String getNodeType() {
		return nodeType;
	}

	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}

	@Column(name = "NodeId")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "Type")
	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	@Column(name = "ParentNode")
	public String getParentNode() {
		return parentNode;
	}

	public void setParentNode(String parentNode) {
		this.parentNode = parentNode;
	}

	@Column(name = "SiteId")
	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}

	@Column(name = "SiteName")
	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	@Column(name = "Zone")
	public String getZone() {
		return zone;
	}

	public void setZone(String zone) {
		this.zone = zone;
	}

	@Column(name = "Manufacturer")
	public String getManufacturer() {
		return manufacturer;
	}

	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}

	@Column(name = "NodeTypeModel")
	public String getNodeTypeModel() {
		return nodeTypeModel;
	}

	public void setNodeTypeModel(String nodetypeModel) {
		this.nodeTypeModel = nodetypeModel;
	}

	@Column(name = "ParenthubSiteName")
	public String getParentHubSiteName() {
		return parentHubSiteName;
	}

	public void setParentHubSiteName(String parenthubSiteName) {
		this.parentHubSiteName = parenthubSiteName;
	}

	@Column(name = "ManagedBy")
	public String getManagedBy() {
		return managedBy;
	}

	public void setManagedBy(String managedBy) {
		this.managedBy = managedBy;
	}

	@Column(name = "SitePriority")
	public String getSitePriority() {
		return sitePriority;
	}

	public void setSitePriority(String sitePriority) {
		this.sitePriority = sitePriority;
	}

	@Column(name = "OnAirDate")
	public String getOnAirDate() {
		return onAirDate;
	}

	public void setOnAirDate(String onAirDate) {
		this.onAirDate = onAirDate;
	}

	@Column(name = "NepStatus")
	public String getNepStatus() {
		return nepStatus;
	}

	public void setNepStatus(String nepStatus) {
		this.nepStatus = nepStatus;
	}

	@Transient
	public NepNeAvailability getNepNeAvailability() {
		return nepNeAvailability;
	}

	public void setNepNeAvailability(NepNeAvailability nepNeAvailability) {
		this.nepNeAvailability = nepNeAvailability;
	}

	@Column(name = "DeletedBy")
	public String getDeletedBy() {
		return deletedBy;
	}

	public void setDeletedBy(String deletedBy) {
		this.deletedBy = deletedBy;
	}

	@Column(name = "DeletedDate")
	public LocalDateTime getDeletedDate() {
		return deletedDate;
	}

	public void setDeletedDate(LocalDateTime deletedDate) {
		this.deletedDate = deletedDate;
	}

	@Transient
	public String getKey() {
		return nodeType + "_" + nodeId + "_" + nodeName;
	}

	@Column(name = "NODE_TYPE_CATEGORY")
	public String getNodeTypeCategory() {
		return nodeTypeCategory;
	}

	public void setNodeTypeCategory(String nodeTypeCategory) {
		this.nodeTypeCategory = nodeTypeCategory;
	}

	@Column(name = "FAMILY")
	public String getFamily() {
		return family;
	}

	public void setFamily(String family) {
		this.family = family;
	}
}
