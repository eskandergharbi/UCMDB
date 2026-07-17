package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author driss
 */

@Entity
@Table(name = "BATTERY")
public class Battery extends PowerInstance {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Constructors
	/** default constructor */
	public Battery() {
		super();
	}

	/** minimal constructor */
	public Battery(String id) {
		this();
		this.id = id;
	}

//	public Battery(String versionId, String id){
//		this(id);
//		setVersionId(versionId);
//	}

	// Property accessors
	@Id
	@Column(name = "BatteryId", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "warrantyId")
	@XmlIDREF
	public String getWarranty() {
		return warranty;
	}

	public void setWarranty(String warranty) {
		this.warranty = warranty;
	}

	@Column(name = "SiteID")
	@XmlIDREF
	public String getSite() {
		return site;
	}

	public void setSite(String site) {
		this.site = site;
	}

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	public String getObjectId() {
		return objectId;
	}

	@Column(name = "ObjectID", length = 100)
	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "Name", length = 100)
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "tag", length = 100)
	public String getTag() {
		return tag;
	}

	public void setTag(String tag) {
		this.tag = tag;
	}

	@Column(name = "SerialNumber", length = 100)
	public String getSerialNumber() {
		return SerialNumber;
	}

	public void setSerialNumber(String serialNumber) {
		SerialNumber = serialNumber;
	}

	@Column(name = "LastCheckUpdate")
	public LocalDateTime getLastCheckUpdate() {
		return lastCheckUpdate;
	}

	public void setLastCheckUpdate(LocalDateTime lastCheckUpdate) {
		this.lastCheckUpdate = lastCheckUpdate;
	}

	@Column(name = "LastComment", length = 100)
	public String getLastComment() {
		return lastComment;
	}

	public void setLastComment(String lastComment) {
		this.lastComment = lastComment;
	}

	@Column(name = "batterytypeid")
	@XmlIDREF
	public String getType() {
		return instanceType;
	}

	public void setType(String batteryType) {
		this.instanceType = batteryType;
	}

	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.BATTERY;
	}

	@Transient
	@XmlTransient
	public String getID_NPT() {
		return String.valueOf(getId());
	}

	@Override
	public Battery copy() {
		Battery newInstance = new Battery(getId());
		newInstance.setVersionId(getVersionId());
 		newInstance.setName(getName());
		newInstance.setExternalCode(getExternalCode());
		newInstance.setVersionId(getVersionId());
		newInstance.setSerialNumber(getSerialNumber());
		newInstance.setSite(getSite());
		newInstance.setType(getType());
		newInstance.setObjectId(getObjectId());

		return newInstance;
	}

	@Override
	@Transient
	@XmlTransient
	public String getDefaultBoardType() {
		return null;
	}

	@Override
	public Boolean hasGenericModel() {
		return null;
	}

	@Override
	public Boolean hasBloackBoxModel() {
		return null;
	}

	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	@Override
	@Transient
	public PossibleNodeType getNeType() {
 		return PossibleNodeType.BATTERY;
	}

}
