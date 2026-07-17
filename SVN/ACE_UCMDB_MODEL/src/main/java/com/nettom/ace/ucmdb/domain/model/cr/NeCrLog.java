package com.nettom.ace.ucmdb.domain.model.cr;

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
import com.nettom.ace.ucmdb.domain.model.NeIdType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.cr.enums.BackupStatus;

@Entity
@Table(name = "NE_CR_LOG")
public class NeCrLog extends Followed {

	private static final long serialVersionUID = -5723395541099240439L;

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

	public NeCrLog() {
		super();
	}

	public NeCrLog(String id, String insertBy, LocalDateTime insertdate, String changedby, LocalDateTime changedate, String neId,
			String neObjectId, String neName, PossibleNodeType nodeType, String typeCategory, String crLogId,
			String diffAttachment, Date diffDate, String failureReason, BackupStatus backupStatus, String versionId,
			String ciId, NeIdType ciIdType, String neActualIp, NeIdType neActualIpType, String neAliasName) {
		super(id, insertBy, insertdate, changedby, changedate);
		this.neId = neId;
		this.neObjectId = neObjectId;
		this.neName = neName;
		this.nodeType = nodeType;
		this.typeCategory = typeCategory;
		this.crLogId = crLogId;
		this.diffAttachment = diffAttachment;
		this.diffDate = diffDate;
		this.failureReason = failureReason;
		this.backupStatus = backupStatus;
		this.versionId = versionId;
		this.ciId = ciId;
		this.ciIdType = ciIdType;
		this.neActualIp = neActualIp;
		this.neActualIpType = neActualIpType;
		this.neAliasName = neAliasName;
	}

	@Id
	public String getId() {
		return id;
	}

	@Column(name = "NE_ID")
	public String getNeId() {
		return neId;
	}

	public void setNeId(String neId) {
		this.neId = neId;
	}

	@Column(name = "NE_OBJECT_ID")
	public String getNeObjectId() {
		return neObjectId;
	}

	public void setNeObjectId(String neObjectId) {
		this.neObjectId = neObjectId;
	}

	@Column(name = "NE_NAME")
	public String getNeName() {
		return neName;
	}

	public void setNeName(String neName) {
		this.neName = neName;
	}

	@Column(name = "NODE_TYPE")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	@Column(name = "TYPE_CATEGORY")
	public String getTypeCategory() {
		return typeCategory;
	}

	public void setTypeCategory(String typeCategory) {
		this.typeCategory = typeCategory;
	}

	@Column(name = "CR_LOG_ID")
	public String getCrLogId() {
		return crLogId;
	}

	public void setCrLogId(String crLogId) {
		this.crLogId = crLogId;
	}

	@Column(name = "DIFF_ATTACHMENT")
	public String getDiffAttachment() {
		return diffAttachment;
	}

	public void setDiffAttachment(String diffAttachment) {
		this.diffAttachment = diffAttachment;
	}

	@Column(name = "DIFF_DATE")
	public Date getDiffDate() {
		return diffDate;
	}

	public void setDiffDate(Date diffDate) {
		this.diffDate = diffDate;
	}

	@Column(name = "FAILURE_REASON")
	public String getFailureReason() {
		return failureReason;
	}

	public void setFailureReason(String failureReason) {
		this.failureReason = failureReason;
	}

	@Column(name = "VERSION_ID")
	public String getVersionId() {
		return versionId;
	}

	@Column(name = "BACKUP_STATUS")
	@Enumerated(EnumType.STRING)
	public BackupStatus getBackupStatus() {
		return backupStatus;
	}

	public void setBackupStatus(BackupStatus backupStatus) {
		this.backupStatus = backupStatus;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "CI_ID")
	public String getCiId() {
		return ciId;
	}

	public void setCiId(String ciId) {
		this.ciId = ciId;
	}

	@Column(name = "CI_ID_TYPE")
	@Enumerated(EnumType.STRING)
	public NeIdType getCiIdType() {
		return ciIdType;
	}

	public void setCiIdType(NeIdType ciIdType) {
		this.ciIdType = ciIdType;
	}

	@Column(name = "NE_ACTUAL_IP")
	public String getNeActualIp() {
		return neActualIp;
	}

	public void setNeActualIp(String neActualIp) {
		this.neActualIp = neActualIp;
	}

	@Column(name = "NE_ACTUAL_IP_TYPE")
	@Enumerated(EnumType.STRING)
	public NeIdType getNeActualIpType() {
		return neActualIpType;
	}

	public void setNeActualIpType(NeIdType neActualIpType) {
		this.neActualIpType = neActualIpType;
	}

	@Column(name = "NE_ALIAS_NAME")
	public String getNeAliasName() {
		return neAliasName;
	}

	public void setNeAliasName(String neAliasName) {
		this.neAliasName = neAliasName;
	}

	@Transient
	public String getNeKey() {
		return nodeType + "_" + ciId;
	}

	@Transient
	public String getUploadConfigName() {
		if (neAliasName != null && !neAliasName.isEmpty())
			return neAliasName;
		return neName;
	}

}