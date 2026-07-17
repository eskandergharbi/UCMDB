package com.nettom.ace.ucmdb.domain.model.view.logical;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.mobinets.nep.client.model.common.PersistentEntity;
import com.nettom.ace.ucmdb.domain.dto.LightNodeInterface;
import com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.PortChannelMode;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.BDInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.CPOSTrunkInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.EthernetTrunkInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.GlobalMpGroupInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.IPTrunkInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LagInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LoopBackInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.MpGroupInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.PortChannelInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.RingInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ServiceInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.TunnelInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VirtualEthernet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VlanInterface;

@Entity
@Table(name = "UCMDB_LOGICAL_INTERFACE_VW")
public class InvLogicalInterface implements PersistentEntity<String> {
	private String id;// equiv PortKey in InvRanInterfacePort
	private String nodeId;
	private String nodeBoardId;
	private String boardTypeCode;
	private String ipDataId;
	private String ipDataV6Id;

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
	private Float actualDemandsMbps;
	private String sfpDescription;
	private String caption;
	private String shelfIndex;
	private String interfaceType;
	private String dType;
	private Boolean isDeviceManagement;
	private String ipAddress;
	private String mask;
	private String gateway;
	private String description;
	private InterfaceState nodeState = InterfaceState.UP;
	private String adminStatus;
	private String vrf;// vpn id
	private String physicalAddress;
	private String ipAddressV6;
	private Float prefix;
	private String linkLocalAddress;
	private String gatewayV6;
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
	private String routeDomain;

	@Id
	@Column(name = "ID")
	@PropertyUI(displayName = "Line State", order = 14)
	@Override
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "NODE_ID")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "NODEBOARDID")
	public String getNodeBoardId() {
		return nodeBoardId;
	}

	public void setNodeBoardId(String nodeBoardId) {
		this.nodeBoardId = nodeBoardId;
	}

	@Column(name = "BOARDTYPECODE")
	public String getBoardTypeCode() {
		return boardTypeCode;
	}

	public void setBoardTypeCode(String boardTypeCode) {
		this.boardTypeCode = boardTypeCode;
	}

	@Column(name = "IPDATAID")
	public String getIpDataId() {
		return ipDataId;
	}

	public void setIpDataId(String ipDataId) {
		this.ipDataId = ipDataId;
	}
	
	@Column(name = "IPDATAV6ID")
	public String getIpDataV6Id() {
		return ipDataV6Id;
	}

	public void setIpDataV6Id(String ipDataV6Id) {
		this.ipDataV6Id = ipDataV6Id;
	}

	@Column(name = "NODE_INDEX")
	public String getNodeIndex() {
		return nodeIndex;
	}

	public void setNodeIndex(String nodeIndex) {
		this.nodeIndex = nodeIndex;
	}

	@Column(name = "NODE_OBJECT_ID")
	public String getNodeObjectId() {
		return nodeObjectId;
	}

	public void setNodeObjectId(String nodeObjectId) {
		this.nodeObjectId = nodeObjectId;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "NODE_NAME")
	public String getNodeName() {
		return nodeName;
	}

	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}

	@Column(name = "NODE_TYPE")
	public String getNodeType() {
		return nodeType;
	}

	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}

	@Column(name = "SITE_ID")
	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}

	@Column(name = "ZONE_NAME")
	public String getZoneName() {
		return zoneName;
	}

	public void setZoneName(String zoneName) {
		this.zoneName = zoneName;
	}

	@Column(name = "SERIAL_NUMBER")
	public String getSerialNumber() {
		return serialNumber;
	}

	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}

	@Column(name = "REALPORTNAME")
	public String getRealPortName() {
		return realPortName;
	}

	public void setRealPortName(String realPortName) {
		this.realPortName = realPortName;
	}

	@Column(name = "PORT_CAPTION")
	public String getPortCaption() {
		return portCaption;
	}

	public void setPortCaption(String portCaption) {
		this.portCaption = portCaption;
	}

	@Column(name = "MODEL_IDENTIFIER")
	public String getModelIdentifier() {
		return modelIdentifier;
	}

	public void setModelIdentifier(String modelIdentifier) {
		this.modelIdentifier = modelIdentifier;
	}

	@Column(name = "CABINETINDEX")
	public String getCabinetIndex() {
		return cabinetIndex;
	}

	public void setCabinetIndex(String cabinetIndex) {
		this.cabinetIndex = cabinetIndex;
	}

	@Column(name = "SLOTINDEX")
	public String getSlotIndex() {
		return slotIndex;
	}

	public void setSlotIndex(String slotIndex) {
		this.slotIndex = slotIndex;
	}

	@Column(name = "INTERFACEINDEX")
	public String getInterfaceIndex() {
		return interfaceIndex;
	}

	public void setInterfaceIndex(String interfaceIndex) {
		this.interfaceIndex = interfaceIndex;
	}

	@Column(name = "INTERFACENAME")
	@PropertyUI(displayName = "Name", order = 0)
	public String getInterfaceName() {
		return interfaceName;
	}

	public void setInterfaceName(String interfaceName) {
		this.interfaceName = interfaceName;
	}

	@Column(name = "VLANID")
	public String getVlanId() {
		return vlanId;
	}

	public void setVlanId(String vlanId) {
		this.vlanId = vlanId;
	}

	@Column(name = "CVLANID")
	public String getCvlanId() {
		return cvlanId;
	}

	public void setCvlanId(String cvlanId) {
		this.cvlanId = cvlanId;
	}

	@Column(name = "VLANSETTRUNK")
	@PropertyUI(displayName = "VLAN", order = 4)
	public String getVlanSetTrunk() {
		return vlanSetTrunk;
	}

	public void setVlanSetTrunk(String vlanSetTrunk) {
		this.vlanSetTrunk = vlanSetTrunk;
	}

	@Column(name = "ActualDemandsMbps")
	@PropertyUI(displayName = "Actual Demand ", order = 6)
	public Float getActualDemandsMbps() {
		return actualDemandsMbps;
	}

	public void setActualDemandsMbps(Float actualDemandsMbps) {
		this.actualDemandsMbps = actualDemandsMbps;
	}

	@Column(name = "SFPDESCRIPTION")
	public String getSfpDescription() {
		return sfpDescription;
	}

	public void setSfpDescription(String sfpDescription) {
		this.sfpDescription = sfpDescription;
	}

	@Column(name = "CAPTION")
	public String getCaption() {
		return caption;
	}

	public void setCaption(String caption) {
		this.caption = caption;
	}

	@Column(name = "SHELFINDEX")
	public String getShelfIndex() {
		return shelfIndex;
	}

	public void setShelfIndex(String shelfIndex) {
		this.shelfIndex = shelfIndex;
	}

	@Column(name = "INTERFACETYPE")
	public String getInterfaceType() {
		return interfaceType;
	}

	public void setInterfaceType(String interfaceType) {
		this.interfaceType = interfaceType;
	}

	@Column(name = "DTYPE")
	public String getdType() {
		return dType;
	}

	public void setdType(String dType) {
		this.dType = dType;
	}

	@Column(name = "isDeviceManagement")
	public Boolean getIsDeviceManagement() {
		return isDeviceManagement;
	}

	public void setIsDeviceManagement(Boolean isDeviceManagement) {
		this.isDeviceManagement = isDeviceManagement;
	}

	@Column(name = "IP_DATA_ADDRESS")
	@PropertyUI(displayName = "IP Address", order = 1)
	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	@Column(name = "IP_DATA_MASK")
	@PropertyUI(displayName = "Subnet Mask", order = 2)
	public String getMask() {
		return mask;
	}

	public void setMask(String mask) {
		this.mask = mask;
	}

	@Column(name = "GATEWAY")
	@PropertyUI(displayName = "Gateway", order = 3)
	public String getGateway() {
		return gateway;
	}

	public void setGateway(String gateway) {
		this.gateway = gateway;
	}

	@Column(name = "description")
	@PropertyUI(displayName = "Description", order = 5)
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		if ((description != null) && (description.length() > 4000))
			description = description.substring(0, 3995) + " ...";
		this.description = description;
	}

	@Column(name = "MAC")
	public String getPhysicalAddress() {
		return physicalAddress;
	}

	public void setPhysicalAddress(String physicalAddress) {
		this.physicalAddress = physicalAddress;
	}

	@Column(name = "IP_V6_ADDRESS")
	@PropertyUI(displayName = "IPV6 Address", order = 7)
	public String getIpAddressV6() {
		return ipAddressV6;
	}

	public void setIpAddressV6(String ipAddressV6) {
		this.ipAddressV6 = ipAddressV6;
	}

	@Column(name = "PREFIX")
	@PropertyUI(displayName = "Prefix", order = 8)
	public Float getPrefix() {
		return prefix;
	}

	public void setPrefix(Float prefix) {
		this.prefix = prefix;
	}

	@Column(name = "GATEWAY_V6")
	@PropertyUI(displayName = "Gateway V6", order = 9)
	public String getGatewayV6() {
		return gatewayV6;
	}

	public void setGatewayV6(String gatewayV6) {
		this.gatewayV6 = gatewayV6;
	}

	@Column(name = "nodestate")
	@Enumerated(EnumType.STRING)
	@PropertyUI(displayName = "Admin Status", order = 13)
	public InterfaceState getNodeState() {
		return nodeState;
	}

	public void setNodeState(InterfaceState nodeState) {
		this.nodeState = nodeState;
	}

	@Column(name = "adminstatus")
	@PropertyUI(displayName = "Link Local Prefix", order = 12)
	public String getAdminStatus() {
		return adminStatus;
	}

	public void setAdminStatus(String adminStatus) {
		this.adminStatus = adminStatus;
	}

	@Column(name = "VRF")
	public String getVrf() {
		return vrf;
	}

	public void setVrf(String Vrf) {
		this.vrf = Vrf;
	}

	@Column(name = "LINK_LOCAL_IP_ADDRESS")
	@PropertyUI(displayName = "Link Local Address", order = 10)
	public String getLinkLocalAddress() {
		return linkLocalAddress;
	}

	public void setLinkLocalAddress(String linkLocalAddress) {
		this.linkLocalAddress = linkLocalAddress;

	}

	@Column(name = "PORT_CHANNEL_MODE")
	@Enumerated(EnumType.STRING)
	public PortChannelMode getPortChannelMode() {
		return portChannelMode;
	}

	public void setPortChannelMode(PortChannelMode portChannelMode) {
		this.portChannelMode = portChannelMode;
	}

	@Column(name = "PROTOCOL")
	public String getProtocol() {
		return protocol;
	}

	public void setProtocol(String protocol) {
		this.protocol = protocol;
	}

	@Column(name = "DESTINATION")
	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	@Column(name = "PATH")
	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	@Column(name = "METRIC")
	public String getMetric() {
		return metric;
	}

	public void setMetric(String metric) {
		this.metric = metric;
	}

	@Column(name = "INTERFACE_ID")
	public String getInterfaceId() {
		return interfaceId;
	}

	public void setInterfaceId(String interfaceId) {
		this.interfaceId = interfaceId;
	}

	@Column(name = "LOGICAL_INTERFACE_TYPE")
	@Enumerated(EnumType.STRING)
	public LogicalInterfaceType getLogicalInterfaceType() {
		return logicalInterfaceType;
	}

	public void setLogicalInterfaceType(LogicalInterfaceType logicalInterfaceType) {
		this.logicalInterfaceType = logicalInterfaceType;
	}

	@Column(name = "EAST_RPR_FAIRNESS_A1_BW")
	public Integer getEastRprFairnessA1BW() {
		return eastrprFairnessA1BW;
	}

	public void setEastRprFairnessA1BW(Integer eastrprFairnessA1BW) {
		this.eastrprFairnessA1BW = eastrprFairnessA1BW;
	}

	@Column(name = "WEST_RPR_FAIRNESS_A1_BW")
	public Integer getWestRprFairnessA1BW() {
		return westrprFairnessA1BW;
	}

	public void setWestRprFairnessA1BW(Integer westrprFairnessA1BW) {
		this.westrprFairnessA1BW = westrprFairnessA1BW;
	}

	@Column(name = "EAST_RPR_FAIRNESS_ALLOC_BW")
	public Integer getEastRprFairnessAllocBW() {
		return eastrprFairnessAllocBW;
	}

	public void setEastRprFairnessAllocBW(Integer eastrprFairnessAllocBW) {
		this.eastrprFairnessAllocBW = eastrprFairnessAllocBW;
	}

	@Column(name = "WEST_RPR_FAIRNESS_ALLOC_BW")
	public Integer getWestRprFairnessAllocBW() {
		return westrprFairnessAllocBW;
	}

	public void setWestRprFairnessAllocBW(Integer westrprFairnessAllocBW) {
		this.westrprFairnessAllocBW = westrprFairnessAllocBW;
	}

	@Column(name = "EAST_RPR_FAIRNESS_WEIGHT")
	public Integer getEastRprFairnessWeight() {
		return eastrprFairnessWeight;
	}

	public void setEastRprFairnessWeight(Integer eastrprFairnessWeight) {
		this.eastrprFairnessWeight = eastrprFairnessWeight;
	}

	@Column(name = "WEST_RPR_FAIRNESS_WEIGHT")
	public Integer getWestRprFairnessWeight() {
		return westrprFairnessWeight;
	}

	public void setWestRprFairnessWeight(Integer westrprFairnessWeight) {
		this.westrprFairnessWeight = westrprFairnessWeight;
	}

	@Column(name = "EAST_RPR_FAIRNESS_RESERVED_BW")
	public Integer getEastRprFairnessReservedBW() {
		return eastrprFairnessReservedBW;
	}

	public void setEastRprFairnessReservedBW(Integer eastrprFairnessReservedBW) {
		this.eastrprFairnessReservedBW = eastrprFairnessReservedBW;
	}

	@Column(name = "WEST_RPR_FAIRNESS_RESERVED_BW")
	public Integer getWestRprFairnessReservedBW() {
		return westrprFairnessReservedBW;
	}

	public void setWestRprFairnessReservedBW(Integer westrprFairnessReservedBW) {
		this.westrprFairnessReservedBW = westrprFairnessReservedBW;
	}

	@Column(name = "RPR_TOTAL_BW")
	public Integer getRprTotalBW() {
		return rprTotalBW;
	}

	public void setRprTotalBW(Integer rprTotalBW) {
		this.rprTotalBW = rprTotalBW;
	}

	@Column(name = "LOCAL_MAC_ADDRESS")
	public String getLocalMacAddress() {
		return localMacAddress;
	}

	public void setLocalMacAddress(String localMacAddress) {
		this.localMacAddress = localMacAddress;
	}

	@Column(name = "EAST_NEIGHBOR_MAC_ADDRESS")
	public String getEastNeighborMacAddress() {
		return eastNeighborMacAddress;
	}

	public void setEastNeighborMacAddress(String eastNeighborMacAddress) {
		this.eastNeighborMacAddress = eastNeighborMacAddress;
	}

	@Column(name = "WEST_NEIGHBOR_MAC_ADDRESS")
	public String getWestNeighborMacAddress() {
		return westNeighborMacAddress;
	}

	public void setWestNeighborMacAddress(String westNeighborMacAddress) {
		this.westNeighborMacAddress = westNeighborMacAddress;
	}

	@Column(name = "RouteDomain")
	@PropertyUI(displayName = "Route Domain", order = 15)
	public String getRouteDomain() {
		return routeDomain;
	}

	public void setRouteDomain(String routeDomain) {
		this.routeDomain = routeDomain;
	}

	@Transient
	public LightNodeInterface toLightNodeInterface() {
		LightNodeInterface lightNodeInterface = new LightNodeInterface();
		lightNodeInterface.setId(getId());
		lightNodeInterface.setInterfaceName(getInterfaceName());
		lightNodeInterface.setNodeId(getNodeId());
		lightNodeInterface.setVersionId(getVersionId());
		return lightNodeInterface;
	}

	@Transient
	public LogicalInterface toLogicalInterface() {
		LogicalInterface logicalInterface = new LogicalInterface();
		if(LogicalInterfaceType.PORTCHANNEL.equals(logicalInterfaceType))
			logicalInterface = new PortChannelInterface();
		else if(LogicalInterfaceType.ETHERNET_TRUNK.equals(logicalInterfaceType))
			logicalInterface = new EthernetTrunkInterface();
		else if(LogicalInterfaceType.IP_TRUNK.equals(logicalInterfaceType))
			logicalInterface = new IPTrunkInterface();
		else if(LogicalInterfaceType.MP_GROUP.equals(logicalInterfaceType))
			logicalInterface = new MpGroupInterface();
		else if(LogicalInterfaceType.LAG.equals(logicalInterfaceType))
			logicalInterface = new LagInterface();
		else if(LogicalInterfaceType.Global_MP_Group.equals(logicalInterfaceType))
			logicalInterface = new GlobalMpGroupInterface();
		else if(LogicalInterfaceType.SERVICE.equals(logicalInterfaceType))
			logicalInterface = new ServiceInterface();
		else if(LogicalInterfaceType.CPOS_Trunk.equals(logicalInterfaceType))
			logicalInterface = new CPOSTrunkInterface();
		
		else if(LogicalInterfaceType.LOOPBACK.equals(logicalInterfaceType))
			logicalInterface = new LoopBackInterface();
		else if(LogicalInterfaceType.VIRTUAL_ETHERNET.equals(logicalInterfaceType))
			logicalInterface = new VirtualEthernet();
		else if(LogicalInterfaceType.TUNNEL.equals(logicalInterfaceType))
		logicalInterface = new TunnelInterface();
		else if(LogicalInterfaceType.L3_VLAN.equals(logicalInterfaceType))
			logicalInterface = new VlanInterface();
		else if(LogicalInterfaceType.L2_VLAN.equals(logicalInterfaceType))
			logicalInterface = new VlanInterface();
		else if(LogicalInterfaceType.BDI.equals(logicalInterfaceType))
		
			logicalInterface = new BDInterface();
		else if(LogicalInterfaceType.RING.equals(logicalInterfaceType))
			logicalInterface = new RingInterface();
		logicalInterface.setActualDemandsMbps(getActualDemandsMbps());
		logicalInterface.setAdminStatus(AdminStatus.fromString(getAdminStatus()));
		logicalInterface.setCVlanId(getCvlanId());
		logicalInterface.setDescription(getDescription());
		logicalInterface.setDestination(getDestination());
		if (getIsDeviceManagement() != null)
			logicalInterface.setDeviceManagement(getIsDeviceManagement());
		logicalInterface.setId(getId());
		logicalInterface.setInterfaceId(getInterfaceId());
		logicalInterface.setInterfaceName(getInterfaceName());
		logicalInterface.setIpData(getIpDataId());
		logicalInterface.setIpDataV6(getIpDataV6Id());
		logicalInterface.setLinkLocalAddress(getLinkLocalAddress());
		logicalInterface.setLogicalInterfaceType(getLogicalInterfaceType());
		logicalInterface.setMetric(getMetric());
		logicalInterface.setNodeId(getNodeId());
		logicalInterface.setNodeState(getNodeState());
		logicalInterface.setNodeType(PossibleNodeType.valueOfType(getNodeType()));
		logicalInterface.setPath(getPath());
		logicalInterface.setPhysicalAddress(getPhysicalAddress());
		logicalInterface.setProtocol(getProtocol());
		logicalInterface.setPortChannelMode(getPortChannelMode());
		logicalInterface.setRealPortName(getRealPortName());
		logicalInterface.setVersionId(getVersionId());
		logicalInterface.setVlanId(getVlanId());
		logicalInterface.setVlanSetTrunk(getVlanSetTrunk());
		logicalInterface.setVrf(getVrf());
		logicalInterface.setIpDataV6(getIpAddressV6());

		return logicalInterface;
	}
	

}

