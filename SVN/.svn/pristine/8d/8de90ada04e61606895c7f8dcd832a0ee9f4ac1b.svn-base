package com.nettom.ace.ucmdb.domain.model.network.threeg;

import java.time.LocalDateTime;
import java.util.EnumSet;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.UserTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.BscOrRnc;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

@Entity
@Table(name = "SRANCONTROLLER")
public class SRanController extends BscOrRnc<SRanController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String elementNodeId;


	// Constructors
	/** default constructor */
	public SRanController() {
		setNeType(PossibleNodeType.SRanController);
		setSelectedOnGis(false);
		setOnSiteNumber(0);
	}

	/** minimal constructor */
	public SRanController(String id) {
		this();
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "sRanID", nullable = false)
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

	@Column(name = "SRANTYPEID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String sRancType) {
		this.instanceType = sRancType;
	}

	
	@Column(name = "SITEID")
	public String getSite() {
		return this.site;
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

	@Column(name = "PROVISIONEDDATE")
	@Override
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

	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.SRAN_Controllor;
	}

	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	@Override
	@Transient
	public SRanController getNptView() {
		return this;
	}

	// ************* Functions from Bean
	/*
	 * @Override public SRanController copy() {
	 * 
	 * SRanController newInstance = new SRanController(getId());
	 * newInstance.setVersionId(getVersionId()); newInstance.setSite(getSite());
	 * newInstance.setParentTelecomComponent(getParentTelecomComponent());
	 * newInstance.setType(getType()); newInstance.setSelectedOnGis(false);
	 * newInstance.setOnSiteNumber(getOnSiteNumber());
	 * newInstance.setName(getName()); newInstance.setObjectId(getObjectId()); if
	 * (getRole2GController() != null) {
	 * newInstance.setRole2GController(getRole2GController().copy()); } if
	 * (getRole3GController() != null) {
	 * newInstance.setRole3GController(getRole3GController().copy()); }
	 * copyConfigurationToNewNode(newInstance);
	 * 
	 * return newInstance; }
	 */

	@Transient
	public String getSiteid() {
		String siteId = "";

		String site = getSite();
		if (site != null)
			siteId = site;

		return siteId;
	}

	
	@Transient
	public String getSiteName() {
		return getSite();
	}

	@Transient
	public String getTypeID() {

		String typeId = "";

		/*
		 * SRanControllerType cType = getType(); if (cType != null) typeId =
		 * cType.getId();
		 */

		return typeId;
	}

	@Transient
	public String getTypeName() {

		String typeName = "";

		/*
		 * SRanControllerType cType = getType(); if (cType != null) typeName =
		 * cType.getName();
		 */

		return typeName;
	}

	@Override
	public Boolean hasGenericModel() {
		if (getCatalogType() != null)
			/* if (getCatalogType().getModel() != null) */
				return Boolean.FALSE;

		return Boolean.TRUE;
	}

	@Transient
	@XmlTransient
	public EnumSet<UserTypes.UsedTechnology> getAvailableTech() {
		//return transientSRanController.getAvailableTech();
		return null;
	}


	public void setAvailableTech(EnumSet<UserTypes.UsedTechnology> availableTech) {
		//transientSRanController.setAvailableTech(availableTech);
	}


	public boolean has2GCapability() {
		//return transientSRanController.has2GCapability();
		return true;
	}

	public boolean has3GCapability() {
		//return transientSRanController.has3GCapability();
		return true;
	}

	@Transient
	public String getOamIp() {
		return "";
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

	
	public void setSRanControllerTypeBean(String sRanControllerTypeBean) {
		setType(sRanControllerTypeBean);
	}

	@Transient
	@XmlTransient
	public String getSRanControllerTypeBean() {
		return getType();
	}

	
	public void setInsertdate(LocalDateTime insertdate) {
		super.setInsertdate(insertdate);
	}


	@Override
	public void setInsertBy(String insertBy) {
		super.setInsertBy(insertBy);
	}

	
	public void setChangedate(LocalDateTime changedate) {
		super.setChangedate(changedate);
	}

	
	@Override
	public void setChangedby(String changedby) {
		super.setChangedby(changedby);
	}

	/*
	 * @Override public TelecomNodePhyInfo getTelPhyInfo() { // TODO Auto-generated
	 * method stub return null; }
	 * 
	 * @Override public void setTelPhyInfo(TelecomNodePhyInfo telPhyInfo) { // TODO
	 * Auto-generated method stub
	 * 
	 * }
	 */

}
