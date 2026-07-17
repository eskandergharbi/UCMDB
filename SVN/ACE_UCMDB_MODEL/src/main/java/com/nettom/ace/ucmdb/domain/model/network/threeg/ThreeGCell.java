package com.nettom.ace.ucmdb.domain.model.network.threeg;

import java.time.LocalDateTime;
import java.util.TreeMap;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.network.Cell;
import com.nettom.ace.ucmdb.domain.model.network.CellBeanBase;
import com.nettom.ace.ucmdb.domain.model.network.NodeCapacityProvider;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvThreeGCell;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */

@Entity
@Table(name = "THREEGCELL")
@PrimaryKeyJoinColumn(name = "CELLID", referencedColumnName = "CELLID")
public class ThreeGCell extends Cell implements NptObject<ThreeGCell>, CellBeanBase, NodeCapacityProvider {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	private Float nbControlCE4ReverseLookup;
	private Long maxNbHsdpsUsersPerTTI;
	private Float maxHsdpaUserPower;
	private Float maxTransmissionPower;
	private String nameWithinParent;
	private Float pagingCapacity;
	private Boolean supportsHspda;

	private Long nbSimActiveHsdpaCodes100;
	private Long nbSimActiveHsdpaCodes95;
	private Long nbSimActiveHsdpaCodes98;
	private Long nbSimCsUsers100;
	private Long nbSimCsUsers95;
	private Long nbSimCsUsers98;
	private Long nbSimHsdpaUsers100;
	private Long nbSimHsdpaUsers95;
	private Long nbSimHsdpaUsers98;
	private Long nbSimUmtsPsUsers100;
	private Long nbSimUmtsPsUsers95;
	private Long nbSimUmtsPsUsers98;
	private Long nbSimUsers100;
	private Long nbSimUsers95;
	private Long nbSimUsers98;
	private String allQoSResults;
	private Float avgCellTrput;
	private Float maxHsdpaTrput100;
	private Float maxHsdpaTrput95;
	private Float maxHsdpaTrput98;
	private Boolean simulationStable;
	private Float nbErlangAverage;
	private Integer pscrambcode;
//	private Boolean hsdpaEnabled;
	private Boolean hsupaEnabled;
	private Boolean qam64Enabled;
	private Boolean dtxEnabled;
	private Boolean mimoEnabled;
	private String mimoConfiguration;

	private String frequencyBand;// Band
	private transient TreeMap<String, ThreeGCarrier> threegCarrierMap = new TreeMap<String, ThreeGCarrier>();

	/** Minimal Constructor */
	public ThreeGCell() {
		super();
	}

	/** Default Constructor */
	public ThreeGCell(String id) {
		super(id);
	}

//	// Property accessors
//	@Id
//	@Column(name = "CellID", nullable = false)
//	public String getId() {
//		return this.id;
//	}
//	
//	public void setId(String id) {
//		this.id = id;
//	}

	@Column(name = "LacID")
	@XmlIDREF
	public String getThreeGLocationArea() {
		return this.locationArea;
	}

	public void setThreeGLocationArea(String locationArea) {
		this.locationArea = locationArea;
	}

	@Column(name = "SacID")
	@XmlIDREF
	public String getServiceArea() {
		return this.serviceArea;
	}

	public void setServiceArea(String serviceArea) {
		this.serviceArea = serviceArea;
	}

	@Column(name = "RacID")
	@XmlIDREF
	public String getThreeGRoutingArea() {
		return this.routingArea;
	}

	public void setThreeGRoutingArea(String routingArea) {
		this.routingArea = routingArea;
	}

	@Column(name = "UraID")
	@XmlIDREF
	public String getRegistrationArea() {
		return this.registrationArea;
	}

	public void setRegistrationArea(String registrationArea) {
		this.registrationArea = registrationArea;
	}

	@Column(name = "NodeBID")
	@XmlIDREF
	public String getNodeB() {
		return this.btsOrNodeB;
	}

	public void setNodeB(String nodeB) {
		this.btsOrNodeB = nodeB;
	}

	@Column(name = "Name", length = 100)
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "ObjectID")
	public String getObjectId() {
		return this.objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "OldLac", length = 100)
	public String getOldLocationArea() {
		return oldLocationArea;
	}

	public void setOldLocationArea(String oldLocationArea) {
		this.oldLocationArea = oldLocationArea;
	}

	@Column(name = "OldRac", length = 100)
	public String getOldRoutingArea() {
		return oldRoutingArea;
	}

	public void setOldRoutingArea(String oldRoutingArea) {
		this.oldRoutingArea = oldRoutingArea;
	}

	@Column(name = "NbControlCE4ReverseLookup")
	public Float getNbControlCE4ReverseLookup() {
		return nbControlCE4ReverseLookup;
	}

	public void setNbControlCE4ReverseLookup(Float nbControlCE4ReverseLookup) {
		this.nbControlCE4ReverseLookup = nbControlCE4ReverseLookup;
	}

	@Column(name = "MaxNbHsdpsUsersPerTTI")
	public Long getMaxNbHsdpsUsersPerTTI() {
		return maxNbHsdpsUsersPerTTI;
	}

	public void setMaxNbHsdpsUsersPerTTI(Long maxNbHsdpsUsersPerTTI) {
		this.maxNbHsdpsUsersPerTTI = maxNbHsdpsUsersPerTTI;
	}

	@Column(name = "MaxHsdpaUserPower")
	public Float getMaxHsdpaUserPower() {
		return maxHsdpaUserPower;
	}

	public void setMaxHsdpaUserPower(Float maxHsdpaUserPower) {
		this.maxHsdpaUserPower = maxHsdpaUserPower;
	}

	@Column(name = "MaxTransmissionPower")
	public Float getMaxTransmissionPower() {
		return maxTransmissionPower;
	}

	public void setMaxTransmissionPower(Float maxTransmissionPower) {
		this.maxTransmissionPower = maxTransmissionPower;
	}

	@Column(name = "NameWithinParent")
	public String getNameWithinParent() {
		return nameWithinParent;
	}

	public void setNameWithinParent(String nameWithinParent) {
		this.nameWithinParent = nameWithinParent;
	}

	@Column(name = "PagingCapacity")
	public Float getPagingCapacity() {
		if (pagingCapacity != null)
			return pagingCapacity;

		else
			return 0f;
	}

	public void setPagingCapacity(Float pagingCapacity) {
		this.pagingCapacity = pagingCapacity;
	}

	@Column(name = "SupportsHspda")
	public Boolean getSupportsHspda() {
		if (supportsHspda != null)
			return supportsHspda;
		return false;
	}

	public void setSupportsHspda(Boolean supportsHspda) {
		this.supportsHspda = supportsHspda;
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

	public void setNbSimUmtsPsUsers100(Long nbSimUumtsPsUsers100) {
		this.nbSimUmtsPsUsers100 = nbSimUumtsPsUsers100;
	}

	@Column(name = "nbSimUmtsPsUsers95")
	public Long getNbSimUmtsPsUsers95() {
		return nbSimUmtsPsUsers95;
	}

	public void setNbSimUmtsPsUsers95(Long nbSimUumtsPsUsers95) {
		this.nbSimUmtsPsUsers95 = nbSimUumtsPsUsers95;
	}

	@Column(name = "nbSimUmtsPsUsers98")
	public Long getNbSimUmtsPsUsers98() {
		return nbSimUmtsPsUsers98;
	}

	public void setNbSimUmtsPsUsers98(Long nbSimUumtsPsUsers98) {
		this.nbSimUmtsPsUsers98 = nbSimUumtsPsUsers98;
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

	@Column(name = "allQoSResults")
	public String getAllQoSResults() {
		return allQoSResults;
	}

	public void setAllQoSResults(String allQoSResults) {
		this.allQoSResults = allQoSResults;
	}

	@Column(name = "avgCellTrput")
	public Float getAvgCellTrput() {
		return avgCellTrput;
	}

	public void setAvgCellTrput(Float avgCellTrput) {
		this.avgCellTrput = avgCellTrput;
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

	@Column(name = "simulationStable")
	public Boolean getSimulationStable() {
		return simulationStable;
	}

	public void setSimulationStable(Boolean simulationStable) {
		this.simulationStable = simulationStable;
	}

	@Column(name = "NbErlangAverage")
	public Float getNbErlangAverage() {
		return nbErlangAverage;
	}

	public void setNbErlangAverage(Float nbErlangAverage) {
		this.nbErlangAverage = nbErlangAverage;
	}

	@Column(name = "InNRA")
	public Boolean isInNRA() {
		return inNRA;
	}

	public void setInNRA(Boolean inNRA) {
		this.inNRA = inNRA;
	}

	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

	@Column(name = "SCRAMBLINGCODE")
	public Integer getPscrambcode() {
		return pscrambcode;
	}

	public void setPscrambcode(Integer pscrambcode) {
		this.pscrambcode = pscrambcode;
	}

	@Column(name = "HSUPAENABLED")
	public Boolean getHsupaEnabled() {
		if (hsupaEnabled != null)
			return hsupaEnabled;
		return false;
	}

	public void setHsupaEnabled(Boolean hsupaEnabled) {
		this.hsupaEnabled = hsupaEnabled;
	}

	@Column(name = "QAM64ENABLED")
	public Boolean getQam64Enabled() {
		if (qam64Enabled != null)
			return qam64Enabled;
		return false;
	}

	public void setQam64Enabled(Boolean qam64Enabled) {
		this.qam64Enabled = qam64Enabled;
	}

	@Column(name = "DTXENABLED")
	public Boolean getDtxEnabled() {
		if (dtxEnabled != null)
			return dtxEnabled;
		return false;
	}

	public void setDtxEnabled(Boolean dtxEnabled) {
		this.dtxEnabled = dtxEnabled;
	}

	@Column(name = "MIMOENABLED")
	public Boolean getMimoEnabled() {
		if (mimoEnabled != null)
			return mimoEnabled;
		return false;
	}

	public void setMimoEnabled(Boolean mimoEnabled) {
		this.mimoEnabled = mimoEnabled;
	}

	@Column(name = "MIMOCONFIGURATION")
	public String getMimoConfiguration() {
		return mimoConfiguration;
	}

	public void setMimoConfiguration(String mimoConfiguration) {
		this.mimoConfiguration = mimoConfiguration;
	}

	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.ThreeGCell;
	}

	@Column(name = "frequencyBand")
	@XmlIDREF
	public String getFrequencyBand() {
		return frequencyBand;
	}

	public void setFrequencyBand(String frequencyBand) {
		this.frequencyBand = frequencyBand;
	}

	@Transient
	@XmlTransient
	public String getNodeBBean() {
		return getNodeB();
	}

	public void setNodeBBean(String nodeBBean) {
		setNodeB(nodeBBean);
	}

	@Transient
	public String getCellId() {
		return getID_NPT();
	}

	@Override
	@Transient
	public String getID_NPT() {

		return getId();
	}

	@Override
	@Transient
	public ThreeGCell getNptView() {
		return this;
	}

	@Transient
	public Boolean isSupportsHspda() {
		return getSupportsHspda();
	}

	@Override
	@Transient
	public Float getErlangMaxCapacity() {
		return null;
	}

	@Override
	@Transient
	public Float getThPtULMaxCapacity() {
		return null;
	}

	@Override
	@Transient
	public Float getThPtDLMaxCapacity() {
		return null;
	}

	@Override
	@Transient
	public String getNptName() {
		return getName();
	}

	public void setInsertdate(LocalDateTime insertdate) {
		super.setInsertdate(insertdate);
	}

	@Override
	public void setInsertBy(String insertBy) {
		super.setInsertBy(insertBy);
	}

	public void setChangedate(LocalDateTime changedate) {
		super.setChangedate(changedate);
	}

	@Override
	public void setChangedby(String changedby) {
		super.setChangedby(changedby);
	}
	
	public ThreeGCell toThreeGCell(InvThreeGCell entity) {
		ThreeGCell threeGCell = new ThreeGCell();
		threeGCell.setId(entity.getId());
		threeGCell.setName(entity.getCellName());
		threeGCell.setObjectId(entity.getObjectId());
		threeGCell.setCellTechnology(entity.getCellTechnology());
		threeGCell.setNodeB(entity.getNodebId());
		threeGCell.setRegistrationArea(entity.getRacId());
		threeGCell.setLocationArea(entity.getLacId());
		threeGCell.setElementNodeId(entity.getElementNodeId());
		return threeGCell;
	}
	
	@Transient
	public int getNbOfCarriers() {
		return threegCarrierMap != null ? threegCarrierMap.size() : 0;
	}
}