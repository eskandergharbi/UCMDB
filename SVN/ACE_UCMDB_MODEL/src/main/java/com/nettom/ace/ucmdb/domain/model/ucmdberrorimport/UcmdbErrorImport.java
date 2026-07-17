package com.nettom.ace.ucmdb.domain.model.ucmdberrorimport;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.ucmdberrorimport.enums.Process;

@Entity
@Table(name="UCMDB_ERROR_IMPORT")
public class UcmdbErrorImport {

	private String id;
	private String user;
	private LocalDateTime startDate;
	private Process process;
	private String fileName;

	public UcmdbErrorImport() {
		super();
	}
	
	public UcmdbErrorImport(String id, String user, LocalDateTime startDate, Process process, String fileName) {
		super();
		this.id = id;
		this.user = user;
		this.startDate = startDate;
		this.process = process;
		this.fileName = fileName;
	}

	@Id
	@Column(name="IMPORT_ID")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name="INSETBY")
	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}
	
	@Column(name="START_DATE")
	public LocalDateTime getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDateTime startDate) {
		this.startDate = startDate;
	}

	@Column(name="PARENT_PROCESS")
	public Process getProcess() {
		return process;
	}

	public void setProcess(Process process) {
		this.process = process;
	}

	@Column(name="FILE_NAME")
	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
}
