package com.nettom.ace.ucmdb.domain.dto;


public class UpdatePairsStatusDtoRequestV1 {
	private String userName;
	private String versionName;
	private String subscriberNo;
	private String woNo;
	private String newStatus;

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public void setVersionName(String versionName) {
		this.versionName = versionName;
	}

	public void setSubscriberNo(String subscriberNo) {
		this.subscriberNo = subscriberNo;
	}

	public void setWoNo(String woNo) {
		this.woNo = woNo;
	}

	public void setNewStatus(String newStatus) {
		this.newStatus = newStatus;
	}

	public String getUserName() {
		return userName;
	}

	public String getVersionName() {
		return versionName;
	}

	public String getSubscriberNo() {
		return subscriberNo;
	}

	public String getWoNo() {
		return woNo;
	}

	public String getNewStatus() {
		return newStatus;
	}
}
