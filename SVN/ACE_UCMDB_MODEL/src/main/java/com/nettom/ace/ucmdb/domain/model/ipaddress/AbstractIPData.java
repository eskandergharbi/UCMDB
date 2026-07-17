package com.nettom.ace.ucmdb.domain.model.ipaddress;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus;

@MappedSuperclass
public class AbstractIPData extends Followed {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6508861561034265506L;
	protected String ipAddress;
	protected String gateway;
	protected String site;
	protected String description;
	protected String networkInterfaceName;
	protected String index;
	protected String nodeId;
	protected String versionId;
	protected String ipRange;
	protected IPStatus ipStatus;
	protected String requester;
	protected LocalDateTime date;
	protected String assignedBy;
	protected String zoneId;
	protected String siteName;
	
	protected String role;
	protected int ipAddressInt = -1;
	protected String routeDomain;
	
	// Constructors
//	/** default constructor */
	public AbstractIPData(){
		
	}
	/** minimal constructor */
	public AbstractIPData(String id){
		this.id = id;
	}
	
	protected AbstractIPData(String id, String nodeId, String ipAddress, String gateway, String networkInterfaceName, String index, String versionId){
		super();
		this.id = id;
		this.nodeId = nodeId;
		this.ipAddress = ipAddress;
		this.gateway = gateway;
		this.networkInterfaceName = networkInterfaceName;
		this.index = index;
		this.versionId = versionId;
	}
	
	
	
	@Id
	@Column(name = "IPDATAID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "IPADDRESS")
	public String getIpAddress() {
		return ipAddress;
	}
	
	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	@Column(name = "GATWEWAY")
	public String getGateway() {
		return gateway;
	}
	
	public void setGateway(String gateway) {
		this.gateway = gateway;
	}
	@Column(name = "NETWORKINTERFACENAME")
	public String getNetworkInterfaceName() {
		return networkInterfaceName;
	}
	
	public void setNetworkInterfaceName(String networkInterfaceName) {
		this.networkInterfaceName = networkInterfaceName;
	}
	
	@Column(name = "IPINDEX")
	public String getIndex() {
		return index;
	}
	
	public void setIndex(String index) {
		this.index = index;
	}
	
	@Column(name = "NODEID")
	public String getNodeId() {
		return nodeId;
	}
	
	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}
	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Column(name = "IPRANGEID")
	public String getIpRange() {
		return ipRange;
	}
	
	public void setIpRange(String ipRange) {
		this.ipRange = ipRange;
	}
	
	@Column(name = "IPSTATUS")
	@Enumerated(EnumType.STRING)
	public IPStatus getIpStatus() {
		return ipStatus;
	}
	
	public void setIpStatus(IPStatus ipStatus) {
		this.ipStatus = ipStatus;
	}
	
	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	@Column(name = "ZONE_ID")
	public String getZoneId() {
		return zoneId;
	}
	
	public void setZoneId(String zoneId) {
		this.zoneId = zoneId;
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

	@Column(name = "IPDATE")
	public LocalDateTime getDate() {
		return date;
	}

	public void setDate(LocalDateTime date) {
		this.date = date;
	}
	
	@Column(name = "SITEID")
	public String getSite() {
		return site;
	}
	
	public void setSite(String site) {
		this.site = site;
	}

	@Column(name = "ROLE")
	public String getRole() {
	    return role;
    }

	public void setRole(String role) {
	    this.role = role;
    }
	
	@Column(name = "RouteDomain")
	public String getRouteDomain() {
		return routeDomain;
	}

	public void setRouteDomain(String routeDomain) {
		this.routeDomain = routeDomain;
	}

	@Transient
	public String getIpIdentifier() {
		return getIpAddress() + "%" + ((getRouteDomain() != null && !getRouteDomain().trim().isEmpty()) ? getRouteDomain() : "default");
	}
}
