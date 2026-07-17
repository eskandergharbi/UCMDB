package com.nettom.ace.ucmdb.domain.model.network;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.OneToOne;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import com.nettom.ace.ucmdb.domain.model.NepPhysicalLink;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.PathMw;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode;
import com.nettom.ace.ucmdb.domain.model.dimension.DimLink;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.PortFlowDirection;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 *
 * @author habdine
 */
@Entity
@Table(name = "TRANSMISSIONLINK")
public class TransmissionLink extends NepPhysicalLink implements DimLink, NptObject<TransmissionLink>,
IElementWithAdditionalInfo, IElementWithName, EntryWithObjectId {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	public static final String PROBLEM_NOT_ENOUGH_E1_PORTS = "Link Congested, Not Enough E1 Ports";
	public static final String PROBLEM_NOT_ENOUGH_ETH_PORTS = "Link Congested, Not Enough ETH Ports";
	public static final String PROBLEM_CHECK_MB_CAPACITY = "Link congested check MB capacity";
	public static final String PROBLEM_NO_E1_PORTS = "Link Congested, No E1 Ports";
	public static final String PROBLEM_NO_ETH_PORTS = "Link Congested, No ETH Ports";
	public static final String PROBLEM_THRESHOLD = "Link congested, Threshold exceeded";
	public static final String PROBLEM_NOT_ENOUGH_LAMBDAS = "Not Enough Lambdas";

	public static final String ROUTE_SPEC_MAIN = "main";
	public static final String ROUTE_SPEC_SPARE = "spare";

	public static final String LINK_DISTANCE = "Link_distance_for_Latency_Calculation";
	public static final String LINK_PERKM = "LINK_PERKM";
	public static final String LINK_QUEUE_SIZE_INBIT = "LINK_QUEUE_SIZE_INBIT";
	public static final String PROCESSING_DELAY = "PROCESSING_DELAY";

	public final static String TRLINK = "trlink";

	public static SimpleDateFormat LINK_DATE_FORMAT = new SimpleDateFormat("dd-MM-yyyy");

	public enum LastModifiedModule {

		Capacity, MW;

		@Override
		public String toString() {
			switch (this) {
			case Capacity:
				return "Capacity";
			case MW:
				return "MW";
			default:
				return null;
			}
		}
	}

	// Fields
	private Long nbPcmLink;
	private Long nbPcmLinkUnused;
	private Long nbPcmChanUnused;
	private Long duplication;
	private Float frequency;

	private String levelxlink;

	private String objectId;
	private String instanceType;
	private String node1Id;
	private String node2Id;
	private String nodeInterface1Id;
	private String nodeInterface2Id;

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

	private String linkName;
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

	private ParentProcess parentProcess;
	private PathMw pathMw;
	private static int trafficChannelsByE1 = 31;
	

	public static int getTrafficChannelsByE1() {
		return trafficChannelsByE1;
	}

	public static void setTrafficChannelsByE1(int tcsByE1) {
		trafficChannelsByE1 = tcsByE1;
	}
	///////////////////////////

	// Constructors

	/** default constructor */
	public TransmissionLink() {
	}

	/** minimal constructor */
	public TransmissionLink(String id) {
		this.id = id;
	}

	// Property accessors
	@Override
	@Id
	@Column(name = "TrLinkID", nullable = false)
	public String getId() {
		return this.id;
	}

	@Override
	public void setId(String id) {
		this.id = id;
	}

	@Override
	@Column(name = "LinkTypeID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String linkType) {
		this.instanceType = linkType;
	}

	@Override
	@Column(name = "Name", length = 200)
	public String getName() {
		return this.name;
	}

	@Override
	public void setName(String name) {
		this.name = name;
	}

	@Override
	@Column(name = "ObjectID", length = 200)
	public String getObjectId() {
		return this.objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "NbPcmLink")
	public Long getNbPcmLink() {
		return this.nbPcmLink;
	}

	public void setNbPcmLink(Long nbPcmLink) {
		this.nbPcmLink = nbPcmLink;
	}

	@Column(name = "NbPcmLinkUnused")
	public Long getNbPcmLinkUnused() {
		return this.nbPcmLinkUnused;
	}

	public void setNbPcmLinkUnused(Long nbPcmLinkUnused) {
		this.nbPcmLinkUnused = nbPcmLinkUnused;
	}

	@Column(name = "NbPcmChanUnused")
	public Long getNbPcmChanUnused() {
		return this.nbPcmChanUnused;
	}

	public void setNbPcmChanUnused(Long nbPcmChanUnused) {
		this.nbPcmChanUnused = nbPcmChanUnused;
	}

	@Column(name = "Duplication")
	public Long getDuplication() {
		return this.duplication;
	}

	public void setDuplication(Long duplication) {
		this.duplication = duplication;
	}

	@Column(name = "Frequency")
	public Float getFrequency() {
		return frequency;
	}

	public void setFrequency(Float frequency) {
		this.frequency = frequency;
	}

	@Column(name = "Node1Id")
	public String getNode1Id() {
		return node1Id;
	}

	public void setNode1Id(String node1Id) {
		this.node1Id = node1Id;
	}

	@Column(name = "Node2Id")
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

	@Column(name = "routingMetric")
	public Float getRoutingMetric() {
		return routingMetric;
	}

	public void setRoutingMetric(Float routingMetric) {
		this.routingMetric = routingMetric;
	}

	@Column(name = "nodeInterface1Id", length = 100)
	public String getNodeInterface1Id() {
		return nodeInterface1Id;
	}

	public void setNodeInterface1Id(String nodeInterface1Id) {
		this.nodeInterface1Id = nodeInterface1Id;
	}

	@Column(name = "nodeInterface2Id", length = 100)
	public String getNodeInterface2Id() {
		return nodeInterface2Id;
	}

	public void setNodeInterface2Id(String nodeInterface2Id) {
		this.nodeInterface2Id = nodeInterface2Id;
	}

	@Column(name = "LXLinkID")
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

	@Column(name = "LinkName", length = 200)
	public String getLinkName() {
		return linkName;
	}

	public void setLinkName(String linkName) {
		this.linkName = linkName;
	}

	@Column(name = "Linkdate")
	public LocalDateTime getLinkDate() {
		return linkDate;
	}

	public void setLinkDate(LocalDateTime linkDate) {
		this.linkDate = linkDate;
	}

	@Column(name = "Requester")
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

	@Column(name = "congestionthreshold")
	public Float getCongestionThreshold() {
		return congestionThreshold;
	}

	public void setCongestionThreshold(Float congestionThreshold) {
		this.congestionThreshold = congestionThreshold;
	}

	@Override
	@Column(name = "ethtomlppp")
	public Boolean getEthToMLppp() {
		return ethToMLppp;
	}

	public void setEthToMLppp(Boolean ethToMLppp) {
		this.ethToMLppp = ethToMLppp;
	}

	@Override
	@Column(name = "Capacity")
	public Float getCapacity() {
		return capacity;
	}

	public void setCapacity(Float capacity) {
		this.capacity = capacity;
	}

	@Column(name = "E1Capacity")
	public Long getE1Capacity() {
		return e1Capacity;
	}

	public void setE1Capacity(Long e1Capacity) {
		this.e1Capacity = e1Capacity;
	}

	@Override
	@Transient
	@XmlTransient
	public Long getMaxE1Capacity() {
		return getE1Capacity();
	}

	public void setMaxE1Capacity(Long maxE1Capacity) {
		setE1Capacity(maxE1Capacity);
	}

	@Column(name = "EnabledRlag")
	public Boolean isEnabledRlag() {
		return enabledRlag;
	}

	public void setEnabledRlag(Boolean enableRlag) {
		this.enabledRlag = enableRlag;
	}

	@Column(name = "maintenancemode")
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

	@Column(name = "isAutoCreated")
	public Boolean getIsAutoCreated() {
		return isAutoCreated;
	}

	public void setIsAutoCreated(Boolean isAutoCreated) {
		this.isAutoCreated = isAutoCreated;
	}

	@Column(name = "direction")
	@Enumerated(EnumType.ORDINAL)
	public PortFlowDirection getDirection() {
		return direction;
	}

	public void setDirection(PortFlowDirection direction) {
		this.direction = direction;
	}

	@Transient
	public String getNode1Type() {
		return node1Type;
	}

	public void setNode1Type(String node1Type) {
		this.node1Type = node1Type;
	}

	@Transient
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
	@Enumerated(EnumType.STRING)
	public ParentProcess getParentProcess() {
		return parentProcess;
	}

	public void setParentProcess(ParentProcess parentProcess) {
		this.parentProcess = parentProcess;
	}

	@Transient
	public boolean isE1() {
		return (this instanceof E1Cable);
	}

	////////////////////// Functions from Bean
	@Override
	@Transient
	public String getEntryName() {
		return getNptName();
	}

	@Override
	@Transient
	public String getNptName() {
		StringBuffer sb = new StringBuffer();
		sb.append(getName());
		sb.append(" - ");
		sb.append(getObjectId());
		return sb.toString();
	}

	public void init(String _version, Site _fromSite, Site _toSite, boolean _isSelected, String _lxLinkType,
			int _indexOnABSites) {

		setVersion(_version);
		/*
		 * setFromSite(_fromSite); setToSite(_toSite); setSelected(_isSelected);
		 * setType(_lxLinkType); setIndexOnABSites(_indexOnABSites);
		 */

	}

	@Transient
	public String getResumedName() {
		return getNptName();
	}

	@Transient
	public String getLinkId() {
		return getID_NPT();
	}

	@Transient
	public long getTotalE1Links() {
		return getMaxE1Capacity();
	}

	@Override
	@Transient
	public TransmissionLink getNptView() {
		return this;
	}

	@Transient
	public String getDuplicationSuffix() {
		String duplicationSuffix = "";
		if (getDuplication() != null) {
			if (getDuplication() == 2)
				duplicationSuffix = "D";
			if (getDuplication() == 3)
				duplicationSuffix = "T";
			if (getDuplication() == 4)
				duplicationSuffix = "Q";
		}
		return duplicationSuffix;
	}

	@Override
	public String toString() {
		return getResumedName();
	}

	public float getDistanceInMeters(double lng1, double lat1, double lng2, double lat2) {

		double earthRadius = 3958.75;
		double dLat = Math.toRadians(lat2 - lat1);
		double dLng = Math.toRadians(lng2 - lng1);
		double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) + Math.cos(Math.toRadians(lat1))
		* Math.cos(Math.toRadians(lat2)) * Math.sin(dLng / 2) * Math.sin(dLng / 2);
		double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
		double dist2 = earthRadius * c;

		int meterConversion = 1609;

		return (new Float(dist2 * meterConversion).floatValue());
	}

	@Override
	@Transient
	public String getID_NPT() {

		return getId();
	}

	@Transient
	public boolean isE1Cable() {
		return isE1();
	}

	@Override
	@Transient
	public String getElementName() {
		return getNptName();
	}

	@Override
	@Transient
	public String getElementId() {
		return getID_NPT();
	}

	public static String getTrLinkKey(String site1ID, String site2ID) {
		String key = site1ID + "-" + site2ID;
		if (site1ID.compareTo(site2ID) > 0)
			key = site2ID + "-" + site1ID;
		return key;
	}

	@Override
	public int compareTo(Object o) {

		return toString().compareTo(o.toString());
	}

	public void setEthToMlppp(boolean ethToMlppp) {
		setEthToMLppp(ethToMlppp);
	}

	public enum ParentProcess {
		UNKNOWN, XML, LLDP, ARP, IPBased, VLAN, ROUTEBUILDER, MANUAL, CSV, OSP, ANPO, TUNNELBUILDER, VNE_SWAP, FIXED,
		BANDWIDTH_PLANNING, SIGNAL_FLOW, AUTO_CONFIGURE, DIRECT_IMPORT, MW_SYNC, STATIC_CONNECTIVITY, DESCRIPTION_BASED;
	}
	
	@Transient
	public boolean isConfigured() {

		if(getNodeInterface1Id() != null && getNodeInterface2Id() != null)
			return true;
		return false;
	}
	
	@OneToOne(fetch = FetchType.EAGER)
	@PrimaryKeyJoinColumn
	@Fetch(FetchMode.JOIN)
	@XmlTransient
	public PathMw getPathMw() {
		return pathMw;
	}
	
	public void setPathMw(PathMw pathMw) {
		this.pathMw = pathMw;
	}
	
	@Transient
	public boolean isInternalTrLink() {
		if(site1Id != null && site2Id!= null)
		{
			if(site1Id.equals(site2Id))
			{
				return true;
			}	
		}
		return false;
	}
}
