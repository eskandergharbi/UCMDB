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
@Table(name = "JUMPER")
public class Jumper extends Followed implements NptObject<Jumper>,EntryOnSite<Site>, IElementWithAdditionalInfo, IElementWithName,EntryWithObjectId{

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
	
	
 	
	public Jumper() {
		super(); 
	}
	
	public Jumper(String id) {
		this();
		this.id = id;
	}
	
	@Id
	@Column(name = "jumperid", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "jumpername", length = 100, nullable = false)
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

	@Column(name = "jumpertypeid")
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
	public PointElementType getFollowedElmentType()
	{
		return PointElementType.Jumper;
	}
	
	//********* Functions from Bean
	
	@Override
	@Transient
	public String getID_NPT() {
		return getId();
	}

	@Override
	@Transient
	public Jumper getNptView() {
		return this;
	}
	
	
 	public void setSiteBean(String _siteBean){
		setSite(_siteBean);
	}
	
	@Transient
	@XmlTransient
	public String getSiteBean(){
		return getSite();
	}
	
	
	
 	public void setJumperType(String jumperType) {
		setType(jumperType);
	}
	
	public String toString() {
		return getName();
	}
 
	
	@Override
	@Transient
	public String getElementName(){
		return getName();
	}
	
	@Override
	@Transient
	public String getElementId(){
		return getID_NPT();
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
	
	 
	@Override
	public int compareTo(Object o) {
		
		return toString().compareTo(o.toString());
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
