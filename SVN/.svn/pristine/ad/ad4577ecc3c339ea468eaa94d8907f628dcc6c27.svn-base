package com.nettom.ace.ucmdb.domain.model.network.gsm;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Node;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 *
 * @author habdine
 */
@Entity
@Table(name = "TRAU")
public class Trau extends Node<Trau> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	private Long reqNb16Kbps;
	private Float aterCsMarginThreshold;
	private Float aMarginThreshold;
	private String elementNodeId;

	// Constructors

	/** default constructor */
	public Trau() {
		setNeType(PossibleNodeType.TRAU);
		setSelectedOnGis(false);
		setOnSiteNumber(0);
	}

	/** minimal constructor */
	public Trau(String id) {
		this();
		this.id = id;
	}

	// Property accessors
	@Override
	@Id
	@Column(name = "TrauID", nullable = false)
	public String getId() {
		return this.id;
	}

	@Override
	public void setId(String id) {
		this.id = id;
	}

	@Override
	@Column(name = "SiteID")
	@XmlIDREF
	public String getSite() {
		return this.site;
	}

	@Override
	public void setSite(String site) {
		this.site = site;
	}

	@Override
	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}

	@Override
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "TrauTypeID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String trautype) {
		this.instanceType = trautype;
	}

	@Override
	@Column(name = "Name", length = 100)
	public String getName() {
		return this.name;
	}

	@Override
	public void setName(String name) {
		this.name = name;
	}

	@Override
	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return this.objectId;
	}

	@Override
	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "ReqNb16Kbps")
	public Long getReqNb16Kbps() {
		return reqNb16Kbps != null ? reqNb16Kbps : 0l;
	}

	public void setReqNb16Kbps(Long reqNb16Kbps) {
		this.reqNb16Kbps = reqNb16Kbps;
	}

	public boolean compare(Trau trau) {
		if (trau == null) {
			return false;
		}
		if (id.equals(trau.getId())) {
			return true;
		} else if (trau.getObjectId() != null && objectId != null && objectId.equals(trau.getObjectId())) {
			return true;
		} else if (trau.getName() != null && name != null && name.equals(trau.getName())) {
			return true;
		}
		return false;
	}

	@Column(name = "AterCsMarginThreshold")
	public Float getAterCsMarginThreshold() {
		return aterCsMarginThreshold;
	}

	public void setAterCsMarginThreshold(Float aterCsMarginThreshold) {
		this.aterCsMarginThreshold = aterCsMarginThreshold;
	}

	@Column(name = "AMarginThreshold")
	public Float getaMarginThreshold() {
		return aMarginThreshold;
	}

	public void setaMarginThreshold(Float aMarginThreshold) {
		this.aMarginThreshold = aMarginThreshold;
	}

	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

	@Override
	@Column(name = "ElementNodeId", length = 100)
	public String getElementNodeId() {
		return elementNodeId;
	}

	@Override
	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.TRAU;
	}

	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	@Override
	@Transient
	public Trau getNptView() {
		return this;
	}

	@Override
	public void setInsertdate(LocalDateTime insertdate) {
		super.setInsertdate(insertdate);
	}

	@Override
	public void setChangedate(LocalDateTime changedate) {
		super.setChangedate(changedate);
	}

	@Override
	public void setNetStatus(String netStatus) {
		super.setNetStatus(netStatus);
	}

	@Override
	public void setProvisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}

	@Transient
	public String getOamIp() {
		return "";
	}

	public void setTrauType(String trauType) {
		setType(trauType);
	}

	@XmlTransient
	@Transient
	public String getTrauType() {
		return getType();
	}

}
