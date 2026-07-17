package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author nsamman
 *
 */

@Entity
@Table(name = "XDSL_SPLITTER")
public class XDSLSplitter extends Node<XDSLSplitter> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public XDSLSplitter() {
		setNeType(PossibleNodeType.XDSL_SPLITTER);
	}

	public XDSLSplitter(String id) {
		this();
		this.id = id;
	}

//	public XDSLSplitter(String versionId, String id) {
//		this(id);
//		setVersionId(versionId);
//	}
//	
	public XDSLSplitter(String id, String versionId, String xDSLSplitterType, String site, String name,
			String objectid) {
		this(id);
		this.versionId = versionId;
		this.instanceType = xDSLSplitterType;
		this.site = site;
		this.name = name;
		this.objectId = objectid;
	}

	@Id
	@Column(name = "id", unique = true, nullable = false)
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

	@Column(name = "XDSL_TYPE_ID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String xDSLSplitterType) {
		this.instanceType = xDSLSplitterType;
	}

	@Column(name = "SITEID")
	@XmlIDREF
	public String getSite() {
		return this.site;
	}

	public void setSite(String site) {
		this.site = site;
	}

	@Column(name = "NAME")
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "OBJECTID")
	public String getObjectId() {
		return this.objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Override
	@Transient
	@XmlTransient
	public String getRouteL1LinkIDsSeparatedwithColon() {
		return "";
	}

	@Override
	public void setRouteL1LinkIDsSeparatedwithColon(String routeL1LinkIDsSeparatedwithColon) {

	}

	@Override
	public Boolean hasBloackBoxModel() {
		return false;
	}

	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	@Override
	@Transient
	public XDSLSplitter getNptView() {
		return this;
	}
	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
 		return PointElementType.XDSL_SPLITTER;
	}

}
