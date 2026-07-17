package com.nettom.ace.ucmdb.domain.model.cr.view;

import java.time.LocalDateTime;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.cr.enums.CrBackupStatus;
import com.nettom.ace.ucmdb.domain.model.cr.enums.CrLogLifeCycleStatus;

@Entity
@Table(name = "UCMDB_CR_LOG_VW")

public class InvCrLog extends Followed {

	private static final long serialVersionUID = 717496622275156112L;
	private String crId;
	private String taskId;
	private String taskDescription;
	private Date implStartDate;
	private Date implEndDate;
	private String status;
	private CrLogLifeCycleStatus lifeCycleStatus;
	private Boolean backupRequired;
	private String requestor;
	private CrBackupStatus crBackupStatus;

	public InvCrLog() {
		super();
	}

	public InvCrLog(String id, String insertBy, LocalDateTime insertDate, String changedBy, LocalDateTime changedDate,
			String crId, String taskId, String taskDescription, Date implStartDate, Date implEndDate, String status,
			CrLogLifeCycleStatus lifeCycleStatus, Boolean backupRequired, String requestor,
			CrBackupStatus crBackupStatus) {
		super(id, insertBy, insertDate, changedBy, changedDate);
		this.crId = crId;
		this.taskId = taskId;
		this.implStartDate = implStartDate;
		this.implEndDate = implEndDate;
		this.status = status;
		this.taskDescription = taskDescription;
		this.lifeCycleStatus = lifeCycleStatus;
		this.backupRequired = backupRequired;
		this.requestor = requestor;
		this.crBackupStatus = crBackupStatus;

	}

	@Id
	public String getId() {
		return id;
	}

	@Column(name = "CRID")
	public String getCrId() {
		return crId;
	}

	public void setCrId(String crId) {
		this.crId = crId;
	}

	@Column(name = "TASKID")
	public String getTaskId() {
		return taskId;
	}

	public void setTaskId(String taskId) {
		this.taskId = taskId;
	}

	@Column(name = "TASK_DESCRIPTION")
	public String getTaskDescription() {
		return taskDescription;
	}

	public void setTaskDescription(String taskDescription) {
		this.taskDescription = taskDescription;
	}

	@Column(name = "IMPL_START_DATE")
	public Date getImplStartDate() {
		return implStartDate;
	}

	public void setImplStartDate(Date implStartDate) {
		this.implStartDate = implStartDate;
	}

	@Column(name = "IMPL_END_DATE")
	public Date getImplEndDate() {
		return implEndDate;
	}

	public void setImplEndDate(Date implEndDate) {
		this.implEndDate = implEndDate;
	}

	@Column(name = "STATUS")
	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Enumerated(EnumType.STRING)
	@Column(name = "LIFE_CYCLE_STATUS")
	public CrLogLifeCycleStatus getLifeCycleStatus() {
		return lifeCycleStatus;
	}

	public void setLifeCycleStatus(CrLogLifeCycleStatus lifeCycleStatus) {
		this.lifeCycleStatus = lifeCycleStatus;
	}

	@Column(name = "BACKUP_REQUIRED")
	public Boolean getBackupRequired() {
		return backupRequired;
	}

	public void setBackupRequired(Boolean backupRequired) {
		this.backupRequired = backupRequired;
	}

	@Column(name = "REQUESTOR")
	public String getRequestor() {
		return requestor;
	}

	public void setRequestor(String requestor) {
		this.requestor = requestor;
	}

	@Enumerated(EnumType.STRING)
	@Column(name = "CR_BACKUP_STATUS")
	public CrBackupStatus getCrBackupStatus() {
		return crBackupStatus;
	}

	public void setCrBackupStatus(CrBackupStatus crBackupStatus) {
		this.crBackupStatus = crBackupStatus;
	}

	@Transient
	public String getCrKey() {
		return crId + "_" + taskId;
	}
}
