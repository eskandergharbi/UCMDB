package com.nettom.ace.ucmdb.domain.model.network;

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
 */

@Entity
@Table(name = "MDU")
public class MDU extends Node<MDU> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private String parentId;
	private String exchangeCode;

	// Constructors
	/** default constructor */
	public MDU() {
		setNeType(PossibleNodeType.MDU);
		 
	}

	public MDU(String objectId, String neName, String site, String type, String parentId) {
		super();
		this.objectId = objectId;
		this.name = neName;
		this.site = site;
		this.instanceType = type;
		this.parentId = parentId;
	}

	/** minimal constructor */
	public MDU(String id) {
		this();
		this.id = id;
	}

	public MDU(String id, String versionId, String nodeType, String site, String name, String objectId) {
		this(id);
		this.versionId = versionId;
		this.instanceType = nodeType;
		this.site = site;
		this.name = name;
		this.objectId = objectId;
	}

	// Property accessors
	@Id
	@Column(name = "MduID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "MduTypeID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String mduType) {
		this.instanceType = mduType;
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

	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.MDU;
	}

	// ****************** Function from Bean

	@Override
	public MDU copy() {
		MDU newInstance = new MDU(getId());
		newInstance.setVersionId(getVersionId());
		newInstance.setSite(getSite());
		newInstance.setType(getType());
 		newInstance.setName(getName());
		newInstance.setExternalCode(getExternalCode());
		newInstance.setVersionId(getVersionId());
		newInstance.setObjectId(getObjectId());
		newInstance.setParentId(getParentId());
		newInstance.setExchangeCode(getExchangeCode());
		// copyConfigurationToNewNode(newInstance);
		return newInstance;
	}

	@Override
	@Transient
	public String getID_NPT() {
		return getId();
	}

	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	@Override
	@Transient
	public MDU getNptView() {
		return this;
	}

	@Column(name = "ParentId")
	public String getParentId() {
		return this.parentId;
	}

	public void setParentId(String parentId) {
		this.parentId = parentId;
	}

	@Column(name = "EXC_CODE", length = 100)
	public String getExchangeCode() {
		return exchangeCode;
	}

	public void setExchangeCode(String exchangeCode) {
		this.exchangeCode = exchangeCode;
	}

	@Transient
	@Override
	public String getNeExchange() {
		return getExchangeCode();
	}
}