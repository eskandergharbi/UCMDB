package com.nettom.ace.ucmdb.domain.dto;

import java.util.Set;

public class CopyOdfCabinetAndMagazineCfgDtoRequest {
	private String srcOdfId;
	private Set<String> destOdfs;
	private String versionName;

	public void setSrcOdfId(String srcOdfId) {
		this.srcOdfId = srcOdfId;
	}

	public String getSrcOdfId() {
		return srcOdfId;
	}

	public Set<String> getDestOdfs() {
		return destOdfs;
	}

	public String getVersionName() {
		return versionName;
	}

	public void setDestOdfs(Set<String> destOdfs) {
		this.destOdfs = destOdfs;
	}

	public void setVersionName(String versionName) {
		this.versionName = versionName;
	}
}