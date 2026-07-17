package com.nettom.ace.ucmdb.domain.model.view.ipmpls;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.InvZone;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNepObject;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;

@Entity
@Table(name = "UCMDB_IP_DATA_VW")
public class InvIPData extends InvNepObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6373442939083866967L;
	private String ipAddress;
	private String mask;
	private String versionId;
	private String zoneId;
	private String zoneObjectId;
 	private String gateway;
	private String objectId;
	private String name;
	private PossibleNodeType nodeType;
	private String nodeId;
	private String typeCategory;
	private String interfaceName;
	private String resultSubInterfaceIndex;
	private String vpnName;
	private String vlanId;
	private String description;
	private IPStatus ipStatus;
	private String range;
	private String dumpsDescription;
	private String requester;
	private String assignedBy;
	private String zoneName;
	private LocalDateTime ipDate;
	private String siteName;
	private String siteId;
	private String siteObjectId;
	private String role;
	private String networkIP;
	private String broadcastIP;
	private String vlan;
//	private NeInterfaceType interfaceType;
	private Set<String> wanIps = new HashSet<>();
	private String loopbBackIP;

	public InvIPData(String ip, String subnetMask, IPStatus status) {
		this.ipAddress=ip;
		this.mask=subnetMask;
		this.ipStatus=status;
	}

	public InvIPData() {
	}
	
    public InvIPData(String ipAddress, String mask, IPStatus ipStatus, String typeCategory) {
        this.ipAddress = ipAddress;
        this.mask = mask;
        this.ipStatus = ipStatus;
        this.typeCategory = typeCategory;
    }

	public InvIPData(String ipAddress) {
		this.ipAddress=ipAddress;
	}

	@Id
	@Column(name = "IPDATAID", nullable = false)
	public String getId() {
		return this.id;
	}

	@PropertyUI(displayName = "IP Address", order = 0)
	@Column(name = "IPADDRESS")
	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	@Column(name = "MASK")
	public String getMask() {
		return mask;
	}

	public void setMask(String mask) {
		this.mask = mask;
	}

	@Column(name = "GATWEWAY")
	public String getGateway() {
		return gateway;
	}

	public void setGateway(String gateway) {
		this.gateway = gateway;
	}

	@Column(name = "NODE_OBJECTID")
	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "NAME")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "NODE_TYPE")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	@Column(name = "NODE_ID")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "TYPECATEGORY")
	public String getTypeCategory() {
		return typeCategory;
	}

	public void setTypeCategory(String typeCategory) {
		this.typeCategory = typeCategory;
	}

	@Column(name = "NETWORKINTERFACENAME")
	public String getInterfaceName() {
		return interfaceName;
	}

	public void setInterfaceName(String interfaceName) {
		this.interfaceName = interfaceName;
	}

	@Column(name = "SUBINTERFACEINDEX")
	public String getResultSubInterfaceIndex() {
		return resultSubInterfaceIndex;
	}

	public void setResultSubInterfaceIndex(String resultSubInterfaceIndex) {
		this.resultSubInterfaceIndex = resultSubInterfaceIndex;
	}

	@Column(name = "VPN_NAME")
	public String getVpnName() {
		return vpnName;
	}

	public void setVpnName(String vpnName) {
		this.vpnName = vpnName;
	}

	@Column(name = "VLANID")
	public String getVlanId() {
		return vlanId;
	}

	public void setVlanId(String vlanId) {
		this.vlanId = vlanId;
	}

	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Column(name = "IPSTATUS")
	@Enumerated(EnumType.STRING)
	public IPStatus getIpStatus() {
		return ipStatus;
	}

	public void setIpStatus(IPStatus ipStatus) {
		this.ipStatus = ipStatus;
	}

	@Column(name = "RANGE")
	public String getRange() {
		return range;
	}

	public void setRange(String range) {
		this.range = range;
	}

	@Column(name = "DUMPS_DESCRIPTION")
	public String getDumpsDescription() {
		return dumpsDescription;
	}

	public void setDumpsDescription(String dumpsDescription) {
		this.dumpsDescription = dumpsDescription;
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

	@Column(name = "IPDATE")
	public LocalDateTime getIpDate() {
		return ipDate;
	}

	public void setIpDate(LocalDateTime ipDate) {
		this.ipDate = ipDate;
	}

	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "ZONEID")
	public String getZoneId() {
		return zoneId;
	}

	public void setZoneId(String zoneId) {
		this.zoneId = zoneId;
	}

	@Column(name = "ZONE_OBJECTID")
	public String getZoneObjectId() {
		return zoneObjectId;
	}

	public void setZoneObjectId(String zoneObjectId) {
		this.zoneObjectId = zoneObjectId;
	}

	@Column(name="SITEID")
	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}

	@Column(name="SITE_OBJECTID")
	public String getSiteObjectId() {
		return siteObjectId;
	}

	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}
	
	@Column(name="ROLE")
	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}
	
	@Column(name="NETWORKIP")
	public String getNetworkIP() {
		return networkIP;
	}

	public void setNetworkIP(String networkIP) {
		this.networkIP = networkIP;
	}
	
	@Column(name="BROADCASTIP")
	public String getBroadcastIP() {
		return broadcastIP;
	}

	public void setBroadcastIP(String broadcastIP) {
		this.broadcastIP = broadcastIP;
	}
	
	@Column(name="VLAN")
	public String getVlan() {
		return vlan;
	}

	public void setVlan(String vlan) {
		this.vlan = vlan;
	}
	
//	@Column(name="INTERFACETYPE")
//	public NeInterfaceType getInterfaceType() {
//		return interfaceType;
//	}
//
//	public void setInterfaceType(NeInterfaceType interfaceType) {
//		this.interfaceType = interfaceType;
//	}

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
		}
		else {
			setZoneId(null);
			setZoneName(null);
		}
	}
	
	@Transient
	public String getLoopbBackIP() {
		return loopbBackIP;
	}

	public void setLoopbBackIP(String loopbBackIP) {
		this.loopbBackIP = loopbBackIP;
	}

	@Transient
	public Set<String> getWanIps() {
		return wanIps;
	}

	public void setWanIps(Set<String> wanIps) {
		this.wanIps = wanIps;
	}
}
