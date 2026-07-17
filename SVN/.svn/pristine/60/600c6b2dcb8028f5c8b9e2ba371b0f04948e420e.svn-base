package com.nettom.ace.ucmdb.domain.model.dwdm;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType;

public abstract class OspPort<T> implements Serializable {
	
	/** default serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	T srcPort;
	
	public OspPort(T srcPort) {
		this.srcPort = srcPort;
	}
	
	public T getSrcPort() {
		return srcPort;
	}
	
	public void setSrcPort(T srcPort) {
		this.srcPort = srcPort;
	}
	
	
	public abstract String getPortName();
	public abstract String getPortKey();
	public abstract String getId();
	public abstract OspConnectionNodeType getOspConnectionElementType();
	
	public String toString() {
		
		if(getPortName() != null && !getPortName().isEmpty())
			return getPortName();
		return getPortKey();
	}
	
}
