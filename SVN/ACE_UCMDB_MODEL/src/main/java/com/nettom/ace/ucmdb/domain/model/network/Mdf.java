package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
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
@Table(name = "MDF")
public class Mdf extends Node<Mdf> { //CopperDistributionFrame

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	public static final String MEDIUM_TYPE = "Copper";

	private String parentId;
	private OspParentType parentType;
	private String workArea;
	private LocalDateTime work;
	private String workBy;
	private String code;
	private String exchangeCode;
	private Double longitude;
	private Double latitude;
	private String zoneId;

	private Integer maxPortCount = 0;
	private Integer bswCount = 0;

	private String code2;

	// Constructors

	/** default constructor */
	public Mdf() {
		setNeType(PossibleNodeType.MDF);
		 
	}

	/** minimal constructor */
	public Mdf(String id) {
		this();
		this.id = id;
	}

	public Mdf(String _version, String _MDFID, String _MDFSite, boolean _isSelected) {
		this(_MDFID);
		setVersionId(_version);
		setSite(_MDFSite); 
	}

	/** full constructor */
	public Mdf(String id, String versionId, String site, String name, String objectid) {
		this(id);
		this.site = site;
		this.name = name;
		this.objectId = objectid;
		this.versionId = versionId;
	}

	// Property accessors
	@Id
	@Column(name = "mdfid", unique = true, nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "MdfTypeID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String mdfType) {
		this.instanceType = mdfType;
	}

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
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
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.MDF;
	}

	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	// ************ Functions from Bean
	@Override
	public Mdf copy() {

		Mdf newInstance = new Mdf(getVersionId(), getId(), getSite(), false);
		newInstance.setName(getName());
		newInstance.setExternalCode(getExternalCode());
		newInstance.setObjectId(getObjectId());
		newInstance.setVersionId(getVersionId());
		newInstance.setCode(getCode());
		newInstance.setParentId(getParentId());
		newInstance.setParentType(getParentType());
		newInstance.setWork(getWork());
		newInstance.setWorkArea(getWorkArea());
		newInstance.setWorkBy(getWorkBy());
		newInstance.setType(getType());
		newInstance.setExchangeCode(getExchangeCode());
		newInstance.setCode2(getCode2());
		return newInstance;
	}

	@Transient
	public String getID_NPT() {
		return String.valueOf(getId());
	}

	@Override
	@Transient
	public Mdf getNptView() {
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

	@Column(name = "EXCH_WAREA")
	public String getWorkArea() {
		return workArea;
	}

	public void setWorkArea(String workArea) {
		this.workArea = workArea;
	}

	@Column(name = "WORK_DATE")
	public LocalDateTime getWork() {
		return work;
	}

	public void setWork(LocalDateTime work) {
		this.work = work;
	}

	@Column(name = "WORK_BY")
	public String getWorkBy() {
		return workBy;
	}

	public void setWorkBy(String workBy) {
		this.workBy = workBy;
	}

	@Column
	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	@Column(name = "EXC_CODE", length = 100)
	public String getExchangeCode() {
		return exchangeCode;
	}

	public void setExchangeCode(String exchangeCode) {
		this.exchangeCode = exchangeCode;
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

	@Column(name = "MAX_PORT_COUNT")
	public Integer getMaxPortCount() {
		return maxPortCount;
	}

	public void setMaxPortCount(Integer maxPortCount) {
		this.maxPortCount = maxPortCount;
	}

	@Column(name = "BSW_COUNT")
	public Integer getBswCount() {
		return bswCount;
	}

	public void setBswCount(Integer bswCount) {
		this.bswCount = bswCount;
	}

	@Column(name = "CODE2")
	public String getCode2() {
		return this.code2;
	}

	public void setCode2(String code2) {
		this.code2 = code2;
	}

	@Transient
	@Override
	public String getNeExchange() {
		return getExchangeCode();
	}

}