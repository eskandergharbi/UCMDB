package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.network.service.ServiceForNetwork;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity(name = "PsServiceForNetwork")
public class PsServiceForNetwork extends ServiceForNetwork implements NptObject<PsServiceForNetwork> {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private String service;
	private String network;
	
	// Constructors
	
	/** Default Constructor */
	public PsServiceForNetwork() {
		super();
	}
	
	/** Minimal Constructor */
	public PsServiceForNetwork(String id) {
		super(id);
	}
	
	// Property accessors
	@Id
	@Column(name = "Service4NetworkID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "Name")
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "PsServiceID")
	@XmlIDREF
	public String getService() {
		return service;
	}
	
	public void setService(String service) {
		this.service = service;
	}
	
	@Column(name = "NETWORK_ID")
	@XmlIDREF
	public String getNetwork() {
		return network;
	}
	
	public void setNetwork(String network) {
		this.network = network;
	}
	
	@Override
	@Transient
	@XmlTransient
	public PsServiceForNetwork getNptView() {
		return this;
	}
	
	@Override
	@Transient
	@XmlTransient
	public String getID_NPT() {		
		return getId();
	}
	
	@Override
	public int compareTo(Object o) {
		return toString().compareTo(o.toString());
	}
	
	@Override
	public String toString() {
		return getName();
	}
	
	@Override
	@Transient
	public String getNptName() {
		return getName();
	}	

}
