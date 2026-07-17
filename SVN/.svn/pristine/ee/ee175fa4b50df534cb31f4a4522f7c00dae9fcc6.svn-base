package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

@Entity
@Table(name = "MGW")
public class Mgw extends Node<Mgw> {

	// General
	private String softwareVersion;
	public final static String MGW = "mgw";
	// Dimensionning
	private Integer mgwBhca;// MGW BHCA
	private Integer simCallsMgw;// Simultaneous Calls per MGW
	private Float maxNbErlangs;// Max # Erlangs
	private String elementNodeId;

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Contructors
	/** Default Constructor */
	public Mgw() {
		setNeType(PossibleNodeType.MGW);
 
	}

	public Mgw(String objectId, String neName, String site, String type) {
		super();
		this.objectId = objectId;
		this.name = neName;
		this.site = site;
		this.instanceType = type;
	}

	/** Minimal Constructor */
	public Mgw(String id) {
		this();
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "MgwID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public void setSite(String site) {
		this.site = site;
	}

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "MgwTypeID")

	public String getType() {
		return this.instanceType;
	}

	public void setType(String mgwType) {
		this.instanceType = mgwType;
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

	@Column(name = "softwareVersion")
	public String getSoftwareVersion() {
		return softwareVersion;
	}

	@Column(name = "mgwBhca")
	public Integer getMgwBhca() {
		return mgwBhca;
	}

	@Column(name = "simCallsMgw")
	public Integer getSimCallsMgw() {
		return simCallsMgw;
	}

	public void setSoftwareVersion(String softwareVersion) {
		this.softwareVersion = softwareVersion;
	}

	public void setMgwBhca(Integer mgwBhca) {
		this.mgwBhca = mgwBhca;
	}

	public void setSimCallsMgw(Integer simCallsMgw) {
		this.simCallsMgw = simCallsMgw;
	}

	public void setGeneralValues(Mgw mgw) {

		// local Attributes
		this.softwareVersion = mgw.getSoftwareVersion();
	}

	public void setDimensiongValues(Mgw mgw) {
		this.mgwBhca = mgw.getMgwBhca();
		this.simCallsMgw = mgw.getSimCallsMgw();
		this.maxNbErlangs = mgw.getMaxNbErlangs();
	}

	public boolean compare(Mgw mgw) {

		if (mgw == null) {
			return false;
		}
		if (id.equals(mgw.getId())) {
			return true;
		} else if (mgw.getObjectId() != null && objectId != null && objectId.equals(mgw.getObjectId())) {
			return true;
		} else if (mgw.getName() != null && name != null && name.equals(mgw.getName())) {
			return true;
		}
		return false;
	}

	@Column(name = "ElementNodeId", length = 100)
	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	@Column(name = "maxNbErlangs")
	public Float getMaxNbErlangs() {
		return maxNbErlangs;
	}

	public void setMaxNbErlangs(Float maxNbErlangs) {
		this.maxNbErlangs = maxNbErlangs;
	}

	@Override
	@Transient
	public Mgw getNptView() {
		return this;
	}


	@Transient
	public String getSiteid() {
		/*
		 * if(getSite() != null) return getSite().getId();
		 */
		return "";
	}

	@Transient
	public String getTypeID() {
		/*
		 * if(getType() != null) return getType().getId();
		 */
		return "";
	}

	@Override
	public Mgw copy() {
		Mgw newMgw = new Mgw();
		return newMgw;
	}

	@Override
	public Boolean hasGenericModel() {
		/*
		 * if(getCatalogType() != null && getCatalogType().getModel() != null) { return
		 * false; }
		 */
		return true;
	}

	@Override
	public Boolean hasBloackBoxModel() {
		String mgwTypeBean = getType();
		if (mgwTypeBean == null)
			return false;
		return true;
	}

	@Transient
	public String getSiteName() {
		return getSite();
	}

	@Transient
	public String getModel() {
		/*
		 * String typeModel = "";
		 * 
		 * if(getCatalogType() != null) typeModel = getCatalogType().getModel();
		 * if(typeModel != null) return typeModel;
		 */
		return "";
	}
 
	@Override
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

	@Transient
	public String getOamIp() {
		return "";
	}
 
	@Override
	@Column(name = "SiteID")
	public String getSite() {
		return site;
	}

	@Transient
	public PointElementType getFollowedElmentType()
	{
		return PointElementType.MGW;
	}

	@Override
	@Transient
	public String getCatalogType() {		
		return getType();
	}	

}
