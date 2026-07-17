package com.nettom.ace.ucmdb.domain.model.customer.data.element;

public class ElementHsrp extends Element {

	private static final long serialVersionUID = 3124283651449339702L;

	private String objectId;
	private String nodeType;
	private String nodeInterfaceName;
	private String subInterfaceIndex;
	private String ipAddress;
	private String subnetMask;
	private String gateway;
	private String hsrpGroup;
	private String hsrppriority;
	private String vlanId;
	private String hsrpType;
	private String track;
	private String reduction;
	private String authentication;

	/**
	 * 
	 */
	public ElementHsrp() {
	}

	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	public String getNodeType() {
		return nodeType;
	}

	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}

	public String getNodeInterfaceName() {
		return nodeInterfaceName;
	}

	public void setNodeInterfaceName(String nodeInterfaceName) {
		this.nodeInterfaceName = nodeInterfaceName;
	}

	public String getSubInterfaceIndex() {
		return subInterfaceIndex;
	}

	public void setSubInterfaceIndex(String subInterfaceIndex) {
		this.subInterfaceIndex = subInterfaceIndex;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public String getSubnetMask() {
		return subnetMask;
	}

	public void setSubnetMask(String subnetMask) {
		this.subnetMask = subnetMask;
	}

	public String getGateway() {
		return gateway;
	}

	public void setGateway(String gateway) {
		this.gateway = gateway;
	}

	public String getHsrpGroup() {
		return hsrpGroup;
	}

	public void setHsrpGroup(String hsrpGroup) {
		this.hsrpGroup = hsrpGroup;
	}

	public String getHsrppriority() {
		return hsrppriority;
	}

	public void setHsrppriority(String hsrppriority) {
		this.hsrppriority = hsrppriority;
	}

	public String getVlanId() {
		return vlanId;
	}

	public void setVlanId(String vlanId) {
		this.vlanId = vlanId;
	}

	public String getHsrpType() {
		return hsrpType;
	}

	public void setHsrpType(String hsrpType) {
		this.hsrpType = hsrpType;
	}

	public String getTrack() {
		return track;
	}

	public void setTrack(String track) {
		this.track = track;
	}

	public String getReduction() {
		return reduction;
	}

	public void setReduction(String reduction) {
		this.reduction = reduction;
	}

	public String getAuthentication() {
		return authentication;
	}

	public void setAuthentication(String authentication) {
		this.authentication = authentication;
	}

}