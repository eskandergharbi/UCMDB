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
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficNode;
import com.nettom.ace.ucmdb.domain.model.network.Node;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
@Table(name = "MFS")
public class Mfs extends Node<Mfs> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private Long gbReqNbPcmChanBeforeSFAlloc;
	private Float gbOverheadFactor;
	private Float loadfactor4overloadedalarms;
	private String elementNodeId;

	// Constructors
	/** default constructor */
	public Mfs() {
		setNeType(PossibleNodeType.MFS);
		setSelectedOnGis(false);
		setOnSiteNumber(0);
	}

	/** minimal constructor */
	public Mfs(String id) {
		this();
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "MfsID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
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

	@Column(name = "SiteID")
	@XmlIDREF
	public String getSite() {
		return this.site;
	}

	public void setSite(String site) {
		this.site = site;
	}

	@Column(name = "MfsTypeID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String mfstype) {
		this.instanceType = mfstype;
	}

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "GbReqNbPcmChanBeforeSFAlloc")
	public Long getGbReqNbPcmChanBeforeSFAlloc() {
		return gbReqNbPcmChanBeforeSFAlloc;
	}

	public void setGbReqNbPcmChanBeforeSFAlloc(Long gbReqNbPcmChanBeforeSFAlloc) {
		this.gbReqNbPcmChanBeforeSFAlloc = gbReqNbPcmChanBeforeSFAlloc;
	}

	@Column(name = "GbOverheadFactor")
	public Float getGbOverheadFactor() {
		if (gbOverheadFactor != null)
			return gbOverheadFactor;
		return 1f;

	}

	public void setGbOverheadFactor(Float gbOverheadFactor) {
		this.gbOverheadFactor = gbOverheadFactor;
	}

	@Column(name = "LoadFactor4OverloadedAlarms")
	public Float getLoadfactor4overloadedalarms() {
		return loadfactor4overloadedalarms;
	}

	public void setLoadfactor4overloadedalarms(Float loadfactor4overloadedalarms) {
		this.loadfactor4overloadedalarms = loadfactor4overloadedalarms;
	}

	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

	@Column(name = "ElementNodeId", length = 100)
	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	public boolean compare(Mfs mfs) {
		if (mfs == null) {
			return false;
		}
		if (id.equals(mfs.getId())) {
			return true;
		} else if (mfs.getObjectId() != null && objectId != null && objectId.equals(mfs.getObjectId())) {
			return true;
		} else if (mfs.getName() != null && name != null && name.equals(mfs.getName())) {
			return true;
		}
		return false;
	}

	@Transient
	public TrafficNode getTrafficNode() {
		return TrafficNode.MFS;
	}

	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.MFS;
	}
	// *********************************************************

	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	@Override
	@Transient
	public Mfs getNptView() {
		return this;
	}

	// *********** Functions from Bean

	public Mfs copy() {
		Mfs aNewMFS = copyViewPart();
		aNewMFS.setParentTelecomComponent(this.getParentTelecomComponent());
		// aNewMFS.setRouteL1LinkIDsSeparatedwithColon(MfsView.getRoute());
		return aNewMFS;
	}

	private Mfs copyViewPart() {
		Mfs newInstance = new Mfs(getId());
		newInstance.setVersionId(getVersionId());
		newInstance.setSite(getSite());
		newInstance.setType(getType());
		newInstance.setSelectedOnGis(false);
		newInstance.setOnSiteNumber(getOnSiteNumber());
		newInstance.setName(getName());
		newInstance.setExternalCode(getExternalCode());
		newInstance.setObjectId(getObjectId());

		return newInstance;
	}

	@Transient
	public String getSiteid() {
		if (getSite() != null)
			return getSite();
		return "";
	}

	@Transient
	public String getTypeID() {

		if (getType() != null)
			return getType();
		return "";
	}

	public void setMFSType(String MFSType) {
		setType(MFSType);
	}

	@Transient
	@XmlTransient
	public String getMFSType() {
		return getType();
	}

	@Transient
	public String getNameForMainMfs() {
		String trafficName = "";
		if (this.isMfsTraffic()) {
			trafficName = this.getName().substring(0, 4);
		}
		return trafficName;
	}

	@Transient
	public boolean isMfsTraffic() {

		// if (this.getName().length()>6)
		// return true;
		// else
		return false;
	}

	public void setInsertdate(LocalDateTime insertdate) {
		super.setInsertdate(insertdate);
	}

	public void setChangedate(LocalDateTime changedate) {
		super.setChangedate(changedate);
	}

	public void setNetStatus(String netStatus) {
		super.setNetStatus(netStatus);
	}

	public void setProvisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}

	@Transient
	public String getOamIp() {
		return "";
	}

}