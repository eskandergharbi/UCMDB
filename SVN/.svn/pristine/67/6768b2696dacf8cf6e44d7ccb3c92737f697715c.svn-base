package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

@Entity
@Table(name = "PGW")
public class Pgw extends Node<Pgw> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private String elementNodeId;

	// Dimensioning
	private Integer maxNbThroughput;
	public final static String PGW = "pgw";

	// Constructors
	/** Default Constructor */
	public Pgw() {
		super();
		setNeType(PossibleNodeType.PGW);
		setOnSiteNumber(0);// will be filled when adding new components to
							// site(filling the treemaps);
		setSelectedOnGis(false);
	}

	/** Minimal Constructor */
	public Pgw(String id) {
		this();
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "PgwId", nullable = false)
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

	@Column(name = "pgwTypeID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String pgwtype) {
		this.instanceType = pgwtype;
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
		return PointElementType.PGW;
	}

	@Column(name = "ElementNodeId", length = 100)
	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	@Column(name = "maxNbThroughput")
	public Integer getMaxNbThroughput() {
		return maxNbThroughput;
	}

	public void setMaxNbThroughput(Integer maxNbThroughput) {
		this.maxNbThroughput = maxNbThroughput;
	}

	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	@Override
	@Transient
	public Pgw getNptView() {
		return this;
	}

	@Override
	public Pgw copy() {

		Pgw newInstance = new Pgw();
		copyNodeProperties(newInstance);
		newInstance.setId(getId());
		newInstance.setVersionId(getVersionId());
		newInstance.setSite(getSite());
		newInstance.setType(getType());
		newInstance.setSelectedOnGis(false);
		newInstance.setOnSiteNumber(getOnSiteNumber());

		return newInstance;
	}

	public void setInsertdate(LocalDateTime insertdate) {
		super.setInsertdate(insertdate);
	}

	public void setChangedate(LocalDateTime changedate) {
		super.setChangedate(changedate);
	}

	@Transient
	public String getMcc() {
		return "";
	}

	@Transient
	public String getMnc() {
		return "";
	}
 
	public void setProvisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}
 
	@Transient
	public String getOamIp() {
		return "";
	}

	public void setPgwType(String pgwType) {
		setType(pgwType);
	}

	@Transient
	@XmlTransient
	public String getPgwType() {
		return getType();
	}

}
