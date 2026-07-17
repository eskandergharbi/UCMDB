package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;
import com.nettom.ace.ucmdb.domain.model.network.threeg.SpusForRnc;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;

@Entity
@Table(name = "RNC_VW")

public class InvRnc extends InvNode {

	private static final long serialVersionUID = -208386020104094681L;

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

	private Float leasedLineAvailability;
	private Float loadFactor4OverloadedAlarms;
	private Long maxNbNodeBInDropInsertChain;
	private Double maxNbCells;
	private Long maxNbCsSubscribers;
	private Double maxNbErlangs;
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
	private String ipAddress;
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

	private Boolean isLocked;

	private Float maxPagingCapacity;

	private Boolean isLockedForSAoptimization;

	private Long maxNbChanges4LAOpt;
	private Float maxIslLoad;
	private Float maxIubTrput;
	private Long nbLicense;
	private Long maxNbChangesPerSubRack;

	private Double maxNbNodeb;
	private Double maxNbSimUser;
	private Double maxCsDLTrput;
	private Double maxPsDLTrput;
	private Double maxDLTrput;
	private Double maxCsULTrput;
	private Double maxPsULTrput;
	private Double maxULTrput;
	private Double maxIubPerLicense;
	private Double maxIubTrputPerES;
	private Double maxIubTrputPerMS;

	private Long nodeB2RncOptStrategy;
	private Float iubTruputBeforeRncOpt;
	private Float overloadThreshold4IubTruput;
	private Float overloadThreshold4IslLoad;
	private String elementNodeId;
	private Double availableChanelEmentsDownLink;
	private Double availableChanelEmentSupLink;
	private String dType;
	private String roleContainer;
	private String mscId;
	private String sgsnId;
	private Float avgNberLangPerSub;
	private VCMapping ethVCMapping;
	private String mscObjectId;
	private String sgsnObjectId;
	
	private Set<InvNode> servingMssMsc =new HashSet<InvNode>();
	private Set<InvNode> servingSgsn =new HashSet<InvNode>();
	private Set<InvNode> servingMgw =new HashSet<InvNode>();
	private Set<InvNode> servingRnc =new HashSet<InvNode>();
	
	private Set<SpusForRnc> spusForRncList = new HashSet<SpusForRnc>();

	@Id
	@Column(name = "RNCID")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "Object ID", order = 0)
	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}

	@PropertyUI(displayName = "RNC Name", order = 1)
	@Column(name = "NAME", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}

	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@Override
	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
		return siteId;
	}

	@Override
	@PropertyUI(displayName = "Site ID", order = 2)
	@Column(name = "SITE_OBJECTID", length = 100)
	public String getSiteObjectId() {
		return siteObjectId;
	}

	@Override
	@PropertyUI(displayName = "RNC Type", order = 3)
	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
		return super.getTypeName();
	}

	@Override
	@PropertyUI(displayName = "Operator", order = 4)
	@Column(name = "OPERATOR_NAME", length = 100)
	public String getOperatorName() {
		return super.getOperatorName();
	}

	@PropertyUI(displayName = "Parent MSCs", order = 5)
	@Column(name = "MSC_OBJECT_ID")
	public String getMscObjectId() {
		return mscObjectId;
	}

	public void setMscObjectId(String mscObjectId) {
		this.mscObjectId = mscObjectId;
	}

	@PropertyUI(displayName = "Parent SGSNs", order = 6)
	@Column(name = "SGSN_OBJECT_ID")
	public String getSgsnObjectId() {
		return sgsnObjectId;
	}

	@PropertyUI(displayName = "Eth VC Mapping", order = 7)
	@Column(name = "ETH_VC_MAPPING")
	public VCMapping getEthVCMapping() {
		return ethVCMapping;
	}

	@Override
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {

		return super.getInsertdate();
	}

	@Override
	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}

	@Override
	@PropertyUI(displayName = "Status", order = 10)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		return super.getNetStatusName();
	}

	@PropertyUI(displayName = "Site Name", order = 11)
	@Column(name = "SITE_NAME", length = 100)
	public String getSiteName() {
		return super.getSiteName();
	}

	@Override
	public LocalDateTime getProvisionedDate() {
		return super.getProvisionedDate();
	}

	@Column(name = "LATITUDE", length = 100)
	public Double getSiteLat() {
		return super.getSiteLat();
	}

	@Column(name = "LONGITUDE", length = 100)
	public Double getSiteLong() {
		return super.getSiteLong();
	}

	@Override
	@Column(name = "INSERTEDBY")
	public String getInsertBy() {
		return super.getInsertBy();
	}

	@Override
	@Column(name = "CHANGEDBY")
	public String getChangedby() {
		return super.getChangedby();
	}

	public void setSgsnObjectId(String sgsnObjectId) {
		this.sgsnObjectId = sgsnObjectId;
	}

	public void setEthVCMapping(VCMapping ethVCMapping) {
		this.ethVCMapping = ethVCMapping;
	}

	public Float getIuCsReqTrputKbpsBsAlloc() {
		return iuCsReqTrputKbpsBsAlloc;
	}

	public void setIuCsReqTrputKbpsBsAlloc(Float iuCsReqTrputKbpsBsAlloc) {
		this.iuCsReqTrputKbpsBsAlloc = iuCsReqTrputKbpsBsAlloc;
	}

	public Float getIuReqTrputKbpsBsAlloc() {
		return iuReqTrputKbpsBsAlloc;
	}

	public void setIuReqTrputKbpsBsAlloc(Float iuReqTrputKbpsBsAlloc) {
		this.iuReqTrputKbpsBsAlloc = iuReqTrputKbpsBsAlloc;
	}

	public Float getIuPsReqTrputKbpsBsAlloc() {
		return iuPsReqTrputKbpsBsAlloc;
	}

	public void setIuPsReqTrputKbpsBsAlloc(Float iuPsReqTrputKbpsBsAlloc) {
		this.iuPsReqTrputKbpsBsAlloc = iuPsReqTrputKbpsBsAlloc;
	}

	public Float getExtraIuBandwithForIurTraffic() {
		return extraIuBandwithForIurTraffic;
	}

	public void setExtraIuBandwithForIurTraffic(Float extraIuBandwithForIurTraffic) {
		this.extraIuBandwithForIurTraffic = extraIuBandwithForIurTraffic;
	}

	public Float getAverageKbpsPerSubscriber() {
		return averageKbpsPerSubscriber;
	}

	public void setAverageKbpsPerSubscriber(Float averageKbpsPerSubscriber) {
		this.averageKbpsPerSubscriber = averageKbpsPerSubscriber;
	}

	public Boolean getSupportsHsdpa() {
		return supportsHsdpa;
	}

	public void setSupportsHsdpa(Boolean supportsHsdpa) {
		this.supportsHsdpa = supportsHsdpa;
	}

	public Float getIuCsReqTrputKbps() {
		return iuCsReqTrputKbps;
	}

	public void setIuCsReqTrputKbps(Float iuCsReqTrputKbps) {
		this.iuCsReqTrputKbps = iuCsReqTrputKbps;
	}

	public Float getIuReqTrputKbps() {
		return iuReqTrputKbps;
	}

	public void setIuReqTrputKbps(Float iuReqTrputKbps) {
		this.iuReqTrputKbps = iuReqTrputKbps;
	}

	public Float getIuPsReqTrputKbps() {
		return iuPsReqTrputKbps;
	}

	public void setIuPsReqTrputKbps(Float iuPsReqTrputKbps) {
		this.iuPsReqTrputKbps = iuPsReqTrputKbps;
	}

	public Long getAbisOptimsationLevel() {
		return abisOptimsationLevel;
	}

	public void setAbisOptimsationLevel(Long abisOptimsationLevel) {
		this.abisOptimsationLevel = abisOptimsationLevel;
	}

	public Float getIuCsOverheadFactor() {
		return iuCsOverheadFactor;
	}

	public void setIuCsOverheadFactor(Float iuCsOverheadFactor) {
		this.iuCsOverheadFactor = iuCsOverheadFactor;
	}

	public Float getIuOverheadFactor() {
		return iuOverheadFactor;
	}

	public void setIuOverheadFactor(Float iuOverheadFactor) {
		this.iuOverheadFactor = iuOverheadFactor;
	}

	public Float getIuPsOverheadFactor() {
		return iuPsOverheadFactor;
	}

	public void setIuPsOverheadFactor(Float iuPsOverheadFactor) {
		this.iuPsOverheadFactor = iuPsOverheadFactor;
	}

	public Float getLeasedLineAvailability() {
		return leasedLineAvailability;
	}

	public void setLeasedLineAvailability(Float leasedLineAvailability) {
		this.leasedLineAvailability = leasedLineAvailability;
	}

	public Float getLoadFactor4OverloadedAlarms() {
		return loadFactor4OverloadedAlarms;
	}

	public void setLoadFactor4OverloadedAlarms(Float loadFactor4OverloadedAlarms) {
		this.loadFactor4OverloadedAlarms = loadFactor4OverloadedAlarms;
	}

	public Long getMaxNbNodeBInDropInsertChain() {
		return maxNbNodeBInDropInsertChain;
	}

	public void setMaxNbNodeBInDropInsertChain(Long maxNbNodeBInDropInsertChain) {
		this.maxNbNodeBInDropInsertChain = maxNbNodeBInDropInsertChain;
	}

	@Column(name = "MaxNbCells")
	public Double getMaxNbCells() {
		return maxNbCells;
	}

	public void setMaxNbCells(Double maxNbCells) {
		this.maxNbCells = maxNbCells;
	}

	public Long getMaxNbCsSubscribers() {
		return maxNbCsSubscribers;
	}

	public void setMaxNbCsSubscribers(Long maxNbCsSubscribers) {
		this.maxNbCsSubscribers = maxNbCsSubscribers;
	}

	@Column(name = "MaxNbErlangs")
	public Double getMaxNbErlangs() {
		return maxNbErlangs;
	}

	public void setMaxNbErlangs(Double maxNbErlangs) {
		this.maxNbErlangs = maxNbErlangs;
	}

	public Long getMaxNbPsSubscribers() {
		return maxNbPsSubscribers;
	}

	public void setMaxNbPsSubscribers(Long maxNbPsSubscribers) {
		this.maxNbPsSubscribers = maxNbPsSubscribers;
	}

	public Long getMaxAvailablePort4eachNodeBSite() {
		return maxAvailablePort4eachNodeBSite;
	}

	public void setMaxAvailablePort4eachNodeBSite(Long maxAvailablePort4eachNodeBSite) {
		this.maxAvailablePort4eachNodeBSite = maxAvailablePort4eachNodeBSite;
	}

	public Long getMaxDsNodeB4eachNodeBSite() {
		return maxDsNodeB4eachNodeBSite;
	}

	public void setMaxDsNodeB4eachNodeBSite(Long maxDsNodeB4eachNodeBSite) {
		this.maxDsNodeB4eachNodeBSite = maxDsNodeB4eachNodeBSite;
	}

	public Long getMaxDsLevelXLinks() {
		return maxDsLevelXLinks;
	}

	public void setMaxDsLevelXLinks(Long maxDsLevelXLinks) {
		this.maxDsLevelXLinks = maxDsLevelXLinks;
	}

	public Long getMaxLevelXHops2NodeB() {
		return maxLevelXHops2NodeB;
	}

	public void setMaxLevelXHops2NodeB(Long maxLevelXHops2NodeB) {
		this.maxLevelXHops2NodeB = maxLevelXHops2NodeB;
	}

	public Long getMaxLevelXLinks4eachNodeBSite() {
		return maxLevelXLinks4eachNodeBSite;
	}

	public void setMaxLevelXLinks4eachNodeBSite(Long maxLevelXLinks4eachNodeBSite) {
		this.maxLevelXLinks4eachNodeBSite = maxLevelXLinks4eachNodeBSite;
	}

	public Long getMaxMajorChangeFromExistingTopo() {
		return maxMajorChangeFromExistingTopo;
	}

	public void setMaxMajorChangeFromExistingTopo(Long maxMajorChangeFromExistingTopo) {
		this.maxMajorChangeFromExistingTopo = maxMajorChangeFromExistingTopo;
	}

	public Float getMaxTrputKbps() {
		return maxTrputKbps;
	}

	public void setMaxTrputKbps(Float maxTrputKbps) {
		this.maxTrputKbps = maxTrputKbps;
	}

	public Float getMicrowaveAvailability() {
		return microwaveAvailability;
	}

	public void setMicrowaveAvailability(Float microwaveAvailability) {
		this.microwaveAvailability = microwaveAvailability;
	}

	public Float getMinReqAvailabilityOfNodeB() {
		return minReqAvailabilityOfNodeB;
	}

	public void setMinReqAvailabilityOfNodeB(Float minReqAvailabilityOfNodeB) {
		this.minReqAvailabilityOfNodeB = minReqAvailabilityOfNodeB;
	}

	public Long getOptParamPopulationSize() {
		return optParamPopulationSize;
	}

	public void setOptParamPopulationSize(Long optParamPopulationSize) {
		this.optParamPopulationSize = optParamPopulationSize;
	}

	public Boolean getPermission2ChangeLoops() {
		return permission2ChangeLoops;
	}

	public void setPermission2ChangeLoops(Boolean permission2ChangeLoops) {
		this.permission2ChangeLoops = permission2ChangeLoops;
	}

	public Long getMaxNbChanges4RAOpt() {
		return maxNbChanges4RAOpt;
	}

	public void setMaxNbChanges4RAOpt(Long maxNbChanges4RAOpt) {
		this.maxNbChanges4RAOpt = maxNbChanges4RAOpt;
	}

	public Long getMaxNbChanges4RncSAOpt() {
		return maxNbChanges4RncSAOpt;
	}

	public void setMaxNbChanges4RncSAOpt(Long maxNbChanges4RncSAOpt) {
		this.maxNbChanges4RncSAOpt = maxNbChanges4RncSAOpt;
	}

	public Float getTrafficScaleFactor4Cells() {
		return trafficScaleFactor4Cells;
	}

	public void setTrafficScaleFactor4Cells(Float trafficScaleFactor4Cells) {
		this.trafficScaleFactor4Cells = trafficScaleFactor4Cells;
	}

	@Column(name = "IP_ADDRESS")
	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public Long getNbSimCsUsers100() {
		return nbSimCsUsers100;
	}

	public void setNbSimCsUsers100(Long nbSimCsUsers100) {
		this.nbSimCsUsers100 = nbSimCsUsers100;
	}

	public Long getNbSimCsUsers95() {
		return nbSimCsUsers95;
	}

	public void setNbSimCsUsers95(Long nbSimCsUsers95) {
		this.nbSimCsUsers95 = nbSimCsUsers95;
	}

	public Long getNbSimCsUsers98() {
		return nbSimCsUsers98;
	}

	public void setNbSimCsUsers98(Long nbSimCsUsers98) {
		this.nbSimCsUsers98 = nbSimCsUsers98;
	}

	public Long getNbSimUmtsPsUsers100() {
		return nbSimUmtsPsUsers100;
	}

	public void setNbSimUmtsPsUsers100(Long nbSimUmtsPsUsers100) {
		this.nbSimUmtsPsUsers100 = nbSimUmtsPsUsers100;
	}

	public Long getNbSimUmtsPsUsers95() {
		return nbSimUmtsPsUsers95;
	}

	public void setNbSimUmtsPsUsers95(Long nbSimUmtsPsUsers95) {
		this.nbSimUmtsPsUsers95 = nbSimUmtsPsUsers95;
	}

	public Long getNbSimUmtsPsUsers98() {
		return nbSimUmtsPsUsers98;
	}

	public void setNbSimUmtsPsUsers98(Long nbSimUmtsPsUsers98) {
		this.nbSimUmtsPsUsers98 = nbSimUmtsPsUsers98;
	}

	public Long getNbSimUsers100() {
		return nbSimUsers100;
	}

	public void setNbSimUsers100(Long nbSimUsers100) {
		this.nbSimUsers100 = nbSimUsers100;
	}

	public Long getNbSimUsers95() {
		return nbSimUsers95;
	}

	public void setNbSimUsers95(Long nbSimUsers95) {
		this.nbSimUsers95 = nbSimUsers95;
	}

	public Long getNbSimUsers98() {
		return nbSimUsers98;
	}

	public void setNbSimUsers98(Long nbSimUsers98) {
		this.nbSimUsers98 = nbSimUsers98;
	}

	public Long getNbUsedCE100() {
		return nbUsedCE100;
	}

	public void setNbUsedCE100(Long nbUsedCE100) {
		this.nbUsedCE100 = nbUsedCE100;
	}

	public Long getNbUsedCE95() {
		return nbUsedCE95;
	}

	public void setNbUsedCE95(Long nbUsedCE95) {
		this.nbUsedCE95 = nbUsedCE95;
	}

	public Long getNbUsedCE98() {
		return nbUsedCE98;
	}

	public void setNbUsedCE98(Long nbUsedCE98) {
		this.nbUsedCE98 = nbUsedCE98;
	}

	public Float getCsDlTrputKbps100() {
		return csDlTrputKbps100;
	}

	public void setCsDlTrputKbps100(Float csDlTrputKbps100) {
		this.csDlTrputKbps100 = csDlTrputKbps100;
	}

	public Float getCsDlTrputKbps95() {
		return csDlTrputKbps95;
	}

	public void setCsDlTrputKbps95(Float csDlTrputKbps95) {
		this.csDlTrputKbps95 = csDlTrputKbps95;
	}

	public Float getCsDlTrputKbps98() {
		return csDlTrputKbps98;
	}

	public void setCsDlTrputKbps98(Float csDlTrputKbps98) {
		this.csDlTrputKbps98 = csDlTrputKbps98;
	}

	public Float getDlTrputKbps100() {
		return dlTrputKbps100;
	}

	public void setDlTrputKbps100(Float dlTrputKbps100) {
		this.dlTrputKbps100 = dlTrputKbps100;
	}

	public Float getDlTrputKbps95() {
		return dlTrputKbps95;
	}

	public void setDlTrputKbps95(Float dlTrputKbps95) {
		this.dlTrputKbps95 = dlTrputKbps95;
	}

	public Float getDlTrputKbps98() {
		return dlTrputKbps98;
	}

	public void setDlTrputKbps98(Float dlTrputKbps98) {
		this.dlTrputKbps98 = dlTrputKbps98;
	}

	public Float getPsDlTrputKbps100() {
		return psDlTrputKbps100;
	}

	public void setPsDlTrputKbps100(Float psDlTrputKbps100) {
		this.psDlTrputKbps100 = psDlTrputKbps100;
	}

	public Float getPsDlTrputKbps95() {
		return psDlTrputKbps95;
	}

	public void setPsDlTrputKbps95(Float psDlTrputKbps95) {
		this.psDlTrputKbps95 = psDlTrputKbps95;
	}

	public Float getPsDlTrputKbps98() {
		return psDlTrputKbps98;
	}

	public void setPsDlTrputKbps98(Float psDlTrputKbps98) {
		this.psDlTrputKbps98 = psDlTrputKbps98;
	}

	public Long getNbSimHsdpaUsers100() {
		return nbSimHsdpaUsers100;
	}

	public void setNbSimHsdpaUsers100(Long nbSimHsdpaUsers100) {
		this.nbSimHsdpaUsers100 = nbSimHsdpaUsers100;
	}

	public Long getNbSimHsdpaUsers95() {
		return nbSimHsdpaUsers95;
	}

	public void setNbSimHsdpaUsers95(Long nbSimHsdpaUsers95) {
		this.nbSimHsdpaUsers95 = nbSimHsdpaUsers95;
	}

	public Long getNbSimHsdpaUsers98() {
		return nbSimHsdpaUsers98;
	}

	public void setNbSimHsdpaUsers98(Long nbSimHsdpaUsers98) {
		this.nbSimHsdpaUsers98 = nbSimHsdpaUsers98;
	}

	public Float getAccessNetCsldtdCostAfterOpt() {
		return accessNetCsldtdCostAfterOpt;
	}

	public void setAccessNetCsldtdCostAfterOpt(Float accessNetCsldtdCostAfterOpt) {
		this.accessNetCsldtdCostAfterOpt = accessNetCsldtdCostAfterOpt;
	}

	public Float getAccessNetCsldtdCostBeforeOpt() {
		return accessNetCsldtdCostBeforeOpt;
	}

	public void setAccessNetCsldtdCostBeforeOpt(Float accessNetCsldtdCostBeforeOpt) {
		this.accessNetCsldtdCostBeforeOpt = accessNetCsldtdCostBeforeOpt;
	}

	public String getRncSaOptChangeSummary() {
		return rncSaOptChangeSummary;
	}

	public void setRncSaOptChangeSummary(String rncSaOptChangeSummary) {
		this.rncSaOptChangeSummary = rncSaOptChangeSummary;
	}

	public Boolean getIsLocked() {
		return isLocked;
	}

	public void setIsLocked(Boolean isLocked) {
		this.isLocked = isLocked;
	}

	public Float getMaxPagingCapacity() {
		return maxPagingCapacity;
	}

	public void setMaxPagingCapacity(Float maxPagingCapacity) {
		this.maxPagingCapacity = maxPagingCapacity;
	}

	public Boolean getIsLockedForSAoptimization() {
		return isLockedForSAoptimization;
	}

	public void setIsLockedForSAoptimization(Boolean isLockedForSAoptimization) {
		this.isLockedForSAoptimization = isLockedForSAoptimization;
	}

	public Long getMaxNbChanges4LAOpt() {
		return maxNbChanges4LAOpt;
	}

	public void setMaxNbChanges4LAOpt(Long maxNbChanges4LAOpt) {
		this.maxNbChanges4LAOpt = maxNbChanges4LAOpt;
	}

	public Float getMaxIslLoad() {
		return maxIslLoad;
	}

	public void setMaxIslLoad(Float maxIslLoad) {
		this.maxIslLoad = maxIslLoad;
	}

	public Float getMaxIubTrput() {
		return maxIubTrput;
	}

	public void setMaxIubTrput(Float maxIubTrput) {
		this.maxIubTrput = maxIubTrput;
	}

	public Long getNbLicense() {
		return nbLicense;
	}

	public void setNbLicense(Long nbLicense) {
		this.nbLicense = nbLicense;
	}

	public Long getMaxNbChangesPerSubRack() {
		return maxNbChangesPerSubRack;
	}

	public void setMaxNbChangesPerSubRack(Long maxNbChangesPerSubRack) {
		this.maxNbChangesPerSubRack = maxNbChangesPerSubRack;
	}

	@Column(name = "MaxNbNodeb")
	public Double getMaxNbNodeb() {
		return maxNbNodeb;
	}

	public void setMaxNbNodeb(Double maxNbNodeb) {
		this.maxNbNodeb = maxNbNodeb;
	}

	@Column(name = "MaxNbSimUser")
	public Double getMaxNbSimUser() {
		return maxNbSimUser;
	}

	public void setMaxNbSimUser(Double maxNbSimUser) {
		this.maxNbSimUser = maxNbSimUser;
	}

	@Column(name = "MaxCsDLTrput")
	public Double getMaxCsDLTrput() {
		return maxCsDLTrput;
	}

	public void setMaxCsDLTrput(Double maxCsDLTrput) {
		this.maxCsDLTrput = maxCsDLTrput;
	}

	@Column(name = "MaxPsDLTrput")
	public Double getMaxPsDLTrput() {
		return maxPsDLTrput;
	}

	public void setMaxPsDLTrput(Double maxPsDLTrput) {
		this.maxPsDLTrput = maxPsDLTrput;
	}

	@Column(name = "MaxDLTrput")
	public Double getMaxDLTrput() {
		return maxDLTrput;
	}

	public void setMaxDLTrput(Double maxDLTrput) {
		this.maxDLTrput = maxDLTrput;
	}

	@Column(name = "MaxCsULTrput")
	public Double getMaxCsULTrput() {
		return maxCsULTrput;
	}

	public void setMaxCsULTrput(Double maxCsULTrput) {
		this.maxCsULTrput = maxCsULTrput;
	}

	@Column(name = "MaxPsULTrput")
	public Double getMaxPsULTrput() {
		return maxPsULTrput;
	}

	public void setMaxPsULTrput(Double maxPsULTrput) {
		this.maxPsULTrput = maxPsULTrput;
	}

	@Column(name = "MaxULTrput")
	public Double getMaxULTrput() {
		return maxULTrput;
	}

	public void setMaxULTrput(Double maxULTrput) {
		this.maxULTrput = maxULTrput;
	}

	@Column(name = "MaxIubPerLicense")
	public Double getMaxIubPerLicense() {
		return maxIubPerLicense;
	}

	public void setMaxIubPerLicense(Double maxIubPerLicense) {
		this.maxIubPerLicense = maxIubPerLicense;
	}

	@Column(name = "MaxIubTrputPerES")
	public Double getMaxIubTrputPerES() {
		return maxIubTrputPerES;
	}

	public void setMaxIubTrputPerES(Double maxIubTrputPerES) {
		this.maxIubTrputPerES = maxIubTrputPerES;
	}

	@Column(name = "MaxIubTrputPerMS")
	public Double getMaxIubTrputPerMS() {
		return maxIubTrputPerMS;
	}

	public void setMaxIubTrputPerMS(Double maxIubTrputPerMS) {
		this.maxIubTrputPerMS = maxIubTrputPerMS;
	}

	public Long getNodeB2RncOptStrategy() {
		return nodeB2RncOptStrategy;
	}

	public void setNodeB2RncOptStrategy(Long nodeB2RncOptStrategy) {
		this.nodeB2RncOptStrategy = nodeB2RncOptStrategy;
	}

	public Float getIubTruputBeforeRncOpt() {
		return iubTruputBeforeRncOpt;
	}

	public void setIubTruputBeforeRncOpt(Float iubTruputBeforeRncOpt) {
		this.iubTruputBeforeRncOpt = iubTruputBeforeRncOpt;
	}

	public Float getOverloadThreshold4IubTruput() {
		return overloadThreshold4IubTruput;
	}

	public void setOverloadThreshold4IubTruput(Float overloadThreshold4IubTruput) {
		this.overloadThreshold4IubTruput = overloadThreshold4IubTruput;
	}

	public Float getOverloadThreshold4IslLoad() {
		return overloadThreshold4IslLoad;
	}

	public void setOverloadThreshold4IslLoad(Float overloadThreshold4IslLoad) {
		this.overloadThreshold4IslLoad = overloadThreshold4IslLoad;
	}

	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	@Column(name = "AvailableChanElementsUplink")
	public Double getAvailableChanelEmentSupLink() {
		return availableChanelEmentSupLink;
	}

	public void setAvailableChanelEmentSupLink(Double availableChanelEmentSupLink) {
		this.availableChanelEmentSupLink = availableChanelEmentSupLink;
	}

	public String getdType() {
		return dType;
	}

	public void setdType(String dType) {
		this.dType = dType;
	}

	@Column(name = "ROLE_CONTAINER")
	public String getRoleContainer() {
		return roleContainer;
	}

	public void setRoleContainer(String roleContainer) {
		this.roleContainer = roleContainer;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	public String getMscId() {
		return mscId;
	}

	public void setMscId(String mscId) {
		this.mscId = mscId;
	}

	public String getSgsnId() {
		return sgsnId;
	}

	public void setSgsnId(String sgsnId) {
		this.sgsnId = sgsnId;
	}

	public Float getAvgNberLangPerSub() {
		return avgNberLangPerSub;
	}

	public void setAvgNberLangPerSub(Float avgNberLangPerSub) {
		this.avgNberLangPerSub = avgNberLangPerSub;
	}

	@Column(name = "AvailableChanElementsDownlink")
	public Double getAvailableChanelEmentsDownLink() {
		return availableChanelEmentsDownLink;
	}

	public void setAvailableChanelEmentsDownLink(Double availableChanelEmentsDownLink) {
		this.availableChanelEmentsDownLink = availableChanelEmentsDownLink;
	}

	@Override
	@Column(name = "RNCTYPEID", length = 100)
	public String getTypeId() {
		return typeId;
	}

	@Transient
	@Override
	public PossibleNodeType getNodeType() {
		return PossibleNodeType.RNC;
	}
	
	@Transient
	public Set<InvNode> getServingMgw() {
		return servingMgw;
	}
	public void setServingMgw(Set<InvNode> servingMgw) {
		this.servingMgw = servingMgw;
	}
 
	@Transient
	public Set<InvNode> getServingMssMsc() {
		return servingMssMsc;
	}
 
	public void setServingMssMsc(Set<InvNode> servingMssMsc) {
		this.servingMssMsc = servingMssMsc;
	}
 
	@Transient
	public Set< InvNode> getServingSgsn() {
		return servingSgsn;
	}
 
	public void setServingSgsn(Set<InvNode> servingSgsn) {
		this.servingSgsn = servingSgsn;
	}
	
	@Transient
	public Set< InvNode> getServingRnc() {
		return servingRnc;
	}
 
	public void setServingRnc(Set<InvNode> servingRnc) {
		this.servingRnc = servingRnc;
	}

	@Transient
	public Set<SpusForRnc> getSpusForRncList() {
		return spusForRncList;
	}

	public void setSpusForRncList(Set<SpusForRnc> spusForRncList) {
		this.spusForRncList = spusForRncList;
	}
	
	@Override
	@Column(name = "MANUFACTUER_NAME")
	public String getManufacturerName() {
		return super.getManufacturerName();
	}
	
	
}
