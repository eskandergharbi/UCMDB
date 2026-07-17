package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dimension.DimPwNode;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author ochaaban
 *
 */

@Entity
@Table(name = "ONT")
public class ONT extends Node<ONT> implements DimPwNode {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	private String exchangeCode;

	@SuppressWarnings("unused")
	private boolean enablePW = true;
	// Constructors

	/** default constructor */
	public ONT() {
		setNeType(PossibleNodeType.ONT);
		setSelectedOnGis(false);
		setOnSiteNumber(0);
	}

	/** minimal constructor */
	public ONT(String id) {
		this();
		this.id = id;
	}

//	public ONT(String versionId, String id) {
//		this(id);
//		setVersionId(versionId);
//	}
//
//
//	/** full constructor */
	public ONT(String id, String versionId, String ontType, String site, String name, String objectid) {
		this(id);
		this.instanceType = ontType;
		this.versionId = versionId;
		this.site = site;
		this.name = name;
		this.objectId = objectid;
	}

	// Property accessors
	@Id
	@Column(name = "id", unique = true, nullable = false, length = 100)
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

	@Column(name = "ont_type_id")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String ontType) {
		this.instanceType = ontType;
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
		return PointElementType.ONT;
	}

	@Column(name = "enablePW")
	public Boolean getEnablePW() {
		return true;
	}

	public void setEnablePW(boolean enablePW) {
		this.enablePW = enablePW;
	}

	@Override
	@Transient
	@XmlTransient
	public Boolean isPwNode() {
		return true;
	}

	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	@Override
	@Transient
	public ONT getNptView() {
		return this;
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