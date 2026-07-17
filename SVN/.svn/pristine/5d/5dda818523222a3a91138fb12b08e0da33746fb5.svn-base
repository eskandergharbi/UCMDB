package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
@Table(name = "TANSMISSION_VC_CONF")
public class TransmissionLinkVcCfg extends Followed {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	public static final float VC12_CAPACITY = 2.176f;
	public static final float VC3_CAPACITY = 50.0f;
	public static final float VC4_CAPACITY = 150.0f;
	
	private Integer index;
	private Integer level;
	private String name;
	private String trafficSource;
	private String trLinkId;
	private Integer status;	
	
	// Constructors
	
	/** Default Constructor */
	public TransmissionLinkVcCfg() {
		super();
	}
	
	/** Minimal Constructor */
	public TransmissionLinkVcCfg(String id) {
		super(id);
	}
	
	// Property accessors
	@Id
	@Column(name = "VC_ID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "VC_INDEX")
	public Integer getIndex() {
		return index;
	}
	
	public void setIndex(Integer index) {
		this.index = index;
	}
	
	@Column(name = "VC_LEVEL")
	public Integer getLevel() {
		return level;
	}
	
	public void setLevel(Integer level) {
		this.level = level;
	}
	
	@Column(name = "NAME")
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "TRAFFIC")
	public String getTrafficSource() {
		return trafficSource;
	}
	
	public void setTrafficSource(String trafficSource) {
		this.trafficSource = trafficSource;
	}
	
	@Column(name = "TR_LINK_ID")
	public String getTrLinkId() {
		return trLinkId;
	}
	
	public void setTrLinkId(String trLinkId) {
		this.trLinkId = trLinkId;
	}

	@Column(name = "OPERATIONALSTATUS")
	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}
}

