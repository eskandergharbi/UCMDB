package com.nettom.ace.ucmdb.domain.model.dwdm;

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

@Entity
@Table(name = "MASK")
public class Mask extends Node<Mask> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	// Fields
	private String versionId;
	private String site;
	private String type;
	private String name;

	/** default constructor */
	public Mask() {
		setNeType(PossibleNodeType.MASK);
		setSelectedOnGis(false);
		setOnSiteNumber(0);
	}

	/** minimal constructor */
	public Mask(String id) {
		this();
		this.id = id;
	}

//	public Mask(String versionId, String id) {
//		this(id);
//		setVersionId(versionId);
//	}

	// Property accessories
	@Id
	@Column(name = "maskid", unique = true, nullable = false)
	public String getId() {
		return this.id;
	}

	public void setSite(String site) {
		this.site = site;
	}

	@Column(name = "masktypeid")
	@XmlIDREF
	public String getType() {
		return this.type;
	}

	public void setType(String type) {
		this.type = type;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "siteid")
	@XmlIDREF
	public String getSite() {
		return site;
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

	@Override
	public int compareTo(Object o) {

		if (o != null)
			return toString().compareTo(o.toString());
		return -1;
	}

	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.MASK;
	}

	// ***************************** The Following inherited from TelecomNodeBean
	@Override
	public Mask copy() {
		Mask newInstance = new Mask(getId());
		newInstance.setName(getName());
		newInstance.setExternalCode(getExternalCode());
		newInstance.setObjectId(getObjectId());
		newInstance.setSite(getSite());
		newInstance.setVersionId(getVersionId());
		newInstance.setOnSiteNumber(getOnSiteNumber());
		newInstance.setSelectedOnGis(false);
		newInstance.setType(getType());
		return newInstance;
	}

	@Override
	@Transient
	@XmlTransient
	public String getID_NPT() {
		return String.valueOf(getId());
	}

	@Override
	@Transient
	public String getCatalogType() {
		return null;
	}

	@Override
	@Transient
	public Mask getNptView() {
		return this;
	}

}