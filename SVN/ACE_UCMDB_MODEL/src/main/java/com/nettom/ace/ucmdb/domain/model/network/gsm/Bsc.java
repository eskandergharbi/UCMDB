package com.nettom.ace.ucmdb.domain.model.network.gsm;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlTransient;

import org.hibernate.annotations.DiscriminatorOptions;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficNode;
import com.nettom.ace.ucmdb.domain.model.network.BscOrRnc;
import com.nettom.ace.ucmdb.domain.model.network.NodeCapacityProvider;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
@Table(name = "BSC")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorOptions(force = true)
@DiscriminatorValue(value = "Bsc")
@XmlSeeAlso(value = Role2GController.class)
public class Bsc extends BscOrRnc<Bsc> implements NodeCapacityProvider {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Attributes
	private Float avgKbpsPerSubscriber;
	private Float blockingRateOnAInterface;
	private Long bscSAOptMaxNbChanges;
	private Long aterPsGbReqNbPcmChanBSFAlloc;
	private Float gbOverheadFactor;
	private Long maxNbAssignedPdch;
	private Long maxNbBcchSdcch;
	private Long maxNbCells;
	private Long maxNbCsSubscribers;
	private Float maxNbErlangs;
	private Long maxNbPsSubscribers;
	private Long maxNbTrxs;
	private Float maxTrput;
	private Float trafficScaleFactor4Cells;

	// Dimension Attributes
	private Long maxNbPcuCards;
	private Long maxNbBts;
	private Float maxNbLapbd16KpbsChannels;
	private Integer maxNbE1;
	private Integer maxNbStm;
	private Integer maxNbEth;
	private Integer maxNbAbisPorts;
	private Integer maxNbAterCsPorts;
	private Long maxNbAterPsGbPorts;
	private Boolean gbPsTrafficAggSupp;

	private String mfs;
	private Boolean locked;
	private Float maxPagingCapacity;
	private Boolean lockedForSAoptimization;
	private Long maxNbChanges;
	private Float aterCsMarginThreshold;
	private Float aMarginThreshold;
	private Float maxUplinkThroughput;

	private Float loadfactor4overloadedalarms;
	private String elementNodeId;
	// Constructors

	/** default constructor */
	public Bsc() {
		setNeType(PossibleNodeType.BSC);
		setSelectedOnGis(false);
		setOnSiteNumber(0);// will be filled when adding new components to
							// site(filling the treemaps);

	}

	/** minimal constructor */
	public Bsc(String id) {
		this();
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "BscID", nullable = false)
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

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "SgsnID")
	public String getSgsn() {
		return this.sgsn;
	}

	public void setSgsn(String sgsn) {
		this.sgsn = sgsn;
	}

	@Column(name = "MscID")
	public String getMsc() {
		return this.msc;
	}

	public void setMsc(String msc) {
		this.msc = msc;
	}

	@Column(name = "BscTypeID")
	public String getType() {
		return this.instanceType;
	}

	public void setType(String bsctype) {
		this.instanceType = bsctype;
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

	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return this.objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "AterPsGbReqNbPcmChanBSFAlloc")
	public Long getAterPsGbReqNbPcmChanBSFAlloc() {
		return aterPsGbReqNbPcmChanBSFAlloc;
	}

	public void setAterPsGbReqNbPcmChanBSFAlloc(Long aterPsGbReqNbPcmChanBSFAlloc) {
		this.aterPsGbReqNbPcmChanBSFAlloc = aterPsGbReqNbPcmChanBSFAlloc;
	}

	@Column(name = "AvgNbErlangPerSub")
	public Float getAvgNbErlangPerSub() {
		return avgNbErlangPerSub != null ? avgNbErlangPerSub : 0.025f;
	}

	public void setAvgNbErlangPerSub(Float avgNbErlangPerSub) {
		this.avgNbErlangPerSub = avgNbErlangPerSub;
	}

	@Column(name = "AvgKbpsPerSubscriber")
	public Float getAvgKbpsPerSubscriber() {
		return avgKbpsPerSubscriber != null ? avgKbpsPerSubscriber : 100;
	}

	public void setAvgKbpsPerSubscriber(Float avgKbpsPerSubscriber) {
		this.avgKbpsPerSubscriber = avgKbpsPerSubscriber;
	}

	@Column(name = "BlockingRateOnAInterface")
	public Float getBlockingRateOnAInterface() {
		return blockingRateOnAInterface != null ? blockingRateOnAInterface : 0;
	}

	public void setBlockingRateOnAInterface(Float blockingRateOnAInterface) {
		this.blockingRateOnAInterface = blockingRateOnAInterface;
	}

	@Column(name = "BscSAOptMaxNbChanges")
	public Long getBscSAOptMaxNbChanges() {
		return bscSAOptMaxNbChanges != null ? bscSAOptMaxNbChanges : 0;
	}

	public void setBscSAOptMaxNbChanges(Long bscSAOptMaxNbChanges) {
		this.bscSAOptMaxNbChanges = bscSAOptMaxNbChanges;
	}

	@Column(name = "GbOverheadFactor")
	public Float getGbOverheadFactor() {
		return gbOverheadFactor;
	}

	public void setGbOverheadFactor(Float gbOverheadFactor) {
		this.gbOverheadFactor = gbOverheadFactor;
	}

	@Column(name = "MaxNbAssignedPdch")
	public Long getMaxNbAssignedPdch() {
		return maxNbAssignedPdch != null ? maxNbAssignedPdch : 0l;
	}

	public void setMaxNbAssignedPdch(Long maxNbAssignedPdch) {
		this.maxNbAssignedPdch = maxNbAssignedPdch;
	}

	@Column(name = "MaxNbBcchSdcch")
	public Long getMaxNbBcchSdcch() {
		return maxNbBcchSdcch != null ? maxNbBcchSdcch : 0l;
	}

	public void setMaxNbBcchSdcch(Long maxNbBcchSdcch) {
		this.maxNbBcchSdcch = maxNbBcchSdcch;
	}

	@Column(name = "MaxNbCells")
	public Long getMaxNbCells() {
		return maxNbCells;
	}

	public void setMaxNbCells(Long maxNbCells) {
		this.maxNbCells = maxNbCells;
	}

	@Column(name = "MaxNbCsSubscribers")
	public Long getMaxNbCsSubscribers() {
		return maxNbCsSubscribers != null ? maxNbCsSubscribers : 0l;
	}

	public void setMaxNbCsSubscribers(Long maxNbCsSubscribers) {
		this.maxNbCsSubscribers = maxNbCsSubscribers;
	}

	@Column(name = "MaxNbErlangs")
	public Float getMaxNbErlangs() {
		return maxNbErlangs != null ? maxNbErlangs : 0;
	}

	public void setMaxNbErlangs(Float maxNbErlangs) {
		this.maxNbErlangs = maxNbErlangs;
	}

	@Column(name = "MaxNbPsSubscribers")
	public Long getMaxNbPsSubscribers() {
		return maxNbPsSubscribers != null ? maxNbPsSubscribers : 0l;
	}

	public void setMaxNbPsSubscribers(Long maxNbPsSubscribers) {
		this.maxNbPsSubscribers = maxNbPsSubscribers;
	}

	@Column(name = "MaxNbTrxs")
	public Long getMaxNbTrxs() {
		return maxNbTrxs;
	}

	public void setMaxNbTrxs(Long maxNbTrxs) {
		this.maxNbTrxs = maxNbTrxs;
	}

	@Column(name = "MaxTrput")
	public Float getMaxTrput() {
		return maxTrput;
	}

	public void setMaxTrput(Float maxTrput) {
		this.maxTrput = maxTrput;
	}

	@Column(name = "TrafficScaleFactor4Cells")
	public Float getTrafficScaleFactor4Cells() {
		return trafficScaleFactor4Cells != null ? trafficScaleFactor4Cells : 1;
	}

	public void setTrafficScaleFactor4Cells(Float trafficScaleFactor4Cells) {
		this.trafficScaleFactor4Cells = trafficScaleFactor4Cells;
	}

	@Column(name = "MfsID")
	public String getMfs() {
		return mfs;
	}

	public void setMfs(String mfs) {
		this.mfs = mfs;
	}

	@Column(name = "ISLOCKED")
	public Boolean isLocked() {
		return locked;
	}

	public void setLocked(Boolean locked) {
		this.locked = locked;
	}

	public boolean compare(Bsc bsc) {

		if (bsc == null) {
			return false;
		}
		if (id.equals(bsc.getId())) {
			return true;
		} else if (bsc.getObjectId() != null && objectId != null && objectId.equals(bsc.getObjectId())) {
			return true;
		} else if (bsc.getName() != null && name != null && name.equals(bsc.getName())) {
			return true;
		}
		return false;
	}

	@Column(name = "maxPagingCapacity")
	public Float getMaxPagingCapacity() {
		if (maxPagingCapacity == null)
			maxPagingCapacity = 20000000f;
		return maxPagingCapacity;
	}

	public void setMaxPagingCapacity(Float maxPagingCapacity) {
		this.maxPagingCapacity = maxPagingCapacity;
	}

	@Column(name = "ISLOCKEDFORSAOPTIMIZATION")
	public Boolean getLockedForSAoptimization() {
		return lockedForSAoptimization != null ? lockedForSAoptimization : false;
	}

	public void setLockedForSAoptimization(Boolean locked) {
		this.lockedForSAoptimization = locked;
	}

	@Transient
	public Long getMaxNbChanges() {
		return maxNbChanges;
	}

	public void setMaxNbChanges(Long maxNbChanges) {
		this.maxNbChanges = maxNbChanges;
	}

	@Column(name = "AterCsMarginThreshold")
	public Float getAterCsMarginThreshold() {
		return aterCsMarginThreshold;
	}

	public void setAterCsMarginThreshold(Float aterCsMarginThreshold) {
		this.aterCsMarginThreshold = aterCsMarginThreshold;
	}

	@Column(name = "AMarginThreshold")
	public Float getaMarginThreshold() {
		return aMarginThreshold;
	}

	public void setaMarginThreshold(Float aMarginThreshold) {
		this.aMarginThreshold = aMarginThreshold;
	}

	@Column(name = "LoadFactor4OverloadedAlarms")
	public Float getLoadfactor4overloadedalarms() {
		return loadfactor4overloadedalarms;
	}

	public void setLoadfactor4overloadedalarms(Float loadfactor4overloadedalarms) {
		this.loadfactor4overloadedalarms = loadfactor4overloadedalarms;
	}

	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

	@Transient
	public TrafficNode getTrafficNode() {
		return TrafficNode.BSC;
	}

	@Transient
	public PointElementType getFollowedElmentType() {
		return PointElementType.BSC;
	}

	@Column(name = "maxNbPcuCards")
	public Long getMaxNbPcuCards() {
		return maxNbPcuCards;
	}

	public void setMaxNbPcuCards(Long maxNbPcuCards) {
		this.maxNbPcuCards = maxNbPcuCards;
	}

	@Column(name = "maxNbBts")
	public Long getMaxNbBts() {
		return maxNbBts;
	}

	public void setMaxNbBts(Long maxNbBts) {
		this.maxNbBts = maxNbBts;
	}

	@Column(name = "maxNbLapbdChannels")
	public Float getMaxNbLapbd16KpbsChannels() {
		return maxNbLapbd16KpbsChannels;
	}

	public void setMaxNbLapbd16KpbsChannels(Float maxNbLapbd16KpbsChannels) {
		this.maxNbLapbd16KpbsChannels = maxNbLapbd16KpbsChannels;
	}

	@Column(name = "maxNbE1")
	public Integer getMaxNbE1() {
		return maxNbE1;
	}

	public void setMaxNbE1(Integer maxNbE1) {
		this.maxNbE1 = maxNbE1;
	}

	@Column(name = "maxNbStm")
	public Integer getMaxNbStm() {
		return maxNbStm;
	}

	public void setMaxNbStm(Integer maxNbStm) {
		this.maxNbStm = maxNbStm;
	}

	@Column(name = "maxNbEth")
	public Integer getMaxNbEth() {
		return maxNbEth;
	}

	public void setMaxNbEth(Integer maxNbEth) {
		this.maxNbEth = maxNbEth;
	}

	@Column(name = "maxNbAbisPorts")
	public Integer getMaxNbAbisPorts() {
		return maxNbAbisPorts;
	}

	public void setMaxNbAbisPorts(Integer maxNbAbisPorts) {
		this.maxNbAbisPorts = maxNbAbisPorts;
	}

	@Column(name = "maxNbAterCsPorts")
	public Integer getMaxNbAterCsPorts() {
		return maxNbAterCsPorts;
	}

	public void setMaxNbAterCsPorts(Integer maxNbAterCsPorts) {
		this.maxNbAterCsPorts = maxNbAterCsPorts;
	}

	@Column(name = "maxNbAterPsGbPorts")
	public Long getMaxNbAterPsGbPorts() {
		return maxNbAterPsGbPorts;
	}

	public void setMaxNbAterPsGbPorts(Long maxNbAterPsGbPorts) {
		this.maxNbAterPsGbPorts = maxNbAterPsGbPorts;
	}

	@Column(name = "gbPsTrafficAggSupported")
	public Boolean isGbPsTrafficAggSupp() {
		return gbPsTrafficAggSupp;
	}

	public void setGbPsTrafficAggSupp(Boolean gbPsTrafficAggSupp) {
		this.gbPsTrafficAggSupp = gbPsTrafficAggSupp;
	}

	@Column(name = "maxUplinkThroughput")
	public Float getMaxUplinkThroughput() {
		return maxUplinkThroughput;
	}

	public void setMaxUplinkThroughput(Float maxUplinkThroughput) {
		this.maxUplinkThroughput = maxUplinkThroughput;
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
	public Bsc getNptView() {
		return this;
	}
	// ************** Functions from beans

	@Override
	public Bsc copy() {
		Bsc newInstance = new Bsc(getId());
		newInstance.setVersionId(getVersionId());
		newInstance.setSite(getSite());
		newInstance.setParentTelecomComponent(getParentTelecomComponent());
		newInstance.setType(getType());
		newInstance.setSelectedOnGis(false);
		newInstance.setOnSiteNumber(getOnSiteNumber());
		newInstance.setName(getName());
		newInstance.setExternalCode(getExternalCode());
		newInstance.setObjectId(getObjectId());
		newInstance.setVersionId(getVersionId());

		// newInstance.setPieces(pieces);
		newInstance.setMsc(getMsc());
		newInstance.setSgsn(getSgsn());
		newInstance.setOperator(getOperator());
		/*
		 * newInstance.setMscBean(getMscBean()); newInstance.setSgsnBean(getSgsnBean());
		 * newInstance.setTrauBoardList(getTrauBoardList()); TreeMap<String, BscPiece>
		 * bscPieces = new TreeMap<String, BscPiece>(); Set<BscPiece> pieces = new
		 * HashSet<BscPiece>(); Set<Map.Entry<String, BscPiece>> set =
		 * getBscPiecesTreemap().entrySet(); for (Map.Entry<String, BscPiece> me : set)
		 * { if(me != null) { BscPiece piece = me.getValue(); BscPiece copyPiece =
		 * piece.copy(); bscPieces.put(piece.getID_NPT(), copyPiece);
		 * pieces.add(copyPiece); } }
		 */
		// newInstance.setBscPiecesTreemap(bscPieces);
		// newInstance.setPieces(pieces);
		// copyLogicalConnectedNode(newInstance);
		// copyConfigurationToNewNode(newInstance);
		return newInstance;
	}

	@Transient
	public String getMscID() {
		return getMsc();
	}

	@Transient
	public String getSgsnID() {
		return getSgsn();
	}

	@Transient
	public String getMfsID() {
		return getMfs();
	}

	@Transient
	public boolean getLsp_aware() {
		return false;
	}

	@Transient
	public boolean getPw_aware() {
		return false;
	}

	@Transient
	public boolean getVlanTaggingPossibility() {

		return true;
	}

	@Transient
	public boolean getVlanQinQTaggingPossibility() {

		return true;
	}

	@Transient
	public boolean getRsvpSupport() {

		return false;
	}

	@Transient
	public boolean getL3VPNSupport() {

		return false;
	}

	@Override
	public Boolean hasGenericModel() {

		return true;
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

	@Transient
	public String getMcc(Version version) {

		return null;
	}

	@Transient
	public String getMnc(Version version) {

		return null;
	}
 

	public void setProvisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}
 
	@Transient
	public String getPcuCardLocation() {
		String result = "";
		return result;
	}

	@Transient
	public String getPcuCardList() {
		StringBuffer sb = new StringBuffer("");

		if (sb.length() > 0)
			sb.setLength(sb.length() - 1);
		return sb.toString();
	}

	public void setMaxNbLapd16KbpsChannels(Float maxNbLapbd16KpbsChannels) {
		setMaxNbLapbd16KpbsChannels(maxNbLapbd16KpbsChannels);
	}

	@Transient
	@XmlTransient
	public Integer getMaxNbSTM() {
		Integer val = null;

		if (getMaxNbStm() != null)
			val = getMaxNbStm();
		else if (getType() != null) {
			// val = getType().getMaxNbSTM();
		}

		return val;
	}

	public void setMaxNbSTM(Integer maxNbStm) {
		setMaxNbStm(maxNbStm);
	}

	public void setMaxNbETH(Integer maxNbEth) {
		setMaxNbEth(maxNbEth);
	}

	public void setMaxNbPsUsersSupp(Integer maxNbPsSubscribers) {
		if (maxNbPsSubscribers != null)
			setMaxNbPsSubscribers(maxNbPsSubscribers.longValue());
		else
			setMaxNbPsSubscribers(null);
	}

	public void setMaxNbCsUsersSupp(Integer maxNbCsSubscribers) {
		if (maxNbCsSubscribers != null)
			setMaxNbCsSubscribers(maxNbCsSubscribers.longValue());
		else
			setMaxNbCsSubscribers(null);
	}

	@Transient
	public Float getMaxThroughput() {
		Float val = null;

		if (getMaxTrput() != null)
			val = getMaxTrput();
		else if (getType() != null) {
			// val = getType().getMaxThroughput();
		}

		return val;
	}

	public void setMaxThroughput(Float maxTrput) {
		setMaxTrput(maxTrput);
	}

	@Transient
	public Integer getMaxNbAterCSports() {
		Integer val = null;

		if (getMaxNbAterCsPorts() != null)
			val = getMaxNbAterCsPorts();
		else if (getType() != null) {
//					val = getType().getMaxNbAterCSports();
		}

		return val;
	}

	public void setMaxNbAterCSports(Integer maxNbAterCsPorts) {
		setMaxNbAterCsPorts(maxNbAterCsPorts);
	}

	@Transient
	public Boolean getGbPsTrafficAggSupp() {
		Boolean val = false;

		if (isGbPsTrafficAggSupp() != null)
			val = isGbPsTrafficAggSupp();
		else if (getType() != null) {
			// val = getType().isGbPsTrafficAggSupported();
		}

		return val;
	}

	@Transient
	public String getOamIp() {
		return "";
	}

	@Override
	@Transient
	public Float getErlangMaxCapacity() {
		return getMaxNbErlangs();
	}

	@Override
	@Transient
	public Float getThPtULMaxCapacity() {
		return getMaxThroughput();
	}

	@Override
	@Transient
	public Float getThPtDLMaxCapacity() {
		return getMaxThroughput();
	}

	@Transient
	public PossibleNodeType getMscs() {
		return PossibleNodeType.MSC;
	}

	@Transient
	public PossibleNodeType getSgsns() {
		return PossibleNodeType.SGSN;
	}

	@Transient
	public Float getComputedMaxErlangs() {
		Float val = null;

		if (getMaxNbErlangs() != null)
			val = getMaxNbErlangs();
		else if (getType() != null) {
			// val = getType().getMaxNbErlangs();
		}

		return val;
	}

	@Transient
	public Long getComputedMaxNbCells() {
		Long val = null;

		if (getMaxNbCells() != null)
			val = getMaxNbCells();
		else if (getType() != null) {
			// val = getType().getMaxNbCells();
		}

		return val;
	}

	@Transient
	public Long getComputedMaxNbTrxs() {
		Long val = null;

		if (getMaxNbTrxs() != null)
			val = getMaxNbTrxs();
		else if (getType() != null) {
			// val = getType().getMaxNbTrx();
		}

		return val;
	}

	@Transient
	public Long getComputedMaxNbPcuCards() {
		Long val = null;

		if (getMaxNbPcuCards() != null)
			val = getMaxNbPcuCards();
		else if (getType() != null) {
			// val = getType().getMaxNbPcuCards();
		}

		return val;
	}

	@Transient
	public Long getComputedMaxNbBts() {
		Long val = null;

		if (getMaxNbBts() != null)
			val = getMaxNbBts();
		else if (getType() != null) {
			// val = getType().getMaxNbBts();
		}

		return val;
	}

	@Transient
	public Integer getComputedMaxNbE1() {
		Integer val = null;

		if (getMaxNbE1() != null)
			val = getMaxNbE1();
		else if (getType() != null) {
			// val = getType().getMaxNbE1();
		}

		return val;

	}

	@Transient
	public Float getComputedMaxUplinkThroughput() {
		Float val = null;

		if (getMaxUplinkThroughput() != null)
			val = getMaxUplinkThroughput();
		else if (getType() != null) {
			// val = getType().getMaxUplinkThroughput();
		}

		return val;
	}

	@Transient
	public Integer getComputedMaxNbAbisPorts() {
		Integer val = null;

		if (getMaxNbAbisPorts() != null)
			val = getMaxNbAbisPorts();
		else if (getType() != null) {
			// val = getType().getMaxNbAbisPorts();
		}

		return val;
	}

	@Transient
	public Long getComputedMaxNbAterPsGbPorts() {
		Long val = null;

		if (getMaxNbAterPsGbPorts() != null)
			val = getMaxNbAterPsGbPorts();
		else if (getType() != null) {
			// val = getType().getMaxNbAterPsGbPorts();
		}

		return val;
	}

	@Transient
	@XmlTransient
	public String getBscType() {
		return getType();
	}

	public void setBscType(String bscType) {
		setType(bscType);
	}

	@Transient
	@XmlTransient
	public Float getMaxErlangs() {
		Float val = null;

		if (getMaxNbErlangs() != null)
			val = getMaxNbErlangs();
		else if (getType() != null) {
			// val = getType().getMaxNbErlangs();
		}

		return val;
	}

	public void setMaxErlangs(Float maxNbErlangs) {
		setMaxNbErlangs(maxNbErlangs);
	}
	
}
