package com.nettom.ace.ucmdb.domain.model.network.service;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;


/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
@Table(name = "PSSERVICE")
public class PsService extends Service {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	public static final String UMTS_ONLY = "umts-only";
	public static final String HSDPA_ONLY = "hsdpa-only";
	public static final String UMTS_HSDPA = "umts-&-hsdpa";
	
	public static final String EXPONENTIAL = "exponential";
	public static final String DETERMINISTIC = "deterministic";
	public static final String PARETO = "pareto";
	public static final String UNIFORM = "uniform";
	
	public static final String ROUND_ROBIN = "Round Robin";
	public static final String MAX_CIR = "Max CIR";
	public static final String PROPORTIONAL_FAIR = "Proportional Fair";
	public static final String ENHANCED_PROPORTIONAL = "Enhanced Proportional Fair";
	
	// Fields
	private Float alphaParameter = 1f;
	private Boolean availableWithEdge;
	private Boolean availableWithGprsEdge = true;
	private Boolean availableWithGprs;
	private Long averageSize = 1L;
	private String hsdpaSchedulerType;
	private Long maxSize = 1L;
	private Long meanNbPacketCalls = 1L;
	private Float meanPacketInterArrivalTime = 1F;
	private Long meanPacketsPerPacketCall = 1L;
	private Float meanReadTime = 1F;
	private Long minSize = 1L;
	private String packetInterArrivalDistribution;
	private String packetSizeDistributionType;
	private Long packetTimeout = 1L;
	private String supported3GSystemTypes = UMTS_HSDPA;
	
	// Constructors
	
	/** Default Constructor */
	public PsService() {
		super();
	}
	
	/** Minimal Constructor */
	public PsService(String id) {
		super(id);
	}
	
	// Property accessors
	@Id
	@Column(name = "PsServiceID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "CatalogID")
//	@XmlIDREF
//	public NpsCatalog getCatalog() {
//		return this.catalog;
//	}
//	
//	public void setCatalog(NpsCatalog catalog) {
//		this.catalog = catalog;
//	}
	
	@Column(name = "Name", length = 100)
	public String getName() {
		return this.name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "AlphaParameter")
	public Float getAlphaParameter() {
		return alphaParameter;
	}
	
	public void setAlphaParameter(Float alphaParameter) {
		this.alphaParameter = alphaParameter;
	}
	
	@Column(name = "AvailableWithEdge")
	public Boolean isAvailableWithEdge() {
		return availableWithEdge;
	}
	
	public void setAvailableWithEdge(Boolean availableWithEdge) {
		this.availableWithEdge = availableWithEdge;
	}
	
	@Column(name = "AvailableWithGprsEdge")
	public Boolean isAvailableWithGprsEdge() {
		return availableWithGprsEdge;
	}
	
	public void setAvailableWithGprsEdge(Boolean availableWithGprsEdge) {
		this.availableWithGprsEdge = availableWithGprsEdge;
	}
	
	@Column(name = "AvailableWithGprs")
	public Boolean isAvailableWithGprs() {
		return availableWithGprs;
	}
	
	public void setAvailableWithGprs(Boolean availableWithGprs) {
		this.availableWithGprs = availableWithGprs;
	}
	
	@Column(name = "AverageSize")
	public Long getAverageSize() {
		return averageSize;
	}
	
	public void setAverageSize(Long averageSize) {
		this.averageSize = averageSize;
	}
	
	@Column(name = "HsdpaSchedulerType")
	public String getHsdpaSchedulerType() {
		return hsdpaSchedulerType;
	}
	
	public void setHsdpaSchedulerType(String hsdpaSchedulerType) {
		this.hsdpaSchedulerType = hsdpaSchedulerType;
	}
	
	@Column(name = "MaxSize")
	public Long getMaxSize() {
		return maxSize;
	}
	
	public void setMaxSize(Long maxSize) {
		this.maxSize = maxSize;
	}
	
	@Column(name = "MeanNbPacketCalls")
	public Long getMeanNbPacketCalls() {
		return meanNbPacketCalls;
	}
	
	public void setMeanNbPacketCalls(Long meanNbPacketCalls) {
		this.meanNbPacketCalls = meanNbPacketCalls;
	}
	
	@Column(name = "MeanPacketInterArrivalTime")
	public Float getMeanPacketInterArrivalTime() {
		return meanPacketInterArrivalTime;
	}
	
	public void setMeanPacketInterArrivalTime(Float meanPacketTnterArrivalTime) {
		this.meanPacketInterArrivalTime = meanPacketTnterArrivalTime;
	}
	
	@Column(name = "MeanPacketsPerPacketCall")
	public Long getMeanPacketsPerPacketCall() {
		return meanPacketsPerPacketCall;
	}
	
	public void setMeanPacketsPerPacketCall(Long meanPacketsPerPacketCall) {
		this.meanPacketsPerPacketCall = meanPacketsPerPacketCall;
	}
	
	@Column(name = "MeanReadTime")
	public Float getMeanReadTime() {
		return meanReadTime;
	}
	
	public void setMeanReadTime(Float meanReadTime) {
		this.meanReadTime = meanReadTime;
	}
	
	@Column(name = "MinSize")
	public Long getMinSize() {
		return minSize;
	}
	
	public void setMinSize(Long minSize) {
		this.minSize = minSize;
	}
	
	@Column(name = "PacketInterArrivalDistribution")
	public String getPacketInterArrivalDistribution() {
		return packetInterArrivalDistribution;
	}
	
	public void setPacketInterArrivalDistribution(String packetInterArrivalDistribution) {
		this.packetInterArrivalDistribution = packetInterArrivalDistribution;
	}
	
	@Column(name = "PacketSizeDistributionType")
	public String getPacketSizeDistributionType() {
		return packetSizeDistributionType;
	}
	
	public void setPacketSizeDistributionType(String packetSizeDistributionType) {
		this.packetSizeDistributionType = packetSizeDistributionType;
	}
	
	@Column(name = "PacketTimeout")
	public Long getPacketTimeout() {
		return packetTimeout;
	}
	
	public void setPacketTimeout(Long packetTimeout) {
		this.packetTimeout = packetTimeout;
	}
	
	@Column(name = "Supported3GSystemTypes")
	public String getSupported3GSystemTypes() {
		return supported3GSystemTypes;
	}
	
	public void setSupported3GSystemTypes(String supported3GSystemTypes) {
		this.supported3GSystemTypes = supported3GSystemTypes;
	}
	
}