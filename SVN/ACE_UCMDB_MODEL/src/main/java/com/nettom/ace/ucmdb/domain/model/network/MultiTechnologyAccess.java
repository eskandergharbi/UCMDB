package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author ochaaban
 */

@Entity
@Table(name = "MULTITECHNOLOGYACCESS")
public class MultiTechnologyAccess extends Node<MultiTechnologyAccess> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	private String parentId;
	private String exchangeCode;

	// Constructors

	/** default constructor */
	public MultiTechnologyAccess() {
		setNeType(PossibleNodeType.MultiTechnologyAccess);
		setSelectedOnGis(false);
		setOnSiteNumber(0);
	}

	public MultiTechnologyAccess(String objectId, String neName, String site, String type) {
		super();
		this.objectId = objectId;
		this.name = neName;
		this.site = site;
		this.instanceType = type;
	}

	/** minimal constructor */
	public MultiTechnologyAccess(String id) {
		this();
		this.id = id;
	}

	// public MultiTechnologyAccess(String versionId, String id) {
	// this(id);
	// setVersionId(versionId);
	// }

	/** full constructor */
	public MultiTechnologyAccess(String id, String versionId, String oltType, String site, String name,
			String objectid) {
		this(id);
		this.versionId = versionId;
		this.instanceType = oltType;
		this.site = site;
		this.name = name;
		this.objectId = objectid;
	}

	// Property accessors
	@Id
	@Column(name = "multiTechnologyAccessid", unique = true, nullable = false, length = 100)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@JoinColumn(name = "versionid")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "multiTechnologyAccessTypeId")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String oltType) {
		this.instanceType = oltType;
	}

	@Column(name = "siteid")
	@XmlIDREF
	public String getSite() {
		return this.site;
	}

	public void setSite(String site) {
		this.site = site;
	}

	@Column(name = "name")
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "objectid")
	public String getObjectId() {
		return this.objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.MultiTechnologyAccess;
	}

	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	@Override
	@Transient
	public MultiTechnologyAccess getNptView() {
		return this;
	}

	@Column(name = "ParentId")
	public String getParentId() {
		return parentId;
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