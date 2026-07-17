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
 * @author habdine
 */
@Entity
@Table(name = "GGSN")
public class Ggsn extends Node<Ggsn> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	private Long nbSimActiveGprsUsers100;
	private Long nbSimActiveGprsUsers95;
	private Long nbSimActiveGprsUsers98;
	private Float gprsDlTrputSimulation100;
	private Float gprsDlTrputSimulation95;
	private Float gprsDlTrputSimulation98;

	private Long nbSimUmtsPsUsers100;
	private Long nbSimUmtsPsUsers95;
	private Long nbSimUmtsPsUsers98;
	private Float psDlTrput100;
	private Float psDlTrput95;
	private Float psDlTrput98;
	private Long nbSimHsdpaUsers100;
	private Long nbSimHsdpaUsers95;
	private Long nbSimHsdpaUsers98;
	private String elementNodeId;

	private Integer maxNbThroughput;

	// Constructors
	public final static String GGSN = "ggsn";

	/** Default Constructor */
	public Ggsn() {
		super();
		setNeType(PossibleNodeType.GGSN);
		setOnSiteNumber(0);// will be filled when adding new components to
							// site(filling the treemaps);
		setSelectedOnGis(false);
	}

	/** Minimal Constructor */
	public Ggsn(String id) {
		this();
		this.id = id;

	}

	// Property accessors
	@Id
	@Column(name = "GgsnID", nullable = false)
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

	@Column(name = "GgsnTypeID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String ggsntype) {
		this.instanceType = ggsntype;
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

	@Column(name = "nbSimActiveGprsUsers100")
	public Long getNbSimActiveGprsUsers100() {
		return nbSimActiveGprsUsers100;
	}

	public void setNbSimActiveGprsUsers100(Long nbSimActiveGprsUsers100) {
		this.nbSimActiveGprsUsers100 = nbSimActiveGprsUsers100;
	}

	@Column(name = "nbSimActiveGprsUsers95")
	public Long getNbSimActiveGprsUsers95() {
		return nbSimActiveGprsUsers95;
	}

	public void setNbSimActiveGprsUsers95(Long nbSimActiveGprsUsers95) {
		this.nbSimActiveGprsUsers95 = nbSimActiveGprsUsers95;
	}

	@Column(name = "nbSimActiveGprsUsers98")
	public Long getNbSimActiveGprsUsers98() {
		return nbSimActiveGprsUsers98;
	}

	public void setNbSimActiveGprsUsers98(Long nbSimActiveGprsUsers98) {
		this.nbSimActiveGprsUsers98 = nbSimActiveGprsUsers98;
	}

	@Column(name = "gprsDlTrputSimulation100")
	public Float getGprsDlTrputSimulation100() {
		return gprsDlTrputSimulation100;
	}

	public void setGprsDlTrputSimulation100(Float gprsDlTrputSimulation100) {
		this.gprsDlTrputSimulation100 = gprsDlTrputSimulation100;
	}

	@Column(name = "gprsDlTrputSimulation95")
	public Float getGprsDlTrputSimulation95() {
		return gprsDlTrputSimulation95;
	}

	public void setGprsDlTrputSimulation95(Float gprsDlTrputSimulation95) {
		this.gprsDlTrputSimulation95 = gprsDlTrputSimulation95;
	}

	@Column(name = "gprsDlTrputSimulation98")
	public Float getGprsDlTrputSimulation98() {
		return gprsDlTrputSimulation98;
	}

	public void setGprsDlTrputSimulation98(Float gprsDlTrputSimulation98) {
		this.gprsDlTrputSimulation98 = gprsDlTrputSimulation98;
	}

	@Column(name = "nbSimUmtsPsUsers100")
	public Long getNbSimUmtsPsUsers100() {
		return nbSimUmtsPsUsers100;
	}

	public void setNbSimUmtsPsUsers100(Long nbSimUmtsPsUsers100) {
		this.nbSimUmtsPsUsers100 = nbSimUmtsPsUsers100;
	}

	@Column(name = "nbSimUmtsPsUsers95")
	public Long getNbSimUmtsPsUsers95() {
		return nbSimUmtsPsUsers95;
	}

	public void setNbSimUmtsPsUsers95(Long nbSimUmtsPsUsers95) {
		this.nbSimUmtsPsUsers95 = nbSimUmtsPsUsers95;
	}

	@Column(name = "nbSimUmtsPsUsers98")
	public Long getNbSimUmtsPsUsers98() {
		return nbSimUmtsPsUsers98;
	}

	public void setNbSimUmtsPsUsers98(Long nbSimUmtsPsUsers98) {
		this.nbSimUmtsPsUsers98 = nbSimUmtsPsUsers98;
	}

	@Column(name = "psDlTrput100")
	public Float getPsDlTrput100() {
		return psDlTrput100;
	}

	public void setPsDlTrput100(Float psDlTrput100) {
		this.psDlTrput100 = psDlTrput100;
	}

	@Column(name = "psDlTrput95")
	public Float getPsDlTrput95() {
		return psDlTrput95;
	}

	public void setPsDlTrput95(Float psDlTrput95) {
		this.psDlTrput95 = psDlTrput95;
	}

	@Column(name = "psDlTrput98")
	public Float getPsDlTrput98() {
		return psDlTrput98;
	}

	public void setPsDlTrput98(Float psDlTrput98) {
		this.psDlTrput98 = psDlTrput98;
	}

	@Column(name = "nbSimHsdpaUsers100")
	public Long getNbSimHsdpaUsers100() {
		return nbSimHsdpaUsers100;
	}

	public void setNbSimHsdpaUsers100(Long nbSimHsdpaUsers100) {
		this.nbSimHsdpaUsers100 = nbSimHsdpaUsers100;
	}

	@Column(name = "nbSimHsdpaUsers95")
	public Long getNbSimHsdpaUsers95() {
		return nbSimHsdpaUsers95;
	}

	public void setNbSimHsdpaUsers95(Long nbSimHsdpaUsers95) {
		this.nbSimHsdpaUsers95 = nbSimHsdpaUsers95;
	}

	@Column(name = "nbSimHsdpaUsers98")
	public Long getNbSimHsdpaUsers98() {
		return nbSimHsdpaUsers98;
	}

	public void setNbSimHsdpaUsers98(Long nbSimHsdpaUsers98) {
		this.nbSimHsdpaUsers98 = nbSimHsdpaUsers98;
	}

	@Column(name = "maxNbThroughput")
	public Integer getMaxNbThroughput() {
		return maxNbThroughput;
	}

	public void setMaxNbThroughput(Integer maxNbThroughput) {
		this.maxNbThroughput = maxNbThroughput;
	}

	@Column(name = "ElementNodeId", length = 100)
	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.GGSN;
	}

	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	@Override
	@Transient
	public Ggsn getNptView() {
		return this;
	}

	private Ggsn copyView() {

		Ggsn newInstance = new Ggsn();
		copyNodeProperties(newInstance);
		newInstance.setId(getId());
		newInstance.setVersionId(getVersionId());
		newInstance.setNbSimActiveGprsUsers100(getNbSimActiveGprsUsers100());
		newInstance.setNbSimActiveGprsUsers95(nbSimActiveGprsUsers95);
		;
		newInstance.setNbSimActiveGprsUsers98(nbSimActiveGprsUsers98);
		;
		newInstance.setGprsDlTrputSimulation100(gprsDlTrputSimulation100);
		;
		newInstance.setGprsDlTrputSimulation95(gprsDlTrputSimulation95);
		;
		newInstance.setGprsDlTrputSimulation98(gprsDlTrputSimulation98);
		;
		newInstance.setNbSimUmtsPsUsers100(nbSimUmtsPsUsers100);
		;
		newInstance.setNbSimUmtsPsUsers95(nbSimUmtsPsUsers95);
		;
		newInstance.setNbSimUmtsPsUsers98(nbSimUmtsPsUsers98);
		;
		newInstance.setPsDlTrput100(psDlTrput100);
		;
		newInstance.setPsDlTrput95(psDlTrput95);
		;
		newInstance.setPsDlTrput98(psDlTrput98);
		;
		newInstance.setNbSimHsdpaUsers100(nbSimHsdpaUsers100);
		;
		newInstance.setNbSimHsdpaUsers95(nbSimHsdpaUsers95);
		;
		newInstance.setNbSimHsdpaUsers98(nbSimHsdpaUsers98);
		;
		newInstance.setElementNodeId(elementNodeId);
		;
		newInstance.setMaxNbThroughput(maxNbThroughput);
		;
		return newInstance;
	}

	public void setGgsnType(String ggsnType) {
		setType(ggsnType);
	}

	@Transient
	public String getGgsnType() {
		return getType();
	}

	public void setInsertdate(LocalDateTime insertdate) {
		super.setInsertdate(insertdate);
	}

	public void setChangedate(LocalDateTime changedate) {
		super.setChangedate(changedate);
	}

	@Transient
	public String getOamIp() {
		return "";
	}
 
	public void setProvisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}

	@Transient
	public String getMcc() {
		return "";
	}

	@Transient
	public String getMnc() {
		return "";
	}

}
