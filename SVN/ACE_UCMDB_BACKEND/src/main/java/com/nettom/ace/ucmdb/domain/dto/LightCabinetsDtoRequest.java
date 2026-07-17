package com.nettom.ace.ucmdb.domain.dto;

import java.util.List;

public class LightCabinetsDtoRequest {
	private List<String> exchangeCodes;
	private List<String> cabinetCodes;
	private String versionName;

	public void setExchangeCodes(List<String> exchangeCodes) {
		this.exchangeCodes = exchangeCodes;
	}

	public void setCabinetCodes(List<String> cabinetCodes) {
		this.cabinetCodes = cabinetCodes;
	}

	public void setVersionName(String versionName) {
		this.versionName = versionName;
	}

	public List<String> getExchangeCodes() {
		return exchangeCodes;
	}

	public List<String> getCabinetCodes() {
		return cabinetCodes;
	}

	public String getVersionName() {
		return versionName;
	}
}

