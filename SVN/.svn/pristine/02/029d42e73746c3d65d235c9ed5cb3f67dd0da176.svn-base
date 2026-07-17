package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */

@Entity
@Table(name = "MSC")
public class Msc extends Node<Msc> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	// Fields
	private Long maxNbBcchSdcch4eachLA;
	private Long maxNbTrx4eachLA;
	private Float laOptAvgNbPagingMessagesPerPch;
	private Long maxNbBcchSdcch;
	private Long maxNbTrxs;
	private String priority1APool;
	private String priority2APool;
	private String priority3APool;
	private String priority4APool;

	// Fields for 3G
	private Boolean supportsHsdpa;

	// FOR OPTIMIZATION Attributes
	private Long maxNb2GCells4eachLA;
	private Long maxNb3GCells4eachLA;

	private Long maxNbCsSubscribers4each2GLA;
	private Long maxNbCsSubscribers4each3GLA;
	private Float maxNbErlangs4each2GLA;
	private Float maxNbErlangs4each3GLA;

	private Long maxNb2GCells;
	private Long maxNb3GCells;

	private Long maxNb2GCsSubscribers;
	private Long maxNb3GCsSubscribers;
	private Float max2GNbErlangs;
	private Float max3GNbErlangs;

	private Long laOptReqNb2GLAinsideNRA;
	private Long laOptReqNb3GLAinsideNRA;
	private Long laOptReqNb2GLAoutsideNRA;
	private Long laOptReqNb3GLAoutsideNRA;

	private Long reqNbOf2GLA;
	private Long reqNbOf3GLA;

	private Long msc2GSAOptMaxNbChanges;
	private Long msc3GSAOptMaxNbChanges;
	private Boolean laOptCan2GLAbeCreatedAndDeleted;
	private Boolean laOptCan3GLAbeCreatedAndDeleted;
	private Long laOptMaxNbChanges4each2GLA;
	private Long laOptMaxNbChanges4each3GLA;

	private Long maxNb2GChanges;
	private Long maxNb3GChanges;

	// Attributes
	private Long maxNbCells4eachLA;
	private Long maxNbCsSubscribers4eachLA;
	private Long maxNbErlangs4eachLA;
	private Long maxNbCells;
	private Long maxNbCsSubscribers;
	private Float maxNbErlangs;
	private String laOptPriority;
	private Long laOptReqNbLAinsideNRA;
	private Long laOptReqNbLAoutsideNRA;
	private Float laOptNbRePagingAttempPerMobile;
	private Boolean canBtsOrNodeBCellsHaveDiffLA;
	private Long mscSAOptMaxNbChanges;
	private Boolean laOptCanLAbeCreatedAndDeleted;
	private Long laOptMaxNbChanges4eachLA;
	private Float laOptMaxCellsPerLA2TolerateHPB;

	private Float trafficScaleFactor42GCells;
	private Float trafficScaleFactor43GCells;
	private String elementNodeId;

	private Integer maxBscs;
	private Integer maxRncs;
	private Integer maxPagingCap;
	private Integer mscBhca;
	private Boolean mscPool;

	public final static String MSC = "msc";

	// Contructors
	/** Default Constructor */
	public Msc() {
 		setNeType(PossibleNodeType.MSC);
 
	}

	/** Minimal Constructor */
	public Msc(String id) {
		this();
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "MscID", nullable = false)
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

	@Column(name = "MscTypeID")
	public String getType() {
		return this.instanceType;
	}

	public void setType(String mscType) {
		this.instanceType = mscType;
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

	@Column(name = "laOptPriority")
	public String getLaOptPriority() {
		return laOptPriority;
	}

	public void setLaOptPriority(String laOptPriority) {
		this.laOptPriority = laOptPriority;
	}

	@Column(name = "laOptReqNbLAinsideNRA")
	public Long getLaOptReqNbLAinsideNRA() {
		if (laOptReqNbLAinsideNRA != null)
			return laOptReqNbLAinsideNRA;
		else
			return 0l;
	}

	public void setLaOptReqNbLAinsideNRA(Long laOptReqNbLAinsideNRA) {
		this.laOptReqNbLAinsideNRA = laOptReqNbLAinsideNRA;
	}

	@Column(name = "laOptReqNbLAoutsideNRA")
	public Long getLaOptReqNbLAoutsideNRA() {
		if (laOptReqNbLAoutsideNRA != null)
			return laOptReqNbLAoutsideNRA;
		else
			return 0l;
	}

	public void setLaOptReqNbLAoutsideNRA(Long laOptReqNbLAoutsideNRA) {
		this.laOptReqNbLAoutsideNRA = laOptReqNbLAoutsideNRA;
	}

	@Column(name = "MaxNbCells4eachLA")
	public Long getMaxNbCells4eachLA() {
		if (maxNbCells4eachLA != null)
			return maxNbCells4eachLA;
		else
			return 0l;
	}

	public void setMaxNbCells4eachLA(Long maxNbCells4eachLA) {
		this.maxNbCells4eachLA = maxNbCells4eachLA;
	}

	@Column(name = "MaxNbCsSubscribers4eachLA")
	public Long getMaxNbCsSubscribers4eachLA() {
		if (maxNbCsSubscribers4eachLA != null)
			return maxNbCsSubscribers4eachLA;
		else
			return 0l;
	}

	public void setMaxNbCsSubscribers4eachLA(Long maxNbCsSubscribers4eachLA) {
		this.maxNbCsSubscribers4eachLA = maxNbCsSubscribers4eachLA;
	}

	@Column(name = "MaxNbErlangs4eachLA")
	public Long getMaxNbErlangs4eachLA() {
		if (maxNbErlangs4eachLA != null)
			return maxNbErlangs4eachLA;
		else
			return 0l;
	}

	public void setMaxNbErlangs4eachLA(Long maxNbErlangs4eachLA) {
		this.maxNbErlangs4eachLA = maxNbErlangs4eachLA;
	}

	@Column(name = "LaOptNbRePagingAttempPerMobile")
	public Float getLaOptNbRePagingAttempPerMobile() {
		if (laOptNbRePagingAttempPerMobile != null)
			return laOptNbRePagingAttempPerMobile;
		else
			return 2f;
	}

	public void setLaOptNbRePagingAttempPerMobile(Float laOptNbRePagingAttempPerMobile) {
		this.laOptNbRePagingAttempPerMobile = laOptNbRePagingAttempPerMobile;
	}

	@Column(name = "CanBtsOrNodeBCellsHaveDiffLA")
	public Boolean getCanBtsOrNodeBCellsHaveDiffLA() {
		return canBtsOrNodeBCellsHaveDiffLA;
	}

	public void setCanBtsOrNodeBCellsHaveDiffLA(Boolean canBtsOrNodeBCellsHaveDiffLA) {
		this.canBtsOrNodeBCellsHaveDiffLA = canBtsOrNodeBCellsHaveDiffLA;
	}

	@Column(name = "MscSAOptMaxNbChanges")
	public Long getMscSAOptMaxNbChanges() {
		if (mscSAOptMaxNbChanges != null)
			return mscSAOptMaxNbChanges;
		else
			return 0l;
	}

	public void setMscSAOptMaxNbChanges(Long mscSAOptMaxNbChanges) {
		this.mscSAOptMaxNbChanges = mscSAOptMaxNbChanges;
	}

	@Column(name = "LaOptCanLAbeCreatedAndDeleted")
	public Boolean getLaOptCanLAbeCreatedAndDeleted() {
		return laOptCanLAbeCreatedAndDeleted;
	}

	public void setLaOptCanLAbeCreatedAndDeleted(Boolean laOptCanLAbeCreatedAndDeleted) {
		this.laOptCanLAbeCreatedAndDeleted = laOptCanLAbeCreatedAndDeleted;
	}

	@Column(name = "mscPool")
	public Boolean getMscPool() {
		return mscPool;
	}

	public void setMscPool(Boolean mscPool) {
		this.mscPool = mscPool;
	}

	@Column(name = "LaOptMaxNbChanges4eachLA")
	public Long getLaOptMaxNbChanges4eachLA() {
		if (laOptMaxNbChanges4eachLA != null)
			return laOptMaxNbChanges4eachLA;
		else
			return 0l;
	}

	public void setLaOptMaxNbChanges4eachLA(Long laOptMaxNbChanges4eachLA) {
		this.laOptMaxNbChanges4eachLA = laOptMaxNbChanges4eachLA;
	}

	@Column(name = "LaOptMaxCellsPerLA2TolerateHPB")
	public Float getLaOptMaxCellsPerLA2TolerateHPB() {
		if (laOptMaxCellsPerLA2TolerateHPB != null)
			return laOptMaxCellsPerLA2TolerateHPB;
		else
			return 0f;
	}

	public void setLaOptMaxCellsPerLA2TolerateHPB(Float laOptMaxCellsPerLA2TolerateHPB) {
		this.laOptMaxCellsPerLA2TolerateHPB = laOptMaxCellsPerLA2TolerateHPB;
	}

	@Column(name = "TrafficScaleFactor42GCells")
	public Float getTrafficScaleFactor42GCells() {
		if (trafficScaleFactor42GCells != null)
			return trafficScaleFactor42GCells;

		return 1f;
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

	public boolean compare(Msc msc) {

		if (msc == null) {
			return false;
		}
		if (id.equals(msc.getId())) {
			return true;
		} else if (msc.getObjectId() != null && objectId != null && objectId.equals(msc.getObjectId())) {
			return true;
		} else if (msc.getName() != null && name != null && name.equals(msc.getName())) {
			return true;
		}
		return false;
	}

	@Column(name = "MaxNb2GCells4eachLA")
	public Long getMaxNb2GCells4eachLA() {
		return maxNb2GCells4eachLA;
	}

	public void setMaxNb2GCells4eachLA(Long maxNb2GCells4eachLA) {
		this.maxNb2GCells4eachLA = maxNb2GCells4eachLA;
	}

	@Column(name = "MaxNb3GCells4eachLA")
	public Long getMaxNb3GCells4eachLA() {
		return maxNb3GCells4eachLA;
	}

	public void setMaxNb3GCells4eachLA(Long maxNb3GCells4eachLA) {
		this.maxNb3GCells4eachLA = maxNb3GCells4eachLA;
	}

	@Column(name = "MaxNbCsSubscribers4each2GLA")
	public Long getMaxNbCsSubscribers4each2GLA() {
		return maxNbCsSubscribers4each2GLA;
	}

	public void setMaxNbCsSubscribers4each2GLA(Long maxNbCsSubscribers4each2GLA) {
		this.maxNbCsSubscribers4each2GLA = maxNbCsSubscribers4each2GLA;
	}

	@Column(name = "MaxNbCsSubscribers4each3GLA")
	public Long getMaxNbCsSubscribers4each3GLA() {
		return maxNbCsSubscribers4each3GLA;
	}

	public void setMaxNbCsSubscribers4each3GLA(Long maxNbCsSubscribers4each3GLA) {
		this.maxNbCsSubscribers4each3GLA = maxNbCsSubscribers4each3GLA;
	}

	@Column(name = "MaxNbErlangs4each2GLA")
	public Float getMaxNbErlangs4each2GLA() {
		return maxNbErlangs4each2GLA;
	}

	public void setMaxNbErlangs4each2GLA(Float maxNbErlangs4each2GLA) {
		this.maxNbErlangs4each2GLA = maxNbErlangs4each2GLA;
	}

	@Column(name = "MaxNbErlangs4each3GLA")
	public Float getMaxNbErlangs4each3GLA() {
		return maxNbErlangs4each3GLA;
	}

	public void setMaxNbErlangs4each3GLA(Float maxNbErlangs4each3GLA) {
		this.maxNbErlangs4each3GLA = maxNbErlangs4each3GLA;
	}

	@Column(name = "MaxNb2GCells")
	public Long getMaxNb2GCells() {
		return maxNb2GCells;
	}

	public void setMaxNb2GCells(Long maxNb2GCells) {
		this.maxNb2GCells = maxNb2GCells;
	}

	@Column(name = "MaxNb3GCells")
	public Long getMaxNb3GCells() {
		return maxNb3GCells;
	}

	public void setMaxNb3GCells(Long maxNb3GCells) {
		this.maxNb3GCells = maxNb3GCells;
	}

	@Column(name = "MaxNb2GCsSubscribers")
	public Long getMaxNb2GCsSubscribers() {
		return maxNb2GCsSubscribers;
	}

	public void setMaxNb2GCsSubscribers(Long maxNb2GCsSubscribers) {
		this.maxNb2GCsSubscribers = maxNb2GCsSubscribers;
	}

	@Column(name = "MaxNb3GCsSubscribers")
	public Long getMaxNb3GCsSubscribers() {
		return maxNb3GCsSubscribers;
	}

	public void setMaxNb3GCsSubscribers(Long maxNb3GCsSubscribers) {
		this.maxNb3GCsSubscribers = maxNb3GCsSubscribers;
	}

	@Column(name = "Max2GNbErlangs")
	public Float getMax2GNbErlangs() {
		return max2GNbErlangs;
	}

	public void setMax2GNbErlangs(Float max2gNbErlangs) {
		max2GNbErlangs = max2gNbErlangs;
	}

	@Column(name = "Max3GNbErlangs")
	public Float getMax3GNbErlangs() {
		return max3GNbErlangs;
	}

	public void setMax3GNbErlangs(Float max3gNbErlangs) {
		max3GNbErlangs = max3gNbErlangs;
	}

	@Column(name = "LaOptReqNb2GLAinsideNRA")
	public Long getLaOptReqNb2GLAinsideNRA() {
		return laOptReqNb2GLAinsideNRA;
	}

	public void setLaOptReqNb2GLAinsideNRA(Long laOptReqNb2GLAinsideNRA) {
		this.laOptReqNb2GLAinsideNRA = laOptReqNb2GLAinsideNRA;
	}

	@Column(name = "LaOptReqNb3GLAinsideNRA")
	public Long getLaOptReqNb3GLAinsideNRA() {
		return laOptReqNb3GLAinsideNRA;
	}

	public void setLaOptReqNb3GLAinsideNRA(Long laOptReqNb3GLAinsideNRA) {
		this.laOptReqNb3GLAinsideNRA = laOptReqNb3GLAinsideNRA;
	}

	@Column(name = "LaOptReqNb2GLAoutsideNRA")
	public Long getLaOptReqNb2GLAoutsideNRA() {
		return laOptReqNb2GLAoutsideNRA;
	}

	public void setLaOptReqNb2GLAoutsideNRA(Long laOptReqNb2GLAoutsideNRA) {
		this.laOptReqNb2GLAoutsideNRA = laOptReqNb2GLAoutsideNRA;
	}

	@Column(name = "LaOptReqNb3GLAoutsideNRA")
	public Long getLaOptReqNb3GLAoutsideNRA() {
		return laOptReqNb3GLAoutsideNRA;
	}

	public void setLaOptReqNb3GLAoutsideNRA(Long laOptReqNb3GLAoutsideNRA) {
		this.laOptReqNb3GLAoutsideNRA = laOptReqNb3GLAoutsideNRA;
	}

	@Column(name = "ReqNbOf2GLA")
	public Long getReqNbOf2GLA() {
		return reqNbOf2GLA;
	}

	public void setReqNbOf2GLA(Long reqNbOf2GLA) {
		this.reqNbOf2GLA = reqNbOf2GLA;
	}

	@Column(name = "ReqNbOf3GLA")
	public Long getReqNbOf3GLA() {
		return reqNbOf3GLA;
	}

	public void setReqNbOf3GLA(Long reqNbOf3GLA) {
		this.reqNbOf3GLA = reqNbOf3GLA;
	}

	@Column(name = "Msc2GSAOptMaxNbChanges")
	public Long getMsc2GSAOptMaxNbChanges() {
		return msc2GSAOptMaxNbChanges;
	}

	public void setMsc2GSAOptMaxNbChanges(Long msc2gsaOptMaxNbChanges) {
		msc2GSAOptMaxNbChanges = msc2gsaOptMaxNbChanges;
	}

	@Column(name = "Msc3GSAOptMaxNbChanges")
	public Long getMsc3GSAOptMaxNbChanges() {
		return msc3GSAOptMaxNbChanges;
	}

	public void setMsc3GSAOptMaxNbChanges(Long msc3gsaOptMaxNbChanges) {
		msc3GSAOptMaxNbChanges = msc3gsaOptMaxNbChanges;
	}

	@Column(name = "LaOptCan2GLAbeCreatedDeleted")
	public Boolean getLaOptCan2GLAbeCreatedAndDeleted() {
		return laOptCan2GLAbeCreatedAndDeleted;
	}

	public void setLaOptCan2GLAbeCreatedAndDeleted(Boolean laOptCan2GLAbeCreatedAndDeleted) {
		this.laOptCan2GLAbeCreatedAndDeleted = laOptCan2GLAbeCreatedAndDeleted;
	}

	@Column(name = "LaOptCan3GLAbeCreatedDeleted")
	public Boolean getLaOptCan3GLAbeCreatedAndDeleted() {
		return laOptCan3GLAbeCreatedAndDeleted;
	}

	public void setLaOptCan3GLAbeCreatedAndDeleted(Boolean laOptCan3GLAbeCreatedAndDeleted) {
		this.laOptCan3GLAbeCreatedAndDeleted = laOptCan3GLAbeCreatedAndDeleted;
	}

	@Column(name = "LaOptMaxNbChanges4each2GLA")
	public Long getLaOptMaxNbChanges4each2GLA() {
		return laOptMaxNbChanges4each2GLA;
	}

	public void setLaOptMaxNbChanges4each2GLA(Long laOptMaxNbChanges4each2GLA) {
		this.laOptMaxNbChanges4each2GLA = laOptMaxNbChanges4each2GLA;
	}

	@Column(name = "LaOptMaxNbChanges4each3GLA")
	public Long getLaOptMaxNbChanges4each3GLA() {
		return laOptMaxNbChanges4each3GLA;
	}

	public void setLaOptMaxNbChanges4each3GLA(Long laOptMaxNbChanges4each3GLA) {
		this.laOptMaxNbChanges4each3GLA = laOptMaxNbChanges4each3GLA;
	}

	@Column(name = "MaxNbBcchSdcch4eachLA")
	public Long getMaxNbBcchSdcch4eachLA() {
		return maxNbBcchSdcch4eachLA;
	}

	public void setMaxNbBcchSdcch4eachLA(Long maxNbBcchSdcch4eachLA) {
		this.maxNbBcchSdcch4eachLA = maxNbBcchSdcch4eachLA;
	}

	@Column(name = "MaxNbTrx4eachLA")
	public Long getMaxNbTrx4eachLA() {
		return maxNbTrx4eachLA;
	}

	public void setMaxNbTrx4eachLA(Long maxNbTrx4eachLA) {
		this.maxNbTrx4eachLA = maxNbTrx4eachLA;
	}

	@Column(name = "LaOptAvgNbPagingMessagesPerPch")
	public Float getLaOptAvgNbPagingMessagesPerPch() {
		if (laOptAvgNbPagingMessagesPerPch != null)
			return laOptAvgNbPagingMessagesPerPch;
		else
			return 0f;
	}

	public void setLaOptAvgNbPagingMessagesPerPch(Float laOptAvgNbPagingMessagesPerPch) {
		this.laOptAvgNbPagingMessagesPerPch = laOptAvgNbPagingMessagesPerPch;
	}

	@Column(name = "MaxNbBcchSdcch")
	public Long getMaxNbBcchSdcch() {
		return maxNbBcchSdcch;
	}

	public void setMaxNbBcchSdcch(Long maxNbBcchSdcch) {
		this.maxNbBcchSdcch = maxNbBcchSdcch;
	}

	@Column(name = "MaxNbTrxs")
	public Long getMaxNbTrxs() {
		return maxNbTrxs;
	}

	public void setMaxNbTrxs(Long maxNbTrxs) {
		this.maxNbTrxs = maxNbTrxs;
	}

	@Column(name = "Priority1APool")
	public String getPriority1APool() {
		return priority1APool;
	}

	public void setPriority1APool(String priority1aPool) {
		priority1APool = priority1aPool;
	}

	@Column(name = "Priority2APool")
	public String getPriority2APool() {
		return priority2APool;
	}

	public void setPriority2APool(String priority2aPool) {
		priority2APool = priority2aPool;
	}

	@Column(name = "Priority3APool")
	public String getPriority3APool() {
		return priority3APool;
	}

	public void setPriority3APool(String priority3aPool) {
		priority3APool = priority3aPool;
	}

	@Column(name = "Priority4APool")
	public String getPriority4APool() {
		return priority4APool;
	}

	public void setPriority4APool(String priority4aPool) {
		priority4APool = priority4aPool;
	}

	@Column(name = "SupportsHsdpa")
	public Boolean getSupportsHsdpa() {
		return supportsHsdpa;
	}

	public void setSupportsHsdpa(Boolean supportsHsdpa) {
		this.supportsHsdpa = supportsHsdpa;
	}

	@Column(name = "ElementNodeId", length = 100)
	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	@Transient
	public Long getMaxNb2GChanges() {
		return maxNb2GChanges;
	}

	public void setMaxNb2GChanges(Long maxNb2GChanges) {
		this.maxNb2GChanges = maxNb2GChanges;
	}

	@Transient
	public Long getMaxNb3GChanges() {
		return maxNb3GChanges;
	}

	public void setMaxNb3GChanges(Long maxNb3GChanges) {
		this.maxNb3GChanges = maxNb3GChanges;
	}

	@Transient
	public PointElementType getFollowedElmentType() {
		return PointElementType.MSC;
	}

	@Column(name = "maxBscs")
	public Integer getMaxBscs() {
		return maxBscs;
	}

	public void setMaxBscs(Integer maxBscs) {
		this.maxBscs = maxBscs;
	}

	@Column(name = "maxRncs")
	public Integer getMaxRncs() {
		return maxRncs;
	}

	public void setMaxRncs(Integer maxRncs) {
		this.maxRncs = maxRncs;
	}

	@Column(name = "maxPagingCap")
	public Integer getMaxPagingCap() {
		return maxPagingCap;
	}

	public void setMaxPagingCap(Integer maxPagingCap) {
		this.maxPagingCap = maxPagingCap;
	}

	@Column(name = "mscBhca")
	public Integer getMscBhca() {
		return mscBhca;
	}

	public void setMscBhca(Integer mscBhca) {
		this.mscBhca = mscBhca;
	}

	/**
	 * Update Dimensioning Values
	 */
	public void setDimensioningAttributes(Msc msc) {
		this.maxNbErlangs = msc.getMaxNbErlangs();
		this.maxNbCsSubscribers = msc.getMaxNbCsSubscribers();
		this.maxBscs = msc.getMaxBscs();
		this.maxRncs = msc.getMaxRncs();
		this.maxPagingCap = msc.getMaxPagingCap();
		this.mscBhca = msc.getMscBhca();

		this.max2GNbErlangs = msc.getMax2GNbErlangs();
		this.maxNb2GCells = msc.getMaxNb2GCells();
		this.maxNb2GCsSubscribers = msc.getMaxNb2GCsSubscribers();
		this.maxNbBcchSdcch = msc.getMaxNbBcchSdcch();
		this.maxNbTrxs = msc.getMaxNbTrxs();
		this.maxNbErlangs4each2GLA = msc.getMaxNbErlangs4each2GLA();
		this.maxNb2GCells4eachLA = msc.getMaxNb2GCells4eachLA();
		this.maxNbCsSubscribers4each2GLA = msc.getMaxNbCsSubscribers4each2GLA();
		this.maxNbBcchSdcch4eachLA = msc.getMaxNbBcchSdcch4eachLA();
		this.maxNbTrx4eachLA = msc.getMaxNbTrx4eachLA();

		this.max3GNbErlangs = msc.getMax3GNbErlangs();
		this.maxNb3GCells = msc.getMaxNb3GCells();
		this.maxNb3GCsSubscribers = msc.getMaxNb3GCsSubscribers();
		this.maxNbErlangs4each3GLA = msc.getMaxNbErlangs4each3GLA();
		this.maxNb3GCells4eachLA = msc.getMaxNb3GCells4eachLA();
		this.maxNbCsSubscribers4each3GLA = msc.getMaxNbCsSubscribers4each3GLA();
	}

	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	@Override
	@Transient
	public Msc getNptView() {
		return this;
	}

	public Msc copy() {
		Msc aNewMSC = copyView();
 		if (getSite() != null)
			aNewMSC.setSite(getSite()); 

		// copyConfigurationToNewNode(aNewMSC);
		return aNewMSC;
	}

	private Msc copyView() {
		Msc newInstance = new Msc();
		copyNodeProperties(newInstance);
		newInstance.setVersionId(getVersionId());
		newInstance.setType(getType());
		newInstance.setSite(getSite());
		newInstance.setMaxNbBcchSdcch4eachLA(maxNbBcchSdcch4eachLA);
		newInstance.setMaxNbTrx4eachLA(maxNbTrx4eachLA);
		newInstance.setLaOptAvgNbPagingMessagesPerPch(laOptAvgNbPagingMessagesPerPch);
		newInstance.setMaxNbBcchSdcch(maxNbBcchSdcch);
		newInstance.setMaxNbTrxs(maxNbTrxs);
		newInstance.setPriority1APool(getPriority1APool());
		newInstance.setPriority2APool(getPriority2APool());
		newInstance.setPriority3APool(getPriority3APool());
		newInstance.setPriority4APool(getPriority4APool());
		newInstance.setSupportsHsdpa(supportsHsdpa);
		newInstance.setMaxNb2GCells4eachLA(maxNb2GCells4eachLA);
		newInstance.setMaxNb3GCells4eachLA(maxNb3GCells4eachLA);
		newInstance.setMaxNbCsSubscribers4each2GLA(maxNbCsSubscribers4each2GLA);
		newInstance.setMaxNbCsSubscribers4each3GLA(maxNbCsSubscribers4each3GLA);
		newInstance.setMaxNbErlangs4each2GLA(maxNbErlangs4each2GLA);
		newInstance.setMaxNbErlangs4each3GLA(maxNbErlangs4each3GLA);
		newInstance.setMaxNb2GCells(maxNb2GCells);
		newInstance.setMaxNb3GCells(maxNb3GCells);
		newInstance.setMaxNb2GCsSubscribers(maxNb2GCsSubscribers);
		newInstance.setMaxNb3GCsSubscribers(maxNb3GCsSubscribers);
		newInstance.setMax2GNbErlangs(getMax2GNbErlangs());
		newInstance.setMax3GNbErlangs(getMax3GNbErlangs());
		newInstance.setLaOptReqNb2GLAinsideNRA(laOptReqNb2GLAinsideNRA);
		newInstance.setLaOptReqNb3GLAinsideNRA(laOptReqNb3GLAinsideNRA);
		newInstance.setLaOptReqNb2GLAoutsideNRA(laOptReqNb2GLAoutsideNRA);
		newInstance.setLaOptReqNb3GLAoutsideNRA(laOptReqNb3GLAoutsideNRA);
		newInstance.setReqNbOf2GLA(reqNbOf2GLA);
		newInstance.setReqNbOf3GLA(reqNbOf3GLA);
		newInstance.setMsc2GSAOptMaxNbChanges(getMsc2GSAOptMaxNbChanges());
		newInstance.setMsc3GSAOptMaxNbChanges(getMsc3GSAOptMaxNbChanges());
		newInstance.setLaOptCan2GLAbeCreatedAndDeleted(laOptCan2GLAbeCreatedAndDeleted);
		newInstance.setLaOptCan3GLAbeCreatedAndDeleted(laOptCan3GLAbeCreatedAndDeleted);
		newInstance.setLaOptMaxNbChanges4each2GLA(laOptMaxNbChanges4each2GLA);
		newInstance.setLaOptMaxNbChanges4each3GLA(laOptMaxNbChanges4each3GLA);
		newInstance.setMaxNb2GChanges(maxNb2GChanges);
		newInstance.setMaxNb3GChanges(maxNb3GChanges);
		newInstance.setMaxNbCells4eachLA(maxNbCells4eachLA);
		newInstance.setMaxNbCsSubscribers4eachLA(maxNbCsSubscribers4eachLA);
		newInstance.setMaxNbErlangs4eachLA(maxNbErlangs4eachLA);
		newInstance.setMaxNbCells(maxNbCells);
		newInstance.setMaxNbCsSubscribers(maxNbCsSubscribers);
		newInstance.setMaxNbErlangs(maxNbErlangs);
		newInstance.setLaOptPriority(laOptPriority);
		newInstance.setLaOptReqNbLAinsideNRA(laOptReqNbLAinsideNRA);
		newInstance.setLaOptReqNbLAoutsideNRA(laOptReqNbLAoutsideNRA);
		newInstance.setLaOptNbRePagingAttempPerMobile(laOptNbRePagingAttempPerMobile);
		newInstance.setCanBtsOrNodeBCellsHaveDiffLA(canBtsOrNodeBCellsHaveDiffLA);
		newInstance.setMscSAOptMaxNbChanges(mscSAOptMaxNbChanges);
		newInstance.setLaOptCanLAbeCreatedAndDeleted(laOptCanLAbeCreatedAndDeleted);
		newInstance.setLaOptMaxNbChanges4eachLA(laOptMaxNbChanges4eachLA);
		newInstance.setLaOptMaxCellsPerLA2TolerateHPB(laOptMaxCellsPerLA2TolerateHPB);
		newInstance.setTrafficScaleFactor42GCells(trafficScaleFactor42GCells);
		newInstance.setTrafficScaleFactor43GCells(trafficScaleFactor43GCells);
		newInstance.setElementNodeId(elementNodeId);
		newInstance.setMaxBscs(maxBscs);
		newInstance.setMaxRncs(maxRncs);
		newInstance.setMaxPagingCap(maxPagingCap);
		newInstance.setMscBhca(mscBhca);
		newInstance.setMscPool(mscPool);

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

	public void setMscType(String mscType) {
		setType(mscType);
	}

	@Transient
	@XmlTransient
	public String getMscType() {
		return getType();
	}

	@Transient
	public Long getMscLaOptMaxNbChanges4each2GLA() {

		if (this instanceof HybridMsc) {

			if (getLaOptMaxNbChanges4each2GLA() != null)
				return getLaOptMaxNbChanges4each2GLA().longValue();
			else
				return 0l;
		}
		return 0l;
	}

	@Transient
	public Long getMscLaOptMaxNbChanges4each3GLA() {

		if (this instanceof HybridMsc) {

			if (getLaOptMaxNbChanges4each3GLA() != null)
				return getLaOptMaxNbChanges4each3GLA().longValue();
			else
				return 0l;
		}
		return 0l;
	}

	@Transient
	public Boolean getMscLaOptCan2GLAbeCreatedAndDeleted() {

		if (this instanceof HybridMsc) {

			if (getLaOptCan2GLAbeCreatedAndDeleted() != null)
				return getLaOptCan2GLAbeCreatedAndDeleted();
			else
				return false;
		}
		return false;
	}

	@Transient
	public Boolean getMscLaOptCan3GLAbeCreatedAndDeleted() {

		if (this instanceof HybridMsc) {

			if (getLaOptCan3GLAbeCreatedAndDeleted() != null)
				return getLaOptCan3GLAbeCreatedAndDeleted();
			else
				return false;
		}
		return false;
	}

	@Transient
	public Long getMscLaOptReqNb2GLAinsideNRA() {

		if (this instanceof HybridMsc) {

			if (getLaOptReqNb2GLAinsideNRA() != null)
				return getLaOptReqNb2GLAinsideNRA().longValue();
			else
				return 0l;
		}
		return 0l;
	}

	@Transient
	public Long getMscLaOptReqNb3GLAinsideNRA() {

		if (this instanceof HybridMsc) {

			if (getLaOptReqNb3GLAinsideNRA() != null)
				return getLaOptReqNb3GLAinsideNRA().longValue();
			else
				return 0l;
		}
		return 0l;
	}

	@Transient
	public Long getMscLaOptReqNb2GLAoutsideNRA() {
		if (this instanceof HybridMsc) {

			if (getLaOptReqNb2GLAoutsideNRA() != null)
				return getLaOptReqNb2GLAoutsideNRA().longValue();
			else
				return 0l;
		}
		return 0l;
	}

	@Transient
	public Long getMscLaOptReqNb3GLAoutsideNRA() {

		if (this instanceof HybridMsc) {

			if (getLaOptReqNb3GLAoutsideNRA() != null)
				return getLaOptReqNb3GLAoutsideNRA().longValue();
			else
				return 0l;
		}
		return 0l;
	}

	@Transient
	public Long getMscMsc2GSAOptMaxNbChanges() {

		if (this instanceof HybridMsc) {

			if (getMsc2GSAOptMaxNbChanges() != null)
				return getMsc2GSAOptMaxNbChanges().longValue();
			else
				return 0l;
		}
		return 0l;
	}

	@Transient
	public Long getMscMsc3GSAOptMaxNbChanges() {

		if (this instanceof HybridMsc) {

			if (getMsc3GSAOptMaxNbChanges() != null)
				return getMsc3GSAOptMaxNbChanges().longValue();
			else
				return 0l;
		}
		return 0l;

	}

	@Transient
	public String getMscLaOptPriority() {

		if (this instanceof HybridMsc) {
			if (getLaOptPriority() != null)
				return getLaOptPriority();
			else
				return "mobility-and-paging";
		} else
			return "mobility-and-paging";
	}

	@Transient
	public boolean getMscCanBtsOrNodeBCellsHaveDiffLA() {

		if (this instanceof HybridMsc) {

			if (getCanBtsOrNodeBCellsHaveDiffLA() != null)
				return getCanBtsOrNodeBCellsHaveDiffLA();
			else
				return false;
		}
		return false;
	}

	@Transient
	public boolean getMscLaOptCanLAbeCreatedAndDeleted() {

		if (this instanceof HybridMsc) {

			if (getLaOptCanLAbeCreatedAndDeleted() != null)
				return getLaOptCanLAbeCreatedAndDeleted();
			else
				return false;
		}
		return false;
	}

	@Transient
	public Long getMscReqNbOf2GLA() {

		if (this instanceof HybridMsc) {

			if (getReqNbOf2GLA() != null)
				return getReqNbOf2GLA().longValue();
			else
				return 0l;
		}
		return 0l;
	}

	@Transient
	public Long getMscReqNbOf3GLA() {

		if (this instanceof HybridMsc) {

			if (getReqNbOf3GLA() != null)
				return getReqNbOf3GLA().longValue();
			else
				return 0l;
		}
		return 0l;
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

	public void setProvisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}

	public void setDimensioningAttributesValues(Msc newMscBean) {
		setDimensioningAttributes(newMscBean);
	}

	@Transient
	public float getMscLaOptAvgNbPagingMessagesPerPch() {
		return getLaOptAvgNbPagingMessagesPerPch();
	}

	@Transient
	public Long getMscMaxNbTrx4eachLA() {
		return getMaxNbTrx4eachLA();
	}

	@Transient
	public Long getMscMaxNbBcchSdcch4eachLA() {
		return getMaxNbBcchSdcch4eachLA();
	}

	@Transient
	public Long getMscMaxNbBcchSdcch() {
		return getMaxNbBcchSdcch();
	}

	@Transient
	public Long getMscMaxNbCells() {
		return getMaxNbCells();
	}

	@Transient
	public Long getMscMaxNbTrxs() {
		return getMaxNbTrxs();
	}

	@Transient
	public Long getMscMaxNbCsSubscribers() {
		return getMaxNbCsSubscribers();
	}

	@Transient
	public Float getMscMaxNbErlangs() {
		return getMaxNbErlangs();
	}

}
