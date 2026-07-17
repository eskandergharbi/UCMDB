package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

@Entity
@Table(name = "SPLITTER")
public class Splitter extends Followed
		implements NptObject<Splitter>, EntryOnSite<Site>, IElementWithAdditionalInfo, EntryWithObjectId {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String name;
	private String objectId;
	private String versionId;
	private String site;
	private String type;
	private String elementNodeId;

	/** Default Constructor */
	public Splitter() {
		super();
	}

	/** Minimal Constructor */
	public Splitter(String id) {
		this();
		this.id = id;
	}

	@Id
	@Column(name = "splitterid", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "splittername", length = 100, nullable = false)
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

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "SITEID")
	@XmlIDREF
	public String getSite() {
		return site;
	}

	public void setSite(String site) {
		this.site = site;
	}

	@Column(name = "splittertypeid")
	@XmlIDREF
	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	@Column(name = "ElementNodeId", length = 100)
	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	@Column(name = "PROVISIONEDDATE")
	@Override
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

	@Transient
	public PointElementType getFollowedElmentType() {
		return PointElementType.Splitter;
	}

	@Override
	@Transient
	public String getID_NPT() {
		if (getSplitterView() != null)
			return getSplitterView().getId();
		return null;
	}

	@Transient
	@XmlTransient
	public Splitter getSplitterView() {
		return this;
	}

	@Transient
	@Override
	public Splitter getNptView() {
		return getSplitterView();
	}

	@Transient
	@XmlTransient
	public String getSiteBean() {
		return getSite();
	}

	public void setSiteBean(String site) {
		setSite(site);
	}

	public void setSplitterType(String splitterType) {
		if (splitterType != null)
			getSplitterView().setType(splitterType);
		else
			getSplitterView().setType(null);
	}

	@Transient
	@XmlTransient
	public String getSplitterType() {
		return getType();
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

	@Transient
	public String getNodeType() {
		return getSplitterType();
	}

	@Transient
	@Override
	public String getElementName() {
		return getName();
	}

	@Transient
	@Override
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
