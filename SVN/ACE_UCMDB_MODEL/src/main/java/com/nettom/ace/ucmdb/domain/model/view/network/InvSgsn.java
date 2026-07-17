package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;

@Entity
@Table(name = "SGSN_VW")
public class InvSgsn extends InvNode {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3106880944004743657L;
	// Fields
	private Float raOptNbRePagingAttmptPerMobile;
	private Float raOptAvgNbPagingMessagesPerPch;
	private Long nbSimActiveGprsUsers100;
	private Long nbSimActiveGprsUsers95;
	private Long nbSimActiveGprsUsers98;
	private Float gprsDlTrputSimulation100;
	private Float gprsDlTrputSimulation95;
	private Float gprsDlTrputSimulation98;

	// 3G Fields
	private Boolean supportsHsdpa;
	private Long nbSimHsdpaUsers100;
	private Long nbSimHsdpaUsers95;
	private Long nbSimHsdpaUsers98;
	private Long nbSimUmtsPsUsers100;
	private Long nbSimUmtsPsUsers95;
	private Long nbSimUmtsPsUsers98;
	private Float psDlTrput100;
	private Float psDlTrput95;
	private Float psDlTrput98;

	// FOR OPTIMIZATION
	private Boolean must2GRAbeSubsetsOf2GLA;
	private Boolean must3GRAbeSubsetsOf3GLA;

	private Long raOptMaxNbChanges4each2GRA;
	private Long raOptMaxNbChanges4each3GRA;

	private Long raOptReqNbOf2GRA;
	private Long raOptReqNbOf3GRA;

	private Boolean raOptCan2GRAbeCreatedAndDeleted;
	private Boolean raOptCan3GRAbeCreatedAndDeleted;

	// Fields
	private Boolean canBtsOrNodeBCellsHaveDiffRA;
	private Boolean canRASpreadOverMoreThan1BscRnc;
	private Boolean mustRAbeSubsetsOfLA;
	private String raOptPriority;

	private Float trafficScaleFactor42GCells;
	private Float trafficScaleFactor43GCells;

	// 2 Networking Attributes
	private String elementNodeId;

	// Dimensioning
	private Double maxThroughput;
	private Double maxNbOfBscs;
	private Double maxNbOfRncs;
	private Double maxAttachedSubscribers;// Maximum number of attached subscribers
	private Double maxPagCapacity;// Maximum paging capacity

	// Dimensioning 2G
	private Double maxNb2gCells;
	private Double maxNbTrxs;
	private Double maxNb2gPsSubscribers;
	private Double maxNb2gThroughput;
	private Double maxNbBcchSdcch;
	private Double maxNbAssignedPdch;
	private Double maxNbCells4each2GRA;
	private Double maxNbTrx4eachRA;
	private Double maxNbPsSubscribers4each2GRA;
	private Double maxTrputKbps4each2GRA;
	private Double maxNbBcchSdcch4eachRA;
	private Double maxNbAssignedPdch4eachRA;

	// Dimensioning 3G
	private Double maxNb3gCells;
	private Double maxNb3gPsSubscribers;
	private Double maxNb3gThroughput;
	private Double maxNbCells4each3GRA;
	private Double maxNbPsSubscribers4each3GRA;
	private Double maxTrputKbps4each3GRA;

	// Networking
	private boolean poolSgsn;
	protected String ggsn;
	private String mfspiece_objectid;

	private Set<InvNode> servingHlrHss = new HashSet<InvNode>();
	private Set<InvNode> servingGgsn = new HashSet<InvNode>();
	private Set<InvNode> connectedSgw = new HashSet<InvNode>();
	private Set<InvNode> connectedSgsn = new HashSet<InvNode>();
	private Set<InvNode> connectedMme = new HashSet<InvNode>();
	private Set<InvNode> connectedMscMss = new HashSet<InvNode>();
	private Set<InvNode> servedBsc = new HashSet<InvNode>();
	private Set<InvNode> servedRnc = new HashSet<InvNode>();
	private Set<InvLocationArea> serving2GLac = new HashSet<InvLocationArea>();
	private Set<InvLocationArea> serving3GLac = new HashSet<InvLocationArea>();
	
	@Id
	@Column(name = "SGSNID")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "SGSN ID", order = 0)
	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}

	@PropertyUI(displayName = "SGSN Name", order = 1)
	@Column(name = "NAME", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}

	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@Column(name = "LATITUDE", length = 100)
	public Double getSiteLat() {
		return super.getSiteLat();
	}

	@Column(name = "LONGITUDE", length = 100)
	public Double getSiteLong() {
		return super.getSiteLong();
	}

	@PropertyUI(displayName = "SGSN Type", order = 2)
	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
		return super.getTypeName();
	}

	@Override
	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
		return super.getSiteId();
	}

	@Column(name = "SITE_NAME", length = 100)
	@Override
	public String getSiteName() {
		return super.getSiteName();
	}
	@Override
	@Column(name = "SITE_OBJECTID")
	@PropertyUI(displayName = "Site Id", order = 3)
	public String getSiteObjectId() {
		return super.getSiteObjectId();
	}

	@PropertyUI(displayName = "Parent Telecom", order = 4)
	@Column(name = "MFSPIECE_OBJECTID", length = 100)
	public String getMfspiece_objectid() {
		return mfspiece_objectid;
	}

	public void setMfspiece_objectid(String mfspiece_objectid) {
		this.mfspiece_objectid = mfspiece_objectid;
	}

	@PropertyUI(displayName = "Max Attached Subscribers", order = 5)
	@Column(name = "MAXATTACHEDSUBSCRIBERS")
	public Double getMaxAttachedSubscribers() {
		return maxAttachedSubscribers;
	}

	@PropertyUI(displayName = "Max Pag Capacity", order = 6)
	@Column(name = "MAXPAGCAPACITY")
	public Double getMaxPagCapacity() {
		return maxPagCapacity;
	}

	@Override
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {
		return super.getInsertdate();
	}

	@Override
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}

	@Override
	@PropertyUI(displayName = "Status Name", order = 7)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		return super.getNetStatusName();
	}

	@Column(name = "MAXTHROUGHPUT")
	public Double getMaxThroughput() {
		return maxThroughput;
	}

	@Column(name = "MAXNBOFBSCS")
	public Double getMaxNbOfBscs() {
		return maxNbOfBscs;
	}

	@Column(name = "MAXNBOFRNCS")
	public Double getMaxNbOfRncs() {
		return maxNbOfRncs;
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

	public void setMaxPagCapacity(Double maxPagCapacity) {
		this.maxPagCapacity = maxPagCapacity;
	}

	@Column(name = "RAOPTNBREPAGINGATTMPTPERMOBILE")
	public Float getRaOptNbRePagingAttmptPerMobile() {
		return raOptNbRePagingAttmptPerMobile;
	}

	public void setRaOptNbRePagingAttmptPerMobile(Float raOptNbRePagingAttmptPerMobile) {
		this.raOptNbRePagingAttmptPerMobile = raOptNbRePagingAttmptPerMobile;
	}

	@Column(name = "RAOPTAVGNBPAGINGMESSAGESPERPCH")
	public Float getRaOptAvgNbPagingMessagesPerPch() {
		return raOptAvgNbPagingMessagesPerPch;
	}

	public void setRaOptAvgNbPagingMessagesPerPch(Float raOptAvgNbPagingMessagesPerPch) {
		this.raOptAvgNbPagingMessagesPerPch = raOptAvgNbPagingMessagesPerPch;
	}

	@Column(name = "NBSIMACTIVEGPRSUSERS100")
	public Long getNbSimActiveGprsUsers100() {
		return nbSimActiveGprsUsers100;
	}

	public void setNbSimActiveGprsUsers100(Long nbSimActiveGprsUsers100) {
		this.nbSimActiveGprsUsers100 = nbSimActiveGprsUsers100;
	}

	@Column(name = "NBSIMACTIVEGPRSUSERS95")
	public Long getNbSimActiveGprsUsers95() {
		return nbSimActiveGprsUsers95;
	}

	public void setNbSimActiveGprsUsers95(Long nbSimActiveGprsUsers95) {
		this.nbSimActiveGprsUsers95 = nbSimActiveGprsUsers95;
	}

	@Column(name = "NBSIMACTIVEGPRSUSERS98")
	public Long getNbSimActiveGprsUsers98() {
		return nbSimActiveGprsUsers98;
	}

	public void setNbSimActiveGprsUsers98(Long nbSimActiveGprsUsers98) {
		this.nbSimActiveGprsUsers98 = nbSimActiveGprsUsers98;
	}

	@Column(name = "GPRSDLTRPUTSIMULATION100")
	public Float getGprsDlTrputSimulation100() {
		return gprsDlTrputSimulation100;
	}

	public void setGprsDlTrputSimulation100(Float gprsDlTrputSimulation100) {
		this.gprsDlTrputSimulation100 = gprsDlTrputSimulation100;
	}

	@Column(name = "GPRSDLTRPUTSIMULATION95")
	public Float getGprsDlTrputSimulation95() {
		return gprsDlTrputSimulation95;
	}

	public void setGprsDlTrputSimulation95(Float gprsDlTrputSimulation95) {
		this.gprsDlTrputSimulation95 = gprsDlTrputSimulation95;
	}

	@Column(name = "GPRSDLTRPUTSIMULATION98")
	public Float getGprsDlTrputSimulation98() {
		return gprsDlTrputSimulation98;
	}

	public void setGprsDlTrputSimulation98(Float gprsDlTrputSimulation98) {
		this.gprsDlTrputSimulation98 = gprsDlTrputSimulation98;
	}

	@Column(name = "SUPPORTSHSDPA")
	public Boolean getSupportsHsdpa() {
		return supportsHsdpa;
	}

	public void setSupportsHsdpa(Boolean supportsHsdpa) {
		this.supportsHsdpa = supportsHsdpa;
	}

	@Column(name = "NBSIMHSDPAUSERS100")
	public Long getNbSimHsdpaUsers100() {
		return nbSimHsdpaUsers100;
	}

	public void setNbSimHsdpaUsers100(Long nbSimHsdpaUsers100) {
		this.nbSimHsdpaUsers100 = nbSimHsdpaUsers100;
	}

	@Column(name = "NBSIMHSDPAUSERS95")
	public Long getNbSimHsdpaUsers95() {
		return nbSimHsdpaUsers95;
	}

	public void setNbSimHsdpaUsers95(Long nbSimHsdpaUsers95) {
		this.nbSimHsdpaUsers95 = nbSimHsdpaUsers95;
	}

	@Column(name = "NBSIMHSDPAUSERS98")
	public Long getNbSimHsdpaUsers98() {
		return nbSimHsdpaUsers98;
	}

	public void setNbSimHsdpaUsers98(Long nbSimHsdpaUsers98) {
		this.nbSimHsdpaUsers98 = nbSimHsdpaUsers98;
	}

	@Column(name = "NBSIMUMTSPSUSERS100")
	public Long getNbSimUmtsPsUsers100() {
		return nbSimUmtsPsUsers100;
	}

	public void setNbSimUmtsPsUsers100(Long nbSimUmtsPsUsers100) {
		this.nbSimUmtsPsUsers100 = nbSimUmtsPsUsers100;
	}

	@Column(name = "NBSIMUMTSPSUSERS95")
	public Long getNbSimUmtsPsUsers95() {
		return nbSimUmtsPsUsers95;
	}

	public void setNbSimUmtsPsUsers95(Long nbSimUmtsPsUsers95) {
		this.nbSimUmtsPsUsers95 = nbSimUmtsPsUsers95;
	}

	@Column(name = "NBSIMUMTSPSUSERS98")
	public Long getNbSimUmtsPsUsers98() {
		return nbSimUmtsPsUsers98;
	}

	public void setNbSimUmtsPsUsers98(Long nbSimUmtsPsUsers98) {
		this.nbSimUmtsPsUsers98 = nbSimUmtsPsUsers98;
	}

	@Column(name = "PSDLTRPUT100")
	public Float getPsDlTrput100() {
		return psDlTrput100;
	}

	public void setPsDlTrput100(Float psDlTrput100) {
		this.psDlTrput100 = psDlTrput100;
	}

	@Column(name = "PSDLTRPUT95")
	public Float getPsDlTrput95() {
		return psDlTrput95;
	}

	public void setPsDlTrput95(Float psDlTrput95) {
		this.psDlTrput95 = psDlTrput95;
	}

	@Column(name = "PSDLTRPUT98")
	public Float getPsDlTrput98() {
		return psDlTrput98;
	}

	public void setPsDlTrput98(Float psDlTrput98) {
		this.psDlTrput98 = psDlTrput98;
	}

	@Column(name = "MUST2GRABESUBSETSOF2GLA")
	public Boolean getMust2GRAbeSubsetsOf2GLA() {
		return must2GRAbeSubsetsOf2GLA;
	}

	public void setMust2GRAbeSubsetsOf2GLA(Boolean must2grAbeSubsetsOf2GLA) {
		must2GRAbeSubsetsOf2GLA = must2grAbeSubsetsOf2GLA;
	}

	@Column(name = "Must3GRAbeSubsetsOf3GLA")
	public Boolean getMust3GRAbeSubsetsOf3GLA() {
		return must3GRAbeSubsetsOf3GLA;
	}

	public void setMust3GRAbeSubsetsOf3GLA(Boolean must3grAbeSubsetsOf3GLA) {
		must3GRAbeSubsetsOf3GLA = must3grAbeSubsetsOf3GLA;
	}

	@Column(name = "RAOPTMAXNBCHANGES4EACH2GRA")
	public Long getRaOptMaxNbChanges4each2GRA() {
		return raOptMaxNbChanges4each2GRA;
	}

	public void setRaOptMaxNbChanges4each2GRA(Long raOptMaxNbChanges4each2GRA) {
		this.raOptMaxNbChanges4each2GRA = raOptMaxNbChanges4each2GRA;
	}

	@Column(name = "RAOPTMAXNBCHANGES4EACH3GRA")
	public Long getRaOptMaxNbChanges4each3GRA() {
		return raOptMaxNbChanges4each3GRA;
	}

	public void setRaOptMaxNbChanges4each3GRA(Long raOptMaxNbChanges4each3GRA) {
		this.raOptMaxNbChanges4each3GRA = raOptMaxNbChanges4each3GRA;
	}

	@Column(name = "RAOPTREQNBOF2GRA")
	public Long getRaOptReqNbOf2GRA() {
		return raOptReqNbOf2GRA;
	}

	public void setRaOptReqNbOf2GRA(Long raOptReqNbOf2GRA) {
		this.raOptReqNbOf2GRA = raOptReqNbOf2GRA;
	}

	@Column(name = "RAOPTREQNBOF3GRA")
	public Long getRaOptReqNbOf3GRA() {
		return raOptReqNbOf3GRA;
	}

	public void setRaOptReqNbOf3GRA(Long raOptReqNbOf3GRA) {
		this.raOptReqNbOf3GRA = raOptReqNbOf3GRA;
	}

	@Column(name = "RAOPTCAN2GRABECREATEDDELETED")
	public Boolean getRaOptCan2GRAbeCreatedAndDeleted() {
		return raOptCan2GRAbeCreatedAndDeleted;
	}

	public void setRaOptCan2GRAbeCreatedAndDeleted(Boolean raOptCan2GRAbeCreatedAndDeleted) {
		this.raOptCan2GRAbeCreatedAndDeleted = raOptCan2GRAbeCreatedAndDeleted;
	}

	@Column(name = "RAOPTCAN3GRABECREATEDDELETED")
	public Boolean getRaOptCan3GRAbeCreatedAndDeleted() {
		return raOptCan3GRAbeCreatedAndDeleted;
	}

	public void setRaOptCan3GRAbeCreatedAndDeleted(Boolean raOptCan3GRAbeCreatedAndDeleted) {
		this.raOptCan3GRAbeCreatedAndDeleted = raOptCan3GRAbeCreatedAndDeleted;
	}

	@Column(name = "CANBTSORNODEBCELLSHAVEDIFFRA")
	public Boolean getCanBtsOrNodeBCellsHaveDiffRA() {
		return canBtsOrNodeBCellsHaveDiffRA;
	}

	public void setCanBtsOrNodeBCellsHaveDiffRA(Boolean canBtsOrNodeBCellsHaveDiffRA) {
		this.canBtsOrNodeBCellsHaveDiffRA = canBtsOrNodeBCellsHaveDiffRA;
	}

	@Column(name = "CANRASPREADOVERMORETHAN1BSCRNC")
	public Boolean getCanRASpreadOverMoreThan1BscRnc() {
		return canRASpreadOverMoreThan1BscRnc;
	}

	public void setCanRASpreadOverMoreThan1BscRnc(Boolean canRASpreadOverMoreThan1BscRnc) {
		this.canRASpreadOverMoreThan1BscRnc = canRASpreadOverMoreThan1BscRnc;
	}

	@Column(name = "MUSTRABESUBSETSOFLA")
	public Boolean getMustRAbeSubsetsOfLA() {
		return mustRAbeSubsetsOfLA;
	}

	public void setMustRAbeSubsetsOfLA(Boolean mustRAbeSubsetsOfLA) {
		this.mustRAbeSubsetsOfLA = mustRAbeSubsetsOfLA;
	}

	@Column(name = "RAOPTPRIORITY")
	public String getRaOptPriority() {
		return raOptPriority;
	}

	public void setRaOptPriority(String raOptPriority) {
		this.raOptPriority = raOptPriority;
	}

	@Column(name = "TRAFFICSCALEFACTOR42GCELLS")
	public Float getTrafficScaleFactor42GCells() {
		return trafficScaleFactor42GCells;
	}

	public void setTrafficScaleFactor42GCells(Float trafficScaleFactor42GCells) {
		this.trafficScaleFactor42GCells = trafficScaleFactor42GCells;
	}

	@Column(name = "TRAFFICSCALEFACTOR43GCELLS")
	public Float getTrafficScaleFactor43GCells() {
		return trafficScaleFactor43GCells;
	}

	public void setTrafficScaleFactor43GCells(Float trafficScaleFactor43GCells) {
		this.trafficScaleFactor43GCells = trafficScaleFactor43GCells;
	}

	@Column(name = "ELEMENTNODEID")
	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	public void setMaxThroughput(Double maxThroughput) {
		this.maxThroughput = maxThroughput;
	}

	public void setMaxNbOfBscs(Double maxNbOfBscs) {
		this.maxNbOfBscs = maxNbOfBscs;
	}

	public void setMaxNbOfRncs(Double maxNbOfRncs) {
		this.maxNbOfRncs = maxNbOfRncs;
	}

	public void setMaxAttachedSubscribers(Double maxAttachedSubscribers) {
		this.maxAttachedSubscribers = maxAttachedSubscribers;
	}

	@Column(name = "MAXNB2GCELLS")
	public Double getMaxNb2gCells() {
		return maxNb2gCells;
	}

	public void setMaxNb2gCells(Double maxNb2gCells) {
		this.maxNb2gCells = maxNb2gCells;
	}

	@Column(name = "MAXNBTRXS")
	public Double getMaxNbTrxs() {
		return maxNbTrxs;
	}

	public void setMaxNbTrxs(Double maxNbTrxs) {
		this.maxNbTrxs = maxNbTrxs;
	}

	@Column(name = "MAXNB2GPSSUBSCRIBERS")
	public Double getMaxNb2gPsSubscribers() {
		return maxNb2gPsSubscribers;
	}

	public void setMaxNb2gPsSubscribers(Double maxNb2gPsSubscribers) {
		this.maxNb2gPsSubscribers = maxNb2gPsSubscribers;
	}

	@Column(name = "MAXNB2GTHROUGHPUT")
	public Double getMaxNb2gThroughput() {
		return maxNb2gThroughput;
	}

	public void setMaxNb2gThroughput(Double maxNb2gThroughput) {
		this.maxNb2gThroughput = maxNb2gThroughput;
	}

	@Column(name = "MAXNBBCCHSDCCH")
	public Double getMaxNbBcchSdcch() {
		return maxNbBcchSdcch;
	}

	public void setMaxNbBcchSdcch(Double maxNbBcchSdcch) {
		this.maxNbBcchSdcch = maxNbBcchSdcch;
	}

	@Column(name = "MAXNBASSIGNEDPDCH")
	public Double getMaxNbAssignedPdch() {
		return maxNbAssignedPdch;
	}

	public void setMaxNbAssignedPdch(Double maxNbAssignedPdch) {
		this.maxNbAssignedPdch = maxNbAssignedPdch;
	}

	@Column(name = "MAXNBCELLS4EACH2GRA")
	public Double getMaxNbCells4each2GRA() {
		return maxNbCells4each2GRA;
	}

	public void setMaxNbCells4each2GRA(Double maxNbCells4each2GRA) {
		this.maxNbCells4each2GRA = maxNbCells4each2GRA;
	}

	@Column(name = "MAXNBTRX4EACHRA")
	public Double getMaxNbTrx4eachRA() {
		return maxNbTrx4eachRA;
	}

	public void setMaxNbTrx4eachRA(Double maxNbTrx4eachRA) {
		this.maxNbTrx4eachRA = maxNbTrx4eachRA;
	}

	@Column(name = "MAXNBPSSUBSCRIBERS4EACH2GRA")
	public Double getMaxNbPsSubscribers4each2GRA() {
		return maxNbPsSubscribers4each2GRA;
	}

	public void setMaxNbPsSubscribers4each2GRA(Double maxNbPsSubscribers4each2GRA) {
		this.maxNbPsSubscribers4each2GRA = maxNbPsSubscribers4each2GRA;
	}

	@Column(name = "MAXTRPUTKBPS4EACH2GRA")
	public Double getMaxTrputKbps4each2GRA() {
		return maxTrputKbps4each2GRA;
	}

	public void setMaxTrputKbps4each2GRA(Double maxTrputKbps4each2GRA) {
		this.maxTrputKbps4each2GRA = maxTrputKbps4each2GRA;
	}

	@Column(name = "MAXNBBCCHSDCCH4EACHRA")
	public Double getMaxNbBcchSdcch4eachRA() {
		return maxNbBcchSdcch4eachRA;
	}

	public void setMaxNbBcchSdcch4eachRA(Double maxNbBcchSdcch4eachRA) {
		this.maxNbBcchSdcch4eachRA = maxNbBcchSdcch4eachRA;
	}

	@Column(name = "MAXNBASSIGNEDPDCH4EACHRA")
	public Double getMaxNbAssignedPdch4eachRA() {
		return maxNbAssignedPdch4eachRA;
	}

	public void setMaxNbAssignedPdch4eachRA(Double maxNbAssignedPdch4eachRA) {
		this.maxNbAssignedPdch4eachRA = maxNbAssignedPdch4eachRA;
	}

	@Column(name = "MAXNB3GCELLS")
	public Double getMaxNb3gCells() {
		return maxNb3gCells;
	}

	public void setMaxNb3gCells(Double maxNb3gCells) {
		this.maxNb3gCells = maxNb3gCells;
	}

	@Column(name = "MAXNB3GPSSUBSCRIBERS")
	public Double getMaxNb3gPsSubscribers() {
		return maxNb3gPsSubscribers;
	}

	public void setMaxNb3gPsSubscribers(Double maxNb3gPsSubscribers) {
		this.maxNb3gPsSubscribers = maxNb3gPsSubscribers;
	}

	@Column(name = "MAXNB3GTHROUGHPUT")
	public Double getMaxNb3gThroughput() {
		return maxNb3gThroughput;
	}

	public void setMaxNb3gThroughput(Double maxNb3gThroughput) {
		this.maxNb3gThroughput = maxNb3gThroughput;
	}

	@Column(name = "MAXNBCELLS4EACH3GRA")
	public Double getMaxNbCells4each3GRA() {
		return maxNbCells4each3GRA;
	}

	public void setMaxNbCells4each3GRA(Double maxNbCells4each3GRA) {
		this.maxNbCells4each3GRA = maxNbCells4each3GRA;
	}

	@Column(name = "MAXNBPSSUBSCRIBERS4EACH3GRA")
	public Double getMaxNbPsSubscribers4each3GRA() {
		return maxNbPsSubscribers4each3GRA;
	}

	public void setMaxNbPsSubscribers4each3GRA(Double maxNbPsSubscribers4each3GRA) {
		this.maxNbPsSubscribers4each3GRA = maxNbPsSubscribers4each3GRA;
	}

	@Column(name = "MAXTRPUTKBPS4EACH3GRA")
	public Double getMaxTrputKbps4each3GRA() {
		return maxTrputKbps4each3GRA;
	}

	public void setMaxTrputKbps4each3GRA(Double maxTrputKbps4each3GRA) {
		this.maxTrputKbps4each3GRA = maxTrputKbps4each3GRA;
	}

	@Column(name = "POOLSGSN")
	public boolean isPoolSgsn() {
		return poolSgsn;
	}

	public void setPoolSgsn(boolean poolSgsn) {
		this.poolSgsn = poolSgsn;
	}

	@Column(name = "GGSNID")
	public String getGgsn() {
		return ggsn;
	}

	public void setGgsn(String ggsn) {
		this.ggsn = ggsn;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Transient
	public Set<InvNode> getServingHlrHss() {
		return servingHlrHss;
	}

	public void setServingHlrHss(Set<InvNode> servingHlrHss) {
		this.servingHlrHss = servingHlrHss;
	}
	@Transient
	public Set<InvNode> getServingGgsn() {
		return servingGgsn;
	}

	public void setServingGgsn(Set<InvNode> servingGgsn) {
		this.servingGgsn = servingGgsn;
	}
	@Transient
	public Set<InvNode> getConnectedSgw() {
		return connectedSgw;
	}
	@Transient
	public void setConnectedSgw(Set<InvNode> connectedSgw) {
		this.connectedSgw = connectedSgw;
	}
	@Transient
	public Set<InvNode> getConnectedSgsn() {
		return connectedSgsn;
	}

	public void setConnectedSgsn(Set<InvNode> connectedSgsn) {
		this.connectedSgsn = connectedSgsn;
	}
	@Transient
	public Set<InvNode> getConnectedMme() {
		return connectedMme;
	}

	public void setConnectedMme(Set<InvNode> connectedMme) {
		this.connectedMme = connectedMme;
	}
	@Transient
	public Set<InvNode> getConnectedMscMss() {
		return connectedMscMss;
	}

	public void setConnectedMscMss(Set<InvNode> connectedMscMss) {
		this.connectedMscMss = connectedMscMss;
	}
	@Transient
	public Set<InvNode> getServedBsc() {
		return servedBsc;
	}

	public void setServedBsc(Set<InvNode> servedBsc) {
		this.servedBsc = servedBsc;
	}
	@Transient
	public Set<InvNode> getServedRnc() {
		return servedRnc;
	}

	public void setServedRnc(Set<InvNode> servedRnc) {
		this.servedRnc = servedRnc;
	}

	@Transient
	public Set<InvLocationArea> getServing2GLac() {
		return serving2GLac;
	}

	public void setServing2GLac(Set<InvLocationArea> serving2GLac) {
		this.serving2GLac = serving2GLac;
	}
	
	@Transient
	public Set<InvLocationArea> getServing3GLac() {
		return serving3GLac;
	}

	public void setServing3GLac(Set<InvLocationArea> serving3GLac) {
		this.serving3GLac = serving3GLac;
	}
	@Override
	@Column(name = "SGSNTYPEID", length = 100)
	public String getTypeId() {
		return typeId;
	}
	
	@Override
	@Column(name = "MANUFACTURER_NAME")
	public String getManufacturerName() {
		return super.getManufacturerName();
	}


}
