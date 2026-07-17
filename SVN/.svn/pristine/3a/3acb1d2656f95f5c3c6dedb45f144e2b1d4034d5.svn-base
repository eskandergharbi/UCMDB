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
 * @author shami
 */

@Entity
@Table(name = "COREELEMENT")
public class CoreElement extends Node<CoreElement> {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private String preCfg;	
 	
	private String elementNodeId;
	
 	
	// Constructors
	
	/** Default Constructor */
	public CoreElement() {
		super();
		setNeType(PossibleNodeType.COREELEMENT);
		setOnSiteNumber(0);
		setSelectedOnGis(false);
	}
	
	/** Minimal Constructor */
	public CoreElement(String id) {
		this();
		this.id = id;
	}
	
	public CoreElement(String objectId, String neName,String site,String type){
		super();
		this.objectId=objectId;
		this.name=neName;
		this.site=site;
		this.instanceType=type;
 	}
		
	// Property accessors
	@Id
	@Column(name = "CoreElementID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "CoreElementTypeID")
	@XmlIDREF
	public String getType() {
		return   this.instanceType;
	}
	 public void setType(String CoreElementType) {
		this.instanceType = CoreElementType;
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
	
	@Column(name = "PreCfg")
	public String getPreCfg() {
		return preCfg;
	}
	
	public void setPreCfg(String preCfg) {
		this.preCfg = preCfg;
	}
	
	@Column(name = "OperatorID")
	@XmlIDREF
	public String getOperator() {
		return this.operator;
	}
	
	public void setOperator(String operator) {
		this.operator = operator;
	}
	
	 
	@Transient
	@Override
	public PointElementType getFollowedElmentType()
	{
		return PointElementType.COREELEMENT;
	}

	@Override
	@Transient
	public String getCatalogType() {		
		return getType();
	}


	@Override
	@Transient
	public CoreElement getNptView() {		
		return this;
	}
	
	@Column(name = "ElementNodeId", length = 100)
	public String getElementNodeId() {
		return elementNodeId;
	}
 public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	 
	
	@Override
	public CoreElement copy() {
		
		CoreElement newInstance = new CoreElement();
		copyNodeProperties(newInstance);
		newInstance.setName(getName());
		newInstance.setObjectId(getObjectId());
		newInstance.setVersionId(getVersionId());
		newInstance.setSite(getSite());
		newInstance.setType(getType());
		newInstance.setSelectedOnGis(false);
		newInstance.setOnSiteNumber(getOnSiteNumber());
		newInstance.setElementNodeId(getElementNodeId());
		 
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
	public Boolean hasBloackBoxModel() {
		return null;
	}
	 @Transient
	public String getOamIp() {
		return "";
	}
 
	@Transient
	@Override
	public LocalDateTime getProvisionedDate() {
		return super.getProvisionedDate();
	}
	 @Transient
	public String getSiteName(){
		return getSite();
	}
	 
	
}
