package com.nettom.ace.ucmdb.domain.model.npt;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;

public class TrafficNodeInfo implements Serializable {

	private static final long serialVersionUID = 9068053788427608478L;

	String address;
	VCMapping vcMapping;

	public String getAddress() {
		return address;
	}

	public VCMapping getVcMapping() {
		return vcMapping;
	}

	public TrafficNodeInfo(String address, VCMapping vcMapping) {
		super();
		this.address = address;
		this.vcMapping = vcMapping;
	}
}
