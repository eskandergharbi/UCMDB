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
 * @author habdine
 */

@Entity
@Table(name = "ODF")
public class Odf extends Node<Odf> { //FiberDistributionFrame

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	public static final String MEDIUM_TYPE = "Fiber";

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

	private String code2;

	// the new AP/ODF after Cutover
	private String newOdf;

	// Constructors
	/** default constructor */
	public Odf() {
		setNeType(PossibleNodeType.ODF);
		setSelectedOnGis(false);
		setOnSiteNumber(0);// will be filled when adding new components to
							// site(filling the treemaps);
	}

	/** minimal constructor */
	public Odf(String id) {
		this();
		this.id = id;
	}

//	public Odf(String versionId, String id) {		
//		this(id);
//		setVersionId(versionId);
//	}

	// Property accessors
	@Id
	@Column(name = "OdfID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "OdfTypeID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String odfType) {
		this.instanceType = odfType;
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
		return PointElementType.ODF;
	}

	// ***************** Functions from Bean
	@Override
	public Odf copy() {
		Odf newInstance = new Odf(getId());
		newInstance.setName(getName());
		newInstance.setExternalCode(getExternalCode());
		newInstance.setVersionId(getVersionId());
		newInstance.setSite(getSite());
		newInstance.setSelectedOnGis(false);
		newInstance.setOnSiteNumber(getOnSiteNumber());
		newInstance.setType(getType());
		newInstance.setObjectId(getObjectId());
		newInstance.setParentId(getParentId());
		newInstance.setParentType(getParentType());
		newInstance.setCode(getCode());
		newInstance.setCode2(getCode2());
		newInstance.setExchangeCode(getExchangeCode());

		return newInstance;
	}

	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	@Override
	@Transient
	public Odf getNptView() {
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

	@Column(name = "NEW_ODF")
	public String getNewOdf() {
		return newOdf;
	}

	public void setNewOdf(String newOdf) {
		this.newOdf = newOdf;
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
