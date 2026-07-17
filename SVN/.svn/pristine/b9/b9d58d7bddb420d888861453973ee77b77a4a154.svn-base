package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import org.hibernate.annotations.Immutable;

import com.mobinets.nep.client.enums.PropertyUI;

@Entity
@Table(name = "MME_VW")
@Immutable
public class InvMme extends InvNode {

	/**
	 * 
	 */
	private static final long serialVersionUID = -9020334412854624044L;
	private String ethVCMapping;
	private String elementNodeId;
	private String ipAddress;
	private String manufacturerName;

	private Set<InvNode> servedENodeB = new HashSet<InvNode>();
	private Set<InvNode> servedSgw = new HashSet<InvNode>();
	private Set<InvNode> servedHss = new HashSet<InvNode>();
	private Set<InvNode> servedMss = new HashSet<InvNode>();
	private Set<InvNode> servedMme = new HashSet<InvNode>();
	private Set<InvNode> servedSgsn = new HashSet<InvNode>();
	private Set<InvTrackingArea> trackingArea = new HashSet<InvTrackingArea>();

	@Id
	@Column(name = "mmeid")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "MME ID", order = 0)
	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}

	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@PropertyUI(displayName = "MME Name", order = 1)
	@Column(name = "Name", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}

	@Override
	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
		return super.getSiteId();
	}

	@Override
	@PropertyUI(displayName = "Site ID", order = 2)
	@Column(name = "SITE_OBJECT_ID", length = 100)
	public String getSiteObjectId() {
		return super.getSiteObjectId();
	}

	@PropertyUI(displayName = "MME Type", order = 3)
	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
		return super.getTypeName();
	}

	@Override
	@PropertyUI(displayName = "Operator", order = 4)
	@Column(name = "OPERATOR_NAME", length = 100)
	public String getOperatorName() {
		return super.getOperatorName();
	}

	@PropertyUI(displayName = "Eth Vc Mapping", order = 5)
	@Column(name = "ETH_VC_MAPPING")
	public String getEthVCMapping() {
		return ethVCMapping;
	}

	public void setEthVCMapping(String ethVCMapping) {
		this.ethVCMapping = ethVCMapping;
	}

	@Override
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {

		return super.getInsertdate();
	}

	@Override
	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}

	@Override
	@PropertyUI(displayName = "Status", order = 8)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		return super.getNetStatusName();
	}

	@Override
	@PropertyUI(displayName = "Provisioned Date", order = 9)
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return super.getProvisionedDate();
	}

	@PropertyUI(displayName = "Site Name", order = 10)
	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	@Override
	@Column(name = "INSERTEDBY")
	public String getInsertBy() {
		return super.getInsertBy();
	}

	@Override
	@Column(name = "CHANGEDBY")
	public String getChangedby() {
		return super.getChangedby();
	}

	@Column(name = "latitude", length = 100)
	public Double getSiteLat() {
		return super.getSiteLat();
	}

	@Column(name = "longitude", length = 100)
	public Double getSiteLong() {
		return super.getSiteLong();
	}

	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	@Column(name = "MANUFACTURER_NAME")
	public String getManufacturerName() {
		return manufacturerName;
	}

	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}

	@Transient
	public Set<InvNode> getServedENodeB() {
		return servedENodeB;
	}

	public void setServedENodeB(Set<InvNode> servedENodeB) {
		this.servedENodeB = servedENodeB;
	}

	@Transient
	public Set<InvNode> getServedSgw() {
		return servedSgw;
	}

	public void setServedSgw(Set<InvNode> servedSgw) {
		this.servedSgw = servedSgw;
	}

	@Transient
	public Set<InvNode> getServedHss() {
		return servedHss;
	}

	public void setServedHss(Set<InvNode> servedHss) {
		this.servedHss = servedHss;
	}

	@Transient
	public Set<InvNode> getServedMss() {
		return servedMss;
	}

	public void setServedMss(Set<InvNode> servedMss) {
		this.servedMss = servedMss;
	}

	@Transient
	public Set<InvNode> getServedMme() {
		return servedMme;
	}

	public void setServedMme(Set<InvNode> servedMme) {
		this.servedMme = servedMme;
	}

	@Transient
	public Set<InvNode> getServedSgsn() {
		return servedSgsn;
	}

	public void setServedSgsn(Set<InvNode> servedSgsn) {
		this.servedSgsn = servedSgsn;
	}

	@Transient
	public Set<InvTrackingArea> getTrackingArea() {
		return trackingArea;
	}

	public void setTrackingArea(Set<InvTrackingArea> trackingArea) {
		this.trackingArea = trackingArea;
	}
	
	@Override
	@Column(name = "MMETYPEID", length = 100)
	public String getTypeId() {
		return typeId;
	}

}
