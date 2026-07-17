package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

@Entity
@Table(name = "SPLICEMODULE")
public class SpliceModule extends Node<SpliceModule> {

	private static final long serialVersionUID = 1L;

	private String siteId;
	private String name;
	private String type;

	private Integer shelfIndex;
	private Integer nbOfSpliceEnclosures;
	private String versionId;
	private List<OspConnection> ospConnections = new ArrayList<OspConnection>();

	@SuppressWarnings("unused")
	private transient Collection<ElementAdditionalInfo> additionalInfos = new ArrayList<ElementAdditionalInfo>();

	public SpliceModule() {
	}

	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return this.id;
	}

	public SpliceModule(String id) {
		this.id = id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "splicemoduletypeid")
	@XmlIDREF
	public String getType() {
		return this.type;
	}

	public void setType(String type) {
		this.type = type;
	}

	@Column(name = "SITEID")
	public String getSiteId() {
		return siteId;
	}

	@Transient
	public String getSiteid() {
		return getSiteId();
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}

	@Column(name = "NAME")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

	@Override
	public String toString() {
		return name;
	}

	@Column(name = "shelf_index")
	public Integer getShelfIndex() {
		return shelfIndex;
	}

	public void setShelfIndex(Integer shelfIndex) {
		this.shelfIndex = shelfIndex;
	}

	@Column(name = "NBOFSPLICEENCLOSURES")
	public Integer getNbOfSpliceEnclosures() {
		return nbOfSpliceEnclosures;
	}

	public void setNbOfSpliceEnclosures(Integer nbOfSpliceEnclosures) {
		this.nbOfSpliceEnclosures = nbOfSpliceEnclosures;
	}

	@Transient
	public List<OspConnection> getOspConnections() {
		return ospConnections;
	}

	public void setOspConnections(List<OspConnection> ospConnections) {
		this.ospConnections = ospConnections;
	}

	@Column(name = "versionId")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	public SpliceModule copy() {

		SpliceModule spliceModule = new SpliceModule();
		spliceModule.setId(getId());
		spliceModule.setName(getName());
		// Tray.setFusionnedStrandIdsStr(getFusionnedStrandIdsStr());
		spliceModule.setNbOfSpliceEnclosures(getNbOfSpliceEnclosures());
		spliceModule.setShelfIndex(getShelfIndex());
		spliceModule.setVersionId(getVersionId());
		return spliceModule;
	}

	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.SpliceModule;
	}

	@Override
	public int compareTo(Object o) {
		if (o != null)
			return toString().compareTo(o.toString());
		return -1;
	}

	@Transient
	@Override
	public String getElementName() {
		return getName();
	}

	@Transient
	@Override
	public String getSite() {
		return this.site;
	}

	@Transient
	public void setSite(String site) {
		this.site = site;
	}

	@Override
	@XmlTransient
	@Transient
	public String getElementId() {
		return getId();
	}

	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	@Override
	@Transient
	public SpliceModule getNptView() {
		return this;
	}

}
