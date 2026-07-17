package com.nettom.ace.ucmdb.domain.model.view.network.threeg;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ServiceArea;

@Entity
@Table(name = "UCMDB_THREEG_SAC_VIEW")
public class InvServiceArea extends Followed {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	private String name;
	private String objectId;
	private String versionId;
	private String lac; /// 3GLocArea

	// Constructors
	/** default constructor */
	public InvServiceArea() {
	}

	/** minimal constructor */
	public InvServiceArea(String id) {
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "SacID", nullable = false)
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
			return "Servive Area " + getObjectId();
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

	@Column(name = "LacID")
	@XmlIDREF
	public String getLac() {
		return this.lac;
	}

	public void setLac(String lac) {
		this.lac = lac;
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
	public ServiceArea toServiceArea(){
		ServiceArea serviceArea = new ServiceArea();
		serviceArea.setId(getId());
		serviceArea.setName(getName());
		serviceArea.setSubNetStatus(getSubNetStatus());
		serviceArea.setExternalCode(getExternalCode());
		serviceArea.setNetStatus(getNetStatus());
		serviceArea.setVersionId(getVersionId());
		serviceArea.setObjectId(getObjectId());
		serviceArea.setInsertBy(getInsertBy());
		serviceArea.setChangedby(getChangedby());
		serviceArea.setInsertdate(getInsertdate());
		serviceArea.setChangedate(getChangedate());
		serviceArea.setLac(getLac());
		return serviceArea;
	}
}
