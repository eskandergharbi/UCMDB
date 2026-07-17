package com.nettom.ace.ucmdb.domain.model.logicalview;

import com.nettom.ace.ucmdb.domain.model.NetStatus;

public class LVLink extends LVObject {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private LVNode from;
	private LVNode to;
	private String label;
	private String interface1;
	private String interface2;
	private String distance;
	private String ip1;
	private String ip2;
	private String ipAddress1;
	private String ipAddress2;
	private String network;
	private String caption1;
	private String caption2;
	private String type;
	private String capacity;
	private boolean isInternal;
	private String portChannel1; // id_npt
	private String portChannel2;
	private String portChannel1Interface; // interface name
	private String portChannel2Interface;
	private String portChannel1Ip; // id_npt
	private String portChannel2Ip;
	private String transmissionMode;
	private String transmissionTechnology;
	private String capacityProperties;
	private NetStatus status;
	public enum LinkLevel{
		PHYSICAL, L3, CONCEPTUAL;
	}
	private LinkLevel linkLevel = LinkLevel.PHYSICAL;
	private boolean isMwLink = false;
	
	public LVLink(LVNode from, LVNode to, String label, String objectId, String interface1, String interface2, String distance, String ip1, String ipAddress1, String ip2, String ipAddress2, String network, String caption1,
	        String caption2, String type, String capacity, boolean isInternal, String portChannel1, String portChannel2, String portChannel1Interface, String portChannel2Interface,
	        String portChannel1Ip, String portChannel2Ip, String transmissionMode, String transmissionTechnology, String capacityProperties, NetStatus status) {
		super(objectId);
		this.from = from;
		this.to = to;
		this.label = label;
		this.objectId = objectId;
		this.interface1 = interface1;
		this.interface2 = interface2;
		this.distance = distance;
		this.setIp1(ip1);
		this.setIp2(ip2);
		this.ipAddress1 = ipAddress1;
		this.ipAddress2 = ipAddress2;
		this.setNetwork(network);
		this.setCaption1(caption1);
		this.setCaption2(caption2);
		this.portChannel1 = portChannel1;
		this.portChannel2 = portChannel2;
		this.setType(type);
		this.setCapacity(capacity);
		this.setInternal(isInternal);
		this.setPortChannel1Interface(portChannel1Interface);
		this.setPortChannel1Ip(portChannel1Ip);
		this.setPortChannel2Interface(portChannel2Interface);
		this.setPortChannel2Ip(portChannel2Ip);
		this.setTransmissionMode(transmissionMode);
		this.transmissionTechnology = transmissionTechnology;
		this.capacityProperties = capacityProperties;
		this.status = status;
	}
	
	public LVLink() {

	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((objectId == null) ? 0 : objectId.hashCode());
		return result;
	}
	
	@Override
	public boolean equals(Object obj) {
		if(this == obj)
			return true;
		if(obj == null)
			return false;
		if(getClass() != obj.getClass())
			return false;
		LVLink other = (LVLink) obj;
		if(objectId == null)
		{
			if(other.objectId != null)
				return false;
		}
		else if(!objectId.equals(other.objectId))
			return false;
		return true;
	}
	
	@Override
	public String toString() {
		return objectId;
	}
	
	public LVNode getFrom() {
		return from;
	}
	
	public void setFrom(LVNode from) {
		this.from = from;
	}
	
	public LVNode getTo() {
		return to;
	}
	
	public void setTo(LVNode to) {
		this.to = to;
	}
	
	public String getLabel() {
		return label;
	}
	
	public void setLabel(String label) {
		this.label = label;
	}
	
	public String getInterface1() {
		return interface1;
	}
	
	public void setInterface1(String interface_1) {
		this.interface1 = interface_1;
	}
	
	public String getInterface2() {
		return interface2;
	}
	
	public void setInterface2(String interface_2) {
		this.interface2 = interface_2;
	}
	
	public String getDistance() {
		return distance;
	}
	
	public void setDistance(String distance) {
		this.distance = distance;
	}
	
	public String getIp1() {
		return ip1;
	}
	
	public void setIp1(String ip1) {
		this.ip1 = ip1;
	}
	
	public String getIp2() {
		return ip2;
	}
	
	public void setIp2(String ip2) {
		this.ip2 = ip2;
	}
	
	public String getNetwork() {
		return network;
	}
	
	public void setNetwork(String network) {
		this.network = network;
	}
	
	public String getCaption1() {
		return caption1;
	}
	
	public void setCaption1(String caption1) {
		this.caption1 = caption1;
	}
	
	public String getCaption2() {
		return caption2;
	}
	
	public void setCaption2(String caption2) {
		this.caption2 = caption2;
	}
	
	public String getPortChannel1() {
		return portChannel1;
	}
	
	public void setPortChannel1(String portChannel1) {
		this.portChannel1 = portChannel1;
	}
	
	public String getPortChannel2() {
		return portChannel2;
	}
	
	public void setPortChannel2(String portChannel2) {
		this.portChannel2 = portChannel2;
	}
	
	public String getType() {
		return type;
	}
	
	public void setType(String type) {
		this.type = type;
	}
	
	public String getCapacity() {
		return capacity;
	}
	
	public void setCapacity(String capacity) {
		this.capacity = capacity;
	}
	
	public boolean isInternal() {
		return isInternal;
	}
	
	public void setInternal(boolean isInternal) {
		this.isInternal = isInternal;
	}

	public String getPortChannel1Interface() {
		return portChannel1Interface;
	}
	
	public void setPortChannel1Interface(String portChannel1Interface) {
		this.portChannel1Interface = portChannel1Interface;
	}
	
	public String getPortChannel2Interface() {
		return portChannel2Interface;
	}
	
	public void setPortChannel2Interface(String portChannel2Interface) {
		this.portChannel2Interface = portChannel2Interface;
	}
	
	public String getPortChannel1Ip() {
		return portChannel1Ip;
	}
	
	public void setPortChannel1Ip(String portChannel1Ip) {
		this.portChannel1Ip = portChannel1Ip;
	}
	
	public String getPortChannel2Ip() {
		return portChannel2Ip;
	}
	
	public void setPortChannel2Ip(String portChannel2Ip) {
		this.portChannel2Ip = portChannel2Ip;
	}
	
	public String getTransmissionMode() {
		return transmissionMode;
	}
	
	public void setTransmissionMode(String transmissionMode) {
		this.transmissionMode = transmissionMode;
	}

	public String getTransmissionTechnology() {
		return transmissionTechnology;
	}

	public void setTransmissionTechnology(String transmissionTechnology) {
		this.transmissionTechnology = transmissionTechnology;
	}

	public String getCapacityProperties() {
		return capacityProperties;
	}

	public void setCapacityProperties(String capacityProperties) {
		this.capacityProperties = capacityProperties;
	}

	public String getIpAddress1() {
		return ipAddress1;
	}

	public void setIpAddress1(String ipAddress1) {
		this.ipAddress1 = ipAddress1;
	}

	public String getIpAddress2() {
		return ipAddress2;
	}

	public void setIpAddress2(String ipAddress2) {
		this.ipAddress2 = ipAddress2;
	}
	
	public LinkLevel getLinkLevel() {
	    return linkLevel;
    }

	public void setLinkLevel(LinkLevel linkLevel) {
	    this.linkLevel = linkLevel;
    }

	public void copy(LVLink link) {
		this.from = link.getFrom();
		this.to = link.getTo();
		this.label = link.getLabel();
		this.objectId = link.getObjectId();
		this.interface1 = link.getInterface1();
		this.interface2 = link.getInterface2();
		this.distance = link.getDistance();
		this.setIp1(link.getIp1());
		this.setIp2(link.getIp2());
		this.ipAddress1 = link.getIpAddress1();
		this.ipAddress2 = link.getIpAddress2();
		this.setNetwork(link.getNetwork());
		this.setCaption1(link.getCaption1());
		this.setCaption2(link.getCaption2());
		this.portChannel1 = link.getPortChannel1();
		this.portChannel2 = link.getPortChannel2();
		this.setType(link.getType());
		this.setCapacity(link.getCapacity());
		this.setInternal(link.isInternal);
		this.setPortChannel1Interface(link.getPortChannel1Interface());
		this.setPortChannel1Ip(link.getPortChannel1Ip());
		this.setPortChannel2Interface(link.getPortChannel2Interface());
		this.setPortChannel2Ip(link.getPortChannel2Ip());
		this.setTransmissionMode(link.getTransmissionMode());
		this.transmissionTechnology = link.getTransmissionTechnology();
		this.capacityProperties = link.getCapacityProperties();
		this.setStatus(link.getStatus());
	}

	public NetStatus getStatus() {
		return status;
	}

	public void setStatus(NetStatus status) {
		this.status = status;
	}

	public boolean isMwLink() {
	    return isMwLink;
    }

	public void setMwLink(boolean isMwLink) {
	    this.isMwLink = isMwLink;
    }
}
