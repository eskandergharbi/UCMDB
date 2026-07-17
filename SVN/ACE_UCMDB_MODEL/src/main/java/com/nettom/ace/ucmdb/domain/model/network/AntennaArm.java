package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author amallat
 */

@Entity
@Table(name = "ANTENNAARM")
public class AntennaArm extends Followed
		implements NptObject<AntennaArm>, IElementWithAdditionalInfo, IElementWithName, EntryWithObjectId {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	// Fields
	private String name;
	private String objectId;
	private String antenna;
	private String site;
	private String type;
	private String versionId;
	private String support;

	private String elementNodeId;

	// Constructors
	/** Default Constructor */
	public AntennaArm() {
		super();
	}

	/** Minimal Constructor */
	public AntennaArm(String id) {
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "ANTENNAARMID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "NAME", length = 100, nullable = false)
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "ANTENNAARMTYPEID")
	@XmlIDREF
	public String getAntennaArmType() {
		return type;
	}

	public void setAntennaArmType(String type) {
		this.type = type;
	}

	@Column(name = "SITEID")
	@XmlIDREF
	public String getSite() {
		return site;
	}

	public void setSite(String site) {
		this.site = site;
	}

	@Column(name = "RADIOANTENNAID")
	@XmlIDREF
	public String getRadioAntenna() {
		return antenna;
	}

	public void setRadioAntenna(String antenna) {
		this.antenna = antenna;
	}

	@Column(name = "ANTENNASUPPORTID")
	@XmlIDREF
	public String getAntennaSupport() {
		return support;
	}

	public void setAntennaSupport(String support) {
		this.support = support;
	}

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "ElementNodeId", length = 100)
	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

	@Transient
	public PointElementType getFollowedElmentType() {
		return PointElementType.AntennaArm;
	}

	// ***************** Functions from Bean
	@Override
	@Transient
	public String getID_NPT() {
		return getId();
	}

	@Override
	@Transient
	public AntennaArm getNptView() {
		return this;
	}

	public String toString() {
		return getName();
	}

	@Override
	public int compareTo(Object o) {
		return toString().compareTo(o.toString());
	}

	public void setNetStatus(String netStatus) {
		super.setNetStatus(netStatus);
	}

	public void setProvisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}

	public void setSubNetStatus(String subNetStatus) {
		super.setSubNetStatus(subNetStatus);
	}

	@Override
	@Transient
	public String getElementName() {
		return getName();
	}

	@Override
	@Transient
	public String getElementId() {
		return getID_NPT();
	}

	@Override
	@Transient
	public String getEntryName() {
		return getName();
	}

	@Override
	@Transient
	public String getNptName() {
		return getName();
	}

}
