package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */

@Entity
@Table(name = "SMARTEXTENSION")
public class SmartExtension extends CrossConnection<SmartExtension> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Constructors
	/** default constructor */
	public SmartExtension() {
		setNeType(PossibleNodeType.SmartExtension);
	 
	}

	/** minimal constructor */
	public SmartExtension(String id) {
		this();
		this.id = id;
	}

//	public SmartExtension(String versionId, String id) {
//		this(id);
//		setVersionId(versionId);
//	}

	// Property accessors
	@Id
	@Column(name = "SmartExtensionID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "SmartExtensionTypeID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String admType) {
		this.instanceType = admType;
	}

	@Column(name = "SiteID")
	@XmlIDREF
	public String getSite() {
		return this.site;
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

	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.SmartExtension;
	}

	// ************************** Functions from Bean
	@Override
	public SmartExtension copy() {
		SmartExtension newInstance = new SmartExtension(getId());
		newInstance.setName(getName());
		newInstance.setExternalCode(getExternalCode());
		newInstance.setVersionId(getVersionId());
		newInstance.setSite(getSite());
 		newInstance.setType(getType());
		newInstance.setObjectId(getObjectId());

		return newInstance;
	}

	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	@Override
	@Transient
	public SmartExtension getNptView() {
		return this;
	}

}