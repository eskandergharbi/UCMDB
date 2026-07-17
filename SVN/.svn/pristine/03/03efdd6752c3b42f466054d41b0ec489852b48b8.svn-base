package com.nettom.ace.ucmdb.domain.model.autoimporter;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NepObject;


@Entity
@Table(name = "IMPORTER_REPORT")
public class AutoImporterReport extends NepObject {
	
	private static final long serialVersionUID = 1L;
	
	private String versionId;
	private Date reportDate;
	private String fileName;
	
	public AutoImporterReport(String versionId, Date executionDate, String xmlPath) {
	    this.versionId = versionId;
	    this.reportDate = executionDate;
	    this.fileName = xmlPath;
    }

	public AutoImporterReport() {
	    // TODO Auto-generated constructor stub
    }

	@Id
	@Column(name = "id")
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@PropertyUI(displayName = "Importation Date", order = 0)
	@Column(name = "Import_DATE")
	public Date getReportDate() {
		return reportDate;
	}
	
	public void setReportDate(Date reportDate) {
		this.reportDate = reportDate;
	}

	@PropertyUI(displayName = "File Name", order = 1)
	@Column(name = "FileName", length=2000)
	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	
}
