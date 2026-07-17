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
@Table(name = "CGP")
public class Cgp extends Node<Cgp> {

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
	public Cgp() {
		super();
		setNeType(PossibleNodeType.CGP);
	 
	}

	/** Minimal Constructor */
	public Cgp(String id) {
		this();
		this.id = id;
	}

//	public Cgp(String versionId, String id) {
//		this(id);
//		setVersionId(versionId);
//	}

	@Id
	@Column(name = "cgpid", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "name", length = 100, nullable = false)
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

	@Column(name = "cgptypeid")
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
		return PointElementType.CGP;
	}

	// *************** Functions from bean

	@Override
	public Cgp copy() {
		Cgp retVal = new Cgp();
		retVal.setName(getName());
		retVal.setObjectId(getObjectId());
		retVal.setVersionId(getVersionId());
		retVal.setSite(getSite());
		retVal.setType(getType());
		retVal.setId(getId()); 
		// copyConfigurationToNewNode(retVal);

		return retVal;
	}

	@Transient
	@XmlTransient
	public String getOamIp() {
		return "";
	}
 
	@Override
	public void setProvisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}

	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	@Override
	@Transient
	public Cgp getNptView() {
		return this;
	}

	@Transient
	@XmlTransient
	public String getCgpType() {
		return getType();
	}

	public void setCgpType(String cgpType) {
		setType(cgpType);
	}

}
