package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author msati
 */
@Entity
@Table(name = "TRACKINGAREA")
public class TrackingArea extends Followed implements NptObject<TrackingArea>, EntryWithObjectId {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	protected String name;
	protected String objectId;
	protected String versionId;

	// Constructors
	/** Default Constructor */
	public TrackingArea() {
		super();
	}

	/** Minimal Constructor */
	public TrackingArea(String id) {
		super();
		this.id = id;
	}

	public boolean compare(TrackingArea tac) {
		if (tac == null) {
			return false;
		}
		if (id.equals(tac.getId())) {
			return true;
		} else if (tac.getObjectId() != null && objectId != null && objectId.equals(tac.getObjectId())) {
			return true;
		} else if (tac.getName() != null && name != null && name.equals(tac.getName())) {
			return true;
		}
		return false;
	}

	@Id
	@Column(name = "TACID", nullable = false)
	public String getId() {
		return id;
	}

	@Column(name = "Name", length = 100)
	public String getName() {
		if (name != null)
			return name;
		else if (getObjectId() != null)
			return "Tracking Area " + getObjectId();
		else
			return "Tracking Area " + getID_NPT();

	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return objectId;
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

	// *********** Functions from Bean

	@Transient
	public String getTrackingAreaName() {

		if (getName() != null)
			return getName();
		else if (getObjectId() != null)
			return "TAC " + getObjectId();
		else
			return "TAC " + getID_NPT();
	}

	@Override
	@Transient
	public String getID_NPT() {

		return String.valueOf(getId());
	}

	@Override
	@Transient
	public TrackingArea getNptView() {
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
	public PossibleNodeType getNeType() {
		return PossibleNodeType.TAC;
	}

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
