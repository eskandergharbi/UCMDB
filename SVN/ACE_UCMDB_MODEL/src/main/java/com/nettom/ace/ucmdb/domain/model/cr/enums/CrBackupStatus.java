package com.nettom.ace.ucmdb.domain.model.cr.enums;

public enum CrBackupStatus {

	VERSION_A_BACKUP_FAILED,VERSION_B_BACKUP_FAILED,VERSION_C_BACKUP_FAILED,VERSION_A_BACKUPED,VERSION_B_BACKUPED,VERSION_C_BACKUPED;
	@Override
	public String toString() {
		switch (this){
		case VERSION_A_BACKUP_FAILED:
			return "Pre-Change Config Backup Failed";
		case VERSION_B_BACKUP_FAILED:
			return "Post-Change Config Backup Failed";
		case VERSION_C_BACKUP_FAILED:
			return "Post-Check Config Backup Failed";
		case VERSION_A_BACKUPED:
			return "Pre-Change Config Backup Successful";
		case VERSION_B_BACKUPED:
			return "Post-Change Config Backup Successful";
		case VERSION_C_BACKUPED:
			return "Post-Check Config Backup Successful";
		default:
			return null;
		}
	}
	
	public String getFormattedPerformingMsg() {
		switch (this){
		case VERSION_A_BACKUP_FAILED:
		case VERSION_A_BACKUPED:
			return "Pre-Change Config Backup";
		case VERSION_B_BACKUP_FAILED:
		case VERSION_B_BACKUPED:
			return "Post-Change Config Backup";
		case VERSION_C_BACKUP_FAILED:
		case VERSION_C_BACKUPED:
			return "Post-Check Config Backup";
		default:
			return null;
		}
	}
	
	public static CrBackupStatus getSuccessBackupStatus(CrBackupStatus crBackupStatus) {
		if(crBackupStatus!=null){
			switch (crBackupStatus){
			case VERSION_A_BACKUP_FAILED:
			case VERSION_A_BACKUPED:
				return VERSION_A_BACKUPED;
			case VERSION_B_BACKUP_FAILED:
			case VERSION_B_BACKUPED:
				return VERSION_B_BACKUPED;
			case VERSION_C_BACKUP_FAILED:
			case VERSION_C_BACKUPED:
				return VERSION_C_BACKUPED;
			}
		}
		return null;
	}
}