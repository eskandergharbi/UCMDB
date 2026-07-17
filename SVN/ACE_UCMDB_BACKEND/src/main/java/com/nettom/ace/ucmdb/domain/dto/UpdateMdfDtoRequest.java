package com.nettom.ace.ucmdb.domain.dto;

public class UpdateMdfDtoRequest {

	private String id;
	private String[] data;
	private String versionName;
	private String status;
	private String userName;

	public void setId(String id) {
		this.id = id;
	}

	public void setData(String[] data) {
		this.data = data;
	}

	public void setVersionName(String versionName) {
		this.versionName = versionName;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getId() {
		return id;
	}

	public String[] getData() {
		return data;
	}

	public String getVersionName() {
		return versionName;
	}

	public String getStatus() {
		return status;
	}

	public String getUserName() {
		return userName;
	}

}
