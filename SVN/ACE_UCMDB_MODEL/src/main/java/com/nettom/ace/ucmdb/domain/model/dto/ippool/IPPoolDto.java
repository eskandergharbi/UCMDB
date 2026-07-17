package com.nettom.ace.ucmdb.domain.model.dto.ippool;

import java.time.LocalDateTime;

import com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;

public class IPPoolDto {

	private String ipAddress;
	private String mask;
	private IPStatus status;
	private String networkIp;
	private String broadcast;
	private String requester;
	private String assignedBy;
	private NpsZone zone;
	private LocalDateTime date;
	private String site;
	private String nodeObjectId;
	private String nodeName;
	private String vlan;

	public IPPoolDto() {
	}

	public IPPoolDto(String ipAddress, String mask, IPStatus status, String networkIp, String broadcast,
			String requester, String assignedBy, NpsZone zone, LocalDateTime date, String site, String nodeObjectId,
			String nodeName, String vlan) {
		super();
		this.ipAddress = ipAddress;
		this.mask = mask;
		this.status = status;
		this.networkIp = networkIp;
		this.broadcast = broadcast;
		this.requester = requester;
		this.assignedBy = assignedBy;
		this.zone = zone;
		this.date = date;
		this.site = site;
		this.nodeObjectId = nodeObjectId;
		this.nodeName = nodeName;
		this.vlan = vlan;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public String getMask() {
		return mask;
	}

	public void setMask(String mask) {
		this.mask = mask;
	}

	public IPStatus getStatus() {
		return status;
	}

	public void setStatus(IPStatus status) {
		this.status = status;
	}

	public String getStatusName() {
		if (status != null)
			return status.toString();

		return "";
	}

	public String getNetworkIp() {
		return networkIp;
	}

	public void setNetworkIp(String networkIp) {
		this.networkIp = networkIp;
	}

	public String getBroadcast() {
		return broadcast;
	}

	public void setBroadcast(String broadcast) {
		this.broadcast = broadcast;
	}

	public String getRequester() {
		return requester;
	}

	public void setRequester(String requester) {
		this.requester = requester;
	}

	public String getAssignedBy() {
		return assignedBy;
	}

	public void setAssignedBy(String assignedBy) {
		this.assignedBy = assignedBy;
	}

	public NpsZone getZone() {
		return zone;
	}

	public void setZone(NpsZone zone) {
		this.zone = zone;
	}

	public LocalDateTime getDate() {
		return date;
	}

	public void setDate(LocalDateTime date) {
		this.date = date;
	}

	public String getSite() {
		return site;
	}

	public void setSite(String site) {
		this.site = site;
	}

	public String getNodeObjectId() {
		return nodeObjectId;
	}

	public void setNodeObjectId(String nodeObjectId) {
		this.nodeObjectId = nodeObjectId;
	}

	public String getNodeName() {
		return nodeName;
	}

	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}

	public String getVlan() {
		return vlan;
	}

	public void setVlan(String vlan) {
		this.vlan = vlan;
	}
}
