package com.nettom.ace.ucmdb.domain.model.dto.nodeinterface;

import com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.PortChannelMode;

public class PortChannelDto {

	private String id;
	private String interfaceName;
	private String interfaceIndex;
	private InterfaceState nodeState = InterfaceState.UP;
	private String description;
	private Boolean deviceManagement;

	private String versionId;
	private String objectId;
	private String nodeName;
	private PossibleNodeType nodeType;

	private String ipAdress;
	private String subnetMask;
	private String ipV6Adress;
	private Integer prefix;
	private String linkLocalAddress;
	private AdminStatus adminStatus;
	private String vrf;
	private String vlanId;
	private String physicalAddress;
	private PortChannelMode portChannelMode;
	private String nodeInterface;
	public PortChannelDto() {
	}

	public PortChannelDto(String id, String interfaceName, String interfaceIndex, InterfaceState nodeState,
			String description, Boolean deviceManagement, String versionId, String objectId,
			String nodeName,PossibleNodeType nodeType) {
		super();
		this.id = id;
		this.interfaceName = interfaceName;
		this.interfaceIndex = interfaceIndex;
		this.nodeState = nodeState;
		this.description = description;
		this.deviceManagement = deviceManagement;
		this.versionId = versionId;
		this.objectId = objectId;
		this.nodeName = nodeName;
		this.nodeType=nodeType;
	}

	
	public PortChannelDto(String id, String interfaceName, String interfaceIndex, InterfaceState nodeState,
			String description, Boolean deviceManagement, String versionId, String objectId, String nodeName,
			PossibleNodeType nodeType, String ipAdress, String subnetMask, String ipV4Adress, Integer prefix,
			String linkLocalAddress, String vrf, String vlanId, String physicalAddress,
			PortChannelMode portChannelMode, String nodeInterface) {
		super();
		this.id = id;
		this.interfaceName = interfaceName;
		this.interfaceIndex = interfaceIndex;
		this.nodeState = nodeState;
		this.description = description;
		this.deviceManagement = deviceManagement;
		this.versionId = versionId;
		this.objectId = objectId;
		this.nodeName = nodeName;
		this.nodeType = nodeType;
		this.ipAdress = ipAdress;
		this.subnetMask = subnetMask;
		this.ipV6Adress = ipV4Adress;
		this.prefix = prefix;
		this.linkLocalAddress = linkLocalAddress;
		this.adminStatus = adminStatus;
		this.vrf = vrf;
		this.vlanId = vlanId;
		this.physicalAddress = physicalAddress;
		this.portChannelMode = portChannelMode;
		this.nodeInterface = nodeInterface;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getInterfaceName() {
		return interfaceName;
	}

	public void setInterfaceName(String interfaceName) {
		this.interfaceName = interfaceName;
	}

	public String getInterfaceIndex() {
		return interfaceIndex;
	}

	public void setInterfaceIndex(String interfaceIndex) {
		this.interfaceIndex = interfaceIndex;
	}

	public InterfaceState getNodeState() {
		return nodeState;
	}

	public void setNodeState(InterfaceState nodeState) {
		this.nodeState = nodeState;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Boolean getDeviceManagement() {
		return deviceManagement;
	}
	public void setDeviceManagement(Boolean deviceManagement) {
		this.deviceManagement = deviceManagement;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	public String getNodeName() {
		return nodeName;
	}

	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}
	
	public PossibleNodeType getNodeType() {
		return nodeType;
	}
	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	public String getIpAdress() {
		return ipAdress;
	}

	public void setIpAdress(String ipAdress) {
		this.ipAdress = ipAdress;
	}

	public String getSubnetMask() {
		return subnetMask;
	}

	public void setSubnetMask(String subnetMask) {
		this.subnetMask = subnetMask;
	}

	public String getIpV6Adress() {
		return ipV6Adress;
	}

	public void setIpV6Adress(String ipV4Adress) {
		this.ipV6Adress = ipV4Adress;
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

	public AdminStatus getAdminStatus() {
		return adminStatus;
	}

	public void setAdminStatus(AdminStatus adminStatus) {
		this.adminStatus = adminStatus;
	}

	public String getVrf() {
		return vrf;
	}

	public void setVrf(String vrf) {
		this.vrf = vrf;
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

	public PortChannelMode getPortChannelMode() {
		return portChannelMode;
	}

	public void setPortChannelMode(PortChannelMode portChannelMode) {
		this.portChannelMode = portChannelMode;
	}

	public String getNodeInterface() {
		return nodeInterface;
	}

	public void setNodeInterface(String nodeInterface) {
		this.nodeInterface = nodeInterface;
	}
	
	

}
