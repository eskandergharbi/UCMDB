package com.nettom.ace.ucmdb.domain.model.network.threeg;

import java.time.LocalDateTime;
import java.util.ArrayList;

import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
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
import javax.xml.bind.annotation.XmlTransient;

import org.hibernate.annotations.DiscriminatorOptions;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficNode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;
import com.nettom.ace.ucmdb.domain.model.dimension.DimQosNode;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TransmissionArchitecture;
import com.nettom.ace.ucmdb.domain.model.network.BtsOrNodeB;
import com.nettom.ace.ucmdb.domain.model.network.NodeCapacityProvider;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

@Entity
@Table(name = "NODEB")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorOptions(force = true)
@DiscriminatorColumn(name = "DTYPE")
@DiscriminatorValue(value = "NodeB")
public class NodeB extends BtsOrNodeB<NodeB> implements DimQosNode, NodeCapacityProvider {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	public final static String NODEB = "nodeb";

	// Attributes
	private String oldRnc;

	private Integer nbLanPort = 1;

	private Long nbAllocCE;
	private Long nbAllocHsdpaCE;
	private Long nbAllocUmtsCE;
	private Long nbAllocHsdpaCodes;
	private Float csIubTrputKbps;
	private Float hsdpaIubTrputKbps;
	private Float maxHsdpaTrputKbps;
	private Float psIubTrputKbps;
	private String r99HsdpaCEAlloc;
	private Float reqIubTrputKbpsSim;
	private Float reqTotalTrputKbps;
	private Boolean separateAllocCE;
	private Float signalingBandwidthKbps;
//	private Boolean supportsHsdpa;
	private Float trafficKbpsAverage;
	private Float reqTrputKbpsDS;
	private Float reqTrputKbps;
	private Float reqTrputKbpsUsed;
	private Float reqTrputKbpsUS;
	private Float reqTrputKbps4ThisNodeBSFAlloc;
	private Float iubOverheadFactor;
	private Float loadFactor4Dimensioning;
	private Float loadFactor4OverloadedAlarms;
	private Boolean lockChain4ThisLeafBtsNodeB;
	private Float softHandover;
	private Float softerHandover;

	private String desiredMsc;
	private String rncSubrack;

	private Long nbSimActiveCE100;
	private Long nbSimActiveCE95;
	private Long nbSimActiveCE98;
	private Long nbSimActiveCEAvg;
	private Long nbSimActiveCEMin;
	private Long nbSimActiveCEStd;
	private Long nbSimActiveHsdpaCodes100;
	private Long nbSimActiveHsdpaCodes95;
	private Long nbSimActiveHsdpaCodes98;
	private Long nbSimCsUsers100;
	private Long nbSimCsUsers95;
	private Long nbSimCsUsers98;
	private Long nbSimHsdpaPsCE100;
	private Long nbSimHsdpaPsCE95;
	private Long nbSimHsdpaPsCE98;
	private Long nbSimHsdpaPsCEAvg;
	private Long nbSimHsdpaPsCEMin;
	private Long nbSimHsdpaPsCEStd;
	private Long nbSimHsdpaUsers100;
	private Long nbSimHsdpaUsers95;
	private Long nbSimHsdpaUsers98;
	private Long nbSimPsCE100;
	private Long nbSimPsCE95;
	private Long nbSimPsCE98;
	private Long nbSimPsCEAvg;
	private Long nbSimPsCEMin;
	private Long nbSimPsCEStd;
	private Long nbSimUmtsCsCE100;
	private Long nbSimUmtsCsCE95;
	private Long nbSimUmtsCsCE98;
	private Long nbSimUmtsCsCEAvg;
	private Long nbSimUmtsCsCEMin;
	private Long nbSimUmtsCsCEStd;
	private Long nbSimUmtsPsCE100;
	private Long nbSimUmtsPsCE95;
	private Long nbSimUmtsPsCE98;
	private Long nbSimUmtsPsCEAvg;
	private Long nbSimUmtsPsCEMin;
	private Long nbSimUmtsPsCEStd;
	private Long nbSimUmtsPsUsers100;
	private Long nbSimUmtsPsUsers95;
	private Long nbSimUmtsPsUsers98;
	private Long nbSimUsers100;
	private Long nbSimUsers95;
	private Long nbSimUsers98;
	private Float csIubTrput100;
	private Float csIubTrput95;
	private Float csIubTrput98;
	private Float csIubTrputAvg;
	private Float csIubTrputMin;
	private Float csIubTrputStd;
	private Float hsdpaIubTrput100;
	private Float hsdpaIubTrput95;
	private Float hsdpaIubTrput98;
	private Float maxHsdpaTrput100;
	private Float maxHsdpaTrput95;
	private Float maxHsdpaTrput98;
	private Long nextCellCount;
	private Float psIubTrput100;
	private Float psIubTrput95;
	private Float psIubTrput98;
	private Float psIubTrputAvg;
	private Float psIubTrputMin;
	private Float psIubTrputStd;
	private Float totalIubTrput100;
	private Float totalIubTrput95;
	private Float totalIubTrput98;
	private Float totalIubTrputAvg;
	private Float totalIubTrputMin;
	private Float totalIubTrputStd;

	private VCMapping ethVCMapping;
	private Boolean lockedForSAoptimization;

	private Float iubTrputForNodeB2RncOpt;
	private Boolean lockedForNodebToRncOpt;

	private Float nbErlangsAvg;
	private long nbOfCells;

	private String oldRncSubrack;
	private Long vlanId;
	private TransmissionArchitecture transmissionArchitectureMode = TransmissionArchitecture.ALL_OVER_LEGACY;
	private Long af11BwPriority;
	private Long af12BwPriority;
	private Long beBwPriority;
	private String locationArea;
	private String routingArea;
//	private Boolean qamSupport;
//	private Boolean hsupaSupport;
//	private Boolean hsdpaSupport;
//	private Boolean mimoSupport;

	// Dimension Attributes
	private Long maxNbCells;
	private Float maxNbErlangs;
	private Integer maxNbPsUsersSupp;
	private Integer maxNbCsUsersSupp;
	private Float maxCsULTrput;
	private Float maxCsDLTrput;
	private Float maxULTrput;
	private Float maxDLTrput;
	private Float maxPsULTrput;
	private Float maxPsDLTrput;
	private Integer maxAvailableChannelDownlink;
	private Integer maxAvailableChannelUplink;

	private Integer availableCesPerCellinDownLink;
	private Integer availableCesPerCellinUpLink;
	private Float maxTransmitPowerPerCell;
	private Float maxRtwpPerCell;
	private Float maxTransmitPower;
	private String elementNodeId;

	// Constructors

	/** default constructor */
	public NodeB() {
		setNeType(PossibleNodeType.NodeB);
		setSelectedOnGis(false);
		setOnSiteNumber(0);

	}

	/** minimal constructor */
	public NodeB(String id) {
		this();
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "NodeBID", nullable = false)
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

	@Column(name = "Name", length = 100)
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "OperatorID")
	@XmlIDREF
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

	@Column(name = "NodeBTypeID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String nodeBType) {
		this.instanceType = nodeBType;
	}

	@Column(name = "RncID")
	@XmlIDREF
	public String getRnc() {
		return this.bscOrRnc;
	}

	public void setRnc(String rnc) {
		this.setParentTelecomComponent(rnc);
		this.bscOrRnc = rnc;
	}

	@Column(name = "LACID")
	@XmlIDREF
	public String getLac() {
		return locationArea;
	}

	public void setLac(String lac) {
		this.locationArea = lac;
	}

	@Column(name = "RACID")
	@XmlIDREF
	public String getRac() {
		return routingArea;
	}

	public void setRac(String rac) {
		this.routingArea = rac;
	}

	@Column(name = "OldRnc")
	public String getOldRnc() {
		if (oldRnc != null)
			return oldRnc;

		else if (getParentTelecomComponent() != null)
			return getParentTelecomComponent();

		else
			return "";

	}

	public void setOldRnc(String oldRnc) {
		this.oldRnc = oldRnc;
	}

	@Column(name = "NbLanPort")
	public Integer getNbLanPort() {
		return nbLanPort;
	}

	public void setNbLanPort(Integer nbLanPort) {
		this.nbLanPort = nbLanPort;
	}

	@Column(name = "HasDownStreamNode")
	public Boolean getHasDownStreamNode() {
		return this.hasDownStreamNode;
	}

	public void setHasDownStreamNode(Boolean hasDownStreamNode) {
		this.hasDownStreamNode = hasDownStreamNode;
	}

	@Column(name = "NbAllocCE")
	public Long getNbAllocCE() {
		return nbAllocCE;
	}

	public void setNbAllocCE(Long nbAllocCE) {
		this.nbAllocCE = nbAllocCE;
	}

	@Column(name = "NbAllocHsdpaCE")
	public Long getNbAllocHsdpaCE() {
		return nbAllocHsdpaCE;
	}

	public void setNbAllocHsdpaCE(Long nbAllocHsdpaCE) {
		this.nbAllocHsdpaCE = nbAllocHsdpaCE;
	}

	@Column(name = "NbAllocUmtsCE")
	public Long getNbAllocUmtsCE() {
		return nbAllocUmtsCE;
	}

	public void setNbAllocUmtsCE(Long nbAllocUmtsCE) {
		this.nbAllocUmtsCE = nbAllocUmtsCE;
	}

	@Column(name = "NbAllocHsdpaCodes")
	public Long getNbAllocHsdpaCodes() {
		return nbAllocHsdpaCodes;
	}

	public void setNbAllocHsdpaCodes(Long nbAllocHsdpaCcodes) {
		this.nbAllocHsdpaCodes = nbAllocHsdpaCcodes;
	}

	@Column(name = "CsIubTrputKbps")
	public Float getCsIubTrputKbps() {
		return csIubTrputKbps;
	}

	public void setCsIubTrputKbps(Float csIubTrputKbps) {
		this.csIubTrputKbps = csIubTrputKbps;
	}

	@Column(name = "HsdpaIubTrputKbps")
	public Float getHsdpaIubTrputKbps() {
		return hsdpaIubTrputKbps;
	}

	public void setHsdpaIubTrputKbps(Float hsdpaIubTrputKbps) {
		this.hsdpaIubTrputKbps = hsdpaIubTrputKbps;
	}

	@Column(name = "MaxHsdpaTrputKbps")
	public Float getMaxHsdpaTrputKbps() {
		return maxHsdpaTrputKbps;
	}

	public void setMaxHsdpaTrputKbps(Float maxHsdpaTrputKbps) {
		this.maxHsdpaTrputKbps = maxHsdpaTrputKbps;
	}

	@Column(name = "PsIubTrputKbps")
	public Float getPsIubTrputKbps() {
		return psIubTrputKbps;
	}

	public void setPsIubTrputKbps(Float psIubTrputKbps) {
		this.psIubTrputKbps = psIubTrputKbps;
	}

	@Column(name = "R99HsdpaCEAlloc")
	public String getR99HsdpaCEAlloc() {
		return r99HsdpaCEAlloc;
	}

	public void setR99HsdpaCEAlloc(String hsdpaCEAlloc) {
		r99HsdpaCEAlloc = hsdpaCEAlloc;
	}

	@Column(name = "ReqIubTrputKbpsSim")
	public Float getReqIubTrputKbpsSim() {
		return reqIubTrputKbpsSim;
	}

	public void setReqIubTrputKbpsSim(Float reqIubTrputKbpsSim) {
		this.reqIubTrputKbpsSim = reqIubTrputKbpsSim;
	}

	@Column(name = "ReqTotalTrputKbps")
	public Float getReqTotalTrputKbps() {
		return reqTotalTrputKbps;
	}

	public void setReqTotalTrputKbps(Float reqTotalTrputKbps) {
		this.reqTotalTrputKbps = reqTotalTrputKbps;
	}

	@Column(name = "SeparateAllocCE")
	public Boolean getSeparateAllocCE() {
		return separateAllocCE;
	}

	public void setSeparateAllocCE(Boolean separateAllocCE) {
		this.separateAllocCE = separateAllocCE;
	}

	@Column(name = "SignalingBandwidthKbps")
	public Float getSignalingBandwidthKbps() {
		return signalingBandwidthKbps;
	}

	public void setSignalingBandwidthKbps(Float signalingBandwidthKbps) {
		this.signalingBandwidthKbps = signalingBandwidthKbps;
	}

//	@Column(name = "SupportsHsdpa")
//	public Boolean getSupportsHsdpa() {
//		return supportsHsdpa;
//	}
//	
//	public void setSupportsHsdpa(Boolean supportsHsdpa) {
//		this.supportsHsdpa = supportsHsdpa;
//	}

	@Column(name = "TrafficKbpsAverage")
	public Float getTrafficKbpsAverage() {
		return trafficKbpsAverage;
	}

	public void setTrafficKbpsAverage(Float trafficKbpsAverage) {
		this.trafficKbpsAverage = trafficKbpsAverage;
	}

	@Column(name = "ReqTrputKbpsDS")
	public Float getReqTrputKbpsDS() {
		return reqTrputKbpsDS;
	}

	public void setReqTrputKbpsDS(Float reqTrputKbpsDS) {
		this.reqTrputKbpsDS = reqTrputKbpsDS;
	}

	@Column(name = "ReqTrputKbps")
	public Float getReqTrputKbps() {
		return reqTrputKbps;
	}

	public void setReqTrputKbps(Float reqTrputKbps) {
		this.reqTrputKbps = reqTrputKbps;
	}

	@Column(name = "ReqTrputKbpsUsed")
	public Float getReqTrputKbpsUsed() {
		return reqTrputKbpsUsed;
	}

	public void setReqTrputKbpsUsed(Float reqTrputKbpsUsed) {
		this.reqTrputKbpsUsed = reqTrputKbpsUsed;
	}

	@Column(name = "ReqTrputKbpsUS")
	public Float getReqTrputKbpsUS() {
		return reqTrputKbpsUS;
	}

	public void setReqTrputKbpsUS(Float reqTrputKbpsUS) {
		this.reqTrputKbpsUS = reqTrputKbpsUS;
	}

	@Column(name = "ReqTrputKbps4ThisNodeBSFAlloc")
	public Float getReqTrputKbps4ThisNodeBSFAlloc() {
		if (reqTrputKbps4ThisNodeBSFAlloc == null)
			reqTrputKbps4ThisNodeBSFAlloc = 0f;

		return reqTrputKbps4ThisNodeBSFAlloc;
	}

	public void setReqTrputKbps4ThisNodeBSFAlloc(Float reqTrputKbps4ThisNodeBSFAlloc) {
		this.reqTrputKbps4ThisNodeBSFAlloc = reqTrputKbps4ThisNodeBSFAlloc;
	}

	@Column(name = "IubOverheadFactor")
	public Float getIubOverheadFactor() {
		return iubOverheadFactor;
	}

	public void setIubOverheadFactor(Float iubOverheadFactor) {
		this.iubOverheadFactor = iubOverheadFactor;
	}

	@Column(name = "LoadFactor4Dimensioning")
	public Float getLoadFactor4Dimensioning() {
		if (loadFactor4Dimensioning != null)
			return loadFactor4Dimensioning;

		return 100f;
	}

	public void setLoadFactor4Dimensioning(Float loadFactor4Dimensioning) {
		this.loadFactor4Dimensioning = loadFactor4Dimensioning;
	}

	@Column(name = "LoadFactor4OverloadedAlarms")
	public Float getLoadFactor4OverloadedAlarms() {
		return loadFactor4OverloadedAlarms;
	}

	public void setLoadFactor4OverloadedAlarms(Float loadFactor4OverloadedAlarms) {
		this.loadFactor4OverloadedAlarms = loadFactor4OverloadedAlarms;
	}

	@Column(name = "LockChain4ThisLeafBtsNodeB")
	public Boolean getLockChain4ThisLeafBtsNodeB() {
		return lockChain4ThisLeafBtsNodeB;
	}

	public void setLockChain4ThisLeafBtsNodeB(Boolean lockChain4ThisLeafBtsNodeB) {
		this.lockChain4ThisLeafBtsNodeB = lockChain4ThisLeafBtsNodeB;
	}

	@Column(name = "SoftHandover")
	public Float getSoftHandover() {
		return softHandover;
	}

	public void setSoftHandover(Float softHandover) {
		this.softHandover = softHandover;
	}

	@Column(name = "SofterHandover")
	public Float getSofterHandover() {
		return softerHandover;
	}

	public void setSofterHandover(Float softerHandover) {
		this.softerHandover = softerHandover;
	}

	@Column(name = "DesiredMscID")
	@XmlIDREF
	public String getDesiredMsc() {
		return desiredMsc;
	}

	public void setDesiredMsc(String desiredMsc) {
		this.desiredMsc = desiredMsc;
	}

	@Column(name = "RncSubrackID")
	@XmlIDREF
	public String getRncSubrack() {
		return rncSubrack;
	}

	public void setRncSubrack(String rncSubrack) {
		this.rncSubrack = rncSubrack;
	}

	@Column(name = "nbSimActiveCE100")
	public Long getNbSimActiveCE100() {
		return nbSimActiveCE100;
	}

	public void setNbSimActiveCE100(Long nbSimActiveCE100) {
		this.nbSimActiveCE100 = nbSimActiveCE100;
	}

	@Column(name = "nbSimActiveCE95")
	public Long getNbSimActiveCE95() {
		return nbSimActiveCE95;
	}

	public void setNbSimActiveCE95(Long nbSimActiveCE95) {
		this.nbSimActiveCE95 = nbSimActiveCE95;
	}

	@Column(name = "nbSimActiveCE98")
	public Long getNbSimActiveCE98() {
		return nbSimActiveCE98;
	}

	public void setNbSimActiveCE98(Long nbSimActiveCE98) {
		this.nbSimActiveCE98 = nbSimActiveCE98;
	}

	@Column(name = "nbSimActiveCEAvg")
	public Long getNbSimActiveCEAvg() {
		return nbSimActiveCEAvg;
	}

	public void setNbSimActiveCEAvg(Long nbSimActiveCEAvg) {
		this.nbSimActiveCEAvg = nbSimActiveCEAvg;
	}

	@Column(name = "nbSimActiveCEMin")
	public Long getNbSimActiveCEMin() {
		return nbSimActiveCEMin;
	}

	public void setNbSimActiveCEMin(Long nbSimActiveCEMin) {
		this.nbSimActiveCEMin = nbSimActiveCEMin;
	}

	@Column(name = "nbSimActiveCEStd")
	public Long getNbSimActiveCEStd() {
		return nbSimActiveCEStd;
	}

	public void setNbSimActiveCEStd(Long nbSimActiveCEStd) {
		this.nbSimActiveCEStd = nbSimActiveCEStd;
	}

	@Column(name = "nbSimActiveHsdpaCodes100")
	public Long getNbSimActiveHsdpaCodes100() {
		return nbSimActiveHsdpaCodes100;
	}

	public void setNbSimActiveHsdpaCodes100(Long nbSimActiveHsdpaCodes100) {
		this.nbSimActiveHsdpaCodes100 = nbSimActiveHsdpaCodes100;
	}

	@Column(name = "nbSimActiveHsdpaCodes95")
	public Long getNbSimActiveHsdpaCodes95() {
		return nbSimActiveHsdpaCodes95;
	}

	public void setNbSimActiveHsdpaCodes95(Long nbSimActiveHsdpaCodes95) {
		this.nbSimActiveHsdpaCodes95 = nbSimActiveHsdpaCodes95;
	}

	@Column(name = "nbSimActiveHsdpaCodes98")
	public Long getNbSimActiveHsdpaCodes98() {
		return nbSimActiveHsdpaCodes98;
	}

	public void setNbSimActiveHsdpaCodes98(Long nbSimActiveHsdpaCodes98) {
		this.nbSimActiveHsdpaCodes98 = nbSimActiveHsdpaCodes98;
	}

	@Column(name = "nbSimCsUsers100")
	public Long getNbSimCsUsers100() {
		return nbSimCsUsers100;
	}

	public void setNbSimCsUsers100(Long nbSimCsUsers100) {
		this.nbSimCsUsers100 = nbSimCsUsers100;
	}

	@Column(name = "nbSimCsUsers95")
	public Long getNbSimCsUsers95() {
		return nbSimCsUsers95;
	}

	public void setNbSimCsUsers95(Long nbSimCsUsers95) {
		this.nbSimCsUsers95 = nbSimCsUsers95;
	}

	@Column(name = "nbSimCsUsers98")
	public Long getNbSimCsUsers98() {
		return nbSimCsUsers98;
	}

	public void setNbSimCsUsers98(Long nbSimCsUsers98) {
		this.nbSimCsUsers98 = nbSimCsUsers98;
	}

	@Column(name = "nbSimHsdpaPsCE100")
	public Long getNbSimHsdpaPsCE100() {
		return nbSimHsdpaPsCE100;
	}

	public void setNbSimHsdpaPsCE100(Long nbSimHsdpaPsCE100) {
		this.nbSimHsdpaPsCE100 = nbSimHsdpaPsCE100;
	}

	@Column(name = "nbSimHsdpaPsCE95")
	public Long getNbSimHsdpaPsCE95() {
		return nbSimHsdpaPsCE95;
	}

	public void setNbSimHsdpaPsCE95(Long nbSimHsdpaPsCE95) {
		this.nbSimHsdpaPsCE95 = nbSimHsdpaPsCE95;
	}

	@Column(name = "nbSimHsdpaPsCE98")
	public Long getNbSimHsdpaPsCE98() {
		return nbSimHsdpaPsCE98;
	}

	public void setNbSimHsdpaPsCE98(Long nbSimHsdpaPsCE98) {
		this.nbSimHsdpaPsCE98 = nbSimHsdpaPsCE98;
	}

	@Column(name = "nbSimHsdpaPsCEAvg")
	public Long getNbSimHsdpaPsCEAvg() {
		return nbSimHsdpaPsCEAvg;
	}

	public void setNbSimHsdpaPsCEAvg(Long nbSimHsdpaPsCEAvg) {
		this.nbSimHsdpaPsCEAvg = nbSimHsdpaPsCEAvg;
	}

	@Column(name = "nbSimHsdpaPsCEMin")
	public Long getNbSimHsdpaPsCEMin() {
		return nbSimHsdpaPsCEMin;
	}

	public void setNbSimHsdpaPsCEMin(Long nbSimHsdpaPsCEMin) {
		this.nbSimHsdpaPsCEMin = nbSimHsdpaPsCEMin;
	}

	@Column(name = "nbSimHsdpaPsCEStd")
	public Long getNbSimHsdpaPsCEStd() {
		return nbSimHsdpaPsCEStd;
	}

	public void setNbSimHsdpaPsCEStd(Long nbSimHsdpaPsCEStd) {
		this.nbSimHsdpaPsCEStd = nbSimHsdpaPsCEStd;
	}

	@Column(name = "nbSimHsdpaUsers100")
	public Long getNbSimHsdpaUsers100() {
		return nbSimHsdpaUsers100;
	}

	public void setNbSimHsdpaUsers100(Long nbSimHsdpaUsers100) {
		this.nbSimHsdpaUsers100 = nbSimHsdpaUsers100;
	}

	@Column(name = "nbSimHsdpaUsers95")
	public Long getNbSimHsdpaUsers95() {
		return nbSimHsdpaUsers95;
	}

	public void setNbSimHsdpaUsers95(Long nbSimHsdpaUsers95) {
		this.nbSimHsdpaUsers95 = nbSimHsdpaUsers95;
	}

	@Column(name = "nbSimHsdpaUsers98")
	public Long getNbSimHsdpaUsers98() {
		return nbSimHsdpaUsers98;
	}

	public void setNbSimHsdpaUsers98(Long nbSimHsdpaUsers98) {
		this.nbSimHsdpaUsers98 = nbSimHsdpaUsers98;
	}

	@Column(name = "nbSimPsCE100")
	public Long getNbSimPsCE100() {
		return nbSimPsCE100;
	}

	public void setNbSimPsCE100(Long nbSimPsCE100) {
		this.nbSimPsCE100 = nbSimPsCE100;
	}

	@Column(name = "nbSimPsCE95")
	public Long getNbSimPsCE95() {
		return nbSimPsCE95;
	}

	public void setNbSimPsCE95(Long nbSimPsCE95) {
		this.nbSimPsCE95 = nbSimPsCE95;
	}

	@Column(name = "nbSimPsCE98")
	public Long getNbSimPsCE98() {
		return nbSimPsCE98;
	}

	public void setNbSimPsCE98(Long nbSimPsCE98) {
		this.nbSimPsCE98 = nbSimPsCE98;
	}

	@Column(name = "nbSimPsCEAvg")
	public Long getNbSimPsCEAvg() {
		return nbSimPsCEAvg;
	}

	public void setNbSimPsCEAvg(Long nbSimPsCEAvg) {
		this.nbSimPsCEAvg = nbSimPsCEAvg;
	}

	@Column(name = "nbSimPsCEMin")
	public Long getNbSimPsCEMin() {
		return nbSimPsCEMin;
	}

	public void setNbSimPsCEMin(Long nbSimPsCEMin) {
		this.nbSimPsCEMin = nbSimPsCEMin;
	}

	@Column(name = "nbSimPsCEStd")
	public Long getNbSimPsCEStd() {
		return nbSimPsCEStd;
	}

	public void setNbSimPsCEStd(Long nbSimPsCEStd) {
		this.nbSimPsCEStd = nbSimPsCEStd;
	}

	@Column(name = "nbSimUmtsCsCE100")
	public Long getNbSimUmtsCsCE100() {
		return nbSimUmtsCsCE100;
	}

	public void setNbSimUmtsCsCE100(Long nbSimUmtsCsCE100) {
		this.nbSimUmtsCsCE100 = nbSimUmtsCsCE100;
	}

	@Column(name = "nbSimUmtsCsCE95")
	public Long getNbSimUmtsCsCE95() {
		return nbSimUmtsCsCE95;
	}

	public void setNbSimUmtsCsCE95(Long nbSimUmtsCsCE95) {
		this.nbSimUmtsCsCE95 = nbSimUmtsCsCE95;
	}

	@Column(name = "nbSimUmtsCsCE98")
	public Long getNbSimUmtsCsCE98() {
		return nbSimUmtsCsCE98;
	}

	public void setNbSimUmtsCsCE98(Long nbSimUmtsCsCE98) {
		this.nbSimUmtsCsCE98 = nbSimUmtsCsCE98;
	}

	@Column(name = "nbSimUmtsCsCEAvg")
	public Long getNbSimUmtsCsCEAvg() {
		return nbSimUmtsCsCEAvg;
	}

	public void setNbSimUmtsCsCEAvg(Long nbSimUmtsCsCEAvg) {
		this.nbSimUmtsCsCEAvg = nbSimUmtsCsCEAvg;
	}

	@Column(name = "nbSimUmtsCsCEMin")
	public Long getNbSimUmtsCsCEMin() {
		return nbSimUmtsCsCEMin;
	}

	public void setNbSimUmtsCsCEMin(Long nbSimUmtsCsCEMin) {
		this.nbSimUmtsCsCEMin = nbSimUmtsCsCEMin;
	}

	@Column(name = "nbSimUmtsCsCEStd")
	public Long getNbSimUmtsCsCEStd() {
		return nbSimUmtsCsCEStd;
	}

	public void setNbSimUmtsCsCEStd(Long nbSimUmtsCsCEStd) {
		this.nbSimUmtsCsCEStd = nbSimUmtsCsCEStd;
	}

	@Column(name = "nbSimUmtsPsCE100")
	public Long getNbSimUmtsPsCE100() {
		return nbSimUmtsPsCE100;
	}

	public void setNbSimUmtsPsCE100(Long nbSimUmtsPsCE100) {
		this.nbSimUmtsPsCE100 = nbSimUmtsPsCE100;
	}

	@Column(name = "nbSimUmtsPsCE95")
	public Long getNbSimUmtsPsCE95() {
		return nbSimUmtsPsCE95;
	}

	public void setNbSimUmtsPsCE95(Long nbSimUmtsPsCE95) {
		this.nbSimUmtsPsCE95 = nbSimUmtsPsCE95;
	}

	@Column(name = "nbSimUmtsPsCE98")
	public Long getNbSimUmtsPsCE98() {
		return nbSimUmtsPsCE98;
	}

	public void setNbSimUmtsPsCE98(Long nbSimUmtsPsCE98) {
		this.nbSimUmtsPsCE98 = nbSimUmtsPsCE98;
	}

	@Column(name = "nbSimUmtsPsCEAvg")
	public Long getNbSimUmtsPsCEAvg() {
		return nbSimUmtsPsCEAvg;
	}

	public void setNbSimUmtsPsCEAvg(Long nbSimUmtsPsCEAvg) {
		this.nbSimUmtsPsCEAvg = nbSimUmtsPsCEAvg;
	}

	@Column(name = "nbSimUmtsPsCEMin")
	public Long getNbSimUmtsPsCEMin() {
		return nbSimUmtsPsCEMin;
	}

	public void setNbSimUmtsPsCEMin(Long nbSimUmtsPsCEMin) {
		this.nbSimUmtsPsCEMin = nbSimUmtsPsCEMin;
	}

	@Column(name = "nbSimUmtsPsCEStd")
	public Long getNbSimUmtsPsCEStd() {
		return nbSimUmtsPsCEStd;
	}

	public void setNbSimUmtsPsCEStd(Long nbSimUmtsPsCEStd) {
		this.nbSimUmtsPsCEStd = nbSimUmtsPsCEStd;
	}

	@Column(name = "nbSimUmtsPsUsers100")
	public Long getNbSimUmtsPsUsers100() {
		return nbSimUmtsPsUsers100;
	}

	public void setNbSimUmtsPsUsers100(Long nbSimUmtsPsUsers100) {
		this.nbSimUmtsPsUsers100 = nbSimUmtsPsUsers100;
	}

	@Column(name = "nbSimUmtsPsUsers95")
	public Long getNbSimUmtsPsUsers95() {
		return nbSimUmtsPsUsers95;
	}

	public void setNbSimUmtsPsUsers95(Long nbSimUmtsPsUsers95) {
		this.nbSimUmtsPsUsers95 = nbSimUmtsPsUsers95;
	}

	@Column(name = "nbSimUmtsPsUsers98")
	public Long getNbSimUmtsPsUsers98() {
		return nbSimUmtsPsUsers98;
	}

	public void setNbSimUmtsPsUsers98(Long nbSimUmtsPsUsers98) {
		this.nbSimUmtsPsUsers98 = nbSimUmtsPsUsers98;
	}

	@Column(name = "nbSimUsers100")
	public Long getNbSimUsers100() {
		return nbSimUsers100;
	}

	public void setNbSimUsers100(Long nbSimUsers100) {
		this.nbSimUsers100 = nbSimUsers100;
	}

	@Column(name = "nbSimUsers95")
	public Long getNbSimUsers95() {
		return nbSimUsers95;
	}

	public void setNbSimUsers95(Long nbSimUsers95) {
		this.nbSimUsers95 = nbSimUsers95;
	}

	@Column(name = "nbSimUsers98")
	public Long getNbSimUsers98() {
		return nbSimUsers98;
	}

	public void setNbSimUsers98(Long nbSimUsers98) {
		this.nbSimUsers98 = nbSimUsers98;
	}

	@Column(name = "csIubTrput100")
	public Float getCsIubTrput100() {
		return csIubTrput100;
	}

	public void setCsIubTrput100(Float csIubTrput100) {
		this.csIubTrput100 = csIubTrput100;
	}

	@Column(name = "csIubTrput95")
	public Float getCsIubTrput95() {
		return csIubTrput95;
	}

	public void setCsIubTrput95(Float csIubTrput95) {
		this.csIubTrput95 = csIubTrput95;
	}

	@Column(name = "csIubTrput98")
	public Float getCsIubTrput98() {
		return csIubTrput98;
	}

	public void setCsIubTrput98(Float csIubTrput98) {
		this.csIubTrput98 = csIubTrput98;
	}

	@Column(name = "csIubTrputAvg")
	public Float getCsIubTrputAvg() {
		return csIubTrputAvg;
	}

	public void setCsIubTrputAvg(Float csIubTrputAvg) {
		this.csIubTrputAvg = csIubTrputAvg;
	}

	@Column(name = "csIubTrputMin")
	public Float getCsIubTrputMin() {
		return csIubTrputMin;
	}

	public void setCsIubTrputMin(Float csIubTrputMin) {
		this.csIubTrputMin = csIubTrputMin;
	}

	@Column(name = "csIubTrputStd")
	public Float getCsIubTrputStd() {
		return csIubTrputStd;
	}

	public void setCsIubTrputStd(Float csIubTrputStd) {
		this.csIubTrputStd = csIubTrputStd;
	}

	@Column(name = "hsdpaIubTrput100")
	public Float getHsdpaIubTrput100() {
		return hsdpaIubTrput100;
	}

	public void setHsdpaIubTrput100(Float hsdpaIubTrput100) {
		this.hsdpaIubTrput100 = hsdpaIubTrput100;
	}

	@Column(name = "hsdpaIubTrput95")
	public Float getHsdpaIubTrput95() {
		return hsdpaIubTrput95;
	}

	public void setHsdpaIubTrput95(Float hsdpaIubTrput95) {
		this.hsdpaIubTrput95 = hsdpaIubTrput95;
	}

	@Column(name = "hsdpaIubTrput98")
	public Float getHsdpaIubTrput98() {
		return hsdpaIubTrput98;
	}

	public void setHsdpaIubTrput98(Float hsdpaIubTrput98) {
		this.hsdpaIubTrput98 = hsdpaIubTrput98;
	}

	@Column(name = "maxHsdpaTrput100")
	public Float getMaxHsdpaTrput100() {
		return maxHsdpaTrput100;
	}

	public void setMaxHsdpaTrput100(Float maxHsdpaTrput100) {
		this.maxHsdpaTrput100 = maxHsdpaTrput100;
	}

	@Column(name = "maxHsdpaTrput95")
	public Float getMaxHsdpaTrput95() {
		return maxHsdpaTrput95;
	}

	public void setMaxHsdpaTrput95(Float maxHsdpaTrput95) {
		this.maxHsdpaTrput95 = maxHsdpaTrput95;
	}

	@Column(name = "maxHsdpaTrput98")
	public Float getMaxHsdpaTrput98() {
		return maxHsdpaTrput98;
	}

	public void setMaxHsdpaTrput98(Float maxHsdpaTrput98) {
		this.maxHsdpaTrput98 = maxHsdpaTrput98;
	}

	@Column(name = "nextCellCount")
	public Long getNextCellCount() {
		return nextCellCount;
	}

	public void setNextCellCount(Long nextCellCount) {
		this.nextCellCount = nextCellCount;
	}

	@Column(name = "psIubTrput100")
	public Float getPsIubTrput100() {
		return psIubTrput100;
	}

	public void setPsIubTrput100(Float psIubTrput100) {
		this.psIubTrput100 = psIubTrput100;
	}

	@Column(name = "psIubTrput95")
	public Float getPsIubTrput95() {
		return psIubTrput95;
	}

	public void setPsIubTrput95(Float psIubTrput95) {
		this.psIubTrput95 = psIubTrput95;
	}

	@Column(name = "psIubTrput98")
	public Float getPsIubTrput98() {
		return psIubTrput98;
	}

	public void setPsIubTrput98(Float psIubTrput98) {
		this.psIubTrput98 = psIubTrput98;
	}

	@Column(name = "psIubTrputAvg")
	public Float getPsIubTrputAvg() {
		return psIubTrputAvg;
	}

	public void setPsIubTrputAvg(Float psIubTrputAvg) {
		this.psIubTrputAvg = psIubTrputAvg;
	}

	@Column(name = "psIubTrputMin")
	public Float getPsIubTrputMin() {
		return psIubTrputMin;
	}

	public void setPsIubTrputMin(Float psIubTrputMin) {
		this.psIubTrputMin = psIubTrputMin;
	}

	@Column(name = "psIubTrputStd")
	public Float getPsIubTrputStd() {
		return psIubTrputStd;
	}

	public void setPsIubTrputStd(Float psIubTrputStd) {
		this.psIubTrputStd = psIubTrputStd;
	}

	@Column(name = "totalIubTrput100")
	public Float getTotalIubTrput100() {
		return totalIubTrput100;
	}

	public void setTotalIubTrput100(Float totalIubTrput100) {
		this.totalIubTrput100 = totalIubTrput100;
	}

	@Column(name = "totalIubTrput95")
	public Float getTotalIubTrput95() {
		return totalIubTrput95;
	}

	public void setTotalIubTrput95(Float totalIubTrput95) {
		this.totalIubTrput95 = totalIubTrput95;
	}

	@Column(name = "totalIubTrput98")
	public Float getTotalIubTrput98() {
		return totalIubTrput98;
	}

	public void setTotalIubTrput98(Float totalIubTrput98) {
		this.totalIubTrput98 = totalIubTrput98;
	}

	@Column(name = "totalIubTrputAvg")
	public Float getTotalIubTrputAvg() {
		return totalIubTrputAvg;
	}

	public void setTotalIubTrputAvg(Float totalIubTrputAvg) {
		this.totalIubTrputAvg = totalIubTrputAvg;
	}

	@Column(name = "totalIubTrputMin")
	public Float getTotalIubTrputMin() {
		return totalIubTrputMin;
	}

	public void setTotalIubTrputMin(Float totalIubTrputMin) {
		this.totalIubTrputMin = totalIubTrputMin;
	}

	@Column(name = "totalIubTrputStd")
	public Float getTotalIubTrputStd() {
		return totalIubTrputStd;
	}

	public void setTotalIubTrputStd(Float totalIubTrputStd) {
		this.totalIubTrputStd = totalIubTrputStd;
	}

	@Column(name = "ETH_VC_Mapping")
	@Enumerated(EnumType.STRING)
	public VCMapping getEthVCMapping() {
		return ethVCMapping;
	}

	public void setEthVCMapping(VCMapping ethVCMapping) {
		this.ethVCMapping = ethVCMapping;
	}

	@Column(name = "ISLOCKEDFORSAOPTIMIZATION")
	public Boolean getLockedForSAoptimization() {
		return lockedForSAoptimization != null ? lockedForSAoptimization : false;
	}

	public void setLockedForSAoptimization(Boolean locked) {
		this.lockedForSAoptimization = locked;
	}

	@Column(name = "IUBTRPUTFORNODEB2RNCOPT")
	public Float getIubTrputForNodeB2RncOpt() {
		float iubtruput = 0f;
		if (iubTrputForNodeB2RncOpt != null)
			iubtruput = iubTrputForNodeB2RncOpt;
		return iubtruput;

	}

	public void setIubTrputForNodeB2RncOpt(Float iubTrputForNodeB2RncOpt) {
		this.iubTrputForNodeB2RncOpt = iubTrputForNodeB2RncOpt;
	}

	@Column(name = "ISLOCKEDFORNODEBTORNCOPT")
	public Boolean isLockedForNodebToRncOpt() {
		boolean islocked = false;
		if (lockedForNodebToRncOpt != null)
			islocked = lockedForNodebToRncOpt;
		return islocked;

	}

	public void setLockedForNodebToRncOpt(Boolean lockedForNodebToRncOpt) {
		this.lockedForNodebToRncOpt = lockedForNodebToRncOpt;
	}

	@Column(name = "NBERLANGSAVERAGE")
	public Float getNbErlangsAvg() {
		return nbErlangsAvg;
	}

	public void setNbErlangsAvg(Float nbErlangsAvg) {
		this.nbErlangsAvg = nbErlangsAvg;
	}

	@Transient
	public long getNbOfCells() {
		return nbOfCells;
	}

	public void setNbOfCells(long nbOfCells) {
		this.nbOfCells = nbOfCells;
	}

	@Column(name = "OldRncSubrack")
	public String getOldRncSubrack() {
		if (oldRncSubrack != null)
			return oldRncSubrack;

		else
			return "";

	}

	public void setOldRncSubrack(String oldRncSubrack) {
		this.oldRncSubrack = oldRncSubrack;
	}

	@Enumerated(EnumType.ORDINAL)
	@Column(name = "TransmissionArchitectureMode")
	public TransmissionArchitecture getTransmissionArchitectureMode() {
		return transmissionArchitectureMode;
	}

	public void setTransmissionArchitectureMode(TransmissionArchitecture transmissionArchitectureMode) {
		this.transmissionArchitectureMode = transmissionArchitectureMode;
	}

	@Column(name = "VLANID")
	public Long getVlanId() {
		return vlanId;
	}

	public void setVlanId(Long vlanId) {
		this.vlanId = vlanId;
	}

	@Column(name = "PriorityRequirementsRate")
	public Long getAf11BwPriority() {
		return af11BwPriority;
	}

	public void setAf11BwPriority(Long af11BwPriority) {
		this.af11BwPriority = af11BwPriority;
	}

	@Column(name = "InteractiveRequirementsRate")
	public Long getAf12BwPriority() {
		return af12BwPriority;
	}

	public void setAf12BwPriority(Long af12BwPriority) {
		this.af12BwPriority = af12BwPriority;
	}

	@Column(name = "BeRequirementsRate")
	public Long getBeBwPriority() {
		return beBwPriority;
	}

	public void setBeBwPriority(Long beBwPriority) {
		this.beBwPriority = beBwPriority;
	}

	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

	@Transient
	public TrafficNode getTrafficNode() {
		return TrafficNode.NodeB;
	}

//	@Column(name = "qamSupport")
//	public Boolean getQamSupport() {
//	    return qamSupport;
//    }
//
//	public void setQamSupport(Boolean qamSupport) {
//	    this.qamSupport = qamSupport;
//    }
//
//	@Column(name = "hsupaSupport")
//	public Boolean getHsupaSupport() {
//	    return hsupaSupport;
//    }
//
//	public void setHsupaSupport(Boolean hsupaSupport) {
//	    this.hsupaSupport = hsupaSupport;
//    }
//	
//	@Column(name = "mimoSupport")
//	public Boolean getMimoSupport() {
//	    return mimoSupport;
//    }
//
//	public void setMimoSupport(Boolean mimoSupport) {
//	    this.mimoSupport = mimoSupport;
//    }	

	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.NodeB;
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

	@Column(name = "MaxCsULTrput")
	public Float getMaxCsULTrput() {
		return maxCsULTrput;
	}

	public void setMaxCsULTrput(Float maxCsULTrput) {
		this.maxCsULTrput = maxCsULTrput;
	}

	@Column(name = "MaxULTrput")
	public Float getMaxULTrput() {
		return maxULTrput;
	}

	public void setMaxULTrput(Float maxULTrput) {
		this.maxULTrput = maxULTrput;
	}

	@Column(name = "MaxPsULTrput")
	public Float getMaxPsULTrput() {
		return maxPsULTrput;
	}

	public void setMaxPsULTrput(Float maxPsULTrput) {
		this.maxPsULTrput = maxPsULTrput;
	}

	@Column(name = "maxNbCsUsersSupp")
	public Integer getMaxNbCsUsersSupp() {
		return maxNbCsUsersSupp;
	}

	public void setMaxNbCsUsersSupp(Integer maxNbCsUsersSupp) {
		this.maxNbCsUsersSupp = maxNbCsUsersSupp;
	}

	@Column(name = "maxNbPsUsersSupp")
	public Integer getMaxNbPsUsersSupp() {
		return maxNbPsUsersSupp;
	}

	public void setMaxNbPsUsersSupp(Integer maxNbPsUsersSupp) {
		this.maxNbPsUsersSupp = maxNbPsUsersSupp;
	}

	@Column(name = "maxAvailableChannelDownlink")
	public Integer getMaxAvailableChannelDownlink() {
		return maxAvailableChannelDownlink;
	}

	public void setMaxAvailableChannelDownlink(Integer maxAvailableChannelDownlink) {
		this.maxAvailableChannelDownlink = maxAvailableChannelDownlink;
	}

	@Column(name = "maxAvailableChannelUplink")
	public Integer getMaxAvailableChannelUplink() {
		return maxAvailableChannelUplink;
	}

	public void setMaxAvailableChannelUplink(Integer maxAvailableChannelUplink) {
		this.maxAvailableChannelUplink = maxAvailableChannelUplink;
	}

	@Column(name = "MaxCsDLTrput")
	public Float getMaxCsDLTrput() {
		return maxCsDLTrput;
	}

	public void setMaxCsDLTrput(Float maxCsDLTrput) {
		this.maxCsDLTrput = maxCsDLTrput;
	}

	@Column(name = "MaxDLTrput")
	public Float getMaxDLTrput() {
		return maxDLTrput;
	}

	public void setMaxDLTrput(Float maxDLTrput) {
		this.maxDLTrput = maxDLTrput;
	}

	@Column(name = "MaxPsDLTrput")
	public Float getMaxPsDLTrput() {
		return maxPsDLTrput;
	}

	public void setMaxPsDLTrput(Float maxPsDLTrput) {
		this.maxPsDLTrput = maxPsDLTrput;
	}

	@Column(name = "availableCesPerCellinDL")
	public Integer getAvailableCesPerCellinDownLink() {
		return availableCesPerCellinDownLink;
	}

	public void setAvailableCesPerCellinDownLink(Integer availableCesPerCellinDownLink) {
		this.availableCesPerCellinDownLink = availableCesPerCellinDownLink;
	}

	@Column(name = "availableCesPerCellinUL")
	public Integer getAvailableCesPerCellinUpLink() {
		return availableCesPerCellinUpLink;
	}

	public void setAvailableCesPerCellinUpLink(Integer availableCesPerCellinUpLink) {
		this.availableCesPerCellinUpLink = availableCesPerCellinUpLink;
	}

	@Column(name = "maxTrPowerPerCell")
	public Float getMaxTransmitPowerPerCell() {
		return maxTransmitPowerPerCell;
	}

	public void setMaxTransmitPowerPerCell(Float maxTransmitPowerPerCell) {
		this.maxTransmitPowerPerCell = maxTransmitPowerPerCell;
	}

	@Column(name = "maxRtwpPerCell")
	public Float getMaxRtwpPerCell() {
		return maxRtwpPerCell;
	}

	public void setMaxRtwpPerCell(Float maxRtwpPerCell) {
		this.maxRtwpPerCell = maxRtwpPerCell;
	}

	@Column(name = "maxTrPower")
	public Float getMaxTransmitPower() {
		return maxTransmitPower;
	}

	public void setMaxTransmitPower(Float maxTransmitPower) {
		this.maxTransmitPower = maxTransmitPower;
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
	public NodeB getNptView() {
		return this;
	}

	// ******** Functions from Bean
	@Override
	public NodeB copy() {
		NodeB newInstance = new NodeB(getId());
		newInstance.setName(getName());
		newInstance.setExternalCode(getExternalCode());
		newInstance.setObjectId(getObjectId());
		newInstance.setVersionId(getVersionId());
		newInstance.setSelectedOnGis(false);
		newInstance.setOnSiteNumber(getOnSiteNumber());
		newInstance.setSite(getSite());
		newInstance.setType(getType());
		newInstance.setRnc(getRnc());
		newInstance.setNbLanPort(getNbLanPort());
		newInstance.setOperator(getOperator());
		newInstance.setVlanId(getVlanId());
		newInstance.setAf11BwPriority(getAf11BwPriority());
		newInstance.setAf12BwPriority(getAf12BwPriority());
		newInstance.setBeBwPriority(getBeBwPriority());
		// newInstance.setTransmissionArchitectureMode(getTransmissionArchitecture());
		newInstance.setLac(getLac());
		// newInstance.setLacBean(getLacBean());
		newInstance.setRac(getRac());
		// newInstance.setRacBean(getRacBean());
		// newInstance.setThreegCellMap(getThreegCellMap());
		// newInstance.setConnectedAntennas(getConnectedAntennas());
		// newInstance.setNeConnections(getNeConnections());
		// newInstance.setLAC(getLAC());
		// newInstance.setOldLac(getOldLac());
		ArrayList<String> groups = this.getGroupLabels();
		newInstance.setGroupLabels(groups);
		// copyConfigurationToNewNode(newInstance);

		return newInstance;
	}

	@Transient
	public String getOldRncName() {
		return getOldRnc();
	}

	@Transient
	public String getSiteid() {
		if (getSite() != null)
			return getSite();
		return "";
	}

	@Transient
	public String getTypeID() {
		if (getType() != null)
			return getType();
		return "";
	}

	@Transient
	public String getRncID() {
		if (getRnc() != null)
			return getRnc();
		return "";
	}

	public void setNodeBType(String NodeBType) {
		setType(NodeBType);
	}

	@Transient
	@XmlTransient
	public String getNodeBType() {
		return getType();
	}

	@Transient
	public Long getNodeBVLANId() {
		return getVlanId();
	}

	@Transient
	public Long getPriorityReq() {
		if (getAf11BwPriority() != null)
			return getAf11BwPriority();
		return 50L;
	}

	@Transient
	public Long getInteractiveReq() {
		if (getAf12BwPriority() != null)
			return getAf12BwPriority();
		return 30L;
	}

	@Transient
	public Long getBestEffortReq() {
		if (getBeBwPriority() != null)
			return getBeBwPriority();
		return 20L;
	}

	public void setPriorityRate(Long priorityRate) {
		setAf11BwPriority(priorityRate);
	}

	public void setInteractiveRate(Long interactiveRate) {
		setAf12BwPriority(interactiveRate);
	}

	public void setBeRate(Long beRate) {
		setBeBwPriority(beRate);
	}

	@Transient
	public int getFreeLanport() {
		if (getNbLanPort() != null)
			return getNbLanPort();
		return 0;
	}

	@Transient
	public float getReqTruputForThisNodeAllocated(Version version) {
		float res = 0f;
		if (getReqTrputKbps4ThisNodeBSFAlloc() != null)
			res = getReqTrputKbps4ThisNodeBSFAlloc() * version.getAllocPoolScaleFactorIub();
		return res;
	}

	@Transient
	@XmlTransient
	public String getParentTelecomComponent() {
		return super.getParentTelecomComponent();
	}

	public void setParentTelecomComponent(String parentTelecomComponent) {
		super.setParentTelecomComponent(parentTelecomComponent);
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

	public void setSubNetStatus(String subNetStatus) {
		super.setSubNetStatus(subNetStatus);
	}

	@Override
	@Transient
	public Float getErlangMaxCapacity() {
		return getMaxNbErlangs();
	}

	@Override
	@Transient
	public Float getThPtULMaxCapacity() {
		return getMaxULTrput();
	}

	@Override
	@Transient
	public Float getThPtDLMaxCapacity() {
		return getMaxDLTrput();
	}

	public void setProvisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}

	@Transient
	public String getJvco() {
		return "JVCO";
	}
	
}