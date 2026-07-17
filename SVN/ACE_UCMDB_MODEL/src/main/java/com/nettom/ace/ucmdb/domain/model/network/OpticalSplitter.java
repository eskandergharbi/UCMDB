package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author ochaaban
 *
 */

@Entity
@Table(name = "OPTICAL_SPLITTER")
public class OpticalSplitter extends Node<OpticalSplitter> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields

	private String parentId;
	private OspParentType parentType;
	private String exchangeCode;
	private String code;
	private Double longitude;
	private Double latitude;
	private String zoneId;

	private String code2;

	// new FDH after Cutover
	private String newOpticalSplitter;

	// Constructors

	/** default constructor */
	public OpticalSplitter() {
		setNeType(PossibleNodeType.Optical_Splitter);
		setSelectedOnGis(false);
		setOnSiteNumber(0);
	}

	/** minimal constructor */
	public OpticalSplitter(String id) {
		this();
		this.id = id;
	}
	

//	public OpticalSplitter(String versionId, String id) {
//		this(id);
//		setVersionId(versionId);
//	}
//
//	/** full constructor */
	public OpticalSplitter(String id, String versionId, String opticalSplitterType, String site, String name,
			String objectid) {
		this(id);
		this.versionId = versionId;
		this.instanceType = opticalSplitterType;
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

	@Column(name = "osplitter_type_id")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String opticalSplitterType) {
		this.instanceType = opticalSplitterType;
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
		return PointElementType.Optical_Splitter;
	}

	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	@Override
	@Transient
	public OpticalSplitter getNptView() {
		return this;
	}

	@Column(name = "ParentId")
	public String getParentId() {
		return parentId;
	}

	public void setParentId(String parentId) {
		this.parentId = parentId;
	}

	@Enumerated(EnumType.STRING)
	@Column(name = "ParentType")
	public OspParentType getParentType() {
		return parentType;
	}

	public void setParentType(OspParentType parentType) {
		this.parentType = parentType;
	}

	@Column(name = "EXC_CODE", length = 100)
	public String getExchangeCode() {
		return exchangeCode;
	}

	public void setExchangeCode(String exchangeCode) {
		this.exchangeCode = exchangeCode;
	}

	@Column(name = "CODE", length = 100)
	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	@Column(name = "LONGITUDE")
	public Double getLongitude() {
		return longitude;
	}

	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}

	@Column(name = "LATITUDE")
	public Double getLatitude() {
		return latitude;
	}

	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}

	@Column(name = "ZONE_ID")
	public String getZoneId() {
		return zoneId;
	}

	public void setZoneId(String zoneId) {
		this.zoneId = zoneId;
	}

	@Column(name = "NEW_OPTICAL_SPLITTER")
	public String getNewOpticalSplitter() {
		return newOpticalSplitter;
	}

	public void setNewOpticalSplitter(String newOpticalSplitter) {
		this.newOpticalSplitter = newOpticalSplitter;
	}

	@Column(name = "CODE2")
	public String getCode2() {
		return this.code2;
	}

	public void setCode2(String code2) {
		this.code2 = code2;
	}

}