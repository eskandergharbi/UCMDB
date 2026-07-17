package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus;
import com.nettom.ace.ucmdb.domain.model.view.InvZone;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;

@Entity
@Table(name = "UCMDB_IPRANGE_VW")
public class InvIPRange extends NepObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1121332515130215557L;

	private String fromIp;
	private String toIp;
	private String mask;
	private IPStatus rangeStatus;
	private String description;
	private String requester;
	private String assignedBy;
	private String versionId;
	private String zoneName;
	private String siteName;
	private LocalDateTime ipRangeDate;
	private String ipRange;
//	private String vlan;
	private String networkIP;
	private String broadcastIP;
	private String nodeName;
	private String nodeObjectId;
	private String role;
	private String zoneObjectId;
	private String zoneId;
	private String siteId;
	private String siteObjectId;

	@Id
	@Column(name = "IPRANGEID")
	@Override
	public String getId() {
		return super.getId();
	}

	@Override
	public void setId(String id) {
		super.setId(id);
	}

	@Column(name = "FROMIP")
	public String getFromIp() {
		return fromIp;
	}

	public void setFromIp(String fromIp) {
		this.fromIp = fromIp;
	}

	@Column(name = "TOIP")
	public String getToIp() {
		return toIp;
	}

	public void setToIp(String toIp) {
		this.toIp = toIp;
	}

	@Column(name = "MASK")
	public String getMask() {
		return mask;
	}

	public void setMask(String value) {
		this.mask = value;
	}

	@Column(name = "RANGESTATUS")
	@Enumerated(EnumType.STRING)
	public IPStatus getRangeStatus() {
		return rangeStatus;
	}

	public void setRangeStatus(IPStatus rangeStatus) {
		this.rangeStatus = rangeStatus;
	}

	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Column(name = "REQUESTER")
	public String getRequester() {
		return requester;
	}

	public void setRequester(String requester) {
		this.requester = requester;
	}

	@Column(name = "ASSIGNEDBY")
	public String getAssignedBy() {
		return assignedBy;
	}

	public void setAssignedBy(String assignedBy) {
		this.assignedBy = assignedBy;
	}

	@Column(name = "ZONE_NAME")
	public String getZoneName() {
		return zoneName;
	}

	public void setZoneName(String zoneName) {
		this.zoneName = zoneName;
	}

	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	@Column(name = "IPRANGEDATE")
	public LocalDateTime getIpRangeDate() {
		return ipRangeDate;
	}

	public void setIpRangeDate(LocalDateTime ipRangeDate) {
		this.ipRangeDate = ipRangeDate;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "IPRANGE")
	public String getIpRange() {
		return ipRange;
	}

	public void setIpRange(String ipRange) {
		this.ipRange = ipRange;
	}

//	@Column(name = "VLAN")
//	public String getVlan() {
//		return vlan;
//	}
//
//	public void setVlan(String vlan) {
//		this.vlan = vlan;
//	}

	@Column(name = "NETWORKIP")
	public String getNetworkIP() {
		return networkIP;
	}

	public void setNetworkIP(String networkIP) {
		this.networkIP = networkIP;
	}

	@Column(name = "BROADCASTIP")
	public String getBroadcastIP() {
		return broadcastIP;
	}

	public void setBroadcastIP(String broadcastIP) {
		this.broadcastIP = broadcastIP;
	}

	@Column(name = "NODE_NAME")
	public String getNodeName() {
		return nodeName;
	}

	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}

	@Column(name = "NODE_OBJECTID")
	public String getNodeObjectId() {
		return nodeObjectId;
	}

	public void setNodeObjectId(String nodeObjectId) {
		this.nodeObjectId = nodeObjectId;
	}

	@Column(name = "ROLE")
	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	@Column(name = "ZONE_OBJECTID")
	public String getZoneObjectId() {
		return zoneObjectId;
	}

	public void setZoneObjectId(String zoneObjectId) {
		this.zoneObjectId = zoneObjectId;
	}

	@Column(name = "ZONE_ID")
	public String getZoneId() {
		return zoneId;
	}

	public void setZoneId(String zoneId) {
		this.zoneId = zoneId;
	}

	@Column(name = "SITEID")
	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}

	@Column(name = "SITE_OBJECTID")
	public String getSiteObjectId() {
		return siteObjectId;
	}

	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}

	@Transient
	public InvSite getInvSite() {
		InvSite invSite = new InvSite();
		invSite.setId(getSiteId());
		invSite.setObjectId(getSiteObjectId());
		invSite.setName(getSiteName());
		return invSite;
	}

	public void setInvSite(InvSite invSite) {
		if (invSite != null) {
			setSiteId(invSite.getId());
			setSiteObjectId(invSite.getObjectId());
			setSiteName(invSite.getName());
		}
	}

	@Transient
	public InvZone getInvZone() {
		if (getZoneId() != null) {
			InvZone npsZone = new InvZone();
			npsZone.setId(getZoneId());
			npsZone.setName(getZoneName());
			npsZone.setObjectId(getZoneObjectId());
			return npsZone;
		}
		return null;
	}

	public void setInvZone(InvZone zone) {
		if (zone != null) {
			setZoneId(zone.getId());
			setZoneName(zone.getName());
		} else {
			setZoneId(null);
			setZoneName(null);
		}
	}
}
