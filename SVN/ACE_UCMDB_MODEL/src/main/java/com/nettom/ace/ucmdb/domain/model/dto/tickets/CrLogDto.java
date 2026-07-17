package com.nettom.ace.ucmdb.domain.model.dto.tickets;

import java.util.Date;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.cr.enums.CrBackupStatus;
import com.nettom.ace.ucmdb.domain.model.cr.enums.CrLogLifeCycleStatus;

public class CrLogDto {
	private static final long serialVersionUID = 717496622275156112L;
	private String crId;
	private String taskId;
	private String taskDescription;
	private Date implStartDate;
	private Date implEndDate;
	private String status;
	private CrLogLifeCycleStatus lifeCycleStatus;
	private Boolean backupRequired;
	private List<NeCrLogDto> transferredNeCrLogs;
	private String requestor;
	private CrBackupStatus crBackupStatus;

	public String getCrId() {
		return crId;
	}

	public void setCrId(String crId) {
		this.crId = crId;
	}

	public String getTaskId() {
		return taskId;
	}

	public void setTaskId(String taskId) {
		this.taskId = taskId;
	}

	public String getTaskDescription() {
		return taskDescription;
	}

	public void setTaskDescription(String taskDescription) {
		this.taskDescription = taskDescription;
	}

	public Date getImplStartDate() {
		return implStartDate;
	}

	public void setImplStartDate(Date implStartDate) {
		this.implStartDate = implStartDate;
	}

	public Date getImplEndDate() {
		return implEndDate;
	}

	public void setImplEndDate(Date implEndDate) {
		this.implEndDate = implEndDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public CrLogLifeCycleStatus getLifeCycleStatus() {
		return lifeCycleStatus;
	}

	public void setLifeCycleStatus(CrLogLifeCycleStatus lifeCycleStatus) {
		this.lifeCycleStatus = lifeCycleStatus;
	}

	public Boolean getBackupRequired() {
		return backupRequired;
	}

	public void setBackupRequired(Boolean backupRequired) {
		this.backupRequired = backupRequired;
	}

	public List<NeCrLogDto> getTransferredNeCrLogs() {
		return transferredNeCrLogs;
	}

	public void setTransferredNeCrLogs(List<NeCrLogDto> transferredNeCrLogs) {
		this.transferredNeCrLogs = transferredNeCrLogs;
	}

	public String getRequestor() {
		return requestor;
	}

	public void setRequestor(String requestor) {
		this.requestor = requestor;
	}

	public CrBackupStatus getCrBackupStatus() {
		return crBackupStatus;
	}

	public void setCrBackupStatus(CrBackupStatus crBackupStatus) {
		this.crBackupStatus = crBackupStatus;
	}

}
