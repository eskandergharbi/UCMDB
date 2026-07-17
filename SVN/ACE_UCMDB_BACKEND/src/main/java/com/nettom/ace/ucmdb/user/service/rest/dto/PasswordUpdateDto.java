package com.nettom.ace.ucmdb.user.service.rest.dto;

public class PasswordUpdateDto {
	private String username;
	private String password;
	
	public PasswordUpdateDto() {
		super();
	}

	public PasswordUpdateDto(String username, String password) {
		super();
		this.username = username;
		this.password = password;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}