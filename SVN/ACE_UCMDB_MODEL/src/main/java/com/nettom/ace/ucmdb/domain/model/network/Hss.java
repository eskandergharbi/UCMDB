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
@Table(name = "HSS")
public class Hss extends Node<Hss> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private String elementNodeId;

	// Dimensioning
	private Integer maxNbSubscribers;

	public final static String HSS = "hss";

	// Constructors
	/** Default Constructor */
	public Hss() {
		super();
		setNeType(PossibleNodeType.HSS);
		setOnSiteNumber(0);// will be filled when adding new components to
							// site(filling the treemaps);
		setSelectedOnGis(false);
	}

	/** Minimal Constructor */
	public Hss(String id) {
		this();
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "HssId", nullable = false)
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

	@Column(name = "hssTypeID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String hsstype) {
		this.instanceType = hsstype;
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

	public void setProvisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}

	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.HSS;
	}

	@Column(name = "ElementNodeId", length = 100)
	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	@Column(name = "maxNbSubscribers")
	public Integer getMaxNbSubscribers() {
		return maxNbSubscribers;
	}

	public void setMaxNbSubscribers(Integer maxNbSubscribers) {
		this.maxNbSubscribers = maxNbSubscribers;
	}

	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	@Override
	@Transient
	public Hss getNptView() {
		return this;
	}

	@Override
	public Hss copy() {

		Hss newInstance = new Hss();
		copyNodeProperties(newInstance);
		newInstance.setId(getId());
		newInstance.setVersionId(getVersionId());
		newInstance.setSite(getSite());
		newInstance.setType(getType());
		newInstance.setSelectedOnGis(false);
		newInstance.setOnSiteNumber(getOnSiteNumber());
		// copyLogicalConnectedNode(newInstance);
		// copyConfigurationToNewNode(newInstance);

		newInstance.setElementNodeId(elementNodeId);
		;
		newInstance.setMaxNbSubscribers(maxNbSubscribers);
		;

		return newInstance;
	}

	// getters and setters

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
 
	@Transient
	public String getOamIp() {
		return "";
	}

	public void setHssType(String hssType) {
		setType(hssType);
	}

	@Transient
	@XmlTransient
	public String getHssType() {
		return getType();
	}

}
