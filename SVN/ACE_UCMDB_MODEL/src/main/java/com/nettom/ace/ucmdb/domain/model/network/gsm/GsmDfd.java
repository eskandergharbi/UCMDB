package com.nettom.ace.ucmdb.domain.model.network.gsm;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlType;

import com.nettom.ace.ucmdb.domain.model.network.Dfd;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
@Table(name = "GSMDFD")
@XmlAccessorType(XmlAccessType.PROPERTY)
@XmlType(name = "GsmDfd")
public class GsmDfd extends Dfd<GsmDfd> {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	 
	// Constructors
	
	/** default constructor */
	public GsmDfd() {
		 
	}
	
	/** minimal constructor */
	public GsmDfd(String id) {
		this();
		this.id = id;
	}
	
	public GsmDfd(String _version, String _DFDID, String _DFDSite, boolean _isSelected, int _onSiteNumber) {
		this(_DFDID);
		setVersionId(_version);
 	}
	
	// Property accessors
	@Id
	@Column(name = "DfdID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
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
	public PointElementType getFollowedElmentType()
	{
		return PointElementType.DDF;
	}

	@Override
	@Transient
	public String getCatalogType() {		
		return null;
	}
	
	 
	 
	 
	@Transient
	public String getLowerCaseName(){
		return getName().toLowerCase();
	}
	
	@Transient
	public String getLowerCaseObjectId(){
		return getObjectId().toLowerCase();
	}

	@Transient
	@Override
	public GsmDfd getNptView() {
 		return this;
	}
 
}
