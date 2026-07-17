package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

/**
 * amallat
 */
@Entity
@Table(name = "RADIOANTENNA")
public class RadioAntenna extends Followed implements NptObject<RadioAntenna>, EntryOnSite<Site>,
		IElementWithAdditionalInfo, IElementWithName, EntryWithObjectId {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	// Fields
	private String name;
	private String objectId;
	private String antennaSupport;
	private String site;
	private String radioAntennaType;
	private Long sector;
	private Float azimuth;
	private Float surfaceHeight;
	private Float landHeight;
	private RadioVisibility visibility;
	private Float mechanicalDowntilt;
	private Float vswr;

	private String versionId;
	private String elementNodeId;

	public static enum RadioVisibility {
		Hidden, NotHidden;

		public String toString() {
			switch (this) {
			case Hidden:
				return "Hidden";
			case NotHidden:
				return "Not Hidden";
			default:
				return super.toString();
			}
		}
	}

	// Constructors
	/** Default Constructor */
	public RadioAntenna() {
		super();
	}

	/** Minimal Constructor */
	public RadioAntenna(String id) {
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "RADIOANTENNAID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "RADIOANTENNANAME", length = 100, nullable = false)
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

	@Column(name = "SECTOR")
	public Long getSector() {
		return sector;
	}

	public void setSector(Long sector) {
		this.sector = sector;
	}

	@Column(name = "RADIOANTENNATYPEID")
	@XmlIDREF
	public String getRadioAntennaType() {
		return radioAntennaType;
	}

	public void setRadioAntennaType(String radioAntennaType) {
		this.radioAntennaType = radioAntennaType;
	}

	@Column(name = "SURFACEHEIGHT")
	public Float getSurfaceHeight() {
		return surfaceHeight;
	}

	public void setSurfaceHeight(Float height) {
		this.surfaceHeight = height;
	}

	@Column(name = "LANDHEIGHT")
	public Float getLandHeight() {
		return landHeight;
	}

	public void setLandHeight(Float height) {
		this.landHeight = height;
	}

	@Column(name = "AZIMUTH")
	public Float getAzimuth() {
		return azimuth;
	}

	public void setAzimuth(Float azimuth) {
		this.azimuth = azimuth;
	}

	@Column(name = "SITEID")
	@XmlIDREF
	public String getSite() {
		return site;
	}

	public void setSite(String site) {
		this.site = site;
	}

	@Column(name = "ANTENNASUPPORTID")
	@XmlIDREF
	public String getAntennaSupport() {
		return antennaSupport;
	}

	public void setAntennaSupport(String antennaSupport) {
		this.antennaSupport = antennaSupport;
	}

	@Column(name = "VISIBILITY")
	@Enumerated(EnumType.STRING)
	public RadioVisibility getVisibility() {
		return visibility;
	}

	public void setVisibility(RadioVisibility visibility) {
		this.visibility = visibility;
	}

	@Column(name = "MECHANICALDOWNTILT")
	public Float getMechanicalDowntilt() {
		return mechanicalDowntilt;
	}

	public void setMechanicalDowntilt(Float mechanicalDowntilt) {
		this.mechanicalDowntilt = mechanicalDowntilt;
	}

	@Column(name = "VSWR")
	public Float getVswr() {
		return vswr;
	}

	public void setVswr(Float vswr) {
		this.vswr = vswr;
	}

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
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
		return PointElementType.RadioAntenna;
	}

	// ***************** Functions from Bean

	@Override
	@Transient
	public String getID_NPT() {
		return getId();
	}

	@Override
	@Transient
	public RadioAntenna getNptView() {
		return this;
	}

	public String toString() {
		return getName();
	}

	@Override
	@Transient
	public String getElementId() {
		return getID_NPT();
	}

	@Override
	@Transient
	public String getElementName() {
		return getName();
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
