package com.nettom.ace.ucmdb.domain.model.network.gsm;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import org.apache.commons.lang3.StringUtils;

import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.network.Cell;
import com.nettom.ace.ucmdb.domain.model.network.CellBeanBase;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGsmCell;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
@Table(name = "GSMCELL")
@PrimaryKeyJoinColumn(name = "CELLID", referencedColumnName = "CELLID")
public class GsmCell extends Cell implements NptObject<GsmCell>, CellBeanBase {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	private Long nbPreemption;
	private Long maxNbCsUsers;
	private Long nbPagingMsg;
	private Float blockingRateAmr;
	private Float blockingRateNonAmr;
	private Float nbErlangAverage;
	private Float nbErlangAverageAmr;
	private Float nbErlangAverageNonAmr;
	private Float trafficKbpsAverage;

	private String pcuCard;

	private Long nbPagingChanPCH;
	private Float dropBLER;
	private String maxCodingSchemeEDGE;
	private String maxCodingSchemeGPRS;

	private String nameWithinParent;

	private Float targetBLER;
	private Float targetVoiceBlocking;
	private Long cOverIDropThreshold;

	private Long nbSimActiveGprsUsers100;
	private Long nbSimActiveGprsUsers95;
	private Long nbSimActiveGprsUsers98;
	private Long nbSimActivePdch100;
	private Long nbSimActivePdch95;
	private Long nbSimActivePdch98;
	private Float averageCellTrput;
	private Float gprsDlTrput100;
	private Float gprsDlTrput95;
	private Float gprsDlTrput98;
	private Float gprsSystemIdleTime;

	private Boolean simulationStable;

	private String allQoSResults;

	private int nbTrx;
//	private float bsic;
	private Boolean gprsEnabled;
	private Boolean edgeEnabled;
	private Boolean amrSupport;
	// private Long bcchArfcn;

	private String hsn;
	private Integer bcc;
	private Integer ncc;
	
	private transient TreeMap<String, Trx> trxTreeMap = new TreeMap<String, Trx>();

	// Constructors

	/** default constructor */
	public GsmCell() {
	}

	/** minimal constructor */
	public GsmCell(String id) {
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
	public String getGsmLocationArea() {
		return this.locationArea;
	}

	public void setGsmLocationArea(String gsmlocationarea) {
		this.locationArea = gsmlocationarea;
	}

	@Column(name = "RacID")
	@XmlIDREF
	public String getGsmRoutingArea() {
		return this.routingArea;
	}

	public void setGsmRoutingArea(String gsmroutingarea) {
		this.routingArea = gsmroutingarea;
	}

	@Column(name = "BtsID")
	@XmlIDREF
	public String getBts() {
		return this.btsOrNodeB;
	}

	public void setBts(String bts) {
		this.btsOrNodeB = bts;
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

	@Column(name = "NbAssignedPDCH")
	public Long getNbAssignedPdch() {
		return this.nbAssignedPdch;
	}

	public void setNbAssignedPdch(Long nbAssignedPdch) {
		this.nbAssignedPdch = nbAssignedPdch;
	}

	@Column(name = "NbBcchSdcch")
	public Long getNbBcchSdcch() {
		return this.nbBcchSdcch;
	}

	public void setNbBcchSdcch(Long nbBcchSdcch) {
		this.nbBcchSdcch = nbBcchSdcch;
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

	@Column(name = "InNRA")
	public Boolean isInNRA() {
		return inNRA;
	}

	public void setInNRA(Boolean inNRA) {
		this.inNRA = inNRA;
	}

	@Column(name = "NbPreemtion")
	public Long getNbPreemption() {
		if (nbPreemption != null)
			return nbPreemption;
		else
			return 0l;
	}

	public void setNbPreemption(Long nbPreemption) {
		this.nbPreemption = nbPreemption;
	}

	@Column(name = "NbErlangAverage")
	public Float getNbErlangAverage() {
		return nbErlangAverage;
	}

	public void setNbErlangAverage(Float nbErlangAverage) {
		this.nbErlangAverage = nbErlangAverage;
	}

	@Column(name = "NbErlangAverageAmr")
	public Float getNbErlangAverageAmr() {
		return nbErlangAverageAmr;
	}

	public void setNbErlangAverageAmr(Float nbErlangAverageAmr) {
		this.nbErlangAverageAmr = nbErlangAverageAmr;
	}

	@Column(name = "NbErlangAverageNonAmr")
	public Float getNbErlangAverageNonAmr() {
		return nbErlangAverageNonAmr;
	}

	public void setNbErlangAverageNonAmr(Float nbErlangAverageNonAmr) {
		this.nbErlangAverageNonAmr = nbErlangAverageNonAmr;
	}

	@Column(name = "TrafficKbpsAverage")
	public Float getTrafficKbpsAverage() {
		return trafficKbpsAverage;
	}

	public void setTrafficKbpsAverage(Float trafficKbpsAverage) {
		this.trafficKbpsAverage = trafficKbpsAverage;
	}

	@Column(name = "BlockingRateAmr")
	public Float getBlockingRateAmr() {
		if (blockingRateAmr != null)
			return blockingRateAmr;
		else
			return 0f;
	}

	public void setBlockingRateAmr(Float blockingRateAmr) {
		this.blockingRateAmr = blockingRateAmr;
	}

	@Column(name = "BlockingRateNonAmr")
	public Float getBlockingRateNonAmr() {
		if (blockingRateNonAmr != null)
			return blockingRateNonAmr;
		else
			return 0f;
	}

	public void setBlockingRateNonAmr(Float blockingRateNonAmr) {
		this.blockingRateNonAmr = blockingRateNonAmr;
	}

	@Column(name = "MaxNbCsUsers")
	public Long getMaxNbCsUsers() {
		if (maxNbCsUsers != null)
			return maxNbCsUsers;
		else
			return 0l;
	}

	public void setMaxNbCsUsers(Long maxNbCsUsers) {
		this.maxNbCsUsers = maxNbCsUsers;
	}

	@Column(name = "NbPagingMsg")
	public Long getNbPagingMsg() {
		if (nbPagingMsg != null)
			return nbPagingMsg;
		else
			return 0l;
	}

	public void setNbPagingMsg(Long nbPagingMsg) {
		this.nbPagingMsg = nbPagingMsg;
	}

	@Column(name = "PcuCardID")
	@XmlIDREF
	public String getPcuCard() {
		return pcuCard;
	}

	public void setPcuCard(String pcuCard) {
		this.pcuCard = pcuCard;
	}

	@Column(name = "NbPagingChanPCH")
	public Long getNbPagingChanPCH() {
		if (nbPagingChanPCH != null)
			return nbPagingChanPCH;
		else
			return 0l;
	}

	public void setNbPagingChanPCH(Long nbPagingChanPCH) {
		this.nbPagingChanPCH = nbPagingChanPCH;
	}

	@Column(name = "DropBLER")
	public Float getDropBLER() {
		return dropBLER;
	}

	public void setDropBLER(Float dropBLER) {
		this.dropBLER = dropBLER;
	}

	@Column(name = "MaxCodingSchemeEDGE")
	public String getMaxCodingSchemeEDGE() {
		if (maxCodingSchemeEDGE != null)
			return maxCodingSchemeEDGE;

		return "mcs-9";
	}

	public void setMaxCodingSchemeEDGE(String maxCodingSchemeEDGE) {
		this.maxCodingSchemeEDGE = maxCodingSchemeEDGE;
	}

	@Column(name = "MaxCodingSchemeGPRS")
	public String getMaxCodingSchemeGPRS() {
		if (maxCodingSchemeGPRS != null)
			return maxCodingSchemeGPRS;
		return "cs-4";
	}

	public void setMaxCodingSchemeGPRS(String maxCodingSchemeGPRS) {
		this.maxCodingSchemeGPRS = maxCodingSchemeGPRS;
	}

	@Column(name = "NameWithinParent")
	public String getNameWithinParent() {
		return nameWithinParent;
	}

	public void setNameWithinParent(String nameWithinParent) {
		this.nameWithinParent = nameWithinParent;
	}

	@Column(name = "TargetBLER")
	public Float getTargetBLER() {
		return targetBLER;
	}

	public void setTargetBLER(Float targetBLER) {
		this.targetBLER = targetBLER;
	}

	@Column(name = "TargetVoiceBlocking")
	public Float getTargetVoiceBlocking() {
		return targetVoiceBlocking;
	}

	public void setTargetVoiceBlocking(Float targetVoiceBlocking) {
		this.targetVoiceBlocking = targetVoiceBlocking;
	}

	@Column(name = "cOverIDropThreshold")
	public Long getcOverIDropThreshold() {
		return cOverIDropThreshold;
	}

	public void setcOverIDropThreshold(Long cOverIDropThreshold) {
		this.cOverIDropThreshold = cOverIDropThreshold;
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

	@Column(name = "averageCellTrput")
	public Float getAverageCellTrput() {
		if (averageCellTrput != null)
			return averageCellTrput;
		else
			return 0f;
	}

	public void setAverageCellTrput(Float averageCellTrput) {
		this.averageCellTrput = averageCellTrput;
	}

	@Column(name = "gprsDlTrput100")
	public Float getGprsDlTrput100() {
		return gprsDlTrput100;
	}

	public void setGprsDlTrput100(Float gprsDlTrput100) {
		this.gprsDlTrput100 = gprsDlTrput100;
	}

	@Column(name = "gprsDlTrput95")
	public Float getGprsDlTrput95() {
		return gprsDlTrput95;
	}

	public void setGprsDlTrput95(Float gprsDlTrput95) {
		this.gprsDlTrput95 = gprsDlTrput95;
	}

	@Column(name = "gprsDlTrput98")
	public Float getGprsDlTrput98() {
		return gprsDlTrput98;
	}

	public void setGprsDlTrput98(Float gprsDlTrput98) {
		this.gprsDlTrput98 = gprsDlTrput98;
	}

	@Column(name = "gprsSystemIdleTime")
	public Float getGprsSystemIdleTime() {
		return gprsSystemIdleTime;
	}

	public void setGprsSystemIdleTime(Float gprsSystemIdleTime) {
		this.gprsSystemIdleTime = gprsSystemIdleTime;
	}

	@Column(name = "simulationStable")
	public Boolean getSimulationStable() {
		if (simulationStable != null)
			return simulationStable;
		return false;
	}

	public void setSimulationStable(Boolean simulationStable) {
		this.simulationStable = simulationStable;
	}

	@Column(name = "allQoSResults")
	public String getAllQoSResults() {
		return allQoSResults;
	}

	public void setAllQoSResults(String allQoSResults) {
		this.allQoSResults = allQoSResults;
	}

	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

	@Transient
	public int getNbTrx() {
		return nbTrx;
	}

	public void setNbTrx(int nbTrx) {
		this.nbTrx = nbTrx;
	}

	@Column(name = "GPRSENABLED")
	public Boolean getGprsEnabled() {
		if (gprsEnabled != null)
			return gprsEnabled;
		return false;
	}

	public void setGprsEnabled(Boolean gprsEnabled) {
		this.gprsEnabled = gprsEnabled;
	}

	@Column(name = "EDGEENABLED")
	public Boolean getEdgeEnabled() {
		if (edgeEnabled != null)
			return edgeEnabled;
		return false;
	}

	public void setEdgeEnabled(Boolean edgeEnabled) {
		this.edgeEnabled = edgeEnabled;
	}

	@Column(name = "AMRSUPPORT")
	public Boolean getAmrSupport() {
		if (amrSupport != null)
			return amrSupport;
		return false;
	}

	public void setAmrSupport(Boolean amrSupport) {
		this.amrSupport = amrSupport;
	}

	@Column(name = "Hsn")
	public String getHsn() {
		return hsn;
	}

	public void setHsn(String hsn) {
		this.hsn = hsn;
	}

	@Column(name = "Bcc")
	public Integer getBcc() {
		return bcc != null ? bcc : 0;
	}

	public void setBcc(Integer bcc) {
		this.bcc = bcc;
	}

	@Column(name = "Ncc")
	public Integer getNcc() {
		return ncc != null ? ncc : 0;
	}

	public void setNcc(Integer ncc) {
		this.ncc = ncc;
	}

	@Transient
	public PointElementType getFollowedElmentType() {
		return PointElementType.GSMCell;
	}

	public boolean compare(GsmCell cell) {
		if (cell == null) {
			return false;
		}
		if (id.equals(cell.getId())) {
			return true;
		} else if (cell.getObjectId() != null && objectId != null && objectId.equals(cell.getObjectId())) {
			return true;
		} else if (cell.getName() != null && name != null && name.equals(cell.getName())) {
			return true;
		}
		return false;
	}

	@Transient
	public long getNbPCH() {
		return (getNbPagingChanPCH() == null) ? 0 : getNbPagingChanPCH();
	}

	@Transient
	@XmlTransient
	public String getBtsBean() {
		return getBts();
	}

	public void setBtsBean(String btsBean) {
		setBts(btsBean);
	}

	@Transient
	public Float getNbErlangAverageT() {
		return getNbErlangAverage();
	}

	@Transient
	public Float getNbErlangAverageAmrT() {
		return getNbErlangAverageAmr();
	}

	@Transient
	public Float getNbErlangAverageNonAmrT() {
		return getNbErlangAverageNonAmr();
	}

	@Override
	@Transient
	public String getID_NPT() {
		return String.valueOf(getId());
	}

	@Transient
	public String getBsic() {
		String bsic = "";
		bsic = getNcc() + "" + getBcc();
		return bsic;
	}

	@Transient
	@XmlTransient
	public Set<Integer> getHsnList() {
		Set<Integer> hsnList = new HashSet<>();
		if (hsn != null) {
			hsnList.addAll(Arrays.stream(hsn.split(",")).filter(h -> !h.isEmpty() && StringUtils.isNumeric(h))
					.map(Integer::parseInt).collect(Collectors.toSet()));
		}
		return hsnList;
	}

	@Transient
	public void setHsnList(Set<Integer> _hsnList) {
		hsn = _hsnList.stream().filter(h -> Objects.nonNull(h)).map(h -> h.toString()).collect(Collectors.joining(","));
	}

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

	@Override
	@Transient
	public GsmCell getNptView() {
		return this;
	}
	
	public GsmCell toGsmCell(InvGsmCell entity) {
		GsmCell gsmCell = new GsmCell();
		gsmCell.setName(entity.getCellName());
		gsmCell.setObjectId(entity.getObjectId());
		gsmCell.setCellTechnology(entity.getCellTechnology());
		gsmCell.setBts(entity.getBtsId());
		gsmCell.setBtsBean(entity.getBtsId());
		gsmCell.setRegistrationArea(entity.getRacId());
		gsmCell.setLocationArea(entity.getLacId());
		gsmCell.setElementNodeId(entity.getElementNodeId());
		return gsmCell;
	}
	
	@Transient
	public int getNbTRX() {
		return trxTreeMap.size();
	}
	
	@Transient
	public TreeMap<String, Trx> getTrxTreeMap() {
		return trxTreeMap;
	}
	
	public void setTrxTreeMap(TreeMap<String, Trx> trxTreeMap) {
		this.trxTreeMap = trxTreeMap;
	}
}
