package com.nettom.ace.ucmdb.domain.dto;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPRange;

public class IpDataDetails implements Serializable {

	private static final long serialVersionUID = 1235240857506234681L;
	
	private String interfaceName;
	private IPData ipData;
	private NeInterfaceType interfaceType; 
	private IPRange range;
	
	public IpDataDetails(String interfaceName, IPData ipData,NeInterfaceType interfaceType) {
		super();
		this.interfaceName = interfaceName;
		this.ipData = ipData;
		this.interfaceType=interfaceType;
	}
	
	public String getInterfaceName() {
		return interfaceName;
	}
	public void setInterfaceName(String interfaceName) {
		this.interfaceName = interfaceName;
	}
	public IPData getIpData() {
		return ipData;
	}
	public void setIpData(IPData ipData) {
		this.ipData = ipData;
	}

	public NeInterfaceType getInterfaceType() {
		return interfaceType;
	}

	public void setInterfaceType(NeInterfaceType interfaceType) {
		this.interfaceType = interfaceType;
	}

	public IPRange getRange() {
		return range;
	}

	public void setRange(IPRange range) {
		this.range = range;
	}
}
