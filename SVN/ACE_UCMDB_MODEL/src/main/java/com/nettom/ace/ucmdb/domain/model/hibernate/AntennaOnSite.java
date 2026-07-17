package com.nettom.ace.ucmdb.domain.model.hibernate;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;

@Entity
@Table(name = "ANTENNAONSITE")
public class AntennaOnSite extends NepObject
		implements IElementWithAdditionalInfo, NptObject<AntennaOnSite>, java.io.Serializable {

	private static final long serialVersionUID = 1L;

	private String name;
	private String serialNumber;
	private String RFID;
	private String site;
	private String antenna;
	private String antennaSupport;
	private String antennaSideArm;
	private LocalDateTime insertDate;
	private LocalDateTime changeDate;
	private String insertedBy;
	private String changedBy;
	private String installationNote;
	private String versionId;
	private String antennaHeight;
	private String antennacfg;

	@Id
	@Column(name = "ID", unique = true, nullable = false, length = 32)
	public String getId() {
		return this.id;
	}

	public void setId(String devidx) {
		this.id = devidx;
	}

	@Column(name = "NAME", length = 100)
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "SERIAL_NUMBER", length = 255)
	public String getSerialNumber() {
		return serialNumber;
	}

	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}

	@Column(name = "RFID", length = 255)
	public String getRFID() {
		return RFID;
	}

	public void setRFID(String rFID) {
		RFID = rFID;
	}

	@Column(name = "SITE_ID", nullable = false)
	public String getSite() {
		return site;
	}

	public void setSite(String site) {
		this.site = site;
	}

	@Column(name = "ANTENNA_ID", nullable = false)
	public String getAntenna() {
		return antenna;
	}

	public void setAntenna(String antenna) {
		this.antenna = antenna;
	}

	@Column(name = "ANTENNA_SUPPORT_ID")
	public String getAntennaSupport() {
		return antennaSupport;
	}

	public void setAntennaSupport(String antennaSupport) {
		this.antennaSupport = antennaSupport;
	}

	@Column(name = "INSERT_DATE")
	public LocalDateTime getInsertDate() {
		return insertDate;
	}

	public void setInsertDate(LocalDateTime insertDate) {
		this.insertDate = insertDate;
	}

	@Column(name = "CHANGE_DATE")
	public LocalDateTime getChangeDate() {
		return changeDate;
	}

	public void setChangeDate(LocalDateTime changeDate) {
		this.changeDate = changeDate;
	}

	@Column(name = "INSERT_BY", length = 100)
	public String getInsertedBy() {
		return insertedBy;
	}

	public void setInsertedBy(String insertedBy) {
		this.insertedBy = insertedBy;
	}

	@Column(name = "CHANGED_BY", length = 100)
	public String getChangedBy() {
		return changedBy;
	}

	public void setChangedBy(String changedBy) {
		this.changedBy = changedBy;
	}

	@Column(name = "ANTENNA_SIDE_ARM_ID")
	public String getAntennaSideArm() {
		return antennaSideArm;
	}

	public void setAntennaSideArm(String antennaSideArm) {
		this.antennaSideArm = antennaSideArm;
	}

	@Column(name = "INSTALLATION_NOTE", length = 255)
	public String getInstallationNote() {
		return installationNote;
	}

	public void setInstallationNote(String installationNote) {
		this.installationNote = installationNote;
	}

	@Column(name = "VersionID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "ANTENNAHEIGHT", length = 32)
	public String getAntennaHeight() {
		return antennaHeight;
	}

	public void setAntennaHeight(String antennaHeight) {
		this.antennaHeight = antennaHeight;
	}

	@Column(name = "ANTENNA_CFGIDX")
	public String getAntennacfg() {
		return antennacfg;
	}

	public void setAntennacfg(String antennacfg) {
		this.antennacfg = antennacfg;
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
	public AntennaOnSite getNptView() {
		return this;
	}

	@Override
	public String toString() {
		return getName();
	}

	public AntennaOnSite copyView() {

		AntennaOnSite newInstance = (AntennaOnSite) clone();
		newInstance.setAntenna(getAntenna());
		newInstance.setSite(getSite());
		newInstance.setAntennaSideArm(getAntennaSideArm());
		newInstance.setAntennaSupport(getAntennaSupport());
		return newInstance;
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