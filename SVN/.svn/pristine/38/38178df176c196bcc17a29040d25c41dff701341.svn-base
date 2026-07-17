package com.nettom.ace.ucmdb.domain.model.network.gsm;

import java.time.LocalDateTime;
import java.util.ArrayList;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlSeeAlso;

import org.hibernate.annotations.DiscriminatorOptions; 
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficNode;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TransmissionArchitecture;
import com.nettom.ace.ucmdb.domain.model.network.BtsOrNodeB;
import com.nettom.ace.ucmdb.domain.model.network.NodeCapacityProvider;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

@Entity
@Table(name = "BTS")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorOptions(force = true)
@DiscriminatorValue(value = "Bts")
@XmlSeeAlso(value = Role2G.class)
public class Bts extends BtsOrNodeB<Bts> implements NodeCapacityProvider {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	public final static String BTS = "bts";

	// Fields
	private Long nbCsUsers;

	private String oldBsc;
	private String bscPortId;

	private String desiredMsc;
	private Float loadFactor4Dimensioning;
	private Boolean lockChain4thisLeafBtsNB;
	private Long reqNbPcmChan4thisNodeUsed;
	private Long reqNbPcmChan4thisNodeBSFAlloc;

	private Long nbDynamicAbisChan100;
	private Long nbDynamicAbisChan95;
	private Long nbDynamicAbisChan98;
	private Long nbCsUsers100;
	private Long nbCsUsers95;
	private Long nbCsUsers98;
	private Long nbExtraDynamicAbisChan100;
	private Long nbExtraDynamicAbisChan95;
	private Long nbExtraDynamicAbisChan98;
	private Long nbSimActiveGprsUsers100;
	private Long nbSimActiveGprsUsers95;
	private Long nbSimActiveGprsUsers98;
	private Long nbSimActivePdch100;
	private Long nbSimActivePdch95;
	private Long nbSimActivePdch98;
	private Long nbTotalDynamicAbisChan100;
	private Long nbTotalDynamicAbisChan95;
	private Long nbTotalDynamicAbisChan98;
	private Long gprsDlTrputKbps100;
	private Long gprsDlTrputKbps95;
	private Long gprsDlTrputKbps98;

	private Boolean lockedForSAoptimization;
	private Float loadfactor4overloadedalarms;

//	private String psTechnology;

	// Dimension Attributes
	private Integer nbPcmChan4Bts;
	private Integer nbPcmChanPerTrx;
	private String dynamicAbisScope;
	private Boolean dynamicAbisSupported;
	private Long maxNbAssignedPdchDownlink;// Max # assigned PDCH in Downlink
	private Long maxNbAssignedPdch4eachCellDownlink;// Max # assigned PDCH for each cell in Downlink
	private Long maxNbCells;
	private Float maxNbErlangs;
	private Float maxNbErlangs4eachCell;
	private Long maxNbOutgoingPorts;
	private Long maxNbTrx;
	private Long maxNbTrx4eachCell;
	private Float maxGprsDLTrput;
	private Float maxGprsDLTrput4eachCell;
	private Float maxULThroughput;
	private Float maxULThroughput4eachCell;

	private Integer maxNbAssignedPdchUplink;
	private Integer maxNbAssignedPdchPerCellUplink;
	private String elementNodeId;
	
	private String dtype;
	// Constructors

	/** default constructor */
	public Bts() {
		setNeType(PossibleNodeType.BTS);
		setOnSiteNumber(0);// will be filled when adding new components to
		// site(filling the btstreemap);
		setSelectedOnGis(false);
	}

	/** minimal constructor */
	public Bts(String id) {
		this();
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "BtsID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "SiteID")
	public String getSite() {
		return this.site;
	}

	public void setSite(String site) {
		this.site = site;
	}

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}
	@Column(name = "DTYPE", insertable = false, updatable = false)
	public String getDtype() {
		return dtype;
	}

	public void setDtype(String dtype) {
		this.dtype = dtype;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "Name", length = 100)
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "OperatorID")
	public String getOperator() {
		return this.operator;
	}

	public void setOperator(String operator) {
		this.operator = operator;
	}

	@Column(name = "BtsTypeID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String btstype) {
		this.instanceType = btstype;
	}

	@Column(name = "BscID")
	@XmlIDREF
	public String getBsc() {
		return this.bscOrRnc;
	}

	public void setBsc(String bsc) {
		this.bscOrRnc = bsc;
	}

	@Column(name = "HasDownStreamNode")
	public Boolean getHasDownStreamNode() {
		return this.hasDownStreamNode;
	}

	public void setHasDownStreamNode(Boolean hasDownStreamNode) {
		this.hasDownStreamNode = hasDownStreamNode;
	}

	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return this.objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "NbCsUsers")
	public Long getNbCsUsers() {
		return nbCsUsers;
	}

	public void setNbCsUsers(Long nbCsUsers) {
		this.nbCsUsers = nbCsUsers;
	}

	@Column(name = "OldBsc", length = 100)
	public String getOldBsc() {
		return oldBsc != null ? oldBsc : (getParentTelecomComponent() != null ? getParentTelecomComponent() : "");
	}

	public void setOldBsc(String oldBsc) {
		this.oldBsc = oldBsc;
	}

	@Column(name = "BscPortID", length = 100)
	public String getBscPortId() {
		return bscPortId;
	}

	public void setBscPortId(String bscPortId) {
		this.bscPortId = bscPortId;
	}

	@Column(name = "DesiredMscID")
	@XmlIDREF
	public String getDesiredMsc() {
		return desiredMsc;
	}

	public void setDesiredMsc(String desiredMsc) {
		this.desiredMsc = desiredMsc;
	}

	@Column(name = "LoadFactor4Dimensioning")
	public Float getLoadFactor4Dimensioning() {
		return loadFactor4Dimensioning;
	}

	public void setLoadFactor4Dimensioning(Float loadFactor4Dimensioning) {
		this.loadFactor4Dimensioning = loadFactor4Dimensioning;
	}

	@Column(name = "LockChain4thisLeafBtsNB")
	public Boolean getLockChain4thisLeafBtsNB() {
		return lockChain4thisLeafBtsNB != null ? lockChain4thisLeafBtsNB : false;
	}

	public void setLockChain4thisLeafBtsNB(Boolean lockChain4thisLeafBtsNB) {
		this.lockChain4thisLeafBtsNB = lockChain4thisLeafBtsNB;
	}

	@Column(name = "ReqNbPcmChan4thisNodeUsed")
	public Long getReqNbPcmChan4thisNodeUsed() {
		return reqNbPcmChan4thisNodeUsed;
	}

	public void setReqNbPcmChan4thisNodeUsed(Long reqNbPcmChan4thisNodeUsed) {
		this.reqNbPcmChan4thisNodeUsed = reqNbPcmChan4thisNodeUsed;
	}

	@Column(name = "ReqNbPcmChan4thisNodeBSFAlloc")
	public Long getReqNbPcmChan4thisNodeBSFAlloc() {
		return reqNbPcmChan4thisNodeBSFAlloc;
	}

	public void setReqNbPcmChan4thisNodeBSFAlloc(Long reqNbPcmChan4thisNodeBSFAlloc) {
		this.reqNbPcmChan4thisNodeBSFAlloc = reqNbPcmChan4thisNodeBSFAlloc;
	}

	@Column(name = "nbDynamicAbisChan100")
	public Long getNbDynamicAbisChan100() {
		return nbDynamicAbisChan100;
	}

	public void setNbDynamicAbisChan100(Long nbDynamicAbisChan100) {
		this.nbDynamicAbisChan100 = nbDynamicAbisChan100;
	}

	@Column(name = "nbDynamicAbisChan95")
	public Long getNbDynamicAbisChan95() {
		return nbDynamicAbisChan95;
	}

	public void setNbDynamicAbisChan95(Long nbDynamicAbisChan95) {
		this.nbDynamicAbisChan95 = nbDynamicAbisChan95;
	}

	@Column(name = "nbDynamicAbisChan98")
	public Long getNbDynamicAbisChan98() {
		return nbDynamicAbisChan98;
	}

	public void setNbDynamicAbisChan98(Long nbDynamicAbisChan98) {
		this.nbDynamicAbisChan98 = nbDynamicAbisChan98;
	}

	@Column(name = "nbCsUsers100")
	public Long getNbCsUsers100() {
		return nbCsUsers100;
	}

	public void setNbCsUsers100(Long nbCsUsers100) {
		this.nbCsUsers100 = nbCsUsers100;
	}

	@Column(name = "nbCsUsers95")
	public Long getNbCsUsers95() {
		return nbCsUsers95;
	}

	public void setNbCsUsers95(Long nbCsUsers95) {
		this.nbCsUsers95 = nbCsUsers95;
	}

	@Column(name = "nbCsUsers98")
	public Long getNbCsUsers98() {
		return nbCsUsers98;
	}

	public void setNbCsUsers98(Long nbCsUsers98) {
		this.nbCsUsers98 = nbCsUsers98;
	}

	@Column(name = "nbExtraDynamicAbisChan100")
	public Long getNbExtraDynamicAbisChan100() {
		return nbExtraDynamicAbisChan100;
	}

	public void setNbExtraDynamicAbisChan100(Long nbExtraDynamicAbisChan100) {
		this.nbExtraDynamicAbisChan100 = nbExtraDynamicAbisChan100;
	}

	@Column(name = "nbExtraDynamicAbisChan95")
	public Long getNbExtraDynamicAbisChan95() {
		return nbExtraDynamicAbisChan95;
	}

	public void setNbExtraDynamicAbisChan95(Long nbExtraDynamicAbisChan95) {
		this.nbExtraDynamicAbisChan95 = nbExtraDynamicAbisChan95;
	}

	@Column(name = "nbExtraDynamicAbisChan98")
	public Long getNbExtraDynamicAbisChan98() {
		return nbExtraDynamicAbisChan98;
	}

	public void setNbExtraDynamicAbisChan98(Long nbExtraDynamicAbisChan98) {
		this.nbExtraDynamicAbisChan98 = nbExtraDynamicAbisChan98;
	}

	@Column(name = "nbSimActiveGprsUsers100")
	public Long getNbSimActiveGprsUsers100() {
		return nbSimActiveGprsUsers100;
	}

	public void setNbSimActiveGprsUsers100(Long nbSimActiveGprsUsers100) {
		this.nbSimActiveGprsUsers100 = nbSimActiveGprsUsers100;
	}

	@Column(name = "nbSimActiveGprsUsers95")
	public Long getNbSimActiveGprsUsers95() {
		return nbSimActiveGprsUsers95;
	}

	public void setNbSimActiveGprsUsers95(Long nbSimActiveGprsUsers95) {
		this.nbSimActiveGprsUsers95 = nbSimActiveGprsUsers95;
	}

	@Column(name = "nbSimActiveGprsUsers98")
	public Long getNbSimActiveGprsUsers98() {
		return nbSimActiveGprsUsers98;
	}

	public void setNbSimActiveGprsUsers98(Long nbSimActiveGprsUsers98) {
		this.nbSimActiveGprsUsers98 = nbSimActiveGprsUsers98;
	}

	@Column(name = "nbSimActivePdch100")
	public Long getNbSimActivePdch100() {
		return nbSimActivePdch100;
	}

	public void setNbSimActivePdch100(Long nbSimActivePdch100) {
		this.nbSimActivePdch100 = nbSimActivePdch100;
	}

	@Column(name = "nbSimActivePdch95")
	public Long getNbSimActivePdch95() {
		return nbSimActivePdch95;
	}

	public void setNbSimActivePdch95(Long nbSimActivePdch95) {
		this.nbSimActivePdch95 = nbSimActivePdch95;
	}

	@Column(name = "nbSimActivePdch98")
	public Long getNbSimActivePdch98() {
		return nbSimActivePdch98;
	}

	public void setNbSimActivePdch98(Long nbSimActivePdch98) {
		this.nbSimActivePdch98 = nbSimActivePdch98;
	}

	@Column(name = "nbTotalDynamicAbisChan100")
	public Long getNbTotalDynamicAbisChan100() {
		return nbTotalDynamicAbisChan100;
	}

	public void setNbTotalDynamicAbisChan100(Long nbTotalDynamicAbisChan100) {
		this.nbTotalDynamicAbisChan100 = nbTotalDynamicAbisChan100;
	}

	@Column(name = "nbTotalDynamicAbisChan95")
	public Long getNbTotalDynamicAbisChan95() {
		return nbTotalDynamicAbisChan95;
	}

	public void setNbTotalDynamicAbisChan95(Long nbTotalDynamicAbisChan95) {
		this.nbTotalDynamicAbisChan95 = nbTotalDynamicAbisChan95;
	}

	@Column(name = "nbTotalDynamicAbisChan98")
	public Long getNbTotalDynamicAbisChan98() {
		return nbTotalDynamicAbisChan98;
	}

	public void setNbTotalDynamicAbisChan98(Long nbTotalDynamicAbisChan98) {
		this.nbTotalDynamicAbisChan98 = nbTotalDynamicAbisChan98;
	}

	@Column(name = "gprsDlTrputKbps100")
	public Long getGprsDlTrputKbps100() {
		return gprsDlTrputKbps100;
	}

	public void setGprsDlTrputKbps100(Long gprsDlTrputKbps100) {
		this.gprsDlTrputKbps100 = gprsDlTrputKbps100;
	}

	@Column(name = "gprsDlTrputKbps95")
	public Long getGprsDlTrputKbps95() {
		return gprsDlTrputKbps95;
	}

	public void setGprsDlTrputKbps95(Long gprsDlTrputKbps95) {
		this.gprsDlTrputKbps95 = gprsDlTrputKbps95;
	}

	@Column(name = "gprsDlTrputKbps98")
	public Long getGprsDlTrputKbps98() {
		return gprsDlTrputKbps98;
	}

	public void setGprsDlTrputKbps98(Long gprsDlTrputKbps98) {
		this.gprsDlTrputKbps98 = gprsDlTrputKbps98;
	}


	
	public boolean compare(Bts bts) {
		if (bts == null) {
			return false;
		}
		if (id.equals(bts.getId())) {
			return true;
		} else if (bts.getObjectId() != null && objectId != null && objectId.equals(bts.getObjectId())) {
			return true;
		} else if (bts.getName() != null && name != null && name.equals(bts.getName())) {
			return true;
		}
		return false;
	}

	@Column(name = "ISLOCKEDFORSAOPTIMIZATION")
	public Boolean getLockedForSAoptimization() {
		return lockedForSAoptimization != null ? lockedForSAoptimization : false;
	}

	public void setLockedForSAoptimization(Boolean locked) {
		this.lockedForSAoptimization = locked;
	}

	@Column(name = "LoadFactor4OverloadedAlarms")
	public Float getLoadfactor4overloadedalarms() {
		return loadfactor4overloadedalarms;
	}

	public void setLoadfactor4overloadedalarms(Float loadfactor4overloadedalarms) {
		this.loadfactor4overloadedalarms = loadfactor4overloadedalarms;
	}

	@Enumerated(EnumType.ORDINAL)
	@Column(name = "TransmissionArchitectureMode")
	public TransmissionArchitecture getTransmissionArchitectureMode() {
		return transmissionArchitectureMode;
	}

	public void setTransmissionArchitectureMode(TransmissionArchitecture transmissionArchitectureMode) {
		this.transmissionArchitectureMode = transmissionArchitectureMode;
	}

	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

	@Transient
	public TrafficNode getTrafficNode() {
		return TrafficNode.BTS;
	}

//	@Column(name = "PsTechnology")
//	public String getPsTechnology() {
//		return psTechnology;
//	}
//	
//	public void setPsTechnology(String psTechnology) {
//		this.psTechnology = psTechnology;
//	}

	@Transient
	public PointElementType getFollowedElmentType() {
		return PointElementType.BTS;
	}

	// Dimension Attributes
	@Column(name = "MaxNbAssignedPdch")
	public Long getMaxNbAssignedPdchDownlink() {
		return maxNbAssignedPdchDownlink;
	}

	public void setMaxNbAssignedPdchDownlink(Long maxNbAssignedPdch) {
		this.maxNbAssignedPdchDownlink = maxNbAssignedPdch;
	}

	@Column(name = "MaxnbAssignedPdch4eachCell")
	public Long getMaxNbAssignedPdch4eachCellDownlink() {
		return maxNbAssignedPdch4eachCellDownlink;
	}

	public void setMaxNbAssignedPdch4eachCellDownlink(Long maxnbAssignedPdch4eachCell) {
		this.maxNbAssignedPdch4eachCellDownlink = maxnbAssignedPdch4eachCell;
	}

	@Column(name = "MaxNbCells")
	public Long getMaxNbCells() {
		return maxNbCells;
	}

	public void setMaxNbCells(Long maxNbCells) {
		this.maxNbCells = maxNbCells;
	}

	@Column(name = "MaxNbErlangs")
	public Float getMaxNbErlangs() {
		return maxNbErlangs;
	}

	public void setMaxNbErlangs(Float maxNbErlangs) {
		this.maxNbErlangs = maxNbErlangs;
	}

	@Column(name = "MaxNbErlangs4eachCell")
	public Float getMaxNbErlangs4eachCell() {
		return maxNbErlangs4eachCell;
	}

	public void setMaxNbErlangs4eachCell(Float maxNbErlangs4eachCell) {
		this.maxNbErlangs4eachCell = maxNbErlangs4eachCell;
	}

	@Column(name = "MaxNbOutgoingPorts")
	public Long getMaxNbOutgoingPorts() {
		return maxNbOutgoingPorts;
	}

	public void setMaxNbOutgoingPorts(Long maxNbOutgoingPorts) {
		this.maxNbOutgoingPorts = maxNbOutgoingPorts;
	}

	@Column(name = "MaxNbTrx")
	public Long getMaxNbTrx() {
		return maxNbTrx;
	}

	public void setMaxNbTrx(Long maxNbTrx) {
		this.maxNbTrx = maxNbTrx;
	}

	@Column(name = "MaxNbTrx4eachCell")
	public Long getMaxNbTrx4eachCell() {
		return maxNbTrx4eachCell;
	}

	public void setMaxNbTrx4eachCell(Long maxnbTrx4eachCell) {
		this.maxNbTrx4eachCell = maxnbTrx4eachCell;
	}

	@Column(name = "MaxGprsDLTrput")
	public Float getMaxGprsDLTrput() {
		return maxGprsDLTrput;
	}

	public void setMaxGprsDLTrput(Float maxGprsDLTrput) {
		this.maxGprsDLTrput = maxGprsDLTrput;
	}

	@Column(name = "MaxGprsDLTrput4eachCell")
	public Float getMaxGprsDLTrput4eachCell() {
		return maxGprsDLTrput4eachCell;
	}

	public void setMaxGprsDLTrput4eachCell(Float maxGprsDLTrput4eachCell) {
		this.maxGprsDLTrput4eachCell = maxGprsDLTrput4eachCell;
	}

	@Column(name = "NbPcmChanPerTrx")
	public Integer getNbPcmChanPerTrx() {
		return nbPcmChanPerTrx;
	}

	public void setNbPcmChanPerTrx(Integer nbPcmChanPerTrx) {
		this.nbPcmChanPerTrx = nbPcmChanPerTrx;
	}

	@Column(name = "DynamicAbisScope")
	public String getDynamicAbisScope() {
		return dynamicAbisScope;
	}

	public void setDynamicAbisScope(String dynamicAbisScope) {
		this.dynamicAbisScope = dynamicAbisScope;
	}

	@Column(name = "DynamicAbisSupported")
	public Boolean isDynamicAbisSupported() {
		return dynamicAbisSupported;
	}

	public void setDynamicAbisSupported(Boolean dynamicAbisSupported) {
		this.dynamicAbisSupported = dynamicAbisSupported;
	}

	@Column(name = "maxULThroughput")
	public Float getMaxULThroughput() {
		return maxULThroughput;
	}

	public void setMaxULThroughput(Float maxULThroughput) {
		this.maxULThroughput = maxULThroughput;
	}

	@Column(name = "maxULThroughput4eachCell")
	public Float getMaxULThroughput4eachCell() {
		return maxULThroughput4eachCell;
	}

	public void setMaxULThroughput4eachCell(Float maxULThroughput4eachCell) {
		this.maxULThroughput4eachCell = maxULThroughput4eachCell;
	}

	@Column(name = "NbPcmChan4Bts")
	public Integer getNbPcmChan4Bts() {
		return nbPcmChan4Bts;
	}

	public void setNbPcmChan4Bts(Integer nbPcmChan4Bts) {
		this.nbPcmChan4Bts = nbPcmChan4Bts;
	}

	@Column(name = "maxNbAssignedPdchUplink")
	public Integer getMaxNbAssignedPdchUplink() {
		return maxNbAssignedPdchUplink;
	}

	@Column(name = "maxNbAssignedPdchPerCellUplink")
	public Integer getMaxNbAssignedPdchPerCellUplink() {
		return maxNbAssignedPdchPerCellUplink;
	}

	public void setMaxNbAssignedPdchUplink(Integer maxNbAssignedPdchUplink) {
		this.maxNbAssignedPdchUplink = maxNbAssignedPdchUplink;
	}

	public void setMaxNbAssignedPdchPerCellUplink(Integer maxNbAssignedPdchPerCellUplink) {
		this.maxNbAssignedPdchPerCellUplink = maxNbAssignedPdchPerCellUplink;
	}

	@Column(name = "ElementNodeId", length = 100)
	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	@Override
	@Transient
	public Bts getNptView() {
		return this;
	}
	// *************** Functions from Bean

	@Override
	public Bts copy() {
		Bts newInstance = new Bts(getId());
		newInstance.setName(getName());
		newInstance.setVersionId(getVersionId());
		newInstance.setParentTelecomComponent(getParentTelecomComponent());
		newInstance.setSite(getSite());
		newInstance.setType(getType());
		newInstance.setSelectedOnGis(false);
		newInstance.setOnSiteNumber(getOnSiteNumber());
		newInstance.setExternalCode(getExternalCode());
		newInstance.setObjectId(getObjectId());

		newInstance.setOperator(getOperator());
		newInstance.setTransmissionArchitectureMode(getTransmissionArchitectureMode());

		// newInstance.setGsmCellsTreeMap(getGsmCellsTreeMap());
		// newInstance.setConnectedAntennas(getConnectedAntennas());
		// newInstance.setNeConnections(getNeConnections());
		ArrayList<String> groups = this.getGroupLabels();
		newInstance.setGroupLabels(groups);
		newInstance.setOnSiteNumber(getOnSiteNumber());
		// newInstance.setLac(getLac());
		// newInstance.setOldLac(getOldLac());
		// TreeMap<String, BtsPiece> btsPieces = new TreeMap<String, BtsPiece>();
		// Set<Map.Entry<String, BtsPiece>> set = getBtsPiecesTreemap().entrySet();
		// Set<BtsPiece> pieces = new HashSet<BtsPiece>();
		/*
		 * for (Map.Entry<String, BtsPiece> me : set) { if(me != null) { BtsPiece piece
		 * = me.getValue(); BtsPiece copyPiece = piece.copy();
		 * btsPieces.put(piece.getID_NPT(), copyPiece); pieces.add(copyPiece); } }
		 *
		 * newInstance.setPieces(pieces); newInstance.setBtsPiecesTreemap(btsPieces);
		 * copyConfigurationToNewNode(newInstance);
		 * 
		 **/
		return newInstance;
	}

	public void setBtsType(String btsType) {
		setType(btsType);
	}

	@Transient
	public long getNbPDCH_Assigned() {
		int nbPdch = 0;
		// for (GsmCell cell : getGsmCellsTreeMap().values())
		// {
		// nbPdch += cell.getNbPDCH();
		// }
		return nbPdch;
	}

	@Transient
	public long getNbBCCH_SDCH() {
		int nbBcchSdcch = 0;
		/*
		 * for (GsmCell cell : getGsmCellsTreeMap().values()) { nbBcchSdcch +=
		 * cell.getNbBCCH_SDCH(); }
		 */
		return nbBcchSdcch;
	}

	@Transient
	public int getNbTRX() {
		int nbTrx = 0;
		/*
		 * for (GsmCell cell : getGsmCellsTreeMap().values()) { nbTrx +=
		 * cell.getNbTRX(); }
		 */
		return nbTrx;
	}

	@Transient
	public long getNbPcmLinkUpstreamReq() {
		long nbpcmUpstrRequired = 0;
		/*
		 * for (BtsPiece pieceBean : getBtsPiecesTreemap().values()) {
		 * if(pieceBean.getReqNbPcmChan4thisNodeBSFAlloc() != null) nbpcmUpstrRequired =
		 * nbpcmUpstrRequired + pieceBean.getReqNbPcmChan4thisNodeBSFAlloc(); }
		 */
		return (long) Math.ceil(nbpcmUpstrRequired / (double) 31);
	}

	@Transient
	public long getNbPcmChannel() {
		long nbpcmChannel = 0;
		/*
		 * for (BtsPiece pieceBean : getBtsPiecesTreemap().values()) {
		 * if(pieceBean.getReqNbPcmChan4thisNodeBSFAlloc() != null) nbpcmChannel =
		 * nbpcmChannel + pieceBean.getReqNbPcmChan4thisNodeBSFAlloc(); }
		 */
		return nbpcmChannel;
	}

	@Transient
	public String getBscID() {
		if (getBsc() != null)
			return getBsc();
		return "";
	}

	@Transient
	public String getBscPort() {
		return getBscPortId();
	}

	public void setBscPort(String bscPort) {
		this.setBscPortId(bscPort);
	}

	@Transient
	public boolean getHasDownStream() {
		if (getHasDownStreamNode() != null)
			return getHasDownStreamNode();
		else
			return false;
	}

	@Transient
	public String getNameWithoutLast_iub() {
		String name = getName();
		if (name.toLowerCase().contains("_iub")) {
			int index = name.lastIndexOf("_iub");
			name = name.substring(0, index);
		}
		return name;
	}

	@Transient
	public static boolean isNumeric(String str) {
		try {
			Double.parseDouble(str);
		} catch (NumberFormatException nfe) {
			return false;
		}
		return true;
	}

	@Transient
	public TransmissionArchitecture getTransmissionArchitecture() {
		if (getTransmissionArchitectureMode() != null)
			return getTransmissionArchitectureMode();
		return TransmissionArchitecture.ALL_OVER_LEGACY;
	}

	@Override
	public Boolean hasBloackBoxModel() {

		return false;
	}

	@Transient
	public String getBscBean() {
		if (getParentTelecomComponent() != null)
			return getParentTelecomComponent();
		return null;
	}

	public void setInsertdate(LocalDateTime insertdate) {
		super.setInsertdate(insertdate);
	}

	public void setChangedate(LocalDateTime changedate) {
		super.setChangedate(changedate);
	}

	public void setExternalCode(String externalCode) {
		super.setExternalCode(externalCode);
	}

	public void setNetStatus(String netStatus) {
		super.setNetStatus(netStatus);
	}

	public void setProvisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}

	public void setSubNetStatus(String subNetStatus) {
		super.setSubNetStatus(subNetStatus);
	}

	@Transient
	public Long getMaxNbcells() {

		return getMaxNbCells();

	}

	public void setMaxNbcells(Long maxNbCells) {
		setMaxNbCells(maxNbCells);
	}

	public void setMaxNbErlangsinDownlink(Float maxNbErlangsinDownlink) {
		setMaxNbErlangs(maxNbErlangsinDownlink);
	}

	@Transient
	public Float getMaxNbErlangsinDownlink4eachCell() {

		return getMaxNbErlangs4eachCell();
	}

	public void setMaxNbErlangsinDownlink4eachCell(Float maxNbErlangsinDownlink4eachCell) {
		setMaxNbErlangs4eachCell(maxNbErlangsinDownlink4eachCell);
	}

	@Transient
	public Boolean getDynamicAbisSupported() {
		if (getType() != null)
			return isDynamicAbisSupported();
		else
			return false;
	}

	@Transient
	public String getOamIp() {
		return "";
	}

	@Override
	@Transient
	public Float getErlangMaxCapacity() {
		return getMaxNbErlangsinDownlink();
	}

	@Override
	@Transient
	public Float getThPtULMaxCapacity() {
		return getMaxULThroughput();
	}

	@Override
	@Transient
	public Float getThPtDLMaxCapacity() {
		return getMaxGprsDLTrput();

	}

	@Transient
	public Float getMaxNbErlangsinDownlink() {

		return getMaxNbErlangs();
	}
	 
}
