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
import com.nettom.ace.ucmdb.domain.model.view.network.InvMsc;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgsn;

@Entity
@Table(name = "BSC_VW")
public class InvBsc extends InvNode {

	private static final long serialVersionUID = 581312158876646782L;
 	private String mscId;
	private String sgsnId;
	private String ipAddress;
	private Float avgKbPsPerSubscriber;
	private Float avgNberLangPerSub; 
	private Float blockIngrateOnaInterface;
	private Float gbOverHeadFactor;
	private Double maxTrPut;
	private Float trafficsCaleFactor4Cells;
	private Long aterPsGbreqNbPcMChanBsFalloc;
	private Long bscSaoptMaxNbChanges;
	private Double maxNbAssignedPdch;
	private Long maxNBbCchSdCcH;
	private Double maxNbcsSubscribers;
	private Double maxNbPsSubscribers;
	private String mfsId;
	private Boolean isLocked;
	private Float maxPagingCapacity;
	private Float aterCsMarginThreShold;
	private Float amarginThreShold;
	private Double maxNbPcuCards;
	private Double maxNbBts;
	private Double maxNbE1;
	private Double maxNbStm;
	private Double maxNbEth;
	private Double maxNbAbisPorts;
	private Double maxNbAterCsPorts;
	private Double maxNbAterPsgbPorts;
	private Double maxNbLapbdChannels;
	private Double gbpsTrafficAggSupported;
	private String dType;
	private String roleContainer;
	private Double maxUpLinkThroughPut;

	private Boolean isLockedForSAoptimization;
	private Float loadfactor4overloadedalarms;

	private Double maxNbCells;
	private Double maxNbErlangs;
	private Double maxNbTrxs;
	private String elementNodeId;
	
	private String sgsnObjectId;
	private String mscObjectId;
	
	
	private Set<InvNode> servingMssMsc =new HashSet<InvNode>();
	private Set<InvNode> servingSgsn =new HashSet<InvNode>();
	private Set<InvNode> servingMgw =new HashSet<InvNode>();
	
	
	@Id
	@Column(name = "BSCID")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "Object ID", order = 0)
	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}
	
	@PropertyUI(displayName = "BSC Name", order = 1)
	@Column(name = "NAME", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}
	
	@Override
	@Column(name = "SITEID", length = 100)
	public String getSiteId() {

		return super.getSiteId();
	}

	@Override
	@PropertyUI(displayName = "BSC Type", order = 3)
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

	
	@PropertyUI(displayName = "Parent MSCs",order = 5)
	@Column(name = "MSC_OBJECTID", length = 100)
	public String getMscObjectId() {
		return mscObjectId;
	}

	public void setMscObjectId(String mscObjectId) {
		this.mscObjectId = mscObjectId;
	}

	@PropertyUI(displayName = "Parent SGSNs",order = 6)
	@Column(name = "SGSN_OBJECTID", length = 100)
	public String getSgsnObjectId() {
		return sgsnObjectId;
	}

	public void setSgsnObjectId(String sgsnObjectId) {
		this.sgsnObjectId = sgsnObjectId;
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

	
	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@PropertyUI(displayName = "Site Name", order = 7)
	@Column(name = "SITE_NAME", length = 100)
	public String getSiteName() {
		return super.getSiteName();
	}
	@PropertyUI(displayName = "Site ID", order = 2)
	@Column(name = "SITE_OBJECTID", length = 100)
	@Override
	public String getSiteObjectId() {
 		return super.getSiteObjectId();
	}

	@Override
	@PropertyUI(displayName = "Status",order = 8)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		return super.getNetStatusName();
	}
	
	@Column(name = "PROVISIONEDDATE")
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
	
	@Column(name = "IP_ADDRESS")
	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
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

	@Column(name = "MSCID")
	public String getMscId() {
		return mscId;
	}

	public void setMscId(String mscId) {
		this.mscId = mscId;
	}

	@Column(name = "SGSNID")
	public String getSgsnId() {
		return sgsnId;
	}

	public void setSgsnId(String sgsnId) {
		this.sgsnId = sgsnId;
	}

	@Column(name = "AVGKBPSPERSUBSCRIBER")
	public Float getAvgKbPsPerSubscriber() {
		return avgKbPsPerSubscriber;
	}

	public void setAvgKbPsPerSubscriber(Float avgKbPsPerSubscriber) {
		this.avgKbPsPerSubscriber = avgKbPsPerSubscriber;
	}

	@Column(name = "AVGNBERLANGPERSUB")
	public Float getAvgNberLangPerSub() {
		return avgNberLangPerSub;
	}

	public void setAvgNberLangPerSub(Float avgNberLangPerSub) {
		this.avgNberLangPerSub = avgNberLangPerSub;
	}

	@Column(name = "BLOCKINGRATEONAINTERFACE")
	public Float getBlockIngrateOnaInterface() {
		return blockIngrateOnaInterface;
	}

	public void setBlockIngrateOnaInterface(Float blockIngrateOnaInterface) {
		this.blockIngrateOnaInterface = blockIngrateOnaInterface;
	}

	@Column(name = "GBOVERHEADFACTOR")
	public Float getGbOverHeadFactor() {
		return gbOverHeadFactor;
	}

	public void setGbOverHeadFactor(Float gbOverHeadFactor) {
		this.gbOverHeadFactor = gbOverHeadFactor;
	}

	@Column(name = "MAXTRPUT")
	public Double getMaxTrPut() {
		return maxTrPut;
	}

	public void setMaxTrPut(Double maxTrPut) {
		this.maxTrPut = maxTrPut;
	}

	@Column(name = "trafficsCaleFactor4Cells")
	public Float getTrafficsCaleFactor4Cells() {
		return trafficsCaleFactor4Cells;
	}

	public void setTrafficsCaleFactor4Cells(Float trafficsCaleFactor4Cells) {
		this.trafficsCaleFactor4Cells = trafficsCaleFactor4Cells;
	}

	@Column(name = "ATERPSGBREQNBPCMCHANBSFALLOC")
	public Long getAterPsGbreqNbPcMChanBsFalloc() {
		return aterPsGbreqNbPcMChanBsFalloc;
	}

	public void setAterPsGbreqNbPcMChanBsFalloc(Long aterPsGbreqNbPcMChanBsFalloc) {
		this.aterPsGbreqNbPcMChanBsFalloc = aterPsGbreqNbPcMChanBsFalloc;
	}

	@Column(name = "BSCSAOPTMAXNBCHANGES")
	public Long getBscSaoptMaxNbChanges() {
		return bscSaoptMaxNbChanges;
	}

	public void setBscSaoptMaxNbChanges(Long bscSaoptMaxNbChanges) {
		this.bscSaoptMaxNbChanges = bscSaoptMaxNbChanges;
	}

	@Column(name = "MAXNBASSIGNEDPDCH")
	public Double getMaxNbAssignedPdch() {
		return maxNbAssignedPdch;
	}

	public void setMaxNbAssignedPdch(Double maxNbAssignedPdch) {
		this.maxNbAssignedPdch = maxNbAssignedPdch;
	}

	@Column(name = "MAXNBBCCHSDCCH")
	public Long getMaxNBbCchSdCcH() {
		return maxNBbCchSdCcH;
	}

	public void setMaxNBbCchSdCcH(Long maxNBbCchSdCcH) {
		this.maxNBbCchSdCcH = maxNBbCchSdCcH;
	}

	@Column(name = "MAXNBCSSUBSCRIBERS")
	public Double getMaxNbcsSubscribers() {
		return maxNbcsSubscribers;
	}

	public void setMaxNbcsSubscribers(Double maxNbcsSubscribers) {
		this.maxNbcsSubscribers = maxNbcsSubscribers;
	}

	@Column(name = "MAXNBPSSUBSCRIBERS")
	public Double getMaxNbPsSubscribers() {
		return maxNbPsSubscribers;
	}

	public void setMaxNbPsSubscribers(Double maxNbPsSubscribers) {
		this.maxNbPsSubscribers = maxNbPsSubscribers;
	}

	@Column(name = "MFSID")
	public String getMfsId() {
		return mfsId;
	}

	public void setMfsId(String mfsId) {
		this.mfsId = mfsId;
	}

	@Column(name = "ISLOCKED")
	public Boolean getIsLocked() {
		return isLocked;
	}

	public void setIsLocked(Boolean isLocked) {
		this.isLocked = isLocked;
	}

	@Column(name = "MAXPAGINGCAPACITY")
	public Float getMaxPagingCapacity() {
		return maxPagingCapacity;
	}

	public void setMaxPagingCapacity(Float maxPagingCapacity) {
		this.maxPagingCapacity = maxPagingCapacity;
	}

	@Column(name = "ATERCSMARGINTHRESHOLD")
	public Float getAterCsMarginThreShold() {
		return aterCsMarginThreShold;
	}

	public void setAterCsMarginThreShold(Float aterCsMarginThreShold) {
		this.aterCsMarginThreShold = aterCsMarginThreShold;
	}

	@Column(name = "AMARGINTHRESHOLD")
	public Float getAmarginThreShold() {
		return amarginThreShold;
	}

	public void setAmarginThreShold(Float amarginThreShold) {
		this.amarginThreShold = amarginThreShold;
	}

	@Column(name = "MAXNBPCUCARDS")
	public Double getMaxNbPcuCards() {
		return maxNbPcuCards;
	}

	public void setMaxNbPcuCards(Double maxNbPcuCards) {
		this.maxNbPcuCards = maxNbPcuCards;
	}

	@Column(name = "MAXNBBTS")
	public Double getMaxNbBts() {
		return maxNbBts;
	}

	public void setMaxNbBts(Double maxNbBts) {
		this.maxNbBts = maxNbBts;
	}

	@Column(name = "MAXNBE1")
	public Double getMaxNbE1() {
		return maxNbE1;
	}

	public void setMaxNbE1(Double maxNbE1) {
		this.maxNbE1 = maxNbE1;
	}

	@Column(name = "MAXNBSTM")
	public Double getMaxNbStm() {
		return maxNbStm;
	}

	public void setMaxNbStm(Double maxNbStm) {
		this.maxNbStm = maxNbStm;
	}

	@Column(name = "MAXNBETH")
	public Double getMaxNbEth() {
		return maxNbEth;
	}

	public void setMaxNbEth(Double maxNbEth) {
		this.maxNbEth = maxNbEth;
	}

	@Column(name = "MAXNBABISPORTS")
	public Double getMaxNbAbisPorts() {
		return maxNbAbisPorts;
	}

	public void setMaxNbAbisPorts(Double maxNbAbisPorts) {
		this.maxNbAbisPorts = maxNbAbisPorts;
	}

	@Column(name = "MAXNBATERCSPORTS")
	public Double getMaxNbAterCsPorts() {
		return maxNbAterCsPorts;
	}

	public void setMaxNbAterCsPorts(Double maxNbAterCsPorts) {
		this.maxNbAterCsPorts = maxNbAterCsPorts;
	}

	@Column(name = "MAXNBATERPSGBPORTS")
	public Double getMaxNbAterPsgbPorts() {
		return maxNbAterPsgbPorts;
	}

	public void setMaxNbAterPsgbPorts(Double maxNbAterPsgbPorts) {
		this.maxNbAterPsgbPorts = maxNbAterPsgbPorts;
	}

	@Column(name = "MAXNBLAPBDCHANNELS")
	public Double getMaxNbLapbdChannels() {
		return maxNbLapbdChannels;
	}

	public void setMaxNbLapbdChannels(Double maxNbLapbdChannels) {
		this.maxNbLapbdChannels = maxNbLapbdChannels;
	}

	@Column(name = "GBPSTRAFFICAGGSUPPORTED")
	public Double getGbpsTrafficAggSupported() {
		return gbpsTrafficAggSupported;
	}

	public void setGbpsTrafficAggSupported(Double gbpsTrafficAggSupported) {
		this.gbpsTrafficAggSupported = gbpsTrafficAggSupported;
	}

	@Column(name = "DTYPE")
	public String getdType() {
		return dType;
	}

	public void setdType(String dType) {
		this.dType = dType;
	}

	@Column(name = "MAXUPLINKTHROUGHPUT")
	public Double getMaxUpLinkThroughPut() {
		return maxUpLinkThroughPut;
	}

	public void setMaxUpLinkThroughPut(Double maxUpLinkThroughPut) {
		this.maxUpLinkThroughPut = maxUpLinkThroughPut;
	}

	@Column(name = "ISLOCKEDFORSAOPTIMIZATION")
	public Boolean getIsLockedForSAoptimization() {
		return isLockedForSAoptimization;
	}

	public void setIsLockedForSAoptimization(Boolean isLockedForSAoptimization) {
		this.isLockedForSAoptimization = isLockedForSAoptimization;
	}

	@Column(name = "LOADFACTOR4OVERLOADEDALARMS")
	public Float getLoadfactor4overloadedalarms() {
		return loadfactor4overloadedalarms;
	}

	public void setLoadfactor4overloadedalarms(Float loadfactor4overloadedalarms) {
		this.loadfactor4overloadedalarms = loadfactor4overloadedalarms;
	}

	@Column(name = "MAXNBCELLS")
	public Double getMaxNbCells() {
		return maxNbCells;
	}

	public void setMaxNbCells(Double maxNbCells) {
		this.maxNbCells = maxNbCells;
	}

	@Column(name = "MAXNBERLANGS")
	public Double getMaxNbErlangs() {
		return maxNbErlangs;
	}

	public void setMaxNbErlangs(Double maxNbErlangs) {
		this.maxNbErlangs = maxNbErlangs;
	}

	@Column(name = "MAXNBTRXS")
	public Double getMaxNbTrxs() {
		return maxNbTrxs;
	}

	public void setMaxNbTrxs(Double maxNbTrxs) {
		this.maxNbTrxs = maxNbTrxs;
	}

	@Column(name = "ELEMENTNODEID")
	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}
	@Transient
	public InvMsc getMsc() {
		InvMsc msc=new InvMsc();
		msc.setId(getMscId());
		msc.setObjectId(getMscObjectId());
 		return msc;
	}

	public void setMsc(InvMsc invMsc) {
		 if(invMsc!=null) {
			 setMscId(invMsc.getId());
			 setMscObjectId(invMsc.getObjectId());
		 }
	}
	@Transient
	public InvSgsn getSgsn() {
		InvSgsn sgsn=new InvSgsn();
		sgsn.setId(getSgsnId());
		sgsn.setObjectId(getSgsnObjectId());
 		return sgsn;
	}

	public void setSgsn(InvSgsn invSgsn) {
		 if(invSgsn!=null) {
			 setSgsnId(invSgsn.getId());
			 setSgsnObjectId(invSgsn.getObjectId());
		 }
	}

	@Transient
	@Override
	public PossibleNodeType getNodeType() {
		return PossibleNodeType.BSC;
	}
	@Column(name = "BSCTYPEID")
	@Override
	public String getTypeId() {
		return super.getTypeId();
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
	
	@Column(name = "MANUFACTUER_NAME")
	public String getManufacturerName() {
		return manufacturerName;
	}
 
	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}
	public void setServingSgsn(Set<InvNode> servingSgsn) {
		this.servingSgsn = servingSgsn;
	}
}
