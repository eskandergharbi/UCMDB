package com.nettom.ace.ucmdb.domain.model.network.gsm;

import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.DiscriminatorOptions;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.RoutingArea;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
@Table(name = "ROUTINGAREA")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "DTYPE")
@DiscriminatorValue(value = "GsmRoutingArea")
@DiscriminatorOptions(force = true)
public class GsmRoutingArea extends RoutingArea {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Constructors

	/** default constructor */
	public GsmRoutingArea() {
	}

	/** minimal constructor */
	public GsmRoutingArea(String id) {
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "RacID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "Name", length = 100)
	public String getName() {
		return this.name;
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

	@Column(name = "AllowedPagingBlockingRate")
	public Float getAllowedPagingBlockingRate() {
		return allowedPagingBlockingRate != null ? allowedPagingBlockingRate : 0f;
	}

	public void setAllowedPagingBlockingRate(Float allowedPagingBlockingRate) {
		this.allowedPagingBlockingRate = allowedPagingBlockingRate;
	}

	@Column(name = "MaxNbPagingMessages")
	public Long getMaxNbPagingMessages() {
		return maxNbPagingMessages != null ? maxNbPagingMessages : 0l;
	}

	public void setMaxNbPagingMessages(Long maxNbPagingMessages) {
		this.maxNbPagingMessages = maxNbPagingMessages;
	}

	@Column(name = "PagingLoadFactor")
	public Float getPagingLoadFactor() {
		return pagingLoadFactor != null ? pagingLoadFactor : 0f;
	}

	public void setPagingLoadFactor(Float pagingLoadFactor) {
		this.pagingLoadFactor = pagingLoadFactor;
	}

	public boolean compare(GsmRoutingArea rac) {
		if (rac == null) {
			return false;
		}
		if (id.equals(rac.id)) {
			return true;
		} else if (rac.objectId != null && objectId != null && objectId.equals(rac.objectId)) {
			return true;
		} else if (rac.name != null && name != null && name.equals(rac.name)) {
			return true;
		}
		return false;
	}

	// ************ Functions from Bean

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
	public PossibleNodeType getNeType() {
		return PossibleNodeType.GSM_RAC;
	}

}
