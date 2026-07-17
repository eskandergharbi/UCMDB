package com.nettom.ace.ucmdb.domain.model.view.network;


import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import com.mobinets.nep.client.enums.PropertyUI;
import com.mobinets.nep.client.model.common.PersistentEntity;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LinkType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionTechnology;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink.LastModifiedModule;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink.ParentProcess;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.PortFlowDirection;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvBoard;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;

@Entity
@Table(name = "UCMDB_TRANSMISSIONLINK_VW")
public class InvTransmissionLink extends Followed implements PersistentEntity<String> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	private String id;
	private String name;
	private LocalDateTime provisionedDate;

	private String fromSite;
	private String toSite;
	private String fromSiteId;
	private String toSiteId;
	private String toSiteName;
	private String fromZone;
	private String toZone;
	private String hubSite1;
	private String hubSite2;
	private TransmissionTechnology technologie;

	private Long nbPcmLink;
	private Long nbPcmLinkUnused;
	private Long nbPcmChanUnused;
	private Long duplication;
	private Float frequency;

	private String levelxlink;
	private String objectId;
	private String instanceType;
	private String node1;
	private String node2;
	private String node1Model;
	private String node1Name;
	private String node2Model;
	private String node2Name;
	private String node1Id;
	private String node2Id;
	private String nodeInterface1Id;
	private String nodeInterface2Id;
	private String nodeInterface1Name;
	private String nodeInterface2Name;

	private Float congestionThreshold;

	private String vcCfgDescription;
	private Float routingMetric = 100f * 1024f * 1024f;
	protected Boolean ethToMLppp = false;
	@Transient
	public double e1congestion;
	@Transient
	public double ethcongestion;
	@Transient
	private String site1Id;
	@Transient
	private String site2Id;
	private String netStatusName;
	private String linkName;
	private String typeName;
	private String typeDtype;
	private String manufacturer;

	private String shelfType1;
	private String shelfType2;
	private String board1Type;
	private String board1Id;
	private String board1Caption;
	private String board1TerminalId;
	private String board1FarEndId;
	private String board2Type;
	private String board2Id;
	private String board2Caption;
	private String board2TerminalId;
	private String board2FarEndId;

	private String board1Index;
	private String board2Index;

	private LocalDateTime linkDate;
	private String requester;
	private LastModifiedModule lastModifiedIn;

	private Float capacity = 0f;
	private Long e1Capacity = 0L;

	private Boolean isMaintenanceMode;

	// RLAG: radio link aggregation group
	// used for MW hybrid links / enable ethernet traffic aggregation
	private Boolean enabledRlag = false;
	private Boolean isAutoCreated = false;
	private PortFlowDirection direction;

	private String node1Type;
	private String node2Type;
	private TransmissionMode connectionTypeHint = TransmissionMode.UNKNOWN;

	private Integer sourceIndex;

	private String logicalPortName1;
	private String logicalPortName2;

	private Boolean isProtection;

	private ParentProcess parentProcess;

	private String versionId;

	private Double fromSiteLat;
	private String fromSiteName;
	private Double fromSiteLong;
	private Double toSiteLat;
	private Double toSiteLong;
	private LinkType linkType;
	
	private String dtype;
	private NodeInterfaceType nodeInterface1Type;
	private NodeInterfaceType nodeInterface2Type;

	private String node1manufacturer;
	private String node2manufacturer;
	
	@Override
	@Id
	@Column(name = "TRLINKID", nullable = false)
	public String getId() {
		return this.id;
	}

	@Override
	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "LinkTypeID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String linkType) {
		this.instanceType = linkType;
	}

	@Column(name = "NAME", length = 200)
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "OBJECTID", length = 200)
	@PropertyUI(displayName = "Transmission Link ID", order = 0)
	public String getObjectId() {
		return this.objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "NBPCMLINK")
	public Long getNbPcmLink() {
		return this.nbPcmLink;
	}

	public void setNbPcmLink(Long nbPcmLink) {
		this.nbPcmLink = nbPcmLink;
	}

	@Column(name = "NBPCMLINKUNUSED")
	public Long getNbPcmLinkUnused() {
		return this.nbPcmLinkUnused;
	}

	public void setNbPcmLinkUnused(Long nbPcmLinkUnused) {
		this.nbPcmLinkUnused = nbPcmLinkUnused;
	}

	@Column(name = "NBPCMCHANUNUSED")
	public Long getNbPcmChanUnused() {
		return this.nbPcmChanUnused;
	}

	public void setNbPcmChanUnused(Long nbPcmChanUnused) {
		this.nbPcmChanUnused = nbPcmChanUnused;
	}

	@Column(name = "DUPLICATION")
	public Long getDuplication() {
		return this.duplication;
	}

	public void setDuplication(Long duplication) {
		this.duplication = duplication;
	}

	@Column(name = "FREQUENCY")
	public Float getFrequency() {
		return frequency;
	}

	public void setFrequency(Float frequency) {
		this.frequency = frequency;
	}

	@Column(name = "NODE1ID")
	public String getNode1Id() {
		return node1Id;
	}

	public void setNode1Id(String node1Id) {
		this.node1Id = node1Id;
	}

	@Column(name = "NODE2ID")
	public String getNode2Id() {
		return node2Id;
	}

	public void setNode2Id(String node2Id) {
		this.node2Id = node2Id;
	}

	@Lob
	@Column(name = "VC_DESCRIPTION")
	public String getVcCfgDescription() {
		return vcCfgDescription;
	}

	public void setVcCfgDescription(String vcCfgDescription) {
		this.vcCfgDescription = vcCfgDescription;
	}

	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}
	@Override
	public void setProvisionedDate(LocalDateTime provisionedDate) {
		this.provisionedDate = provisionedDate;
	}

	@Column(name = "ROUTINGMETRIC")
	public Float getRoutingMetric() {
		return routingMetric;
	}

	public void setRoutingMetric(Float routingMetric) {
		this.routingMetric = routingMetric;
	}

	@Column(name = "NODEINTERFACE1ID", length = 100)
	public String getNodeInterface1Id() {
		return nodeInterface1Id;
	}

	public void setNodeInterface1Id(String nodeInterface1Id) {
		this.nodeInterface1Id = nodeInterface1Id;
	}

	@Column(name = "NODEINTERFACE2ID", length = 100)
	public String getNodeInterface2Id() {
		return nodeInterface2Id;
	}

	public void setNodeInterface2Id(String nodeInterface2Id) {
		this.nodeInterface2Id = nodeInterface2Id;
	}

	@Column(name = "LXLINKID")
	@XmlIDREF
	public String getLevelxlink() {
		return this.levelxlink;
	}

	public void setLevelxlink(String levelxlink) {
		this.levelxlink = levelxlink;
	}

	@Transient
	public String getSite1Id() {
		return site1Id;
	}

	public void setSite1Id(String site1Id) {
		this.site1Id = site1Id;
	}

	@Transient
	public String getSite2Id() {
		return site2Id;
	}

	public void setSite2Id(String site2Id) {
		this.site2Id = site2Id;
	}

	@Column(name = "LINKNAME")
	@PropertyUI(displayName = "Link Name", order = 1)
	public String getLinkName() {
		return linkName;
	}
	public void setLinkName(String linkName) {
		this.linkName = linkName;
	}
	@Column(name = "TYPE_DTYPE")
	public String getTypeDtype() {
		return typeDtype;
	}
	public void setTypeDtype(String typeDtype) {
		this.typeDtype = typeDtype;
	}

	@Column(name = "LINKDATE")
	@PropertyUI(displayName = "Link Date", order = 45)
	public LocalDateTime getLinkDate() {
		return linkDate;
	}

	public void setLinkDate(LocalDateTime linkDate) {
		this.linkDate = linkDate;
	}

	@Column(name = "REQUESTER")
	@PropertyUI(displayName = "Requester", order = 46)
	public String getRequester() {
		return requester;
	}

	public void setRequester(String requester) {
		this.requester = requester;
	}

	@Column(name = "LASTMODIFIEDIN")
	@Enumerated(EnumType.STRING)
	public LastModifiedModule getLastModifiedIn() {
		return lastModifiedIn;
	}

	public void setLastModifiedIn(LastModifiedModule lastModifiedIn) {
		this.lastModifiedIn = lastModifiedIn;
	}

	@Column(name = "CONGESTIONTHRESHOLD")
	@PropertyUI(displayName = "Congestion Threshold", order = 47)
	public Float getCongestionThreshold() {
		return congestionThreshold;
	}

	public void setCongestionThreshold(Float congestionThreshold) {
		this.congestionThreshold = congestionThreshold;
	}

	@Column(name = "ETHTOMLPPP")
	public Boolean getEthToMLppp() {
		return ethToMLppp;
	}

	public void setEthToMLppp(Boolean ethToMLppp) {
		this.ethToMLppp = ethToMLppp;
	}

	@Column(name = "CAPACITY")
	@PropertyUI(displayName = "Capacity", order = 48)
	public Float getCapacity() {
		return capacity;
	}

	public void setCapacity(Float capacity) {
		this.capacity = capacity;
	}

	@Column(name = "E1CAPACITY")
	public Long getE1Capacity() {
		return e1Capacity;
	}

	public void setE1Capacity(Long e1Capacity) {
		this.e1Capacity = e1Capacity;
	}

	@Column(name = "FROMSITE")
	@PropertyUI(displayName = "From Site", order = 3)
	public String getFromSite() {
		return fromSite;
	}

	public void setFromSite(String fromSite) {
		this.fromSite = fromSite;
	}

	@Column(name = "FROMZONE")
	@PropertyUI(displayName = "From Zone", order = 3)
	public String getFromZone() {
		return fromZone;
	}

	public void setFromZone(String fromZone) {
		this.fromZone = fromZone;
	}

	@Column(name = "TOZONE")
	@PropertyUI(displayName = "To Zone", order = 4)
	public String getToZone() {
		return toZone;
	}

	public void setToZone(String toZone) {
		this.toZone = toZone;
	}

	@Column(name = "TOSITE")
	@PropertyUI(displayName = "To Site", order = 4)
	public String getToSite() {
		return toSite;
	}

	public void setToSite(String toSite) {
		this.toSite = toSite;
	}
	@Column(name = "TOSITE_ID")
	public String getToSiteId() {
		return toSiteId;
	}
	public void setToSiteId(String toSiteId) {
		this.toSiteId = toSiteId;
	}
	@Column(name = "FROMSITE_ID")
	public String getFromSiteId() {
		return fromSiteId;
	}
	public void setFromSiteId(String fromSiteId) {
		this.fromSiteId = fromSiteId;
	}

	@Column(name = "HUBSITE1")
	@PropertyUI(displayName = "Hub Site 1", order = 5)
	public String getHubSite1() {
		return hubSite1;
	}

	public void setHubSite1(String hubSite1) {
		this.hubSite1 = hubSite1;
	}

	@Column(name = "HUBSITE2")
	@PropertyUI(displayName = "Hub Site 2", order = 6)
	public String getHubSite2() {
		return hubSite2;
	}

	public void setHubSite2(String hubSite2) {
		this.hubSite2 = hubSite2;
	}

	@Column(name = "TYPENAME")
	@PropertyUI(displayName = "Link type", order = 2)
	public String getTypeName() {
		return typeName;
	}

	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}

	@Column(name = "TECHNOLOGY")
	@PropertyUI(displayName = "Technology", order = 24)
	public TransmissionTechnology getTechnologie() {
		return technologie;
	}

	public void setTechnologie(TransmissionTechnology technologie) {
		this.technologie = technologie;
	}

	@Column(name = "MAXE1CAPACITY")
	@PropertyUI(displayName = "Max E1 Capacity", order = 24)
	public Long getMaxE1Capacity() {
		return getE1Capacity();
	}

	public void setMaxE1Capacity(Long maxE1Capacity) {
		setE1Capacity(maxE1Capacity);
	}

	@Column(name = "ENABLEDRLAG")
	public Boolean isEnabledRlag() {
		return enabledRlag;
	}

	public void setEnabledRlag(Boolean enableRlag) {
		this.enabledRlag = enableRlag;
	}

	@Column(name = "MAINTENANCEMODE")
	@PropertyUI(displayName = "Maintenance Mode", order = 52)
	public Boolean getIsMaintenanceMode() {
		return isMaintenanceMode;
	}

	public void setIsMaintenanceMode(Boolean isMaintenanceMode) {
		this.isMaintenanceMode = isMaintenanceMode;
	}

	@Override
	@Transient
	public PointElementType getFollowedElmentType() {
		return PointElementType.trlink;
	}

	@Column(name = "ISAUTOCREATED")
	@PropertyUI(displayName = "Is Auto Created", order = 55)
	public Boolean getIsAutoCreated() {
		return isAutoCreated;
	}

	public void setIsAutoCreated(Boolean isAutoCreated) {
		this.isAutoCreated = isAutoCreated;
	}

	@Column(name = "DIRECTION")
	@Enumerated(EnumType.ORDINAL)
	public PortFlowDirection getDirection() {
		return direction;
	}

	public void setDirection(PortFlowDirection direction) {
		this.direction = direction;
	}

	@Column(name = "NODE1TYPE")
	@PropertyUI(displayName = "Node 1 Type", order = 7)
	public String getNode1Type() {
		return node1Type;
	}

	public void setNode1Type(String node1Type) {
		this.node1Type = node1Type;
	}

	@Column(name = "NODE2TYPE")
	@PropertyUI(displayName = "Node 2 Type", order = 11)
	public String getNode2Type() {
		return node2Type;
	}

	public void setNode2Type(String node2Type) {
		this.node2Type = node2Type;
	}

	@Transient
	public TransmissionMode getConnectionTypeHint() {
		return connectionTypeHint;
	}

	public void setConnectionTypeHint(TransmissionMode connectionTypeHint) {
		this.connectionTypeHint = connectionTypeHint;
	}

	@Column(name = "SOURCEINDEX")
	@PropertyUI(displayName = "Source Index", order = 65)
	public Integer getSourceIndex() {
		if (sourceIndex != null)
			return sourceIndex;
		else
			return 1;
	}

	public void setSourceIndex(Integer sourceIndex) {
		this.sourceIndex = sourceIndex;
	}

	@Column(name = "PARENT_PROCESS")
	@PropertyUI(displayName = "Parent Process", order = 79)
	@Enumerated(EnumType.STRING)
	public ParentProcess getParentProcess() {
		return parentProcess;
	}

	public void setParentProcess(ParentProcess parentProcess) {
		this.parentProcess = parentProcess;
	}

	@Column(name = "NODE1")
	@PropertyUI(displayName = "Node 1", order = 8)
	public String getNode1() {
		return node1;
	}

	public void setNode1(String node1) {
		this.node1 = node1;
	}

	@Column(name = "NODE2")
	@PropertyUI(displayName = "Node 2", order = 12)
	public String getNode2() {
		return node2;
	}

	public void setNode2(String node2) {
		this.node2 = node2;
	}

	@Column(name = "NODE1MODEL")
	@PropertyUI(displayName = "Node 1 Model", order = 9)
	public String getNode1Model() {
		return node1Model;
	}

	public void setNode1Model(String node1Model) {
		this.node1Model = node1Model;
	}

	@Column(name = "NODE1NAME")
	@PropertyUI(displayName = "Node 1 Name", order = 10)
	public String getNode1Name() {
		return node1Name;
	}

	public void setNode1Name(String node1Name) {
		this.node1Name = node1Name;
	}

	@Column(name = "NODE2MODEL")
	@PropertyUI(displayName = "Node 2 Model", order = 13)
	public String getNode2Model() {
		return node2Model;
	}

	public void setNode2Model(String node2Model) {
		this.node2Model = node2Model;
	}

	@Column(name = "NODE2NAME")
	@PropertyUI(displayName = "Node 2 Name", order = 14)
	public String getNode2Name() {
		return node2Name;
	}

	public void setNode2Name(String node2Name) {
		this.node2Name = node2Name;
	}

	@Column(name = "BOARD1TYPE")
	@PropertyUI(displayName = "Board 1 Type", order = 15)
	public String getBoard1Type() {
		return board1Type;
	}

	public void setBoard1Type(String board1Type) {
		this.board1Type = board1Type;
	}

	@Column(name = "BOARD1TERMINALID")
	@PropertyUI(displayName = "Board 1 Terminal Id", order = 16)
	public String getBoard1TerminalId() {
		return board1TerminalId;
	}

	public void setBoard1TerminalId(String board1TerminalId) {
		this.board1TerminalId = board1TerminalId;
	}

	@Column(name = "BOARD1FARENDID")
	@PropertyUI(displayName = "Board 1 FarEnd Id", order = 17)
	public String getBoard1FarEndId() {
		return board1FarEndId;
	}

	public void setBoard1FarEndId(String board1FarEndId) {
		this.board1FarEndId = board1FarEndId;
	}

	@Column(name = "BOARD2TYPE")
	@PropertyUI(displayName = "Board 2 Type", order = 18)
	public String getBoard2Type() {
		return board2Type;
	}

	public void setBoard2Type(String board2Type) {
		this.board2Type = board2Type;
	}

	@Column(name = "BOARD2TERMINALID")
	@PropertyUI(displayName = "Board 2 Termianl Id", order = 19)
	public String getBoard2TerminalId() {
		return board2TerminalId;
	}

	public void setBoard2TerminalId(String board2TerminalId) {
		this.board2TerminalId = board2TerminalId;
	}

	@Column(name = "BOARD2FARENDID")
	@PropertyUI(displayName = "Board 2 FarEnd Id", order = 20)
	public String getBoard2FarEndId() {
		return board2FarEndId;
	}

	public void setBoard2FarEndId(String board2FarEndId) {
		this.board2FarEndId = board2FarEndId;
	}

	@Column(name = "NODEINTERFACE1NAME")
	@PropertyUI(displayName = "Node Interface 1", order = 21)
	public String getNodeInterface1Name() {
		return nodeInterface1Name;
	}

	public void setNodeInterface1Name(String nodeInterface1Name) {
		this.nodeInterface1Name = nodeInterface1Name;
	}

	@Column(name = "NODEINTERFACE2NAME")
	@PropertyUI(displayName = "Node Interface 2", order = 22)
	public String getNodeInterface2Name() {
		return nodeInterface2Name;
	}

	public void setNodeInterface2Name(String nodeInterface2Name) {
		this.nodeInterface2Name = nodeInterface2Name;
	}

	@Column(name = "NEPSTATUS_NAME")
	@PropertyUI(displayName = "Status", order = 53)
	public String getNetStatusName() {
		return netStatusName;
	}

	public void setNetStatusName(String netStatusName) {
		this.netStatusName = netStatusName;
	}

	@Column(name = "SHELFTYPE1")
	@PropertyUI(displayName = "Shelf Type 1", order = 77)
	public String getShelfType1() {
		return shelfType1;
	}

	public void setShelfType1(String shelfType1) {
		this.shelfType1 = shelfType1;
	}

	@Column(name = "SHELFTYPE2")
	@PropertyUI(displayName = "Shelf Type 2", order = 78)
	public String getShelfType2() {
		return shelfType2;
	}

	public void setShelfType2(String shelfType2) {
		this.shelfType2 = shelfType2;
	}

	@Column(name = "MANUFACTURER")
	@PropertyUI(displayName = "Manufacturer", order = 25)
	public String getManufacturer() {
		return manufacturer;
	}

	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}

	@Column(name = "BOARD1INDEX")
	@PropertyUI(displayName = "Board 1", order = 66)
	public String getBoard1Index() {
		return board1Index;
	}

	public void setBoard1Index(String board1Index) {
		this.board1Index = board1Index;
	}

	@Column(name = "BOARD2INDEX")
	@PropertyUI(displayName = "Board 2", order = 67)
	public String getBoard2Index() {
		return board2Index;
	}

	public void setBoard2Index(String board2Index) {
		this.board2Index = board2Index;
	}

	@Column(name = "LOGICALPORTNAME1")
	@PropertyUI(displayName = "Logical Port Name 1", order = 71)
	public String getLogicalPortName1() {
		return logicalPortName1;
	}

	public void setLogicalPortName1(String logicalPortName1) {
		this.logicalPortName1 = logicalPortName1;
	}

	@Column(name = "LOGICALPORTNAME2")
	@PropertyUI(displayName = "Logical Port Name 2", order = 72)
	public String getLogicalPortName2() {
		return logicalPortName2;
	}

	public void setLogicalPortName2(String logicalPortName2) {
		this.logicalPortName2 = logicalPortName2;
	}

	@Column(name = "ISPROTECTION")
	@PropertyUI(displayName = "Is Protection", order = 57)
	public Boolean getIsProtection() {
		return isProtection;
	}

	public void setIsProtection(Boolean isProtection) {
		this.isProtection = isProtection;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "fromsite_lat")
	public Double getFromSiteLat() {
		return fromSiteLat;
	}

	public void setFromSiteLat(Double fromSiteLat) {
		this.fromSiteLat = fromSiteLat;
	}
	@Column(name = "fromsite_long")
	public Double getFromSiteLong() {
		return fromSiteLong;
	}

	public void setFromSiteLong(Double fromSiteLong) {
		this.fromSiteLong = fromSiteLong;
	}
	@Column(name = "tosite_lat")
	public Double getToSiteLat() {
		return toSiteLat;
	}

	public void setToSiteLat(Double toSiteLat) {
		this.toSiteLat = toSiteLat;
	}
	@Column(name = "tosite_long")
	public Double getToSiteLong() {
		return toSiteLong;
	}

	public void setToSiteLong(Double toSiteLong) {
		this.toSiteLong = toSiteLong;
	}
	@Transient
	public InvTransmissionLinkType getInvTransmissionLinkType()  {
		if(getType() !=null) {
			InvTransmissionLinkType invTransmissionLinkType = new InvTransmissionLinkType();
			invTransmissionLinkType.setId(getType());
			invTransmissionLinkType.setName(getTypeName());
			return invTransmissionLinkType;
		}
		return null;
	}

	public void setInvTransmissionLinkType(InvTransmissionLinkType invTransmissionLinkType) {
		if(invTransmissionLinkType!=null) {
			setType(invTransmissionLinkType.getId());
			setTypeName(invTransmissionLinkType.getName());
			setMaxE1Capacity(invTransmissionLinkType.getMaxE1Capacity());
		}

		else {
			setType(null);
			setTypeName(null);
		}

	}
	@Transient
	public InvSite getLightFromSite() {
		InvSite site1 = new InvSite( );
		site1.setId(getFromSiteId());
		site1.setName(getFromSiteName());
		site1.setObjectId(getFromSite());
		 
		return site1;
	}
	

	 
	public void setLightFromSite(InvSite site1) {
		if(site1!=null) {
			setFromSite(site1.getObjectId());
			setFromSiteId(site1.getId());
			setFromSiteName(site1.getName());
		}else {
			setFromSite(null);
			setFromSiteId(null);
			setFromSiteName(null);
		}
		 
	}
	@Column(name = "fromsite_name")
	public String getFromSiteName() {
		return fromSiteName;
	}
	
	public void setFromSiteName(String fromSiteName) {
		this.fromSiteName=fromSiteName;
	}
	@Transient
	public InvSite getLightToSite() {
		InvSite site2 = new InvSite( );
		site2.setId(getToSiteId());
		site2.setName(getToSiteName());
		site2.setObjectId(getToSite());
		 
		return site2;
	}
	

	 
	public void setLightToSite(InvSite site1) {
		if(site1!=null) {
			setToSite(site1.getObjectId());
			setToSiteId(site1.getId());
			setToSiteName(site1.getName());
		}else {
			setToSite(null);
			setToSiteId(null);
			setToSiteName(null);
		}
		 
	}
	@Column(name = "tosite_name")
	public String getToSiteName() {
		return toSiteName;
	}
	public void setToSiteName(String toSiteName) {
		this.toSiteName=toSiteName;
	}
	@Transient
	public InvNetworkElement getNodeFrom() {
		if(getNode1Id()!=null) {
			InvNetworkElement invNetworkElement = new InvNetworkElement();
			invNetworkElement.setId(getNode1Id());
			invNetworkElement.setNodeName(getNode1Name());
			invNetworkElement.setNodeType(PossibleNodeType.valueOfType((getNode1Type())));
			return invNetworkElement;
		}
		return null;
	}
	public void setNodeFrom(InvNetworkElement invNetworkElement) {
		if(invNetworkElement!=null) {
			setNode1Id(invNetworkElement.getId());
			setNode1(invNetworkElement.getObjectId());
			setNode1Name(invNetworkElement.getNodeName());
			setNode1Type(invNetworkElement.getNodeType().name());
			setNode1Model(invNetworkElement.getModel());
		} else {
			setNode1Id(null);
			setNode1(null);
			setNode1Name(null);
			setNode1Type(null);
			setNode1Model(null);
		}
	}
	@Transient
	public InvNetworkElement getNodeTo() {
		if(getNode2Id()!=null) {
			InvNetworkElement invNetworkElement = new InvNetworkElement();
			invNetworkElement.setId(getNode2Id());
			invNetworkElement.setNodeName(getNode2Name());
			invNetworkElement.setNodeType(PossibleNodeType.valueOfType((getNode2Type())));
			return invNetworkElement;
		}
		return null;
	}
	public void setNodeTo(InvNetworkElement invNetworkElement) {
		if(invNetworkElement!=null) {
			setNode2Id(invNetworkElement.getId());
			setNode2(invNetworkElement.getObjectId());
			setNode2Name(invNetworkElement.getNodeName());
			setNode2Type(invNetworkElement.getNodeType().name());
			setNode2Model(invNetworkElement.getModel());
		} else {
			setNode2Id(null);
			setNode2(null);
			setNode2Name(null);
			setNode2Type(null);
			setNode2Model(null);
		}
	}
	@Column(name = "BOARD1ID")
	public String getBoard1Id() {
		return board1Id;
	}

	public void setBoard1Id(String board1Id) {
		this.board1Id = board1Id;
	}
	@Column(name = "BOARD1_CAPTION")
	public String getBoard1Caption() {
		return board1Caption;
	}

	public void setBoard1Caption(String board1Caption) {
		this.board1Caption = board1Caption;
	}
	@Column(name = "BOARD2ID")
	public String getBoard2Id() {
		return board2Id;
	}

	public void setBoard2Id(String board2Id) {
		this.board2Id = board2Id;
	}
	@Column(name = "BOARD2_CAPTION")
	public String getBoard2Caption() {
		return board2Caption;
	}

	public void setBoard2Caption(String board2Caption) {
		this.board2Caption = board2Caption;
	}
	@Transient
	public InvBoard getNodeBoardFrom() {
		if(getBoard1Id()!=null) {
			InvBoard invBoard = new InvBoard();
			invBoard.setId(getBoard1Id());
			invBoard.setBoardCaption(getBoard1Caption());
			return invBoard;
		}
		return null;
	}
	public void setNodeBoardFrom(InvBoard invBoard) {
		if(invBoard!=null) {
			setBoard1Id(invBoard.getId());
			setBoard1Caption(invBoard.getBoardCaption());
		}else {
			setBoard1Id(null);
			setBoard1Caption(null);
		}
	}
	@Transient
	public InvBoard getNodeBoardTo() {
		if(getBoard2Id()!=null) {
			InvBoard invBoard = new InvBoard();
			invBoard.setId(getBoard2Id());
			invBoard.setBoardCaption(getBoard2Caption());
			return invBoard;
		}
		return null;
	}
	public void setNodeBoardTo(InvBoard invBoard) {
		if(invBoard!=null) {
			setBoard2Id(invBoard.getId());
			setBoard2Caption(invBoard.getBoardCaption());
		}else {
			setBoard2Id(null);
			setBoard2Caption(null);
		}
	}
	@Transient
	public InvNodeInterface getInvNodeInterfaceFrom() {
		if(getNodeInterface1Id()!=null) {
			InvNodeInterface invNodeInterface = new InvNodeInterface();
			invNodeInterface.setId(getNodeInterface1Id());
			invNodeInterface.setInterfaceName(getNodeInterface1Name());
			return invNodeInterface;
		}
		return null;
	}
	public void setInvNodeInterfaceFrom(InvNodeInterface invNodeInterface) {
		if(invNodeInterface!=null) {
			setNodeInterface1Id(invNodeInterface.getId());
			setNodeInterface1Name(invNodeInterface.getInterfaceName());
		}else {
			setNodeInterface1Id(null);
			setNodeInterface1Name(null);
		}
	}
	@Transient
	public InvNodeInterface getInvNodeInterfaceTo() {
		if(getNodeInterface2Id()!=null) {
			InvNodeInterface invNodeInterface = new InvNodeInterface();
			invNodeInterface.setId(getNodeInterface2Id());
			invNodeInterface.setInterfaceName(getNodeInterface2Name());
			return invNodeInterface;
		}
		return null;
	}
	public void setInvNodeInterfaceTo(InvNodeInterface invNodeInterface) {
		if(invNodeInterface!=null) {
			setNodeInterface2Id(invNodeInterface.getId());
			setNodeInterface2Name(invNodeInterface.getInterfaceName());
		}else {
			setNodeInterface2Id(null);
			setNodeInterface2Name(null);
		}
	}

	@Transient
	public NetStatus getInvNetStatus() {
		if(getNetStatus()==null) return null;
		NetStatus netStatus = new NetStatus();
		netStatus.setId(getNetStatus());
		netStatus.setName(getNetStatusName());
		return netStatus;
	}

	public void setInvNetStatus(NetStatus netStatus) {
		if (netStatus != null) {
			setNetStatus(netStatus.getId());
			setNetStatusName(netStatus.getName());
		}
	}
	@Transient
	public boolean isConfigured() {

		if(getNodeInterface1Id() != null && getNodeInterface2Id() != null)
			return true;
		return false;
	}
	@Column(name = "LINK_TYPE_TYPE")
	public LinkType getLinkType() {
		return linkType;
	}

	public void setLinkType(LinkType linkType) {
		this.linkType = linkType;
	}
	@Transient
	public boolean isMwLinkAndEnabledRlag() {
		return enabledRlag && linkType!=null &&  linkType.equals(LinkType.MW);
	}

	@Transient
	public boolean isInternalTrLink() {
		if(fromSiteId != null && toSiteId!= null)
		{
			if(fromSiteId.equals(toSiteId))
			{
				return true;
			}	
		}
		return false;
	}

	@Column(name="dtype")
	public String getDtype() {
		return dtype;
	}

	public void setDtype(String dtype) {
		this.dtype = dtype;
	}

	@Column(name="nodeinterface1type")
	@Enumerated(value = EnumType.STRING)
	public NodeInterfaceType getNodeInterface1Type() {
		return nodeInterface1Type;
	}

	public void setNodeInterface1Type(NodeInterfaceType nodeInterface1Type) {
		this.nodeInterface1Type = nodeInterface1Type;
	}

	@Column(name="nodeinterface2type")
	@Enumerated(value = EnumType.STRING)
	public NodeInterfaceType getNodeInterface2Type() {
		return nodeInterface2Type;
	}

	public void setNodeInterface2Type(NodeInterfaceType nodeInterface2Type) {
		this.nodeInterface2Type = nodeInterface2Type;
	}

	@Column(name="node1manufacturer")
	public String getNode1manufacturer() {
		return node1manufacturer;
	}

	public void setNode1manufacturer(String node1manufacturer) {
		this.node1manufacturer = node1manufacturer;
	}

	@Column(name="node2manufacturer")
	public String getNode2manufacturer() {
		return node2manufacturer;
	}

	public void setNode2manufacturer(String node2manufacturer) {
		this.node2manufacturer = node2manufacturer;
	}
	
	
	
	
	

}
