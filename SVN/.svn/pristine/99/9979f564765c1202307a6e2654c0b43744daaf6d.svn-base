package com.nettom.ace.ucmdb.domain.model.network.threeg;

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
import com.nettom.ace.ucmdb.domain.model.network.LocationArea;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */

@Entity
@Table(name = "LOCATIONAREA")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "DTYPE")
@DiscriminatorValue(value = "ThreeGLocationArea")
@DiscriminatorOptions(force = true)
public class ThreeGLocationArea extends LocationArea {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Constructors
	/** Default Constructor */
	public ThreeGLocationArea() {
		super();
	}

	/** Minimal Constructor */
	public ThreeGLocationArea(String id) {
		super(id);
	}

	// Property accessors
	@Id
	@Column(name = "LacID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "Name", length = 100)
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
		if (allowedPagingBlockingRate == null)
			allowedPagingBlockingRate = 0F;

		return allowedPagingBlockingRate;
	}

	public void setAllowedPagingBlockingRate(Float allowedPagingBlockingRate) {
		this.allowedPagingBlockingRate = allowedPagingBlockingRate;
	}

	@Column(name = "MaxNbPagingMessages")
	public Long getMaxNbPagingMessages() {
		if (maxNbPagingMessages == null)
			maxNbPagingMessages = 0L;
		return maxNbPagingMessages;
	}

	public void setMaxNbPagingMessages(Long maxNbPagingMessages) {
		this.maxNbPagingMessages = maxNbPagingMessages;
	}

	@Column(name = "PagingLoadFactor")
	public Float getPagingLoadFactor() {
		if (pagingLoadFactor == null)
			pagingLoadFactor = 100F;

		return pagingLoadFactor;

	}

	public void setPagingLoadFactor(Float pagingLoadFactor) {
		this.pagingLoadFactor = pagingLoadFactor;
	}

	@Column(name = "BhTraffic")
	public Double getBhTraffic() {
		return bhTraffic;
	}

	public void setBhTraffic(Double bhTraffic) {
		this.bhTraffic = bhTraffic;
	}

	@Column(name = "BhNbSubscriber")
	public Double getBhNbSubscriber() {
		return bhNbSubscriber;
	}

	public void setBhNbSubscriber(Double bhNbSubscriber) {
		this.bhNbSubscriber = bhNbSubscriber;
	}

	@Column(name = "InNRA")
	public Boolean isInNRA() {
		return inNRA != null ? inNRA : false;
	}

	public void setInNRA(Boolean inNRA) {
		this.inNRA = inNRA;
	}

	// ******************* Functions from Bean
	@Transient
	public String getLocationAreaName() {
		if (getName() != null)
			return getName();
		else if (getObjectId() != null)
			return "LAC " + getObjectId();
		else
			return "LAC " + getID_NPT();
	}

	@Transient
	public PossibleNodeType getNeType() {
		return PossibleNodeType.UMTS_LAC;
	}

	public String toString() {
		return getName();
	}
}
