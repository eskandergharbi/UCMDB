package com.nettom.ace.ucmdb.domain.model.dto;

import com.nettom.ace.ucmdb.domain.dto.LightNodeInterface;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.PortChannelMode;

public class DeviceIpManagementDto {

	private String id;// equiv PortKey in InvRanInterfacePort
	private String nodeId;
	private String nodeBoardId;
	private String boardTypeCode;
	private String ipDataId;
	private String nodeIndex;
	private String nodeObjectId;
	private String versionId;
	private String nodeName;
	private String nodeType;
	private String siteId;
	private String zoneName;
	private String serialNumber;
	private String realPortName;
	private String portCaption;
	private String modelIdentifier;
	private String cabinetIndex;
	private String slotIndex;
	private String interfaceIndex;
	private String interfaceName;// equiv name in InvRanInterfacePort
	private String vlanId;
	private String cvlanId;
	private String vlanSetTrunk;
	private String sfpDescription;
	private String caption;
	private String shelfIndex;
	private String interfaceType;
	private String dType;
	private Boolean isDeviceManagement;
	private String ipAddress;
	private String mask;
	private String description;
	private InterfaceState nodeState = InterfaceState.UP;
	private String adminStatus;
	private String vrf;// vpn id
	private String physicalAddress;
	private String ipAddressV6;
	private Integer prefix;
	private String linkLocalAddress;
	private PortChannelMode portChannelMode;

	// specific for huawei tunnel interface
	private String protocol;
	private String destination;
	private String path;
	private String metric;
	private String interfaceId;
	private LogicalInterfaceType logicalInterfaceType;

	// specific for Logical interface
	private Integer eastrprFairnessA1BW = 10;
	private Integer westrprFairnessA1BW = 10;
	private Integer eastrprFairnessAllocBW = 0;
	private Integer westrprFairnessAllocBW = 0;
	private Integer eastrprFairnessWeight = 1;
	private Integer westrprFairnessWeight = 1;
	private Integer eastrprFairnessReservedBW = 0;
	private Integer westrprFairnessReservedBW = 0;
	private Integer rprTotalBW = 1000;
	private String localMacAddress;
	private String eastNeighborMacAddress;
	private String westNeighborMacAddress;
	private String gateway;

	public DeviceIpManagementDto(String id, String nodeObjectId, String nodeType, String interfaceName, String ipAddress,
			String mask, String gateway, String vlanSetTrunk, String description, String adminStatus, InterfaceState nodeState) {
		super();
		this.id = id;
		this.nodeObjectId = nodeObjectId;
		this.nodeType = nodeType;
		this.interfaceName = interfaceName;
		this.ipAddress = ipAddress;
		this.mask = mask;
		this.gateway = gateway;
		this.vlanSetTrunk = vlanSetTrunk;
		this.description = description;
		this.adminStatus = adminStatus;
		this.nodeState = nodeState;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	public String getNodeBoardId() {
		return nodeBoardId;
	}

	public void setNodeBoardId(String nodeBoardId) {
		this.nodeBoardId = nodeBoardId;
	}

	public String getBoardTypeCode() {
		return boardTypeCode;
	}

	public void setBoardTypeCode(String boardTypeCode) {
		this.boardTypeCode = boardTypeCode;
	}

	public String getIpDataId() {
		return ipDataId;
	}

	public void setIpDataId(String ipDataId) {
		this.ipDataId = ipDataId;
	}

	public String getNodeIndex() {
		return nodeIndex;
	}

	public void setNodeIndex(String nodeIndex) {
		this.nodeIndex = nodeIndex;
	}

	public String getNodeObjectId() {
		return nodeObjectId;
	}

	public void setNodeObjectId(String nodeObjectId) {
		this.nodeObjectId = nodeObjectId;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	public String getNodeName() {
		return nodeName;
	}

	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}

	public String getNodeType() {
		return PossibleNodeType.valueOf(nodeType).toString();
	}

	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}

	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}

	public String getZoneName() {
		return zoneName;
	}

	public void setZoneName(String zoneName) {
		this.zoneName = zoneName;
	}

	public String getSerialNumber() {
		return serialNumber;
	}

	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}

	public String getRealPortName() {
		return realPortName;
	}

	public void setRealPortName(String realPortName) {
		this.realPortName = realPortName;
	}

	public String getPortCaption() {
		return portCaption;
	}

	public void setPortCaption(String portCaption) {
		this.portCaption = portCaption;
	}

	public String getModelIdentifier() {
		return modelIdentifier;
	}

	public void setModelIdentifier(String modelIdentifier) {
		this.modelIdentifier = modelIdentifier;
	}

	public String getCabinetIndex() {
		return cabinetIndex;
	}

	public void setCabinetIndex(String cabinetIndex) {
		this.cabinetIndex = cabinetIndex;
	}

	public String getSlotIndex() {
		return slotIndex;
	}

	public void setSlotIndex(String slotIndex) {
		this.slotIndex = slotIndex;
	}

	public String getInterfaceIndex() {
		return interfaceIndex;
	}

	public void setInterfaceIndex(String interfaceIndex) {
		this.interfaceIndex = interfaceIndex;
	}

	public String getInterfaceName() {
		return interfaceName;
	}

	public void setInterfaceName(String interfaceName) {
		this.interfaceName = interfaceName;
	}

	public String getVlanId() {
		return vlanId;
	}

	public void setVlanId(String vlanId) {
		this.vlanId = vlanId;
	}

	public String getCvlanId() {
		return cvlanId;
	}

	public void setCvlanId(String cvlanId) {
		this.cvlanId = cvlanId;
	}

	public String getVlanSetTrunk() {
		return vlanSetTrunk;
	}

	public void setVlanSetTrunk(String vlanSetTrunk) {
		this.vlanSetTrunk = vlanSetTrunk;
	}

	public String getSfpDescription() {
		return sfpDescription;
	}

	public void setSfpDescription(String sfpDescription) {
		this.sfpDescription = sfpDescription;
	}

	public String getCaption() {
		return caption;
	}

	public void setCaption(String caption) {
		this.caption = caption;
	}

	public String getShelfIndex() {
		return shelfIndex;
	}

	public void setShelfIndex(String shelfIndex) {
		this.shelfIndex = shelfIndex;
	}

	public String getInterfaceType() {
		return interfaceType;
	}

	public void setInterfaceType(String interfaceType) {
		this.interfaceType = interfaceType;
	}

	public String getdType() {
		return dType;
	}

	public void setdType(String dType) {
		this.dType = dType;
	}

	public Boolean getIsDeviceManagement() {
		return isDeviceManagement;
	}

	public void setIsDeviceManagement(Boolean isDeviceManagement) {
		this.isDeviceManagement = isDeviceManagement;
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

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		if ((description != null) && (description.length() > 4000))
			description = description.substring(0, 3995) + " ...";
		this.description = description;
	}

	public String getPhysicalAddress() {
		return physicalAddress;
	}

	public void setPhysicalAddress(String physicalAddress) {
		this.physicalAddress = physicalAddress;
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

	public InterfaceState getNodeState() {
		return nodeState;
	}

	public void setNodeState(InterfaceState nodeState) {
		this.nodeState = nodeState;
	}

	public String getAdminStatus() {
		return adminStatus;
	}

	public void setAdminStatus(String adminStatus) {
		this.adminStatus = adminStatus;
	}

	public String getVrf() {
		return vrf;
	}

	public void setVrf(String Vrf) {
		this.vrf = Vrf;
	}

	public String getLinkLocalAddress() {
		return linkLocalAddress;
	}

	public void setLinkLocalAddress(String linkLocalAddress) {
		this.linkLocalAddress = linkLocalAddress;

	}

	public PortChannelMode getPortChannelMode() {
		return portChannelMode;
	}

	public void setPortChannelMode(PortChannelMode portChannelMode) {
		this.portChannelMode = portChannelMode;
	}

	public String getProtocol() {
		return protocol;
	}

	public void setProtocol(String protocol) {
		this.protocol = protocol;
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	public String getMetric() {
		return metric;
	}

	public void setMetric(String metric) {
		this.metric = metric;
	}

	public String getInterfaceId() {
		return interfaceId;
	}

	public void setInterfaceId(String interfaceId) {
		this.interfaceId = interfaceId;
	}

	public LogicalInterfaceType getLogicalInterfaceType() {
		return logicalInterfaceType;
	}

	public void setLogicalInterfaceType(LogicalInterfaceType logicalInterfaceType) {
		this.logicalInterfaceType = logicalInterfaceType;
	}

	public Integer getEastRprFairnessA1BW() {
		return eastrprFairnessA1BW;
	}

	public void setEastRprFairnessA1BW(Integer eastrprFairnessA1BW) {
		this.eastrprFairnessA1BW = eastrprFairnessA1BW;
	}

	public Integer getWestRprFairnessA1BW() {
		return westrprFairnessA1BW;
	}

	public void setWestRprFairnessA1BW(Integer westrprFairnessA1BW) {
		this.westrprFairnessA1BW = westrprFairnessA1BW;
	}

	public Integer getEastRprFairnessAllocBW() {
		return eastrprFairnessAllocBW;
	}

	public void setEastRprFairnessAllocBW(Integer eastrprFairnessAllocBW) {
		this.eastrprFairnessAllocBW = eastrprFairnessAllocBW;
	}

	public Integer getWestRprFairnessAllocBW() {
		return westrprFairnessAllocBW;
	}

	public void setWestRprFairnessAllocBW(Integer westrprFairnessAllocBW) {
		this.westrprFairnessAllocBW = westrprFairnessAllocBW;
	}

	public Integer getEastRprFairnessWeight() {
		return eastrprFairnessWeight;
	}

	public void setEastRprFairnessWeight(Integer eastrprFairnessWeight) {
		this.eastrprFairnessWeight = eastrprFairnessWeight;
	}

	public Integer getWestRprFairnessWeight() {
		return westrprFairnessWeight;
	}

	public void setWestRprFairnessWeight(Integer westrprFairnessWeight) {
		this.westrprFairnessWeight = westrprFairnessWeight;
	}

	public Integer getEastRprFairnessReservedBW() {
		return eastrprFairnessReservedBW;
	}

	public void setEastRprFairnessReservedBW(Integer eastrprFairnessReservedBW) {
		this.eastrprFairnessReservedBW = eastrprFairnessReservedBW;
	}

	public Integer getWestRprFairnessReservedBW() {
		return westrprFairnessReservedBW;
	}

	public void setWestRprFairnessReservedBW(Integer westrprFairnessReservedBW) {
		this.westrprFairnessReservedBW = westrprFairnessReservedBW;
	}

	public Integer getRprTotalBW() {
		return rprTotalBW;
	}

	public void setRprTotalBW(Integer rprTotalBW) {
		this.rprTotalBW = rprTotalBW;
	}

	public String getLocalMacAddress() {
		return localMacAddress;
	}

	public void setLocalMacAddress(String localMacAddress) {
		this.localMacAddress = localMacAddress;
	}

	public String getEastNeighborMacAddress() {
		return eastNeighborMacAddress;
	}

	public void setEastNeighborMacAddress(String eastNeighborMacAddress) {
		this.eastNeighborMacAddress = eastNeighborMacAddress;
	}

	public String getWestNeighborMacAddress() {
		return westNeighborMacAddress;
	}

	public void setWestNeighborMacAddress(String westNeighborMacAddress) {
		this.westNeighborMacAddress = westNeighborMacAddress;
	}

	public String getGateway() {
		return gateway;
	}

	public void setGateway(String gateway) {
		this.gateway = gateway;
	}
	
	public LightNodeInterface toLightNodeInterface() {
		LightNodeInterface lightNodeInterface = new LightNodeInterface();
		lightNodeInterface.setId(getId());
		lightNodeInterface.setInterfaceName(getInterfaceName());
		lightNodeInterface.setNodeId(getNodeId());
		lightNodeInterface.setVersionId(getVersionId());
		return lightNodeInterface;
	}

}
