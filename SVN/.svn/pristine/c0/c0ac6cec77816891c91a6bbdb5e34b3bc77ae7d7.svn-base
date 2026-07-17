package com.nettom.ace.ucmdb.domain.model.network.threeg;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.network.EntryWithObjectId;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author msati
 */
@Entity
@Table(name = "REGISTRATIONAREA")
public class RegistrationArea extends Followed implements NptObject<RegistrationArea>, EntryWithObjectId {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	protected String name;
	protected String objectId;
	protected String versionId;
	private String rac;

	// Constructors
	/** Default Constructor */
	public RegistrationArea() {
	}

	/** Minimal Constructor */
	public RegistrationArea(String id) {
		this.id = id;
	}

	@Id
	@Column(name = "UraID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "Name", length = 100)
	public String getName() {
		if (this.name != null)
			return this.name;
		else if (getObjectId() != null)
			return "Registration Area " + getObjectId();
		else
			return "Registration Area " + getID_NPT();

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

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "RacID")
	@XmlIDREF
	public String getRac() {
		return this.rac;
	}

	public void setRac(String rac) {
		this.rac = rac;
	}

	public boolean compare(RegistrationArea ura) {
		if (ura == null) {
			return false;
		}
		if (id.equals(ura.id)) {
			return true;
		} else if (ura.objectId != null && objectId != null && objectId.equals(ura)) {
			return true;
		} else if (ura.name != null && name != null && name.equals(ura.name)) {
			return true;
		}
		return false;
	}

	// ************* Functions from Bean

	@Override
	@Transient
	public String getID_NPT() {
		return String.valueOf(getId());
	}

	@Override
	@Transient
	public RegistrationArea getNptView() {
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

	@Transient
	@XmlTransient
	public String getRacBean() {
		return getRac();
	}

	public void setRacBean(String racBean) {
		setRac(racBean);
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
	
	@Column(name = "CHANGEDATE")
	@Override
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}

	@Column(name = "INSERTEDBY")
	@Override
	public String getInsertBy() {
		return super.getInsertBy();
	}

	@Column(name = "CHANGEDBY")
	@Override
	public String getChangedby() {
		return super.getChangedby();
	}
	
	@Override
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatus() {
		return super.getNetStatus();
	}
}
