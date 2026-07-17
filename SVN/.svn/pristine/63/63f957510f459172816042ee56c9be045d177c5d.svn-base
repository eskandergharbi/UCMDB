package com.nettom.ace.ucmdb.domain.model.network.gsm;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.CrossConnection;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
@Table(name = "DXX")
public class Dxx extends CrossConnection<Dxx> {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
 	
	// Constructors
	/** default constructor */
	public Dxx() {
		setNeType(PossibleNodeType.DXX);
		setSelectedOnGis(false);
		setOnSiteNumber(0);

	}
	
	/** minimal constructor */
	public Dxx(String id) {
		this();
		this.id = id;
	}
	
	// Property accessors
	@Id
	@Column(name = "DxxID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "DxxTypeID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}
	
	public void setType(String dxxtype) {
		this.instanceType = dxxtype;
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
	public PointElementType getFollowedElmentType()
	{
		return PointElementType.DXX;
	}
	
	
	//************** Functions from Bean
	@Override
	public Dxx copy() {
		Dxx newInstance = new Dxx(getId());
		newInstance.setName(getName());
		newInstance.setExternalCode(getExternalCode());
		newInstance.setVersionId(getVersionId());
		newInstance.setSite(getSite());
		newInstance.setType(getType());
		newInstance.setObjectId(getObjectId());
 
		
		return newInstance;
	}
	
	@Transient
	public String getSiteid() {
		if(getSite() != null)
			return getSite();
		return "";
	}
	
	@Transient
	public String getTypeID() {
		if(getType() != null)
			return getType();
		return "";
	}
	
	 
	
	@Override
	@Transient
	public String getCatalogType() {		
		return getType();
	}


	@Override
	@Transient
	public Dxx getNptView() {		
		return this;
	}
 
}
