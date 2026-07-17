package com.nettom.ace.ucmdb.domain.model.npt;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.StaticRoutingProtocol;

public class StaticRouteValidationObject implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private String nxtHopId;
	private StaticRoutingProtocol staticRoutingProtocol;
	private int index;
	
	public StaticRouteValidationObject(String nxtHopId, StaticRoutingProtocol staticRoutingProtocol, int index) {
		super();
		this.nxtHopId = nxtHopId;
		this.staticRoutingProtocol = staticRoutingProtocol;
		this.index = index;
	}
	
	public String getNxtHopId() {
		return nxtHopId;
	}
	
	public void setNxtHopId(String nxtHopId) {
		this.nxtHopId = nxtHopId;
	}
	
	public StaticRoutingProtocol getStaticRoutingProtocol() {
		return staticRoutingProtocol;
	}
	
	public void setStaticRoutingProtocol(StaticRoutingProtocol staticRoutingProtocol) {
		this.staticRoutingProtocol = staticRoutingProtocol;
	}
	
	public int getIndex() {
		return index;
	}
	
	public void setIndex(int index) {
		this.index = index;
	}
}
