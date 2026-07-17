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
@Table(name = "HLR")
public class Hlr extends Node<Hlr>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String elementNodeId;
	
	private Integer maxNbSubscribers;
	
	public final static String HLR = "hlr";
	
	
	/** Default Constructor */
	public Hlr() {
		super();
		setNeType(PossibleNodeType.HLR);
		setOnSiteNumber(0);
		setSelectedOnGis(false);
	}

	/** Minimal Constructor */
	public Hlr(String id) {
		this();
		this.id = id;
	}

	@Id
	@Column(name = "hlrid", nullable = false)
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

	@Column(name = "hlrtypeid")
	@XmlIDREF
	public String getType() {
		return instanceType;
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
		return PointElementType.HLR;
	}


	@Column(name ="maxNbSubscribers")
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
	public Hlr getNptView() {		
		return this;
	}
	
	 
	 @Transient
	public String getOamIp() {
		return "";
	}
			
	@Override
	@Transient
	@XmlTransient
	public String getRouteL1LinkIDsSeparatedwithColon() {
		return null;
	}

	 
	@Override
	public Hlr copy() {
		Hlr newInstance = new Hlr();
		 
		return newInstance;
    }
 
	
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
 
	@XmlTransient
	@Transient
	public String getHlrType() {
		return getType();
	}

 	public void setHlrType(String hlrType) {
		setType(hlrType);
	}
}
