package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NptObject;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
@Table(name = "RING")
public class Ring extends Followed implements NptObject<Ring> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	private String name;
	private String linksIDs = "";
	private Float lanCapacity = 0f;// Kbps
	private Long e1Capacity = 0L;
	private String versionId;

	// Constructors

	/** default constructor */
	public Ring() {
	}

	/** minimal constructor */
	public Ring(String id) {
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "RingID", nullable = false)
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

	@Lob
	@Column(name = "LinksIDs")
	public String getLinksIDs() {
		return linksIDs;
	}

	public void setLinksIDs(String linksIDs) {
		this.linksIDs = linksIDs;
	}
	
	@Column(name = "LanCapacity")
	public Float getLanCapacity() {
		return lanCapacity;
	}

	public void setLanCapacity(Float lanCapacity) {
		this.lanCapacity = lanCapacity;
	}

	@Column(name = "E1Capacity")
	public Long getE1Capacity() {
		return e1Capacity;
	}

	public void setE1Capacity(Long e1Capacity) {
		this.e1Capacity = e1Capacity;
	}

	@Column(name = "VersionID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	public void addCapacity(float c) {
		lanCapacity += c;
	}

	@Override
	@Transient
	@XmlTransient
	public String getID_NPT() {
		return getId();
	}

	@Override
	@Transient
	@XmlTransient
	public Ring getNptView() {
		return this;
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
	public String getEntryName() {
		return getName();
	}

	@Override
	@Transient
	public String getNptName() {
		return getName();
	}

}