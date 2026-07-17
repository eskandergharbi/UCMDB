package com.nettom.ace.ucmdb.domain.model.customer.data.element;

import com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;

public class ElementSubInterface extends Element {

	
	private static final long serialVersionUID = 9195882423756964379L;
	
	private String objectId;
	private String objectType;
	private String parentInterfaceName;
	private String subInterfaceIndex;
	private String ipAddress;
	private String subnetMask;
	private String vlanId;
	private String physicalAddress;
	private String cVlanId;
	private String ipAddressV6;
	private Integer prefix;
	private String linkLocalAddress;
	private String encapsulationType;
	protected AdminStatus adminStatus = AdminStatus.NOSHUTDOWN;
	protected InterfaceState nodeState = InterfaceState.UP;
	
	
	/**
	 * 
	 */
	public ElementSubInterface() {
		// TODO Auto-generated constructor stub
	}

	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	public String getObjectType() {
		return objectType;
	}

	public void setObjectType(String objectType) {
		this.objectType = objectType;
	}

	public String getParentInterfaceName() {
		return parentInterfaceName;
	}

	public void setParentInterfaceName(String parentInterfaceName) {
		this.parentInterfaceName = parentInterfaceName;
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

	public String getVlanId() {
		return vlanId;
	}

	public void setVlanId(String vlanId) {
		this.vlanId = vlanId;
	}

	public String getPhysicalAddress() {
		return physicalAddress;
	}

	public void setPhysicalAddress(String physicalAddress) {
		this.physicalAddress = physicalAddress;
	}

	public String getCVlanId() {
		return cVlanId;
	}

	public void setcVlanId(String cVlanId) {
		this.cVlanId = cVlanId;
	}

	public String getIpAddressV6() {
		return ipAddressV6;
	}

	public void setIpAddressV6(String ipAddressV6) {
		this.ipAddressV6 = ipAddressV6;
	}

	public Integer getPrefix() {
		return prefix;
	}

	public void setPrefix(Integer prefix) {
		this.prefix = prefix;
	}

	public String getLinkLocalAddress() {
		return linkLocalAddress;
	}

	public void setLinkLocalAddress(String linkLocalAddress) {
		this.linkLocalAddress = linkLocalAddress;
	}

	public String getEncapsulationType() {
		return encapsulationType;
	}

	public void setEncapsulationType(String encapsulationType) {
		this.encapsulationType = encapsulationType;
	}

	public AdminStatus getAdminStatus() {
		return adminStatus;
	}

	public void setAdminStatus(AdminStatus adminStatus) {
		this.adminStatus = adminStatus;
	}

	public InterfaceState getNodeState() {
		return nodeState;
	}

	public void setNodeState(InterfaceState nodeState) {
		this.nodeState = nodeState;
	}	
}
