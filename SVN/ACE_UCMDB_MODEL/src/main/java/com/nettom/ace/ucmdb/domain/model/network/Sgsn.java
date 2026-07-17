package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
@Table(name = "SGSN")
public class Sgsn extends Node<Sgsn> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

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
	private Float maxThroughput;
	private Integer maxNbOfBscs;
	private Integer maxNbOfRncs;
	private Integer maxAttachedSubscribers;// Maximum number of attached subscribers
	private Integer maxPagCapacity;// Maximum paging capacity

	// Dimensioning 2G
	private Integer maxNb2gCells;
	private Integer maxNbTrxs;
	private Integer maxNb2gPsSubscribers;
	private Float maxNb2gThroughput;
	private Integer maxNbBcchSdcch;
	private Integer maxNbAssignedPdch;
	private Long maxNbCells4each2GRA;
	private Long maxNbTrx4eachRA;
	private Long maxNbPsSubscribers4each2GRA;
	private Float maxTrputKbps4each2GRA;
	private Long maxNbBcchSdcch4eachRA;
	private Long maxNbAssignedPdch4eachRA;

	// Dimensioning 3G
	private Integer maxNb3gCells;
	private Integer maxNb3gPsSubscribers;
	private Float maxNb3gThroughput;
	private Long maxNbCells4each3GRA;
	private Long maxNbPsSubscribers4each3GRA;
	private Float maxTrputKbps4each3GRA;

	// Networking
	private boolean poolSgsn;
	protected String ggsn;

	public final static String SGSN = "Sgsn";

	// Constructors
	/** Default Constructor */
	public Sgsn() {
		super();
		setNeType(PossibleNodeType.SGSN);
		setOnSiteNumber(0);
		setSelectedOnGis(false);
	}

	/** Minimal Constructor */
	public Sgsn(String id) {
		this();
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "SgsnID", nullable = false)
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

	@Column(name = "SgsnTypeID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String gsmsgsntype) {
		this.instanceType = gsmsgsntype;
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

	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return this.objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "CanBtsOrNodeBCellsHaveDiffRA")
	public Boolean getCanBtsOrNodeBCellsHaveDiffRA() {
		return canBtsOrNodeBCellsHaveDiffRA;
	}

	public void setCanBtsOrNodeBCellsHaveDiffRA(Boolean canBtsOrNodeBCellsHaveDiffRA) {
		this.canBtsOrNodeBCellsHaveDiffRA = canBtsOrNodeBCellsHaveDiffRA;
	}

	@Column(name = "CanRASpreadOverMoreThan1BscRnc")
	public Boolean getCanRASpreadOverMoreThan1BscRnc() {
		return canRASpreadOverMoreThan1BscRnc;
	}

	public void setCanRASpreadOverMoreThan1BscRnc(Boolean canRASpreadOverMoreThan1BscRnc) {
		this.canRASpreadOverMoreThan1BscRnc = canRASpreadOverMoreThan1BscRnc;
	}

	@Column(name = "MustRAbeSubsetsOfLA")
	public Boolean getMustRAbeSubsetsOfLA() {
		return mustRAbeSubsetsOfLA;
	}

	public void setMustRAbeSubsetsOfLA(Boolean mustRAbeSubsetsOfLA) {
		this.mustRAbeSubsetsOfLA = mustRAbeSubsetsOfLA;
	}

	@Column(name = "RaOptPriority")
	public String getRaOptPriority() {
		return raOptPriority;
	}

	public void setRaOptPriority(String raOptPriority) {
		this.raOptPriority = raOptPriority;
	}

	@Column(name = "TrafficScaleFactor42GCells")
	public Float getTrafficScaleFactor42GCells() {
		if (trafficScaleFactor42GCells != null)
			return trafficScaleFactor42GCells;

		return (float) 1;

	}

	public void setTrafficScaleFactor42GCells(Float trafficScaleFactor42GCells) {
		this.trafficScaleFactor42GCells = trafficScaleFactor42GCells;
	}

	@Column(name = "TrafficScaleFactor43GCells")
	public Float getTrafficScaleFactor43GCells() {
		if (trafficScaleFactor43GCells != null)
			return trafficScaleFactor43GCells;

		return 1f;
	}

	public void setTrafficScaleFactor43GCells(Float trafficScaleFactor43GCells) {
		this.trafficScaleFactor43GCells = trafficScaleFactor43GCells;
	}

	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

	public boolean compare(Sgsn sgsn) {

		if (sgsn == null) {
			return false;
		}
		if (id.equals(sgsn.getId())) {
			return true;
		} else if (sgsn.getObjectId() != null && objectId != null && objectId.equals(sgsn.getObjectId())) {
			return true;
		} else if (sgsn.getName() != null && name != null && name.equals(sgsn.getName())) {
			return true;
		}
		return false;
	}

	@Column(name = "MaxNbCells4each2GRA")
	public Long getMaxNbCells4each2GRA() {
		return maxNbCells4each2GRA;
	}

	public void setMaxNbCells4each2GRA(Long maxNbCells4each2GRA) {
		this.maxNbCells4each2GRA = maxNbCells4each2GRA;
	}

	@Column(name = "MaxNbCells4each3GRA")
	public Long getMaxNbCells4each3GRA() {
		return maxNbCells4each3GRA;
	}

	public void setMaxNbCells4each3GRA(Long maxNbCells4each3GRA) {
		this.maxNbCells4each3GRA = maxNbCells4each3GRA;
	}

	@Column(name = "MaxNbPsSubscribers4each2GRA")
	public Long getMaxNbPsSubscribers4each2GRA() {
		return maxNbPsSubscribers4each2GRA;
	}

	public void setMaxNbPsSubscribers4each2GRA(Long maxNbPsSubscribers4each2GRA) {
		this.maxNbPsSubscribers4each2GRA = maxNbPsSubscribers4each2GRA;
	}

	@Column(name = "MaxNbPsSubscribers4each3GRA")
	public Long getMaxNbPsSubscribers4each3GRA() {
		return maxNbPsSubscribers4each3GRA;
	}

	public void setMaxNbPsSubscribers4each3GRA(Long maxNbPsSubscribers4each3GRA) {
		this.maxNbPsSubscribers4each3GRA = maxNbPsSubscribers4each3GRA;
	}

	@Column(name = "MaxTrputKbps4each2GRA")
	public Float getMaxTrputKbps4each2GRA() {
		return maxTrputKbps4each2GRA;
	}

	public void setMaxTrputKbps4each2GRA(Float maxTrputKbps4each2GRA) {
		this.maxTrputKbps4each2GRA = maxTrputKbps4each2GRA;
	}

	@Column(name = "MaxTrputKbps4each3GRA")
	public Float getMaxTrputKbps4each3GRA() {
		return maxTrputKbps4each3GRA;
	}

	public void setMaxTrputKbps4each3GRA(Float maxTrputKbps4each3GRA) {
		this.maxTrputKbps4each3GRA = maxTrputKbps4each3GRA;
	}

	@Column(name = "Must2GRAbeSubsetsOf2GLA")
	public Boolean getMust2GRAbeSubsetsOf2GLA() {
		if (this instanceof HybridSgsn)
			return must2GRAbeSubsetsOf2GLA != null ? must2GRAbeSubsetsOf2GLA : false;
		return false;
	}

	public void setMust2GRAbeSubsetsOf2GLA(Boolean must2grAbeSubsetsOf2GLA) {
		must2GRAbeSubsetsOf2GLA = must2grAbeSubsetsOf2GLA;
	}

	@Column(name = "Must3GRAbeSubsetsOf3GLA")
	public Boolean getMust3GRAbeSubsetsOf3GLA() {
		if (this instanceof HybridSgsn)
			return must3GRAbeSubsetsOf3GLA != null ? must3GRAbeSubsetsOf3GLA : false;
		return false;
	}

	public void setMust3GRAbeSubsetsOf3GLA(Boolean must3grAbeSubsetsOf3GLA) {
		must3GRAbeSubsetsOf3GLA = must3grAbeSubsetsOf3GLA;
	}

	@Column(name = "RaOptMaxNbChanges4each2GRA")
	public Long getRaOptMaxNbChanges4each2GRA() {
		if (this instanceof HybridSgsn)
			return raOptMaxNbChanges4each2GRA != null ? raOptMaxNbChanges4each2GRA : 0l;
		return 0l;
	}

	public void setRaOptMaxNbChanges4each2GRA(Long raOptMaxNbChanges4each2GRA) {
		this.raOptMaxNbChanges4each2GRA = raOptMaxNbChanges4each2GRA;
	}

	@Column(name = "RaOptMaxNbChanges4each3GRA")
	public Long getRaOptMaxNbChanges4each3GRA() {
		if (this instanceof HybridSgsn)
			return raOptMaxNbChanges4each3GRA != null ? raOptMaxNbChanges4each3GRA : 0l;
		return 0l;
	}

	public void setRaOptMaxNbChanges4each3GRA(Long raOptMaxNbChanges4each3GRA) {
		this.raOptMaxNbChanges4each3GRA = raOptMaxNbChanges4each3GRA;
	}

	@Column(name = "RaOptReqNbOf2GRA")
	public Long getRaOptReqNbOf2GRA() {
		if (this instanceof HybridSgsn)
			return raOptReqNbOf2GRA != null ? raOptReqNbOf2GRA : 0l;
		return 0l;
	}

	public void setRaOptReqNbOf2GRA(Long raOptReqNbOf2GRA) {
		this.raOptReqNbOf2GRA = raOptReqNbOf2GRA;
	}

	@Column(name = "RaOptReqNbOf3GRA")
	public Long getRaOptReqNbOf3GRA() {
		if (this instanceof HybridSgsn)
			return raOptReqNbOf3GRA != null ? raOptReqNbOf3GRA : 0l;
		return 0l;
	}

	public void setRaOptReqNbOf3GRA(Long raOptReqNbOf3GRA) {
		this.raOptReqNbOf3GRA = raOptReqNbOf3GRA;
	}

	@Column(name = "RaOptCan2GRAbeCreatedDeleted")
	public Boolean getRaOptCan2GRAbeCreatedAndDeleted() {
		if (this instanceof HybridSgsn)
			return raOptCan2GRAbeCreatedAndDeleted != null ? raOptCan2GRAbeCreatedAndDeleted : false;
		return false;
	}

	public void setRaOptCan2GRAbeCreatedAndDeleted(Boolean raOptCan2GRAbeCreatedAndDeleted) {
		this.raOptCan2GRAbeCreatedAndDeleted = raOptCan2GRAbeCreatedAndDeleted;
	}

	@Column(name = "RaOptCan3GRAbeCreatedDeleted")
	public Boolean getRaOptCan3GRAbeCreatedAndDeleted() {
		if (this instanceof HybridSgsn)
			return raOptCan3GRAbeCreatedAndDeleted != null ? raOptCan3GRAbeCreatedAndDeleted : false;
		return false;
	}

	public void setRaOptCan3GRAbeCreatedAndDeleted(Boolean raOptCan3GRAbeCreatedAndDeleted) {
		this.raOptCan3GRAbeCreatedAndDeleted = raOptCan3GRAbeCreatedAndDeleted;
	}

	@Column(name = "MaxNbAssignedPdch4eachRA")
	public Long getMaxNbAssignedPdch4eachRA() {
		return maxNbAssignedPdch4eachRA;
	}

	public void setMaxNbAssignedPdch4eachRA(Long maxNbAssignedPdch4eachRA) {
		this.maxNbAssignedPdch4eachRA = maxNbAssignedPdch4eachRA;
	}

	@Column(name = "MaxNbBcchSdcch4eachRA")
	public Long getMaxNbBcchSdcch4eachRA() {
		return maxNbBcchSdcch4eachRA;
	}

	public void setMaxNbBcchSdcch4eachRA(Long maxNbBcchSdcch4eachRA) {
		this.maxNbBcchSdcch4eachRA = maxNbBcchSdcch4eachRA;
	}

	@Column(name = "MaxNbTrx4eachRA")
	public Long getMaxNbTrx4eachRA() {
		return maxNbTrx4eachRA;
	}

	public void setMaxNbTrx4eachRA(Long maxNbTrx4eachRA) {
		this.maxNbTrx4eachRA = maxNbTrx4eachRA;
	}

	@Column(name = "RaOptNbRePagingAttmptPerMobile")
	public Float getRaOptNbRePagingAttmptPerMobile() {
		if (this instanceof HybridSgsn)
			return raOptNbRePagingAttmptPerMobile != null ? raOptNbRePagingAttmptPerMobile : 0f;
		return 0f;
	}

	public void setRaOptNbRePagingAttmptPerMobile(Float raOptNbRePagingAttmptPerMobile) {
		this.raOptNbRePagingAttmptPerMobile = raOptNbRePagingAttmptPerMobile;
	}

	@Column(name = "RaOptAvgNbPagingMessagesPerPch")
	public Float getRaOptAvgNbPagingMessagesPerPch() {
		if (this instanceof HybridSgsn)
			return raOptAvgNbPagingMessagesPerPch != null ? raOptAvgNbPagingMessagesPerPch : 0f;
		return 0f;
	}

	public void setRaOptAvgNbPagingMessagesPerPch(Float raOptAvgNbPagingMessagesPerPch) {
		this.raOptAvgNbPagingMessagesPerPch = raOptAvgNbPagingMessagesPerPch;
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

	@Column(name = "gprsDlTrputSimulation100")
	public Float getGprsDlTrputSimulation100() {
		return gprsDlTrputSimulation100;
	}

	public void setGprsDlTrputSimulation100(Float gprsDlTrputSimulation100) {
		this.gprsDlTrputSimulation100 = gprsDlTrputSimulation100;
	}

	@Column(name = "gprsDlTrputSimulation95")
	public Float getGprsDlTrputSimulation95() {
		return gprsDlTrputSimulation95;
	}

	public void setGprsDlTrputSimulation95(Float gprsDlTrputSimulation95) {
		this.gprsDlTrputSimulation95 = gprsDlTrputSimulation95;
	}

	@Column(name = "gprsDlTrputSimulation98")
	public Float getGprsDlTrputSimulation98() {
		return gprsDlTrputSimulation98;
	}

	public void setGprsDlTrputSimulation98(Float gprsDlTrputSimulation98) {
		this.gprsDlTrputSimulation98 = gprsDlTrputSimulation98;
	}

	@Column(name = "SupportsHsdpa")
	public Boolean getSupportsHsdpa() {
		return supportsHsdpa;
	}

	public void setSupportsHsdpa(Boolean supportsHsdpa) {
		this.supportsHsdpa = supportsHsdpa;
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

	@Column(name = "psDlTrput100")
	public Float getPsDlTrput100() {
		return psDlTrput100;
	}

	public void setPsDlTrput100(Float psDlTrput100) {
		this.psDlTrput100 = psDlTrput100;
	}

	@Column(name = "psDlTrput95")
	public Float getPsDlTrput95() {
		return psDlTrput95;
	}

	public void setPsDlTrput95(Float psDlTrput95) {
		this.psDlTrput95 = psDlTrput95;
	}

	@Column(name = "psDlTrput98")
	public Float getPsDlTrput98() {
		return psDlTrput98;
	}

	public void setPsDlTrput98(Float psDlTrput98) {
		this.psDlTrput98 = psDlTrput98;
	}

	@Column(name = "maxAttachedSubscribers")
	public Integer getMaxAttachedSubscribers() {
		return maxAttachedSubscribers;
	}

	public void setMaxAttachedSubscribers(Integer maxAttachedSubscribers) {
		this.maxAttachedSubscribers = maxAttachedSubscribers;
	}

	@Column(name = "maxPagCapacity")
	public Integer getMaxPagCapacity() {
		return maxPagCapacity;
	}

	public void setMaxPagCapacity(Integer maxPagCapacity) {
		this.maxPagCapacity = maxPagCapacity;
	}

	@Column(name = "ElementNodeId", length = 100)
	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	public void setDimensioningValues(Integer maxAttachedSubscribers, Integer maxPagCapacity) {
		this.maxAttachedSubscribers = maxAttachedSubscribers;
		this.maxPagCapacity = maxPagCapacity;
	}

	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.SGSN;
	}

	@Column(name = "MAXTHROUGHPUT")
	public Float getMaxThroughput() {
		return maxThroughput;
	}

	public void setMaxThroughput(Float maxThroughput) {
		this.maxThroughput = maxThroughput;
	}

	@Column(name = "MAXNBOFBSCS")
	public Integer getMaxNbOfBscs() {
		return maxNbOfBscs;
	}

	public void setMaxNbOfBscs(Integer maxNbOfBscs) {
		this.maxNbOfBscs = maxNbOfBscs;
	}

	@Column(name = "MAXNBOFRNCS")
	public Integer getMaxNbOfRncs() {
		return maxNbOfRncs;
	}

	public void setMaxNbOfRncs(Integer maxNbOfRncs) {
		this.maxNbOfRncs = maxNbOfRncs;
	}

	@Column(name = "MAXNB2GCELLS")
	public Integer getMaxNb2gCells() {
		return maxNb2gCells;
	}

	public void setMaxNb2gCells(Integer maxNb2gCells) {
		this.maxNb2gCells = maxNb2gCells;
	}

	@Column(name = "MAXNBTRXS")
	public Integer getMaxNbTrxs() {
		return maxNbTrxs;
	}

	public void setMaxNbTrxs(Integer maxNbTrxs) {
		this.maxNbTrxs = maxNbTrxs;
	}

	@Column(name = "MAXNB2GPSSUBSCRIBERS")
	public Integer getMaxNb2gPsSubscribers() {
		return maxNb2gPsSubscribers;
	}

	public void setMaxNb2gPsSubscribers(Integer maxNb2gPsSubscribers) {
		this.maxNb2gPsSubscribers = maxNb2gPsSubscribers;
	}

	@Column(name = "MAXNB2GTHROUGHPUT")
	public Float getMaxNb2gThroughput() {
		return maxNb2gThroughput;
	}

	public void setMaxNb2gThroughput(Float maxNb2gThroughput) {
		this.maxNb2gThroughput = maxNb2gThroughput;
	}

	@Column(name = "MAXNBBCCHSDCCH")
	public Integer getMaxNbBcchSdcch() {
		return maxNbBcchSdcch;
	}

	public void setMaxNbBcchSdcch(Integer maxNbBcchSdcch) {
		this.maxNbBcchSdcch = maxNbBcchSdcch;
	}

	@Column(name = "MAXNBASSIGNEDPDCH")
	public Integer getMaxNbAssignedPdch() {
		return maxNbAssignedPdch;
	}

	public void setMaxNbAssignedPdch(Integer maxNbAssignedPdch) {
		this.maxNbAssignedPdch = maxNbAssignedPdch;
	}

	@Column(name = "MAXNB3GCELLS")
	public Integer getMaxNb3gCells() {
		return maxNb3gCells;
	}

	public void setMaxNb3gCells(Integer maxNb3gCells) {
		this.maxNb3gCells = maxNb3gCells;
	}

	@Column(name = "MAXNB3GPSSUBSCRIBERS")
	public Integer getMaxNb3gPsSubscribers() {
		return maxNb3gPsSubscribers;
	}

	public void setMaxNb3gPsSubscribers(Integer maxNb3gPsSubscribers) {
		this.maxNb3gPsSubscribers = maxNb3gPsSubscribers;
	}

	@Column(name = "MAXNB3GTHROUGHPUT")
	public Float getMaxNb3gThroughput() {
		return maxNb3gThroughput;
	}

	public void setMaxNb3gThroughput(Float maxNb3gThroughput) {
		this.maxNb3gThroughput = maxNb3gThroughput;
	}

	@Column(name = "POOLSGSN")
	public boolean isPoolSgsn() {
		return poolSgsn;
	}

	public void setPoolSgsn(boolean poolSgsn) {
		this.poolSgsn = poolSgsn;
	}

	@Column(name = "GgsnID")
	@XmlIDREF
	public String getGgsn() {
		return this.ggsn;
	}

	public void setGgsn(String ggsn) {
		this.ggsn = ggsn;
	}

	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	@Override
	@Transient
	public Sgsn getNptView() {
		return this;
	}

	public Sgsn copy() {
		Sgsn aNewSGSN = copyView();// new SgsnBean(getVersionId(), sgsnView);

		return aNewSGSN;
	}

	private Sgsn copyView() {

		Sgsn newInstance = (Sgsn) clone();
		newInstance.setVersionId(getVersionId());
		newInstance.setType(getType());
		newInstance.setSite(getSite());
		return newInstance;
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

	public void setSgsnType(String sgsnType) {
		setType(sgsnType);
	}

	@Transient
	@XmlTransient
	public String getSgsnType() {
		return getType();
	}

	public Boolean canRASpreadOverMoreThan1BscRnc() {
		return getCanRASpreadOverMoreThan1BscRnc();
	}

	public void setInsertdate(LocalDateTime insertdate) {
		super.setInsertdate(insertdate);
	}

	public void setChangedate(LocalDateTime changedate) {
		super.setChangedate(changedate);
	}

	@Transient
	public String getOamIp() {
		return "";
	}

	@Transient
	public String getMcc() {
		return "";
	}

	@Transient
	public String getMnc() {
		return "";
	}
 
	public void setProvisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}

	@Transient
	public String getSgsnRaOptPriority() {
		if (this instanceof HybridSgsn)
			return getRaOptPriority() != null ? getRaOptPriority() : "mobility-and-paging";
		return "mobility-and-paging";
	}

	@Transient
	public Boolean getSgsnCanRASpreadOverMoreThan1BscRnc() {
		if (this instanceof HybridSgsn)
			return getCanRASpreadOverMoreThan1BscRnc() != null ? getCanRASpreadOverMoreThan1BscRnc() : false;
		return false;
	}

	@Transient
	public Boolean getSgsnCanBtsOrNodeBCellsHaveDiffRA() {
		if (this instanceof HybridSgsn)
			return getCanBtsOrNodeBCellsHaveDiffRA() != null ? getCanBtsOrNodeBCellsHaveDiffRA() : false;
		return false;
	}

	@Transient
	public Boolean getSgsnMustRAbeSubsetsOfLA() {
		if (this instanceof HybridSgsn)
			return getMustRAbeSubsetsOfLA() != null ? getMustRAbeSubsetsOfLA() : false;
		return false;
	}

}