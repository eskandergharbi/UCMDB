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
@Table(name = "GENERATOR")
public class Generator extends PowerInstance {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Constructors
	/** default constructor */
	public Generator() {
		super();
	}

	/** minimal constructor */
	public Generator(String id) {
		this();
		this.id = id;
	}

//	public Generator(String versionId, String id) {
//		this(id);
//		setVersionId(versionId);
//	}

	// Property accessors
	@Id
	@Column(name = "GeneratorId", nullable = false)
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

	@Column(name = "generatortypeid")
	@XmlIDREF
	public String getType() {
		return instanceType;
	}

	public void setType(String generatorType) {
		this.instanceType = generatorType;
	}

	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.GENERATOR;
	}
	

	@Override
	@Transient
	@XmlTransient
	public String getID_NPT() {
		return String.valueOf(getId());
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
	public Generator copy() {
		Generator newInstance = new Generator(getId());
 		newInstance.setName(getName());
		newInstance.setExternalCode(getExternalCode());
		newInstance.setVersionId(getVersionId());
		newInstance.setSerialNumber(getSerialNumber());
		newInstance.setSite(getSite());
		newInstance.setType(getType());
		newInstance.setObjectId(getObjectId());

 		return newInstance;
	}

	@Transient
	@Override
	public PossibleNodeType getNeType() {
		return PossibleNodeType.GENERATOR;
	}

}
