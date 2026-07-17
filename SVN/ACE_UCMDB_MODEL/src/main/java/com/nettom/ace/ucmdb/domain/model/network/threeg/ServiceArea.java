package com.nettom.ace.ucmdb.domain.model.network.threeg;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.network.EntryWithObjectId;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
@Table(name = "SERVICEAREA")
public class ServiceArea extends Followed implements NptObject<ServiceArea>, EntryWithObjectId {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	private String name;
	private String objectId;
	private String versionId;
	private String lac; /// 3GLocArea

	// Constructors
	/** default constructor */
	public ServiceArea() {
	}

	/** minimal constructor */
	public ServiceArea(String id) {
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "SacID", nullable = false)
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
			return "Servive Area " + getObjectId();
		else
			return "Servive Area " + getID_NPT();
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

	@Column(name = "LacID")
	@XmlIDREF
	public String getLac() {
		return this.lac;
	}

	public void setLac(String lac) {
		this.lac = lac;
	}

	public boolean compare(ServiceArea sac) {
		if (sac == null) {
			return false;
		}
		if (id.equals(sac.id)) {
			return true;
		} else if (sac.objectId != null && objectId != null && objectId.equals(sac.objectId)) {
			return true;
		} else if (sac.name != null && name != null && name.equals(sac.name)) {
			return true;
		}
		return false;
	}

	// ************** Functions from Bean

	@Override
	@Transient
	public String getID_NPT() {
		return String.valueOf(getId());
	}

	@Override
	@Transient
	public ServiceArea getNptView() {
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

	@Column(name = "INSERTDATE")
	@Override
	public LocalDateTime getInsertdate() {
		return super.getInsertdate();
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
