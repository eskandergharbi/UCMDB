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
@Table(name = "IPCLK")
public class Ipclk extends Node<Ipclk> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String elementNodeId;

	/** Default Constructor */
	public Ipclk() {
		super();
		setNeType(PossibleNodeType.IPCLK); 
	}

	/** Minimal Constructor */
	public Ipclk(String id) {
		this();
		this.id = id;
	}
	
//	public Ipclk(String verisonId, String id) {
//		this(id);
//		setVersionId(verisonId);
//	}

	@Id
	@Column(name = "ipclkid", nullable = false)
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

	@Column(name = "ipclktypeid")
	@XmlIDREF
	public String getType() {
		return  instanceType;
	}

	public void setType(String type) {
		this.instanceType = type;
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
	public PointElementType getFollowedElmentType()
	{
		return PointElementType.IPCLK;
	}
	
	 
	
	@Transient
	@XmlTransient
 	public String getOamIp() {
		return "";
	}
	
	@Override	
	public Ipclk copy() {
		Ipclk retVal = new Ipclk();
		retVal.setName(getName());
		retVal.setObjectId(getObjectId());
		retVal.setVersionId(getVersionId());
		retVal.setSite(getSite());
		retVal.setType(getType());
		retVal.setId(getId()); 
		//copyConfigurationToNewNode(retVal);
	    return retVal;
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
	public Ipclk getNptView() {		
		return this;
	}

	
	@Transient
	@XmlTransient
	public String getIpclkType() {
		return getType();
	}

 	public void setIpclkType(String ipclkType) {
		setType(ipclkType);
	}
	
}
