package com.nettom.ace.ucmdb.domain.model.view.ipmpls;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNepObject;

@Entity
@Table(name = "UCMDB_IP_VRF_RECORDS_VW")
public class InvIPVRFRecords extends InvNepObject{

	/**
	 * 
	 */
	private static final long serialVersionUID = 222051246790641256L;
	
	private String routerName;
	private String vpnName;
	private String rd;
	private String routingProtocolType;
	private String destIp;
	private String destMask;
	private String nextHopIp;
	private String interfaceName;
	private String ipAddress;
	private String nodeName;
	private String srcInterface;
	private Double metric;
	private String age;
	private String description;
	private String status;
	private String versionId;
	

	
	@Id
	@Column(name = "NODEID",nullable = false)
	public String getId() {
		return this.id;
	}

	@PropertyUI(displayName = "Router Name", order = 0)
	@Column(name = "ROUTER_NAME")
	public String getRouterName() {
		return routerName;
	}


	public void setRouterName(String routerName) {
		this.routerName = routerName;
	}

	@PropertyUI(displayName = "VRF Name", order = 1)
	@Column(name = "VPN_NAME")
	public String getVpnName() {
		return vpnName;
	}

	public void setVpnName(String vpnName) {
		this.vpnName = vpnName;
	}

	@PropertyUI(displayName = "RD", order = 2)
	@Column(name = "RD")
	public String getRd() {
		return rd;
	}

	public void setRd(String rd) {
		this.rd = rd;
	}

	@PropertyUI(displayName = "Routing Protocol", order = 3)
	@Column(name = "ROUTINGPROTOCOLTYPE")
	public String getRoutingProtocolType() {
		return routingProtocolType;
	}

	public void setRoutingProtocolType(String routingProtocolType) {
		this.routingProtocolType = routingProtocolType;
	}

	@PropertyUI(displayName = "Network IP", order = 4)
	@Column(name = "DESTIP")
	public String getDestIp() {
		return destIp;
	}

	public void setDestIp(String destIp) {
		this.destIp = destIp;
	}

	@PropertyUI(displayName = "Mask", order = 5)
	@Column(name = "DESTMASK")
	public String getDestMask() {
		return destMask;
	}

	public void setDestMask(String destMask) {
		this.destMask = destMask;
	}

	@PropertyUI(displayName = "Next Hop IP", order = 6)
	@Column(name = "NEXTHOPIP")
	public String getNextHopIp() {
		return nextHopIp;
	}

	public void setNextHopIp(String nextHopIp) {
		this.nextHopIp = nextHopIp;
	}

	@PropertyUI(displayName = "Next Hop Interface", order = 7)
	@Column(name = "INTERFACENAME")
	public String getInterfaceName() {
		return interfaceName;
	}

	public void setInterfaceName(String interfaceName) {
		this.interfaceName = interfaceName;
	}

	@PropertyUI(displayName = "Next Hop", order = 8)
	@Column(name = "NODE_NAME")
	public String getNodeName() {
		return nodeName;
	}

	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}
	
	@PropertyUI(displayName = "Local IP", order = 9)
	@Column(name = "IPADDRESS")
	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	@PropertyUI(displayName = "Local Interface", order = 10)
	@Column(name = "SRCINTERFACE")
	public String getSrcInterface() {
		return srcInterface;
	}

	public void setSrcInterface(String srcInterface) {
		this.srcInterface = srcInterface;
	}

	@PropertyUI(displayName = "Metric", order = 11)
	@Column(name = "METRIC")
	public Double getMetric() {
		return metric;
	}

	public void setMetric(Double metric) {
		this.metric = metric;
	}
	
	@PropertyUI(displayName = "Age", order = 12)
	@Column(name = "AGE")
	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}

	@PropertyUI(displayName = "Description", order = 13)
	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@PropertyUI(displayName = "Status", order = 14)
	@Column(name = "STATUS")
	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	
}
