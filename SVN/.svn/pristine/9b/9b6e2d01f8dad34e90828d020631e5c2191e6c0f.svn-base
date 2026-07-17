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
import javax.xml.bind.annotation.XmlTransient;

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
@DiscriminatorValue(value = "GsmLocationArea")
@DiscriminatorOptions(force = true)
public class GsmLocationArea extends LocationArea {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Constructors
	/** default constructor */
	public GsmLocationArea() {
	}

	/** minimal constructor */
	public GsmLocationArea(String id) {
		this.id = id;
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
			return "2G Location Area " + getObjectId();
		else
			return "2G Location Area " + getID_NPT();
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
			maxNbPagingMessages = 0l;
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

	@Column(name = "InNRA")
	public Boolean isInNRA() {
		return inNRA;
	}

	public void setInNRA(Boolean inNRA) {
		this.inNRA = inNRA;
	}

	@Column(name = "BhTraffic")
	public Double getBhTraffic() {
		if (bhTraffic != null)
			return bhTraffic;
		else
			return 0d;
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

	public boolean compare(GsmLocationArea lac) {
		if (lac == null) {
			return false;
		}
		if (id.equals(lac.id)) {
			return true;
		} else if (lac.objectId != null && objectId != null && objectId.equals(lac.objectId)) {
			return true;
		} else if (lac.name != null && name != null && name.equals(lac.name)) {
			return true;
		}
		return false;
	}

	// ********** Functions from bean

	@Transient
	@XmlTransient
	public boolean isNRA() {
		if (isInNRA() != null) {
			return isInNRA();
		} else { // null

			return false;
		}
	}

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
		return PossibleNodeType.GSM_LAC;
	}

	public String toString() {
		return name;
	}
}
