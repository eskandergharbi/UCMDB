package com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration;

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

import org.hibernate.annotations.Immutable;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.dto.LightNodeInterface;
import com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.AbstractInterface.RingInterfaceConfiguration;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNepObject;

@Entity
@Table(name = "UCMDB_PORT_VW")
@Immutable
public class InvNodeInterface extends InvNepObject {

	/**
	 *
	 */
	private static final long serialVersionUID = -6974333017169859772L;

	private String versionId;
	private String objectId;
	private String nodeName;
	private String assetType;
	private String nodeIndex;// equiv PortKey in InvRanInterfacePort et unique par nodeId et version (main
								// interface key / ou _)
	private String nodeType;
	private String serialNumber;
	private Long issueNumber;
	private String typeCategory;
	private int cabinetIndex;
	private int slotIndex;
	private NodeInterfaceType modelIdentifier;
	private Integer shelfIndex;
	private Integer interfaceIndex;// port
	private String interfaceName;// port
	private String interfaceType;
	private InterfaceState nodeState;
	private String vlanId;
	private String cVlanId;
	private String vLanSetTrunk;
	private String mac;
	private String externalState;
	private Long possibleLevel;
	private String interfaceStatus;
	private String sfpDescription;
	private String caption;
	private String stationName;
	private String technology;
	private String adminStatus;
	private String nodeId;
	private String boardId;
	private String trLinkId;
	private String ipDataId;
	private String lambdaName;
	private float frequency;
	private String boardTypeCode;
	private String portCaption;
	private String zoneName;
	private String siteName;
	private String siteId;
	private String nodeInterfaceStatusId;
	private RingInterfaceConfiguration physicalInterface;
	private String dumpsSerialNumber;
	private String nodeInterfaceId;

	@Id
	@Column(name = "ID", nullable = false)
	@Override
	public String getId() {
		return super.getId();
	}

	@Column(name= "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@PropertyUI(displayName = "Node Name", order = 0)
	@Column(name = "NODE_NAME")
	public String getNodeName() {
		return nodeName;
	}

	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}

	@PropertyUI(displayName = "Object ID", order = 1)
	@Column(name = "NODE_OBJECT_ID")
	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@PropertyUI(displayName = "Asset Type", order = 2)
	@Column(name = "ASSET_TYPE")
	public String getAssetType() {
		return assetType;
	}

	public void setAssetType(String assetType) {
		this.assetType = assetType;
	}

	@PropertyUI(displayName = "Cabinet", order = 4)
	@Column(name= "CABINETINDEX")
	public int getCabinetIndex() {
		return cabinetIndex;
	}

	public void setCabinetIndex(int cabinetIndex) {
		this.cabinetIndex = cabinetIndex;
	}

	@PropertyUI(displayName = "Shelf", order = 5)
	@Column(name= "SHELFINDEX")
	public Integer getShelfIndex() {
		return shelfIndex;
	}

	public void setShelfIndex(Integer shelfIndex) {
		this.shelfIndex = shelfIndex;
	}

	@PropertyUI(displayName = "Index On Slot", order = 7)
	@Column(name= "SLOTINDEX")
	public int getSlotIndex() {
		return slotIndex;
	}

	public void setSlotIndex(int slotIndex) {
		this.slotIndex = slotIndex;
	}

	@PropertyUI(displayName = "Index On Board", order = 8)
	@Column(name= "INTERFACEINDEX")
	public Integer getInterfaceIndex() {
		return interfaceIndex;
	}

	public void setInterfaceIndex(Integer interfaceIndex) {
		this.interfaceIndex = interfaceIndex;
	}

	@Column(name = "MODEL_IDENTIFIER")
	@Enumerated(value = EnumType.STRING)
	public NodeInterfaceType getModelIdentifier() {
		return modelIdentifier;
	}

	public void setModelIdentifier(NodeInterfaceType modelIdentifier) {
		this.modelIdentifier = modelIdentifier;
	}

	@PropertyUI(displayName = "Interface Name", order = 9)
	@Column(name= "INTERFACENAME")
	public String getInterfaceName() {
		return interfaceName;
	}

	public void setInterfaceName(String interfaceName) {
		this.interfaceName = interfaceName;
	}

	@PropertyUI(displayName = "Interface Type", order = 10)
	@Column(name= "INTERFACETYPE")
	public String getInterfaceType() {
		return interfaceType;
	}

	public void setInterfaceType(String interfaceType) {
		this.interfaceType = interfaceType;
	}

	@PropertyUI(displayName = "Line State", order = 11)
	@Enumerated(EnumType.STRING)
	@Column(name= "NODESTATE")
	public InterfaceState getNodeState() {
		return nodeState;
	}

	public void setNodeState(InterfaceState nodeState) {
		this.nodeState = nodeState;
	}

	@PropertyUI(displayName = "S-VLAN", order = 11)
	@Column(name= "VLANID")
	public String getVlanId() {
		return vlanId;
	}

	public void setVlanId(String vlanId) {
		this.vlanId = vlanId;
	}

	@PropertyUI(displayName = "C-VLAN", order = 12)
	@Column(name= "CVLANID")
	public String getcVlanId() {
		return cVlanId;
	}

	public void setcVlanId(String cVlanId) {
		this.cVlanId = cVlanId;
	}

	@Column(name= "VLANSETTRUNK")
	@PropertyUI(displayName = "Vlan Set Trunk", order = 13)
	public String getvLanSetTrunk() {
		return vLanSetTrunk;
	}

	
	public void setvLanSetTrunk(String vLanSetTrunk) {
		this.vLanSetTrunk = vLanSetTrunk;
	}

	@PropertyUI(displayName = "MAC", order = 14)
	@Column(name= "MAC")
	public String getMac() {
		return mac;
	}

	public void setMac(String mac) {
		this.mac = mac;
	}

	@PropertyUI(displayName = "External State", order = 14)
	@Column(name= "EXTERNALSTATE")
	public String getExternalState() {
		return externalState;
	}

	public void setExternalState(String externalState) {
		this.externalState = externalState;
	}

	@PropertyUI(displayName = "Possible Level", order = 15)
	@Column(name= "POSSIBLELEVEL")
	public Long getPossibleLevel() {
		return possibleLevel;
	}

	public void setPossibleLevel(Long possibleLevel) {
		this.possibleLevel = possibleLevel;
	}

	@PropertyUI(displayName = "Interface Status", order = 16)
	@Column(name= "INTERFACESTATUS")
	public String getInterfaceStatus() {
		return interfaceStatus;
	}

	public void setInterfaceStatus(String interfaceStatus) {
		this.interfaceStatus = interfaceStatus;
	}

	@PropertyUI(displayName = "SFP Description", order = 17)
	@Column(name= "SFPDESCRIPTION")
	public String getSfpDescription() {
		return sfpDescription;
	}

	public void setSfpDescription(String sfpDescription) {
		this.sfpDescription = sfpDescription;
	}

	@PropertyUI(displayName = "Caption", order = 18)
	@Column(name= "CAPTION")
	public String getCaption() {
		return caption;
	}

	public void setCaption(String caption) {
		this.caption = caption;
	}

	@PropertyUI(displayName = "Admin Stat", order = 19)
	@Column(name= "ADMINSTATUS")
	public String getAdminStatus() {
		return adminStatus;
	}

	public void setAdminStatus(String adminStatus) {
		this.adminStatus = adminStatus;
	}

	@PropertyUI(displayName = "Station Name", order = 20)
	@Column(name = "STATION_NAME")
	public String getStationName() {
		return stationName;
	}

	public void setStationName(String stationName) {
		this.stationName = stationName;
	}

	@PropertyUI(displayName = "Physical Interface", order = 21)
	@Column(name = "Physical_Interface")
	@Enumerated(EnumType.STRING)
	public RingInterfaceConfiguration getPhysicalInterface() {
		return physicalInterface;
	}

	public void setPhysicalInterface(RingInterfaceConfiguration physicalInterface) {
		this.physicalInterface = physicalInterface;
	}

	@PropertyUI(displayName = "Technology", order = 22)
	@Column(name= "TECHNOLOGY")
	public String getTechnology() {
		return technology;
	}

	public void setTechnology(String technology) {
		this.technology = technology;
	}

	@Column(name = "NODE_INDEX")
	public String getNodeIndex() {
		return nodeIndex;
	}

	public void setNodeIndex(String nodeIndex) {
		this.nodeIndex = nodeIndex;
	}

	@PropertyUI(displayName = "Port Type", order = 6)
	@Column(name = "NODE_TYPE")
	public String getNodeType() {
		return nodeType;
	}

	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}

	@PropertyUI(displayName = "Port SN", order = 10)
	@Column(name = "SERIAL_NUMBER")
	public String getSerialNumber() {
		return serialNumber;
	}

	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}

	@PropertyUI(displayName = "Port Issue Number", order = 11)
	@Column(name= "ISSUENUMBER")
	public Long getIssueNumber() {
		return issueNumber;
	}

	public void setIssueNumber(Long issueNumber) {
		this.issueNumber = issueNumber;
	}

	@PropertyUI(displayName = "Type Category", order = 12)
	@Column(name = "TYPE_CATEGORY")
	public String getTypeCategory() {
		return typeCategory;
	}

	public void setTypeCategory(String typeCategory) {
		this.typeCategory = typeCategory;
	}

	@Column(name = "NODE_ID")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "NODEBOARDID")
	public String getBoardId() {
		return boardId;
	}

	public void setBoardId(String boardId) {
		this.boardId = boardId;
	}

	@Column(name = "TR_LINK_ID")
	public String getTrLinkId() {
		return trLinkId;
	}

	@Column(name = "IPDATAID")
	public String getIpDataId() {
		return ipDataId;
	}

	public void setIpDataId(String ipDataId) {
		this.ipDataId = ipDataId;
	}

	public void setTrLinkId(String trLinkId) {
		this.trLinkId = trLinkId;
	}

	@Transient
	public Set<String> getTrlinkIds() {

		Set<String> trlinkIds = new HashSet<String>();

		if (trLinkId != null)
			for (String id : trLinkId.split(":"))
				if (id.length() > 0 && id != null && !id.equals("null"))
					trlinkIds.add(id);

		return trlinkIds;
	}

	public LightNodeInterface toLightNodeInterface() {
		LightNodeInterface lightNodeInterface = new LightNodeInterface();
		lightNodeInterface.setId(getId());
		lightNodeInterface.setVersionId(getVersionId());
		lightNodeInterface.setInterfaceName(getInterfaceName());
		lightNodeInterface.setNodeId(getNodeId());
		return lightNodeInterface;
	}

	@Column(name = "lambdaname")
	public String getLambdaName() {
		return lambdaName;
	}

	public void setLambdaName(String lambdaName) {
		this.lambdaName = lambdaName;
	}

	@Column(name = "frequency")
	public Float getFrequency() {
		return frequency;
	}

	public void setFrequency(Float frequency) {
		if (frequency != null)
			this.frequency = frequency;
	}

	@Column(name = "boardtypecode")
	public String getBoardTypeCode() {
		return boardTypeCode;
	}

	public void setBoardTypeCode(String boardTypeCode) {
		this.boardTypeCode = boardTypeCode;
	}

	@Column(name = "port_caption")
	public String getPortCaption() {
		return portCaption;
	}

	public void setPortCaption(String portCaption) {
		this.portCaption = portCaption;
	}

	@Column(name = "ZONE_NAME")
	public String getZoneName() {
		return zoneName;
	}

	public void setZoneName(String zoneName) {
		this.zoneName = zoneName;
	}

	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	@Transient
	public boolean isDown() {

		if (getNodeState() != null && (getNodeState() == InterfaceState.DOWN
				|| getNodeState() == InterfaceState.DOWNDISABLED || getNodeState() == InterfaceState.DOWNERRDISABLED
				|| getNodeState() == InterfaceState.DOWNFAULTY || getNodeState() == InterfaceState.DOWNMONITORING
				|| getNodeState() == InterfaceState.DOWNNOTCONNECTED))
			return true;
		else
			return false;
	}

	@Transient
	public boolean isModem() {
		return NodeInterfaceType.valueOf(getInterfaceType()) == NodeInterfaceType.IF;
	}

	@Transient
	public String getKey() {

		return getNodeIndex();
	}

	public void setFrequency(float frequency) {
		this.frequency = frequency;
	}

	@Column(name = "SITE_ID")
	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}
	
	@Transient
	public boolean hasConnection() {
		Set<String> trlinkIds = getTrlinkIds();
		return trlinkIds != null && trlinkIds.size() > 0;
	}
	
	@Transient
	public String getFirstLinkId() {
		if(hasConnection())
			return getTrlinkIds().iterator().next();
		return "";
	}
	
	public void addTrlink(String id) {
		Set<String> trlinkIds = getTrlinkIds();
		trlinkIds.add(id);
		setTrlinks(trlinkIds);
	}
	
	public void removeTrlink(String id) {
		Set<String> trlinkIds = getTrlinkIds();
		trlinkIds.remove(id);
		setTrlinks(trlinkIds);
	}
	
	public void setTrlinks(Set<String> trlinkIds) {
		StringBuffer buffer = new StringBuffer();
		if(trlinkIds != null)
			for (String trlinkId : trlinkIds)
			{
				buffer.append(trlinkId);
				buffer.append(":");
			}
		
		String trlinkId = buffer.length() > 1 ? buffer.substring(0, buffer.length() - 1) : null;
		
		setTrLinkId(trlinkId);
	}
	
	@Column(name = "NODEINTERFACESTATUSID")
	public String getNodeInterfaceStatusId() {
		return nodeInterfaceStatusId;
	}

	public void setNodeInterfaceStatusId(String nodeInterfaceStatusId) {
		this.nodeInterfaceStatusId = nodeInterfaceStatusId;
	}
	
	@Column(name = "DUMPS_SERIAL_NUMBER")
	public String getDumpsSerialNumber() {
		return dumpsSerialNumber;
	}

	public void setDumpsSerialNumber(String dumpsSerialNumber) {
		this.dumpsSerialNumber = dumpsSerialNumber;
	}

	@Transient
	public boolean isShutdown() {
		
		String adminStatus = getAdminStatus();
		
		if(adminStatus == null)
			
			return false;
		
		if(adminStatus.equalsIgnoreCase( AdminStatus.SHUTDOWN.toString()))
			
			return true;
		
		return false;
		
	}
	@Column(name="nodeInterfaceId")
	public String getNodeInterfaceId() {
		return nodeInterfaceId;
	}

	public void setNodeInterfaceId(String nodeInterfaceId) {
		this.nodeInterfaceId = nodeInterfaceId;
	}

	public static NodeInterface toNodeInterface(InvNodeInterface invNodeInterface) {
		NodeInterface nodeInterface = new NodeInterface();
		nodeInterface.setInterfaceName(invNodeInterface.getInterfaceName());
		nodeInterface.setIpData(invNodeInterface.getIpDataId());
		nodeInterface.setNodeState(invNodeInterface.getNodeState()); 
		nodeInterface.setVlanId(invNodeInterface.getVlanId());
		nodeInterface.setCVlanId(invNodeInterface.getcVlanId());
		nodeInterface.setVlanSetTrunk(invNodeInterface.getvLanSetTrunk());
		nodeInterface.setVersionId(invNodeInterface.getVersionId());
		nodeInterface.setInterfaceIndex(invNodeInterface.getInterfaceIndex());
		nodeInterface.setExternalStateDescription(invNodeInterface.getExternalState());
		nodeInterface.setLambdaName(invNodeInterface.getLambdaName());
		nodeInterface.setSfpDescription(invNodeInterface.getSfpDescription()); 
		nodeInterface.setNodeInterfaceStatus(invNodeInterface.getNodeInterfaceStatusId());
		nodeInterface.setNodeId(invNodeInterface.getNodeId());  
		nodeInterface.setFrequency(invNodeInterface.getFrequency());
		nodeInterface.setSerial(invNodeInterface.getSerialNumber());
		nodeInterface.setStationName(invNodeInterface.getStationName());
		nodeInterface.setPhysicalInterface(invNodeInterface.getPhysicalInterface());
		nodeInterface.setDumpsSerialNumber(invNodeInterface.getDumpsSerialNumber());
		nodeInterface.setInsertdate(LocalDateTime.now());
		return nodeInterface;
	}
}