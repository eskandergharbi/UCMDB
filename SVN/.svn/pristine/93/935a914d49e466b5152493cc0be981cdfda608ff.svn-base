package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "VERSIONBACKUPADDITIONALINFO")
public class VersionBackupAdditionalInfo extends NepObject {
	
	private static final long serialVersionUID = 1L;
	
	private String additionalInfoAttribute;
	private String versionBackupConfId;
	private String srcVersionId;
	
	/** default constructor */
	public VersionBackupAdditionalInfo() {
		super();
	}
	
	
	public VersionBackupAdditionalInfo(String additionalInfoName, String versionBackupConfId, String srcVersionId) {
		super();
		this.additionalInfoAttribute = additionalInfoName;
		this.versionBackupConfId = versionBackupConfId;
		this.srcVersionId = srcVersionId;
	}


	/** minimal constructor */
	public VersionBackupAdditionalInfo(String id) {
		super(id);
	}
	
	@Id
	@Column(name = "ID")
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	@Column(name = "ADDITIONALINFOATTRIBUTE")
	public String getAdditionalInfoAttribute() {
		return additionalInfoAttribute;
	}

	public void setAdditionalInfoAttribute(String additionalInfoName) {
		this.additionalInfoAttribute = additionalInfoName;
	}

	@Column(name = "versionBackupConfId")
	public String getVersionBackupConfId() {
		return versionBackupConfId;
	}
	
	public void setVersionBackupConfId(String versionBackupConfId) {
		this.versionBackupConfId = versionBackupConfId;
	}

	@Column(name = "srcVersionId")
	public String getSrcVersionId() {
	    return srcVersionId;
    }

	public void setSrcVersionId(String srcVersionId) {
	    this.srcVersionId = srcVersionId;
    }
}