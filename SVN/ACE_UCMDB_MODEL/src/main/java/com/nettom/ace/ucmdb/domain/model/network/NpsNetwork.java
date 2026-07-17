package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Network;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 * @author radhami
 */
@Entity
@Table(name = "NETWORK")
public class NpsNetwork extends Network {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Constructors

	private boolean hasSignalFlow = true;
	private boolean isConsiderMaintenanceLambda = false;

	/** default constructor */
	public NpsNetwork() {
	}

	/** minimal constructor */
	public NpsNetwork(String id) {
		this.id = id;
	}

	private WdmLinkCapacity wdmLinkCapacity;
	private WdmLinkCongestion wdmLinkCongestion;

	public enum WdmLinkCapacity {
		SUMOFlAMBDACAPACITIES, SUMOFSERVICECAPACITIES;

		public String toString() {

			switch (this) {
			case SUMOFlAMBDACAPACITIES:
				return "Sum of Lambda Capacities";
			case SUMOFSERVICECAPACITIES:
				return "Sum of Service Capacities";
			default:
				return "Sum of Lambda Capacities";
			}
		}
	}

	public enum WdmLinkCongestion {
		ONELAMBDACONGESTED, ONESERVICECONGESTED, SUMOFlAMBDASCONGESTED, SUMOFSERVICESCONGESTED;

		public String toString() {

			switch (this) {
			case ONELAMBDACONGESTED:
				return "One Lambda Congested";
			case ONESERVICECONGESTED:
				return "One Service Congested";
			case SUMOFlAMBDASCONGESTED:
				return "Sum Of Lambdas Congested";
			case SUMOFSERVICESCONGESTED:
				return "Sum Of Services Congested";
			default:
				return "One Lambda Congested";
			}
		}
	}

	@Column(name = "SystemType")
	public String getSystemType() {
		return systemType;
	}

	public void setSystemType(String systemType) {
		this.systemType = systemType;
	}

	@Column(name = "AcknowledgementDelay")
	public Long getAcknowledgementDelay() {
		if (acknowledgementDelay == null)
			return 1L;
		return acknowledgementDelay;
	}

	public void setAcknowledgementDelay(Long acknowledgementDelay) {
		this.acknowledgementDelay = acknowledgementDelay;
	}

	@Column(name = "CodingScheme")
	public String getCodingScheme() {
		return codingScheme;
	}

	public void setCodingScheme(String codingScheme) {
		this.codingScheme = codingScheme;
	}

	@Column(name = "ForcePreemptionFor2G")
	public Boolean getForcePreemptionFor2G() {
		if (forcePreemptionFor2G == null)
			return true;
		return forcePreemptionFor2G;
	}

	public void setForcePreemptionFor2G(Boolean forcePreemptionFor2G) {
		this.forcePreemptionFor2G = forcePreemptionFor2G;
	}

	@Column(name = "ForcePreemptionFor3G")
	public Boolean getForcePreemptionFor3G() {
		if (forcePreemptionFor3G == null)
			return true;
		return forcePreemptionFor3G;
	}

	public void setForcePreemptionFor3G(Boolean forcePreemptionFor3G) {
		this.forcePreemptionFor3G = forcePreemptionFor3G;
	}

	@Column(name = "GsmFrequencyBand")
	public String getGsmFrequencyBand() {
		return gsmFrequencyBand;
	}

	public void setGsmFrequencyBand(String gsmFrequencyBand) {
		this.gsmFrequencyBand = gsmFrequencyBand;
	}

	@Column(name = "SimulationTime")
	public Float getSimulationTime() {
		if (simulationTime == null)
			return 1F;
		return simulationTime;
	}

	public void setSimulationTime(Float simulationTime) {
		this.simulationTime = simulationTime;
	}

	@Column(name = "SupportsHspda")
	public Boolean getSupportsHspda() {
		if (supportsHspda == null)
			return false;
		return supportsHspda;
	}

	public void setSupportsHspda(Boolean supportsHspda) {
		this.supportsHspda = supportsHspda;
	}

	@Column(name = "TransmissionStandard")
	public String getTransmissionStandard() {
		return transmissionStandard;
	}

	public void setTransmissionStandard(String transmissionStandard) {
		this.transmissionStandard = transmissionStandard;
	}

	// Property accessors
	@Column(name = "COMMENT1")
	public String getComment1() {
		return this.comment1;
	}

	public void setComment1(String comment1) {
		this.comment1 = comment1;
	}

	@Column(name = "EQUIPNETIDX", length = 32)
	public String getEquipnetidx() {
		return this.equipnetidx;
	}

	public void setEquipnetidx(String equipnetidx) {
		this.equipnetidx = equipnetidx;
	}

	@Column(name = "STATUS", nullable = false, length = 24)
	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Column(name = "BSUSED", nullable = false, length = 1)
	public String getBsused() {
		return this.bsused;
	}

	public void setBsused(String bsused) {
		this.bsused = bsused;
	}

	@Column(name = "ACCESSMODE", nullable = false, length = 1)
	public String getAccessmode() {
		return this.accessmode;
	}

	public void setAccessmode(String accessmode) {
		this.accessmode = accessmode;
	}

	@Column(name = "NETADMIN", length = 16)
	public String getNetadmin() {
		return this.netadmin;
	}

	public void setNetadmin(String netadmin) {
		this.netadmin = netadmin;
	}

	@Id
	@Column(name = "network_id", unique = true, nullable = false, length = 32)
	public String getId() {
		return this.id;
	}

	public void setId(String netversionIdx) {
		this.id = netversionIdx;
	}

	@Column(name = "Name", length = 100)
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "dataset", length = 32)
	public String getDataset() {
		return this.datasetVd;
	}

	public void setDataset(String dataset) {
		this.datasetVd = dataset;
	}

	@Column(name = "OWNER", nullable = false, length = 16)
	public String getOwner() {
		return this.owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	@Transient
//	@Column(name = "NAME", nullable = false, length = 16)
	public String getVersion() {
		return this.name;
	}

	public void setVersion(String version) {
		this.name = version;
	}

	@Transient
	public boolean isCoupledVersion() {
		return false;
	}

//	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "networkId")
//	public List<NpsArea> getAreas() {
//		return areas;
//	}
//	
//	public void setAreas(List<NpsArea> areas) {
//		this.areas = areas;
//	}

//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "ROOTID")
//	@XmlIDREF
//	public Root getRoot() {
//		return this.root;
//	}
//	
//	public void setRoot(Root root) {
//		this.root = root;
//	}

	@Column(name = "ROOTID")
	public String getRootId() {
		return this.rootId;
	}

	public void setRootId(String root) {
		this.rootId = root;
	}


	@Column(name = "wdmlinkcapacity")
	@Enumerated(EnumType.STRING)
	public WdmLinkCapacity getWdmLinkCapacity() {
		return this.wdmLinkCapacity;
	}

	public void setWdmLinkCapacity(WdmLinkCapacity wdmLinkCapacity) {
		this.wdmLinkCapacity = wdmLinkCapacity;
	}

	@Column(name = "wdmlinkcongestion")
	@Enumerated(EnumType.STRING)
	public WdmLinkCongestion getWdmLinkCongestion() {
		return this.wdmLinkCongestion;
	}

	public void setWdmLinkCongestion(WdmLinkCongestion wdmLinkCongestion) {
		this.wdmLinkCongestion = wdmLinkCongestion;
	}

//	@Transient
//	public List<NpsArea> getNpsAreas() {
//		List<NpsArea> result = new ArrayList<NpsArea>();
//		Iterator<NpsArea> iterator = areas.iterator();
//		while (iterator.hasNext()) {
//			NpsArea area = (NpsArea) iterator.next();
//			result.add((NpsArea) area);
//		}
//		return result;
//	}

	@Transient
	public boolean isHasSignalFlow() {
		return hasSignalFlow;
	}

	public void setHasSignalFlow(boolean hasSignalFlow) {
		this.hasSignalFlow = hasSignalFlow;
	}

	@Transient
	public boolean isConsiderMaintenanceLambda() {
		return isConsiderMaintenanceLambda;
	}

	public void setConsiderMaintenanceLambda(boolean isConsiderMaintenanceLambda) {
		this.isConsiderMaintenanceLambda = isConsiderMaintenanceLambda;
	}

}
