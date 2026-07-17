package com.nettom.ace.ucmdb.domain.model.anpo;


import java.io.Serializable;


import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;

import com.nettom.ace.ucmdb.domain.model.NetStatus;

@XmlAccessorType(XmlAccessType.PROPERTY)
public class Hop implements Serializable {
	
	/** serialVersionUID */
    private static final long serialVersionUID = 1L;
    
	private String node1Id;
	private String node2Id;
	private String trLinkId;
	private String node1Type;
	private String node2Type;
	
	private String tribDetails1;
	private String tribDetails2;
	private NetStatus netstatus = null;
	
	public Hop() {
		
	}
	
	public Hop(String node1id, String node2id, String trLinkId) {
		super();
		this.node1Id = node1id;
		this.node2Id = node2id;
		this.trLinkId = trLinkId;
	}
	
	public Hop(String node1id, String node2id, String trLinkId, String node1Type, String node2Type) {
		this(node1id, node2id, trLinkId, node1Type, node2Type, null);
	}
	
	public Hop(String node1id, String node2id, String trLinkId, String node1Type, String node2Type, NetStatus _netstatus) {
		super();
		this.node1Id = node1id;
		this.node2Id = node2id;
		this.trLinkId = trLinkId;
		this.node1Type = node1Type;
		this.node2Type = node2Type;
		this.netstatus = _netstatus;
	}
	
	public String getNode1Id() {
		return node1Id;
	}
	
	public void setNode1Id(String node1Id) {
		this.node1Id = node1Id;
	}
	
	public String getNode2Id() {
		return node2Id;
	}
	
	public void setNode2Id(String node2Id) {
		this.node2Id = node2Id;
	}
	
	public String getTrLinkId() {
		return trLinkId;
	}
	
	public void setTrLinkId(String trLinkId) {
		this.trLinkId = trLinkId;
	}
	
	public String getNode1Type() {
		return node1Type;
	}
	
	public void setNode1Type(String node1Type) {
		this.node1Type = node1Type;
	}
	
	public String getNode2Type() {
		return node2Type;
	}
	
	public void setNode2Type(String node2Type) {
		this.node2Type = node2Type;
	}
	
	public String getTribDetails1() {
		return tribDetails1;
	}
	
	public void setTribDetails1(String tribDetails1) {
		this.tribDetails1 = tribDetails1;
	}
	
	public String getTribDetails2() {
		return tribDetails2;
	}
	
	public void setTribDetails2(String tribDetails2) {
		this.tribDetails2 = tribDetails2;
	}
	
	public boolean equals(Object obj) {
		
		if(this == obj)
			return true;
		
		if(obj == null)
			return false;
		
		if(getClass() != obj.getClass())
			return false;
		
		if((node1Id == null) || (node2Id == null))
			return false;
		
		Hop other = (Hop) obj;
		
		if((trLinkId == null) && (other.trLinkId == null))
			return(((node1Id.equals(other.node1Id)) && (node2Id.equals(other.node2Id))) || ((node1Id.equals(other.node2Id)) && (node2Id.equals(other.node1Id))));
		
		if((trLinkId != null) && (other.trLinkId != null))
			return((((node1Id.equals(other.node1Id)) && (node2Id.equals(other.node2Id))) || ((node1Id.equals(other.node2Id)) && (node2Id.equals(other.node1Id)))) && (trLinkId.equals(other.trLinkId)));
		
		return false;
	}
	
	public int hashCode() {
		return -1;
	}
	
	public String toString() {
		
		return "[trlink] " + trLinkId + " \t[node1] " + node1Id + "\t[node2] " + node2Id;
	}
	
	public NetStatus getNetstatus() {
		return netstatus;
	}
	
	public void setNetstatus(NetStatus netstatus) {
		this.netstatus = netstatus;
	}
	
	public void reverse() {
		
		String temp = node1Id;
		node1Id = node2Id;
		node2Id = temp;
		
		temp = node1Type;
		node1Type = node2Type;
		node2Type = temp;
		
		temp = tribDetails1;
		tribDetails1 = tribDetails2;
		tribDetails2 = temp;
	}
	
	public Hop copy()
	{
		Hop oHop = new Hop();
		oHop.setNode1Id(node1Id);
		oHop.setNode1Type(node1Type);
		oHop.setNode2Id(node2Id);
		oHop.setNode2Type(node2Type);
		oHop.setNetstatus(netstatus);
		oHop.setTribDetails1(tribDetails1);
		oHop.setTribDetails2(tribDetails2);
		oHop.setTrLinkId(trLinkId);
		return oHop;
	}
	
}
