package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.Operator;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

/**
 * amallat
 */

@Entity
@Table(name = "ANTENNASUPPORT")
public class AntennaSupport extends Followed
		implements NptObject<AntennaSupport>, EntryOnSite<Site>, IElementWithAdditionalInfo, EntryWithObjectId {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	// Fields
	private String name;
	private String objectId;
	private String antennaSupportType;
// 	private Float height;
	private Float length;
	private Float weight;
	private String site;
	private String versionId;
	private Boolean newLocation;
	private Operator owner;

	private String elementNodeId;

	// Constructors
	/** Default Constructor */
	public AntennaSupport() {
		super();
	}

	/** Minimal Constructor */
	public AntennaSupport(String id) {
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "ANTENNASUPPORTID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "ANTENNASUPPORTNAME", length = 100, nullable = false)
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

	@Column(name = "ANTENNASUPPORTTYPEID")
	@XmlIDREF
	public String getAntennaSupportType() {
		return antennaSupportType;
	}

	public void setAntennaSupportType(String type) {
		this.antennaSupportType = type;
	}

//	@Column(name = "HEIGHT")
//	public Float getHeight() {
//		return height;
//	}
//
//	public void setHeight(Float height) {
//		this.height = height;
//	}

	@Column(name = "LENGTH")
	public Float getLength() {
		return length;
	}

	public void setLength(Float length) {
		this.length = length;
	}

	@Column(name = "WEIGHT")
	public Float getWeight() {
		return weight;
	}

	public void setWeight(Float weight) {
		this.weight = weight;
	}

	@Column(name = "SITEID")
	@XmlIDREF
	public String getSite() {
		return site;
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

	@Column(name = "NEW_LOCATION")
	public Boolean getNewLocation() {
		return newLocation;
	}

	public void setNewLocation(Boolean newLocation) {
		this.newLocation = newLocation;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "OWNERID")
	public Operator getOwner() {
		return owner;
	}

	public void setOwner(Operator owner) {
		this.owner = owner;
	}

	@Column(name = "ElementNodeId", length = 100)
	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

	@Transient
	public PointElementType getFollowedElmentType() {
		return PointElementType.AntennaSupport;
	}

	@Override
	public int compareTo(Object o) {
		return toString().compareTo(o.toString());
	}

	@Override
	@Transient
	@XmlTransient
	public String getID_NPT() {
		return getId();
	}

	@Override
	@Transient
	@XmlTransient
	public AntennaSupport getNptView() {
		return this;
	}

	@Override
	@Transient
	@XmlTransient
	public String getElementName() {
		return getName();
	}

	@Override
	@Transient
	@XmlTransient
	public String getElementId() {
		return getId();
	}

	@Override
	public String toString() {
		return getName();
	}

	public void setNetStatus(String netStatus) {
		super.setNetStatus(netStatus);
	}

	public void setSubNetStatus(String subNetStatus) {
		super.setSubNetStatus(subNetStatus);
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
