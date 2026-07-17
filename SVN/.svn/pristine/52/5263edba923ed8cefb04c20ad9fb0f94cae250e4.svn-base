package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;
import javax.xml.bind.annotation.XmlType;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

@Entity(name="com.mobinets.nps.model.network.Feeder")
@Table(name = "FEEDER")
@XmlType(name = "feederAccessories")
public class Feeder extends Followed implements   NptObject<Feeder>, EntryOnSite<Site>, IElementWithAdditionalInfo ,EntryWithObjectId{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String name;
	private String objectId;
	private String versionId;
	private String site;
	private String type;
	private Float length;
	private String elementNodeId;
	
 	
	public Feeder() {
		super();
 	}
	
	public Feeder(String id) {
		this();
		this.id = id;
	}
	
	@Id
	@Column(name = "feederid", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "feedername", length = 100, nullable = false)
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

	@Column(name = "feedertypeid")
	@XmlIDREF
	public String getType() {
		return type;
	}
	
 	public void setType(String type) {
		this.type = type;
	}
	
	@Column(name = "length")
	public Float getLength() {
		return length;
	}

 	public void setLength(Float length) {
		this.length = length;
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
		return PointElementType.Feeder;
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
	
	@XmlTransient
	@Transient
	public String getNodeType() {
		return getType();
	}

	@XmlTransient
	@Transient
	@Override
	public String getID_NPT() {
		return getId();
	}
	
	@XmlTransient
	@Transient
	public Feeder getNptView() {
		return this;
	}
	
	@XmlTransient
	@Transient
	public Feeder getFeederView(){
		return this;
	}
	
	public String toString() {
		return getName();
	}
	
	@Override
	public int compareTo(Object o) {
		
		return toString().compareTo(o.toString());
	}
 
 
	
	@Transient
	@XmlTransient
	@Override
	public String getElementName(){
		return getName();
	}
	
	@Transient
	@XmlTransient
	@Override
	public String getElementId(){
		return getID_NPT();
	}

	@Transient
	@XmlTransient
	public String getFeederType() {
		return getType();
	}
	
	public void setFeederType(String type) {
		setType(type);
	}
	
	@Transient
	@XmlTransient
	public String getSiteBean() {
		return getSite();
	}

	public void setSiteBean(String site) {
		setSite(site);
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

