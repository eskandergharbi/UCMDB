package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;

import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */

@Table(name = "LOCATIONAREA")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public class LocationArea extends Followed implements NptObject<LocationArea>, EntryWithObjectId {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	protected String name;
	protected String objectId;
	protected String versionId;
	protected Float allowedPagingBlockingRate;
	protected Long maxNbPagingMessages;
	protected Float pagingLoadFactor;
	protected Double bhTraffic; // Busy Hour Traffic
	protected Double bhNbSubscriber;// Busy Hour Number Of Subscriber
	protected Boolean inNRA;// in National Roaming Area

	// Constructors
	/** Default Constructor */
	public LocationArea() {
		super();
	}

	/** Minimal Constructor */
	public LocationArea(String id) {
		super();
		this.id = id;
	}

	public boolean compare(LocationArea lac) {
		if (lac == null) {
			return false;
		}
		if (id.equals(lac.getId())) {
			return true;
		} else if (lac.getObjectId() != null && objectId != null && objectId.equals(lac.getObjectId())) {
			return true;
		} else if (lac.getName() != null && name != null && name.equals(lac.getName())) {
			return true;
		}
		return false;
	}

	public String getName() {
		if (name != null)
			return name;
		else if (getObjectId() != null)
			return "Location Area " + getObjectId();
		else
			return "Location Area " + getID_NPT();
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	public String getVersionId() {
		return versionId;
	}

	@Transient
	public PointElementType getFollowedElmentType() {
		return PointElementType.Gsm_Lac;
	}

	// ************** Functions from Bean

	@Override
	@Transient
	public String getID_NPT() {
		return String.valueOf(getId());
	}

	@Override
	public int compareTo(Object o) {
		return toString().compareTo(o.toString());
	}

	@Override
	@Transient
	public LocationArea getNptView() {
		return this;
	}

	public void setProvisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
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

	@Override
	public String toString() {
		return getName();
	}

}
