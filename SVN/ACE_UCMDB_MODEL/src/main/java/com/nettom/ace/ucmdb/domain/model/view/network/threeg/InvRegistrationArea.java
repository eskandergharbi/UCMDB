package com.nettom.ace.ucmdb.domain.model.view.network.threeg;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.network.threeg.RegistrationArea;

@Entity
@Table(name = "UCMDB_THREEG_URA_VIEW")
public class InvRegistrationArea extends Followed {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	protected String name;
	protected String objectId;
	protected String versionId;
	private String rac;

	// Constructors
	/** Default Constructor */
	public InvRegistrationArea() {
	}

	/** Minimal Constructor */
	public InvRegistrationArea(String id) {
		this.id = id;
	}

	@Id
	@Column(name = "UraID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "Name", length = 100)
	public String getName() {
		if (this.name != null)
			return this.name;
		else if (getObjectId() != null)
			return "Registration Area " + getObjectId();
		else
			return "";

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

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "RacID")
	@XmlIDREF
	public String getRac() {
		return this.rac;
	}

	public void setRac(String rac) {
		this.rac = rac;
	}

	public void setRacBean(String racBean) {
		setRac(racBean);
	}
	
	@Column(name = "CHANGEDATE")
	@Override
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}

	@Column(name = "INSERTEDBY")
	@Override
	public String getInsertBy() {
		return super.getInsertBy();
	}

	@Column(name = "CHANGEDBY")
	@Override
	public String getChangedby() {
		return super.getChangedby();
	}
	
	@Override
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatus() {
		return super.getNetStatus();
	}
	
	@Transient
	public RegistrationArea toRegistrationArea(){
		RegistrationArea registrationArea = new RegistrationArea();
		registrationArea.setId(getId());
		registrationArea.setName(getName());
		registrationArea.setSubNetStatus(getSubNetStatus());
		registrationArea.setExternalCode(getExternalCode());
		registrationArea.setNetStatus(getNetStatus());
		registrationArea.setVersionId(getVersionId());
		registrationArea.setObjectId(getObjectId());
		registrationArea.setInsertBy(getInsertBy());
		registrationArea.setChangedby(getChangedby());
		registrationArea.setInsertdate(getInsertdate());
		registrationArea.setChangedate(getChangedate());
		registrationArea.setRac(getRac());
		return registrationArea;
	}
}