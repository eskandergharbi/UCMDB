package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Table(name = "ROUTINGAREA")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public class RoutingArea extends Followed implements NptObject<RoutingArea>, EntryWithObjectId {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	protected String name;
	protected String objectId;
	protected String versionId;
	protected Float allowedPagingBlockingRate;
	protected Long maxNbPagingMessages;
	protected Float pagingLoadFactor;

	// Constructors
	/** Default Constructor */
	public RoutingArea() {
		super();
	}

	/** Minimal Constructor */
	public RoutingArea(String id) {
		super();
		this.id = id;
	}

	public boolean compare(RoutingArea lac) {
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
			return "Routing Area " + getObjectId();
		else
			return "Routing Area " + getID_NPT();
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

	@Transient
	public PointElementType getFollowedElmentType() {
		return PointElementType.Gsm_Rac;
	}

	@Transient
	public String getVersionId() {
		return versionId;
	}

	// ************* Functions from Bean

	@Transient
	public String getRoutingAreaName() {

		if (getName() != null)
			return getName();
		else if (getObjectId() != null)
			return "RAC " + getObjectId();
		else
			return "RAC " + getID_NPT();
	}

	@Override
	@Transient
	public String getID_NPT() {
		return getId();
	}

	@Override
	@Transient
	public RoutingArea getNptView() {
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
		return null;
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
