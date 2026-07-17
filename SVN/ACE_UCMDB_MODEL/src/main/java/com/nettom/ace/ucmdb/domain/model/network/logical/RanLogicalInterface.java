package com.nettom.ace.ucmdb.domain.model.network.logical;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.InterfacesTypes;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.RanInterfaceTransmissionTechnology;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author msati
 */
@Entity
@Table(name = "RANLOGICALINTERFACE")
public class RanLogicalInterface extends Followed implements NptObject<RanLogicalInterface> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	private String name;
	private InterfacesTypes type;
	private RanInterfaceTransmissionTechnology technology;
	private Integer rxbw;
	private Integer txbw;
	private String versionId;

	// Constructors
	/** Default Constructor */
	public RanLogicalInterface() {
		super();
	}

	/** Minimal Constructor */
	public RanLogicalInterface(String id) {
		super();
		this.id = id;
	}

	@Id
	@Column(name = "interface_id", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "interface_Name")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "interface_type")
	@Enumerated(EnumType.STRING)
	public InterfacesTypes getType() {
		return type;
	}

	public void setType(InterfacesTypes type) {
		this.type = type;
	}

	@Column(name = "interface_technology")
	@Enumerated(EnumType.STRING)
	public RanInterfaceTransmissionTechnology getTechnology() {
		return technology;
	}

	public void setTechnology(RanInterfaceTransmissionTechnology technology) {
		this.technology = technology;
	}

	@Column(name = "Rxbw")
	public Integer getRxbw() {
		return rxbw;
	}

	public void setRxbw(Integer rxbw) {
		this.rxbw = rxbw;
	}

	@Column(name = "Txbw")
	public Integer getTxbw() {
		return txbw;
	}

	public void setTxbw(Integer txbw) {
		this.txbw = txbw;
	}

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Transient
	public void init(String name, InterfacesTypes type, RanInterfaceTransmissionTechnology technology,
			String versionId) {
		this.name = name;
		this.type = type;
		this.technology = technology;
		this.versionId = versionId;
	}

	// ***************** Functions from Bean
	@Override
	@Transient
	public String getID_NPT() {
		return getId();
	}

	@Override
	@Transient
	public RanLogicalInterface getNptView() {
		return this;
	}

	@Override
	public String toString() {
		return getName();
	}

	@Override
	public int compareTo(Object o) {
		return toString().compareTo(o.toString());
	}

	@Override
	@Transient
	public String getEntryName() {
		return getName();
	}

	@Override
	@Transient
	public String getNptName() {
		return getName();
	}

}
