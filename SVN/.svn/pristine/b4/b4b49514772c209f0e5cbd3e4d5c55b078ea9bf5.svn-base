package com.nettom.ace.ucmdb.domain.model.network.threeg;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import org.hibernate.annotations.DiscriminatorOptions;

import com.nettom.ace.ucmdb.domain.model.UserTypes.NodeB2RncOptStrategy;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficNode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;
import com.nettom.ace.ucmdb.domain.model.network.BscOrRnc;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

@Entity
@Table(name = "RNC")
@Inheritance(strategy= InheritanceType.SINGLE_TABLE )
@DiscriminatorOptions(force=true)
@DiscriminatorColumn(name = "DTYPE")
@DiscriminatorValue(value="Rnc")
public class Rnc extends BscOrRnc<Rnc>  {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	

	
	private Float iuCsReqTrputKbpsBsAlloc;
	private Float iuReqTrputKbpsBsAlloc;
	private Float iuPsReqTrputKbpsBsAlloc;
	private Float extraIuBandwithForIurTraffic;
	private Float averageKbpsPerSubscriber;
	private Boolean supportsHsdpa;
	
	private Float iuCsReqTrputKbps;
	private Float iuReqTrputKbps;
	private Float iuPsReqTrputKbps;
	
	private Long abisOptimsationLevel;
	private Float iuCsOverheadFactor;
	private Float iuOverheadFactor;
	private Float iuPsOverheadFactor;
	private Long maxNbChanges4LAOpt;
	private Float leasedLineAvailability;
	private Float loadFactor4OverloadedAlarms;
	private Long maxNbNodeBInDropInsertChain;
	private Long maxNbCells;
	private Long maxNbCsSubscribers;
	private Float maxNbErlangs;
	private Long maxNbPsSubscribers;
	private Long maxAvailablePort4eachNodeBSite;
	private Long maxDsNodeB4eachNodeBSite;
	private Long maxDsLevelXLinks;
	private Long maxLevelXHops2NodeB;
	private Long maxLevelXLinks4eachNodeBSite;
	private Long maxMajorChangeFromExistingTopo;
	private Float maxTrputKbps;
	private Float microwaveAvailability;
	private Float minReqAvailabilityOfNodeB;
	private Long optParamPopulationSize;
	private Boolean permission2ChangeLoops;
	private Long maxNbChanges4RAOpt;
	private Long maxNbChanges4RncSAOpt;
	private Float trafficScaleFactor4Cells;
	
	private Long nbSimCsUsers100;
	private Long nbSimCsUsers95;
	private Long nbSimCsUsers98;
	private Long nbSimUmtsPsUsers100;
	private Long nbSimUmtsPsUsers95;
	private Long nbSimUmtsPsUsers98;
	private Long nbSimUsers100;
	private Long nbSimUsers95;
	private Long nbSimUsers98;
	private Long nbUsedCE100;
	private Long nbUsedCE95;
	private Long nbUsedCE98;
	private Float csDlTrputKbps100;
	private Float csDlTrputKbps95;
	private Float csDlTrputKbps98;
	private Float dlTrputKbps100;
	private Float dlTrputKbps95;
	private Float dlTrputKbps98;
	
	private Float psDlTrputKbps100;
	private Float psDlTrputKbps95;
	private Float psDlTrputKbps98;
	private Long nbSimHsdpaUsers100;
	private Long nbSimHsdpaUsers95;
	private Long nbSimHsdpaUsers98;
	
	private Float accessNetCsldtdCostAfterOpt;
	private Float accessNetCsldtdCostBeforeOpt;
	
	private String rncSaOptChangeSummary;
	
	private Boolean locked;
	
	private Float maxPagingCapacity;
	private VCMapping ethVCMapping;
	private Boolean lockedForSAoptimization;
	
	private Long maxNbChanges;
	
	private Float maxIslLoad;
	private Float maxIubTrput;
	private Long nbLicense;
	private Long maxNbChangesPerSubRack;
	
	private Long maxNbNodeb;
	private Float maxNbSimUser;
	private Float maxCsDLTrput;
	private Float maxPsDLTrput;
	private Float maxDLTrput;
	private Float maxCsULTrput;
	private Float maxPsULTrput;
	private Float maxULTrput;
	private Integer availableChannelElementsDownlink;
	private Integer availableChannelElementsUplink;
	private Float maxIubPerLicense;
	private Float maxIubTrputPerES;
	private Float maxIubTrputPerMS;
	
	private NodeB2RncOptStrategy nodeB2RncOptStrategy;
	
	private Float iubTruputBeforeRncOpt;
	
	private Float overloadThreshold4IubTruput;
	private Float overloadThreshold4IslLoad;

	private String elementNodeId;
	
	// Constructors
	
	/** default constructor */
	public Rnc() {
		setNeType(PossibleNodeType.RNC);
		setSelectedOnGis(false);
		setOnSiteNumber(0);// will be filled when adding new components to
		                   // site(filling the treemaps);

	}
	
	@Column(name = "ISLOCKED")
	public Boolean getLocked() {
		return locked;
	}
	
	public void setLocked(Boolean locked) {
		this.locked = locked;
	}
	
	/** minimal constructor */
	public Rnc(String id) {
		this();
		this.id = id;
	}
	
	// Property accessors
	@Id
	@Column(name = "RncID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "SiteID")
	@XmlIDREF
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
	
	@Column(name = "RncTypeID")
	@XmlIDREF
	public String getType() {
		return  this.instanceType;
	}
	
	public void setType(String rncType) {
		this.instanceType = rncType;
	}
	
	@Column(name = "SgsnID")
	@XmlIDREF
	public String getSgsn() {
		return this.sgsn;
	}
	
	public void setSgsn(String sgsn) {
		this.sgsn = sgsn;
	}
	
	@Column(name = "MscID")
	@XmlIDREF
	public String getMsc() {
		return this.msc;
	}
	
	public void setMsc(String msc) {
		this.msc = msc;
	}
	
	@Column(name = "IuCsReqTrputKbpsBsAlloc")
	public Float getIuCsReqTrputKbpsBsAlloc() {
		return iuCsReqTrputKbpsBsAlloc;
	}
	
	public void setIuCsReqTrputKbpsBsAlloc(Float iuCsReqTrputKbpsBsAlloc) {
		this.iuCsReqTrputKbpsBsAlloc = iuCsReqTrputKbpsBsAlloc;
	}
	
	@Column(name = "IuReqTrputKbpsBsAlloc")
	public Float getIuReqTrputKbpsBsAlloc() {
		return iuReqTrputKbpsBsAlloc;
	}
	
	public void setIuReqTrputKbpsBsAlloc(Float iuReqTrputKbpsBsAlloc) {
		this.iuReqTrputKbpsBsAlloc = iuReqTrputKbpsBsAlloc;
	}
	
	@Column(name = "IuPsReqTrputKbpsBsAlloc")
	public Float getIuPsReqTrputKbpsBsAlloc() {
		return iuPsReqTrputKbpsBsAlloc;
	}
	
	public void setIuPsReqTrputKbpsBsAlloc(Float iuPsReqTrputKbpsBsAlloc) {
		this.iuPsReqTrputKbpsBsAlloc = iuPsReqTrputKbpsBsAlloc;
	}
	
	@Column(name = "ExtraIuBandwithForIurTraffic")
	public Float getExtraIuBandwithForIurTraffic() {
		return extraIuBandwithForIurTraffic != null ?  extraIuBandwithForIurTraffic: 100f;
	}
	
	public void setExtraIuBandwithForIurTraffic(Float extraIuBandwithForIurTraffic) {
		this.extraIuBandwithForIurTraffic = extraIuBandwithForIurTraffic;
	}
	
	@Column(name = "SupportsHsdpa")
	public Boolean getSupportsHsdpa() {
		return supportsHsdpa;
	}
	
	public void setSupportsHsdpa(Boolean supportsHsdpa) {
		this.supportsHsdpa = supportsHsdpa;
	}
	
	@Column(name = "IuCsReqTrputKbps")
	public Float getIuCsReqTrputKbps() {
		return iuCsReqTrputKbps;
	}
	
	public void setIuCsReqTrputKbps(Float iuCsReqTrputKbps) {
		this.iuCsReqTrputKbps = iuCsReqTrputKbps;
	}
	
	@Column(name = "IuReqTrputKbps")
	public Float getIuReqTrputKbps() {
		return iuReqTrputKbps;
	}
	
	public void setIuReqTrputKbps(Float iuReqTrputKbps) {
		this.iuReqTrputKbps = iuReqTrputKbps;
	}
	
	@Column(name = "IuPsReqTrputKbps")
	public Float getIuPsReqTrputKbps() {
		return iuPsReqTrputKbps;
	}
	
	public void setIuPsReqTrputKbps(Float iuPsReqTrputKbps) {
		this.iuPsReqTrputKbps = iuPsReqTrputKbps;
	}
	
	@Column(name = "AvgNbErlangPerSub")
	public Float getAvgNbErlangPerSub() {
		return avgNbErlangPerSub;
	}
	
	public void setAvgNbErlangPerSub(Float avgNbErlangPerSub) {
		this.avgNbErlangPerSub = avgNbErlangPerSub;
	}
	
	@Column(name = "AbisOptimsationLevel")
	public Long getAbisOptimsationLevel() {
		return abisOptimsationLevel;
	}
	
	public void setAbisOptimsationLevel(Long abisOptimsationLevel) {
		this.abisOptimsationLevel = abisOptimsationLevel;
	}
	
	@Column(name = "IuCsOverheadFactor")
	public Float getIuCsOverheadFactor() {
		return iuCsOverheadFactor != null ? iuCsOverheadFactor : 100f;
	}
	
	public void setIuCsOverheadFactor(Float iuCsOverheadFactor) {
		this.iuCsOverheadFactor = iuCsOverheadFactor;
	}
	
	@Column(name = "IuOverheadFactor")
	public Float getIuOverheadFactor() {
		return iuOverheadFactor != null ? iuOverheadFactor : 100f;
	}
	
	public void setIuOverheadFactor(Float iuOverheadFactor) {
		this.iuOverheadFactor = iuOverheadFactor;
	}
	
	@Column(name = "IuPsOverheadFactor")
	public Float getIuPsOverheadFactor() {
		return iuPsOverheadFactor!=null ? iuPsOverheadFactor :100f;
	}
	
	public void setIuPsOverheadFactor(Float iuPsOverheadFactor) {
		this.iuPsOverheadFactor = iuPsOverheadFactor;
	}
	
	@Column(name = "MaxNbChanges4LAOpt")
	public Long getMaxNbChanges4LAOpt() {
		return maxNbChanges4LAOpt;
	}
	
	public void setMaxNbChanges4LAOpt(Long maxNbChanges4LAOpt) {
		this.maxNbChanges4LAOpt = maxNbChanges4LAOpt;
	}
	
	@Column(name = "LeasedLineAvailability")
	public Float getLeasedLineAvailability() {
		return leasedLineAvailability;
	}
	
	public void setLeasedLineAvailability(Float leasedLineAvailability) {
		this.leasedLineAvailability = leasedLineAvailability;
	}
	
	@Column(name = "LoadFactor4OverloadedAlarms")
	public Float getLoadFactor4OverloadedAlarms() {
		return loadFactor4OverloadedAlarms;
	}
	
	public void setLoadFactor4OverloadedAlarms(Float loadFactor4OverloadedAlarms) {
		this.loadFactor4OverloadedAlarms = loadFactor4OverloadedAlarms;
	}
	
	@Column(name = "MaxNbNodeBInDropInsertChain")
	public Long getMaxNbNodeBInDropInsertChain() {
		return maxNbNodeBInDropInsertChain;
	}
	
	public void setMaxNbNodeBInDropInsertChain(Long maxNbNodeBInDropInsertChain) {
		this.maxNbNodeBInDropInsertChain = maxNbNodeBInDropInsertChain;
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
		return maxNbCsSubscribers;
	}
	
	public void setMaxNbCsSubscribers(Long maxNbCsSubscribers) {
		this.maxNbCsSubscribers = maxNbCsSubscribers;
	}
	
	@Column(name = "MaxNbErlangs")
	public Float getMaxNbErlangs() {
		return maxNbErlangs;
	}
	
	public void setMaxNbErlangs(Float maxNbErlangs) {
		this.maxNbErlangs = maxNbErlangs;
	}
	
	@Column(name = "MaxNbPsSubscribers")
	public Long getMaxNbPsSubscribers() {
		return maxNbPsSubscribers;
	}
	
	public void setMaxNbPsSubscribers(Long maxNbPsSubscribers) {
		this.maxNbPsSubscribers = maxNbPsSubscribers;
	}
	
	@Column(name = "MaxAvailablePort4eachNodeBSite")
	public Long getMaxAvailablePort4eachNodeBSite() {
		return maxAvailablePort4eachNodeBSite;
	}
	
	public void setMaxAvailablePort4eachNodeBSite(Long maxAvailablePort4eachNodeBSite) {
		this.maxAvailablePort4eachNodeBSite = maxAvailablePort4eachNodeBSite;
	}
	
	@Column(name = "MaxDsNodeB4eachNodeBSite")
	public Long getMaxDsNodeB4eachNodeBSite() {
		return maxDsNodeB4eachNodeBSite;
	}
	
	public void setMaxDsNodeB4eachNodeBSite(Long maxDsNodeB4eachNodeBSite) {
		this.maxDsNodeB4eachNodeBSite = maxDsNodeB4eachNodeBSite;
	}
	
	@Column(name = "MaxDsLevelXLinks")
	public Long getMaxDsLevelXLinks() {
		return maxDsLevelXLinks;
	}
	
	public void setMaxDsLevelXLinks(Long maxDsLevelXLinks) {
		this.maxDsLevelXLinks = maxDsLevelXLinks;
	}
	
	@Column(name = "MaxLevelXHops2NodeB")
	public Long getMaxLevelXHops2NodeB() {
		return maxLevelXHops2NodeB;
	}
	
	public void setMaxLevelXHops2NodeB(Long maxLevelXHops2NodeB) {
		this.maxLevelXHops2NodeB = maxLevelXHops2NodeB;
	}
	
	@Column(name = "MaxLevelXLinks4eachNodeBSite")
	public Long getMaxLevelXLinks4eachNodeBSite() {
		return maxLevelXLinks4eachNodeBSite;
	}
	
	public void setMaxLevelXLinks4eachNodeBSite(Long maxLevelXLinks4eachNodeBSite) {
		this.maxLevelXLinks4eachNodeBSite = maxLevelXLinks4eachNodeBSite;
	}
	
	@Column(name = "MaxMajorChangeFromExistingTopo")
	public Long getMaxMajorChangeFromExistingTopo() {
		return maxMajorChangeFromExistingTopo;
	}
	
	public void setMaxMajorChangeFromExistingTopo(Long maxMajorChangeFromExistingTopo) {
		this.maxMajorChangeFromExistingTopo = maxMajorChangeFromExistingTopo;
	}
	
	@Column(name = "MaxTrputKbps")
	public Float getMaxTrputKbps() {
		return maxTrputKbps;
	}
	
	public void setMaxTrputKbps(Float maxTrputKpbs) {
		this.maxTrputKbps = maxTrputKpbs;
	}
	
	@Column(name = "MicrowaveAvailability")
	public Float getMicrowaveAvailability() {
		return microwaveAvailability;
	}
	
	public void setMicrowaveAvailability(Float microwaveAvailability) {
		this.microwaveAvailability = microwaveAvailability;
	}
	
	@Column(name = "MinReqAvailabilityOfNodeB")
	public Float getMinReqAvailabilityOfNodeB() {
		return minReqAvailabilityOfNodeB;
	}
	
	public void setMinReqAvailabilityOfNodeB(Float minReqAvailabilityOfNodeB) {
		this.minReqAvailabilityOfNodeB = minReqAvailabilityOfNodeB;
	}
	
	@Column(name = "OptParamPopulationSize")
	public Long getOptParamPopulationSize() {
		return optParamPopulationSize;
	}
	
	public void setOptParamPopulationSize(Long optParamPopulationSize) {
		this.optParamPopulationSize = optParamPopulationSize;
	}
	
	@Column(name = "Permission2ChangeLoops")
	public Boolean getPermission2ChangeLoops() {
		return permission2ChangeLoops;
	}
	
	public void setPermission2ChangeLoops(Boolean permission2ChangeLoops) {
		this.permission2ChangeLoops = permission2ChangeLoops;
	}
	
	@Column(name = "MaxNbChanges4RAOpt")
	public Long getMaxNbChanges4RAOpt() {
		return maxNbChanges4RAOpt;
	}
	
	public void setMaxNbChanges4RAOpt(Long maxNbChanges4RAOpt) {
		this.maxNbChanges4RAOpt = maxNbChanges4RAOpt;
	}
	
	@Column(name = "MaxNbChanges4RncSAOpt")
	public Long getMaxNbChanges4RncSAOpt() {
		return maxNbChanges4RncSAOpt !=null ? maxNbChanges4RncSAOpt:0l;
	}
	
	public void setMaxNbChanges4RncSAOpt(Long maxNbChanges4RncSAOpt) {
		this.maxNbChanges4RncSAOpt = maxNbChanges4RncSAOpt;
	}
	
	@Column(name = "TrafficScaleFactor4Cells")
	public Float getTrafficScaleFactor4Cells() {
		return trafficScaleFactor4Cells != null ? trafficScaleFactor4Cells : 1f;
	}
	
	public void setTrafficScaleFactor4Cells(Float trafficScaleFactor4Cells) {
		this.trafficScaleFactor4Cells = trafficScaleFactor4Cells;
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
	
	@Column(name = "nbUsedCE100")
	public Long getNbUsedCE100() {
		return nbUsedCE100;
	}
	
	public void setNbUsedCE100(Long nbUsedCE100) {
		this.nbUsedCE100 = nbUsedCE100;
	}
	
	@Column(name = "nbUsedCE95")
	public Long getNbUsedCE95() {
		return nbUsedCE95;
	}
	
	public void setNbUsedCE95(Long nbUsedCE95) {
		this.nbUsedCE95 = nbUsedCE95;
	}
	
	@Column(name = "nbUsedCE98")
	public Long getNbUsedCE98() {
		return nbUsedCE98;
	}
	
	public void setNbUsedCE98(Long nbUsedCE98) {
		this.nbUsedCE98 = nbUsedCE98;
	}
	
	@Column(name = "csDlTrputKbps100")
	public Float getCsDlTrputKbps100() {
		return csDlTrputKbps100;
	}
	
	public void setCsDlTrputKbps100(Float csDlTrputKbps100) {
		this.csDlTrputKbps100 = csDlTrputKbps100;
	}
	
	@Column(name = "csDlTrputKbps95")
	public Float getCsDlTrputKbps95() {
		return csDlTrputKbps95;
	}
	
	public void setCsDlTrputKbps95(Float csDlTrputKbps95) {
		this.csDlTrputKbps95 = csDlTrputKbps95;
	}
	
	@Column(name = "csDlTrputKbps98")
	public Float getCsDlTrputKbps98() {
		return csDlTrputKbps98;
	}
	
	public void setCsDlTrputKbps98(Float csDlTrputKbps98) {
		this.csDlTrputKbps98 = csDlTrputKbps98;
	}
	
	@Column(name = "dlTrputKbps100")
	public Float getDlTrputKbps100() {
		return dlTrputKbps100;
	}
	
	public void setDlTrputKbps100(Float dlTrputKbps100) {
		this.dlTrputKbps100 = dlTrputKbps100;
	}
	
	@Column(name = "dlTrputKbps95")
	public Float getDlTrputKbps95() {
		return dlTrputKbps95;
	}
	
	public void setDlTrputKbps95(Float dlTrputKbps95) {
		this.dlTrputKbps95 = dlTrputKbps95;
	}
	
	@Column(name = "dlTrputKbps98")
	public Float getDlTrputKbps98() {
		return dlTrputKbps98;
	}
	
	public void setDlTrputKbps98(Float dlTrputKbps98) {
		this.dlTrputKbps98 = dlTrputKbps98;
	}
	
	@Column(name = "psDlTrputKbps100")
	public Float getPsDlTrputKbps100() {
		return psDlTrputKbps100;
	}
	
	public void setPsDlTrputKbps100(Float psDlTrputKbps100) {
		this.psDlTrputKbps100 = psDlTrputKbps100;
	}
	
	@Column(name = "psDlTrputKbps95")
	public Float getPsDlTrputKbps95() {
		return psDlTrputKbps95;
	}
	
	public void setPsDlTrputKbps95(Float psDlTrputKbps95) {
		this.psDlTrputKbps95 = psDlTrputKbps95;
	}
	
	@Column(name = "psDlTrputKbps98")
	public Float getPsDlTrputKbps98() {
		return psDlTrputKbps98;
	}
	
	public void setPsDlTrputKbps98(Float psDlTrputKbps98) {
		this.psDlTrputKbps98 = psDlTrputKbps98;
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
	
	@Column(name = "accessNetCsldtdCostAfterOpt")
	public Float getAccessNetCsldtdCostAfterOpt() {
		return accessNetCsldtdCostAfterOpt;
	}
	
	public void setAccessNetCsldtdCostAfterOpt(Float accessNetCsldtdCostAfterOpt) {
		this.accessNetCsldtdCostAfterOpt = accessNetCsldtdCostAfterOpt;
	}
	
	@Column(name = "accessNetCsldtdCostBeforeOpt")
	public Float getAccessNetCsldtdCostBeforeOpt() {
		return accessNetCsldtdCostBeforeOpt;
	}
	
	public void setAccessNetCsldtdCostBeforeOpt(Float accessNetCsldtdCostBeforeOpt) {
		this.accessNetCsldtdCostBeforeOpt = accessNetCsldtdCostBeforeOpt;
	}
	
	@Column(name = "rncSaOptChangeSummary")
	public String getRncSaOptChangeSummary() {
		return rncSaOptChangeSummary;
	}
	
	public void setRncSaOptChangeSummary(String rncSaOptChangeSummary) {
		this.rncSaOptChangeSummary = rncSaOptChangeSummary;
	}
	
	@Column(name = "maxPagingCapacity")
	public Float getMaxPagingCapacity() {
		
		return maxPagingCapacity;
	}
	
	public void setMaxPagingCapacity(Float maxPagingCapacity) {
		this.maxPagingCapacity = maxPagingCapacity;
	}
	
	@Column(name = "ETH_VC_Mapping")
	public VCMapping getEthVCMapping() {
		return ethVCMapping;
	}
	
 	public void setEthVCMapping(VCMapping ethVCMapping) {
		this.ethVCMapping = ethVCMapping;
	}
	
	@Column(name = "ISLOCKEDFORSAOPTIMIZATION")
	public Boolean getLockedForSAoptimization() {
		return lockedForSAoptimization !=null ? lockedForSAoptimization:false;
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
	
	@Column(name = "MaxIslLoad")
	public Float getMaxIslLoad() {
		return maxIslLoad !=null ? maxIslLoad: 200f;
	}
	
	public void setMaxIslLoad(Float maxIslLoad) {
		this.maxIslLoad = maxIslLoad;
	}
	
	@Column(name = "NbLicense")
	public Long getNbLicense() {
		return nbLicense != null ? nbLicense :0l;
	}
	
	public void setNbLicense(Long nbLicense) {
		this.nbLicense = nbLicense;
	}
	
	@Column(name = "MaxNbChangesPerSubrack")
	public Long getMaxNbChangesPerSubRack() {
		return maxNbChangesPerSubRack != null ? maxNbChangesPerSubRack: 0l;
	}
	
	public void setMaxNbChangesPerSubRack(Long maxNbChangesPerSubRack) {
		this.maxNbChangesPerSubRack = maxNbChangesPerSubRack;
	}
	
	@Column(name = "MaxIubTrput")
	public Float getMaxIubTrput() {
		return maxIubTrput;
	}
	
	public void setMaxIubTrput(Float maxIubTrput) {
		this.maxIubTrput = maxIubTrput;
	}
	
	@Column(name = "NodeB2RncOptStrategy")
	public NodeB2RncOptStrategy getNodeB2RncOptStrategy() {
		return nodeB2RncOptStrategy != null ? nodeB2RncOptStrategy : NodeB2RncOptStrategy.MinimizeSoftHandover;
	}
	
	public void setNodeB2RncOptStrategy(NodeB2RncOptStrategy nodeB2RncOptStrategy) {
		this.nodeB2RncOptStrategy = nodeB2RncOptStrategy;
	}
	
	@Column(name = "AverageKbpsPerSubscriber")
	public Float getAverageKbpsPerSubscriber() {
		return averageKbpsPerSubscriber != null ? averageKbpsPerSubscriber : 100f;
	}
	
	public void setAverageKbpsPerSubscriber(Float averageKbpsPerSubscriber) {
		this.averageKbpsPerSubscriber = averageKbpsPerSubscriber;
	}
	
	@Column(name = "IubTruputBeforeRncOpt")
	public Float getIubTruputBeforeRncOpt() {
		return iubTruputBeforeRncOpt;
	}
	
	public void setIubTruputBeforeRncOpt(Float iubTruputBeforeRncOpt) {
		this.iubTruputBeforeRncOpt = iubTruputBeforeRncOpt;
	}
	
	@Column(name = "OverloadThreshold4IubTruput")
	public Float getOverloadThreshold4IubTruput() {
		return overloadThreshold4IubTruput !=null ? overloadThreshold4IubTruput :80f;
	}
	
	public void setOverloadThreshold4IubTruput(Float overloadThreshold4IubTruput) {
		this.overloadThreshold4IubTruput = overloadThreshold4IubTruput;
	}
	
	@Column(name = "OverloadThreshold4IslLoad")
	public Float getOverloadThreshold4IslLoad() {
		return overloadThreshold4IslLoad != null ? overloadThreshold4IslLoad: 80f;
	}
	
	public void setOverloadThreshold4IslLoad(Float overloadThreshold4IslLoad) {
		this.overloadThreshold4IslLoad = overloadThreshold4IslLoad;
	}
	
	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}
	
	@Transient
	public TrafficNode getTrafficNode() {
		return TrafficNode.RNC;
	}
	
	@Transient
	@Override
	public PointElementType getFollowedElmentType()
	{
		return PointElementType.RNC;
	}
	
	@Column(name = "MaxNbNodeb")
	public Long getMaxNbNodeb() {
		return maxNbNodeb;
	}

	public void setMaxNbNodeb(Long maxNbNodeb) {
		this.maxNbNodeb = maxNbNodeb;
	}
	
	@Column(name = "MaxNbSimUser")
	public Float getMaxNbSimUser() {
		return maxNbSimUser;
	}

	public void setMaxNbSimUser(Float maxNbSimUser) {
		this.maxNbSimUser = maxNbSimUser;
	}
	
	@Column(name = "MaxCsDLTrput")
	public Float getMaxCsDLTrput() {
		return maxCsDLTrput != null ? maxCsDLTrput : null;
	}
	
 	public void setMaxCsDLTrput(Float maxCsDLTrput) {
		this.maxCsDLTrput = maxCsDLTrput;
	}
	
	@Column(name = "MaxPsDLTrput")
	public Float getMaxPsDLTrput() {
		return maxPsDLTrput != null ? maxPsDLTrput : null;
	}

 	public void setMaxPsDLTrput(Float maxPsDLTrput) {
		this.maxPsDLTrput = maxPsDLTrput;
	}
	
	@Column(name = "MaxDLTrput")
	public Float getMaxDLTrput() {
		return maxDLTrput != null ? maxDLTrput : null;
	}

 	public void setMaxDLTrput(Float maxDLTrput) {
		this.maxDLTrput = maxDLTrput;
	}
	
	@Column(name = "MaxCsULTrput")
	public Float getMaxCsULTrput() {
		return maxCsULTrput != null ? maxCsULTrput : null;
	}

 	public void setMaxCsULTrput(Float maxCsULTrput) {
		this.maxCsULTrput = maxCsULTrput;
	}
	
	@Column(name = "MaxPsULTrput")
	public Float getMaxPsULTrput() {
		return maxPsULTrput != null ? maxPsULTrput : null;
	}

 	public void setMaxPsULTrput(Float maxPsULTrput) {
		this.maxPsULTrput = maxPsULTrput;
	}
	
	@Column(name = "MaxULTrput")
	public Float getMaxULTrput() {
		return maxULTrput != null ? maxULTrput : null;
	}

 	public void setMaxULTrput(Float maxULTrput) {
		this.maxULTrput = maxULTrput;
	}
	
	@Column(name = "AvailableChanElementsDownlink")
	public Integer getAvailableChannelElementsDownlink() {
		return availableChannelElementsDownlink;
	}

	public void setAvailableChannelElementsDownlink(
			Integer availableChannelElementsDownlink) {
		this.availableChannelElementsDownlink = availableChannelElementsDownlink;
	}
	
	@Column(name = "AvailableChanElementsUplink")
	public Integer getAvailableChannelElementsUplink() {
		return availableChannelElementsUplink;
	}
	
	public void setAvailableChannelElementsUplink(
			Integer availableChannelElementsUplink) {
		this.availableChannelElementsUplink = availableChannelElementsUplink;
	}
	
	@Column(name = "MaxIubPerLicense")
	public Float getMaxIubPerLicense() {
		return maxIubPerLicense;
	}

 	public void setMaxIubPerLicense(Float maxIubPerLicense) {
		this.maxIubPerLicense = maxIubPerLicense;
	}
	
	@Column(name = "MaxIubTrputPerES")
	public Float getMaxIubTrputPerES() {
		return maxIubTrputPerES != null ? maxIubTrputPerES : null;
	}

 	public void setMaxIubTrputPerES(Float maxIubTrputPerES) {
		this.maxIubTrputPerES = maxIubTrputPerES;
	}
	
	@Column(name = "MaxIubTrputPerMS")
	public Float getMaxIubTrputPerMS() {
		return maxIubTrputPerMS != null ? maxIubTrputPerMS : null;
	}

 	public void setMaxIubTrputPerMS(Float maxIubTrputPerMS) {
		this.maxIubTrputPerMS = maxIubTrputPerMS;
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
	public Rnc getNptView() {		
		return this;
	}
	
	//************* Functions from Bean
	@Override
	public Rnc copy() {

		Rnc newInstance = new Rnc();
		copyNodeProperties(newInstance);
		newInstance.setId(getId());
		newInstance.setVersionId(getVersionId());
		newInstance.setSite(getSite());
		newInstance.setParentTelecomComponent(getParentTelecomComponent());
		newInstance.setType(getType());
		newInstance.setSelectedOnGis(false);
		newInstance.setOnSiteNumber(getOnSiteNumber());
	 
	//	copyLogicalConnectedNode(newInstance);		
		//copyConfigurationToNewNode(newInstance);	
		
		newInstance.setIuCsReqTrputKbpsBsAlloc(getIuCsReqTrputKbpsBsAlloc());
		newInstance.setIuReqTrputKbpsBsAlloc(getIuReqTrputKbpsBsAlloc());
		newInstance.setIuPsReqTrputKbpsBsAlloc(getIuPsReqTrputKbpsBsAlloc());
		newInstance.setExtraIuBandwithForIurTraffic(getExtraIuBandwithForIurTraffic());
		newInstance.setAverageKbpsPerSubscriber(getAverageKbpsPerSubscriber());
		newInstance.setSupportsHsdpa(getSupportsHsdpa());
		newInstance.setIuCsReqTrputKbps(getIuCsReqTrputKbps());
		newInstance.setIuReqTrputKbps(getIuReqTrputKbps());
		newInstance.setIuPsReqTrputKbps(getIuPsReqTrputKbps());
		newInstance.setAbisOptimsationLevel(getAbisOptimsationLevel());
		newInstance.setIuCsOverheadFactor(getIuCsOverheadFactor());
		newInstance.setIuOverheadFactor(getIuOverheadFactor());
		newInstance.setIuPsOverheadFactor(getIuPsOverheadFactor());
		newInstance.setMaxNbChanges4LAOpt(getMaxNbChanges4LAOpt());
		newInstance.setLeasedLineAvailability(getLeasedLineAvailability());
		newInstance.setLoadFactor4OverloadedAlarms(getLoadFactor4OverloadedAlarms());
		newInstance.setMaxNbNodeBInDropInsertChain(getMaxNbNodeBInDropInsertChain());
		newInstance.setMaxNbCells(getMaxNbCells());
		newInstance.setMaxNbCsSubscribers(getMaxNbCsSubscribers());
		newInstance.setMaxNbErlangs(getMaxNbErlangs());
		newInstance.setMaxNbPsSubscribers(getMaxNbPsSubscribers());
		newInstance.setMaxAvailablePort4eachNodeBSite(getMaxAvailablePort4eachNodeBSite());
		newInstance.setMaxDsNodeB4eachNodeBSite(getMaxDsNodeB4eachNodeBSite());
		newInstance.setMaxDsLevelXLinks(getMaxDsLevelXLinks());
		newInstance.setMaxLevelXHops2NodeB(getMaxLevelXHops2NodeB());
		newInstance.setMaxLevelXLinks4eachNodeBSite(getMaxLevelXLinks4eachNodeBSite());
		newInstance.setMaxMajorChangeFromExistingTopo(getMaxMajorChangeFromExistingTopo());
		newInstance.setMaxTrputKbps(getMaxTrputKbps());
		newInstance.setMicrowaveAvailability(getMicrowaveAvailability());
		newInstance.setMinReqAvailabilityOfNodeB(getMinReqAvailabilityOfNodeB());
		newInstance.setOptParamPopulationSize(getOptParamPopulationSize());
		newInstance.setPermission2ChangeLoops(getPermission2ChangeLoops());
		newInstance.setMaxNbChanges4RAOpt(getMaxNbChanges4RAOpt());
		newInstance.setMaxNbChanges4RncSAOpt(getMaxNbChanges4RncSAOpt());
		newInstance.setTrafficScaleFactor4Cells(getTrafficScaleFactor4Cells());
		newInstance.setNbSimCsUsers100(getNbSimCsUsers100());
		newInstance.setNbSimCsUsers95(getNbSimCsUsers95());
		newInstance.setNbSimCsUsers98(getNbSimCsUsers98());
		newInstance.setNbSimUmtsPsUsers100(getNbSimUmtsPsUsers100());
		newInstance.setNbSimUmtsPsUsers95(getNbSimUmtsPsUsers95());
		newInstance.setNbSimUmtsPsUsers98(getNbSimUmtsPsUsers98());
		newInstance.setNbSimUsers100(getNbSimUsers100());
		newInstance.setNbSimUsers95(getNbSimUsers95());
		newInstance.setNbSimUsers98(getNbSimUsers98());
		newInstance.setNbUsedCE100(getNbUsedCE100());
		newInstance.setNbUsedCE95(getNbUsedCE95());
		newInstance.setNbUsedCE98(getNbUsedCE98());
		newInstance.setCsDlTrputKbps100(getCsDlTrputKbps100());
		newInstance.setCsDlTrputKbps95(getCsDlTrputKbps95());
		newInstance.setCsDlTrputKbps98(getCsDlTrputKbps98());
		newInstance.setDlTrputKbps100(getDlTrputKbps100());
		newInstance.setDlTrputKbps95(getDlTrputKbps95());
		newInstance.setDlTrputKbps98(getDlTrputKbps98());
		newInstance.setPsDlTrputKbps100(getPsDlTrputKbps100());
		newInstance.setPsDlTrputKbps95(getPsDlTrputKbps95());
		newInstance.setPsDlTrputKbps98(getPsDlTrputKbps98());
		newInstance.setNbSimHsdpaUsers100(getNbSimHsdpaUsers100());
		newInstance.setNbSimHsdpaUsers95(getNbSimHsdpaUsers95());
		newInstance.setNbSimHsdpaUsers98(getNbSimHsdpaUsers98());
		newInstance.setAccessNetCsldtdCostAfterOpt(getAccessNetCsldtdCostAfterOpt());
		newInstance.setAccessNetCsldtdCostBeforeOpt(getAccessNetCsldtdCostBeforeOpt());
		newInstance.setRncSaOptChangeSummary(getRncSaOptChangeSummary());
		newInstance.setLocked(getLocked());
		newInstance.setMaxPagingCapacity(getMaxPagingCapacity());
		newInstance.setEthVCMapping(getEthVCMapping());
		newInstance.setLockedForSAoptimization(getLockedForSAoptimization());
		newInstance.setMaxNbChanges(getMaxNbChanges());
		newInstance.setMaxIslLoad(getMaxIslLoad());
		newInstance.setMaxIubTrput(getMaxIubTrput());
		newInstance.setNbLicense(getNbLicense());
		newInstance.setMaxNbChangesPerSubRack(getMaxNbChangesPerSubRack());
		newInstance.setMaxNbNodeb(getMaxNbNodeb());
		newInstance.setMaxNbSimUser(getMaxNbSimUser());
		newInstance.setMaxCsDLTrput(getMaxCsDLTrput());
		newInstance.setMaxPsDLTrput(getMaxPsDLTrput());
		newInstance.setMaxDLTrput(getMaxDLTrput());
		newInstance.setMaxCsULTrput(getMaxCsULTrput());
		newInstance.setMaxPsULTrput(getMaxPsULTrput());
		newInstance.setMaxULTrput(getMaxULTrput());
		newInstance.setAvailableChannelElementsDownlink(getAvailableChannelElementsDownlink());
		newInstance.setAvailableChannelElementsUplink(getAvailableChannelElementsUplink());
		newInstance.setMaxIubPerLicense(getMaxIubPerLicense());
		newInstance.setMaxIubTrputPerES(getMaxIubTrputPerES());
		newInstance.setMaxIubTrputPerMS(getMaxIubTrputPerMS());
		newInstance.setNodeB2RncOptStrategy(getNodeB2RncOptStrategy());
		newInstance.setIubTruputBeforeRncOpt(getIubTruputBeforeRncOpt());
		newInstance.setOverloadThreshold4IubTruput(getOverloadThreshold4IubTruput());
		newInstance.setOverloadThreshold4IslLoad(getOverloadThreshold4IslLoad());

		return newInstance;
	}
	
   	public void setRncType(String rncType) {
		setType(rncType);
	}
	
	@Transient
	@XmlTransient
	public String getRncType() {
		return this.getType();
	}

 	 
 
 
	
	@Transient
	public float getIuCsReqTruput(Version version) {
		float res = 0f;
		if(version.getDimQoSTarget4Rncs().equals("100%") && getCsDlTrputKbps100() != null)
		{
			res = (getCsDlTrputKbps100() * getIuCsOverheadFactor()) * (getExtraIuBandwithForIurTraffic() / 100 + 1);
		}
		else if(version.getDimQoSTarget4Rncs().equals("98%") && getCsDlTrputKbps98() != null)
		{
			res = (getCsDlTrputKbps98() * getIuCsOverheadFactor()) * (getExtraIuBandwithForIurTraffic() / 100 + 1);
		}
		else if(version.getDimQoSTarget4Rncs().equals("100%") && getCsDlTrputKbps95() != null)
		{
			res = (getCsDlTrputKbps95() * getIuCsOverheadFactor()) * (getExtraIuBandwithForIurTraffic() / 100 + 1);
		}
		return res;
	}
	
	@Transient
	public float getIuPsReqTruput(Version version) {
		float res = 0f;
		if(version.getDimQoSTarget4Rncs().equals("100%") && getPsDlTrputKbps100() != null)
		{
			res = (getPsDlTrputKbps100() * getIuCsOverheadFactor()) * (getExtraIuBandwithForIurTraffic() / 100 + 1);
		}
		else if(version.getDimQoSTarget4Rncs().equals("98%") && getPsDlTrputKbps98() != null)
		{
			res = (getPsDlTrputKbps98() * getIuCsOverheadFactor()) * (getExtraIuBandwithForIurTraffic() / 100 + 1);
		}
		else if(version.getDimQoSTarget4Rncs().equals("100%") && getPsDlTrputKbps95() != null)
		{
			res = (getPsDlTrputKbps95() * getIuCsOverheadFactor()) * (getExtraIuBandwithForIurTraffic() / 100 + 1);
		}
		return res;
	}
	
	@Transient
	public float getIuReqTruput(Version version) {
		float res = 0f;
		if(version.getDimQoSTarget4Rncs().equals("100%") && getDlTrputKbps100() != null)
		{
			res = (getDlTrputKbps100() * getIuCsOverheadFactor()) * (getExtraIuBandwithForIurTraffic() / 100 + 1);
		}
		else if(version.getDimQoSTarget4Rncs().equals("98%") && getDlTrputKbps98() != null)
		{
			res = (getDlTrputKbps98() * getIuCsOverheadFactor()) * (getExtraIuBandwithForIurTraffic() / 100 + 1);
		}
		else if(version.getDimQoSTarget4Rncs().equals("100%") && getDlTrputKbps95() != null)
		{
			res = (getDlTrputKbps95() * getIuCsOverheadFactor()) * (getExtraIuBandwithForIurTraffic() / 100 + 1);
		}
		return res;
	}
	
	@Transient
	public float getIuCsReqTruputAllocated(Version version) {
		float res = 0f;
		if(getIuCsReqTrputKbpsBsAlloc() != null)
			res = getIuCsReqTrputKbpsBsAlloc() * version.getAllocPoolScaleFactorIuCs();
		return res;
	}
	
	@Transient
	public float getIuPsReqTruputAllocated(Version version) {
		float res = 0f;
		if(getIuPsReqTrputKbpsBsAlloc() != null)
			res = getIuPsReqTrputKbpsBsAlloc() * version.getAllocPoolScaleFactorIuPs();
		return res;
	}
	
	@Transient
	public float getIuReqTruputAllocated(Version version) {
		float res = 0f;
		if(getIuReqTrputKbpsBsAlloc() != null)
			res = getIuReqTrputKbpsBsAlloc() * version.getAllocPoolScaleFactorIu();
		return res;
	}
	
	
	 
	
	@Transient
	public float getAverageNbErlangsPerSubscriber() {
		
		if(getAvgNbErlangPerSub() != null)
			return getAvgNbErlangPerSub();
		
		return 0.025F;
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
	
	 public void setMaxNbofNodebs(Long maxNbNodeb) {
		setMaxNbNodeb(maxNbNodeb);
	}
	
	 public void setMaxnbofcells(Long maxNbCells) {
		setMaxNbCells(maxNbCells);
	}
	
	 public void setMaxnbearlangs(Float maxNbErlangs) {
		setMaxNbErlangs(maxNbErlangs);
	}
	
	 
 	public void setMaxnbusers(Float maxNbSimUser) {
		setMaxNbSimUser(maxNbSimUser);
	}
	
	
	
	
	 	public void setAvailablechannelelementsDownlink(Integer availableChannelElementsDownlink) {
		setAvailableChannelElementsDownlink(availableChannelElementsDownlink);
	}
	
	 	public void setAvailablechannelelementsUplink(Integer availableChannelElementsUplink) {
		setAvailableChannelElementsUplink(availableChannelElementsUplink);
	}
	 	public void setMaxiublicense(Float maxIubPerLicense) {
		setMaxIubPerLicense(maxIubPerLicense);
	}

 	@Transient
	public String getOamIp() {
		return "";
	}
	
	 
 public void setProvisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}
	
	
 	@Transient
	public String getJvco() {
		return "JVCO";
	}
	
 
	
	 @Transient
	public PossibleNodeType getMscs() {
		return PossibleNodeType.MSC;
	}

	 @Transient
	public PossibleNodeType getSgsns() {
		return PossibleNodeType.SGSN;
	}
	 	
}
