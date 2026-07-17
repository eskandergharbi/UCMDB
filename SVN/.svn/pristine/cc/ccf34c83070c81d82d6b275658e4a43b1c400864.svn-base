package com.nettom.ace.ucmdb.domain.model.dto.tickets;

import java.util.Date;

import com.nettom.ace.ucmdb.domain.model.NeIdType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.cr.enums.BackupStatus;
import com.nettom.ace.ucmdb.domain.model.cr.enums.CrBackupStatus;
import com.nettom.ace.ucmdb.domain.model.cr.enums.CrLogLifeCycleStatus;

public class NeCrLogDto {

	private CrLogDto crLog;
	private String neId;
	private String neObjectId;
	private String neName;
	private PossibleNodeType nodeType;
	private String typeCategory;
	private String crLogId;
	private String diffAttachment;
	private Date diffDate;
	private String failureReason;
	private BackupStatus backupStatus;
	private String versionId;
	private String ciId;
	private NeIdType ciIdType;
	private String neActualIp;
	private NeIdType neActualIpType;
	private String neAliasName;

	public NeCrLogDto() {
		crLog=new CrLogDto();
	}

	public String getNeId() {
		return neId;
	}

	public void setNeId(String neId) {
		this.neId = neId;
	}

	public String getNeObjectId() {
		return neObjectId;
	}

	public void setNeObjectId(String neObjectId) {
		this.neObjectId = neObjectId;
	}

	public String getNeName() {
		return neName;
	}

	public void setNeName(String neName) {
		this.neName = neName;
	}

	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	public String getTypeCategory() {
		return typeCategory;
	}

	public void setTypeCategory(String typeCategory) {
		this.typeCategory = typeCategory;
	}

	public String getCrLogId() {
		return crLogId;
	}

	public void setCrLogId(String crLogId) {
		this.crLogId = crLogId;
	}

	public String getDiffAttachment() {
		return diffAttachment;
	}

	public void setDiffAttachment(String diffAttachment) {
		this.diffAttachment = diffAttachment;
	}

	public Date getDiffDate() {
		return diffDate;
	}

	public void setDiffDate(Date diffDate) {
		this.diffDate = diffDate;
	}

	public String getFailureReason() {
		return failureReason;
	}

	public void setFailureReason(String failureReason) {
		this.failureReason = failureReason;
	}

	public BackupStatus getBackupStatus() {
		return backupStatus;
	}

	public void setBackupStatus(BackupStatus backupStatus) {
		this.backupStatus = backupStatus;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	public String getCiId() {
		return ciId;
	}

	public void setCiId(String ciId) {
		this.ciId = ciId;
	}

	public NeIdType getCiIdType() {
		return ciIdType;
	}

	public void setCiIdType(NeIdType ciIdType) {
		this.ciIdType = ciIdType;
	}

	public String getNeActualIp() {
		return neActualIp;
	}

	public void setNeActualIp(String neActualIp) {
		this.neActualIp = neActualIp;
	}

	public NeIdType getNeActualIpType() {
		return neActualIpType;
	}

	public void setNeActualIpType(NeIdType neActualIpType) {
		this.neActualIpType = neActualIpType;
	}

	public String getNeAliasName() {
		return neAliasName;
	}

	public void setNeAliasName(String neAliasName) {
		this.neAliasName = neAliasName;
	}

	public CrLogDto getCrLog() {
		return crLog;
	}

	public void setCrLog(CrLogDto crLog) {
		this.crLog = crLog;
	}

	public String getTaskId() {
		return getCrLog().getTaskId();
	}

	public void setTaskId(String taskId) {
		this.getCrLog().setTaskId(taskId);
	}

	public String getTaskDescription() {
		return getCrLog().getTaskDescription();
	}

	public void setTaskDescription(String taskDescription) {
		this.getCrLog().setTaskDescription(taskDescription);
	}

	public Date getImplStartDate() {
		return getCrLog().getImplStartDate();
	}

	public void setImplStartDate(Date date) {
		getCrLog().setImplStartDate(date);
	}

	public Date getImplEndDate() {
		return getCrLog().getImplEndDate();
	}

	public void setImplEndDate(Date date) {
		getCrLog().setImplEndDate(date);
	}

	public String getStatus() {
		return getCrLog().getStatus();
	}

	public void setStatus(String status) {
		getCrLog().setStatus(status);
	}

	public CrLogLifeCycleStatus getLifeCycleStatus() {
		return getCrLog().getLifeCycleStatus();
	}

	public Boolean getBackupRequired() {
		return getCrLog().getBackupRequired();
	}

	public String getRequestor() {
		return getCrLog().getRequestor();
	}

	public void setRequestor(String req) {
		getCrLog().setRequestor(req);
	}

	public CrBackupStatus getCrBackupStatus() {
		return getCrLog().getCrBackupStatus();
	}

	public NeCrLogDto(String crLogId, String taskId, String neObjectId, String neName,String taskDesc, Date implStartDate,
			Date implEndDate, String status, String requestor, String failureReason) {
		super();
		this.crLog=new CrLogDto();
		this.crLogId = crLogId;
		setTaskId(taskId);
		this.neObjectId = neObjectId;
		this.neName = neName;
		this.failureReason = failureReason;
		setTaskDescription(taskDesc);
		setRequestor(requestor);
		setStatus(status);
		setImplStartDate(implStartDate);
		setImplEndDate(implEndDate);
	}

}
