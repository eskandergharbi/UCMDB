package com.nettom.ace.ucmdb.domain.model;

import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement;

public class PhysicalConnectivityRoute {
	
	private Map<String, OspConnectionElement> connections;
	private LinkedList<String> strands;
	
	private OspConnectionElement fistElement;
	private OspConnectionElement lastElement;
	
	private Set<String> spliceTrays;
	
	public PhysicalConnectivityRoute() {
	}
	
	public Map<String, OspConnectionElement> getConnections() {
		return connections;
	}
	
	public void setConnections(Map<String, OspConnectionElement> connections) {
		this.connections = connections;
	}
	
	public LinkedList<String> getStrands() {
		return strands;
	}
	
	public void setStrands(LinkedList<String> strands) {
		this.strands = strands;
	}
	
	public String getFirstStrand() {
		if(strands != null && strands.size() > 0)
			return strands.getFirst();
		return null;
	}
	
	public String getLastStrand() {
		if(strands != null && strands.size() > 0)
			return strands.getLast();
		return null;
	}
	
	public OspConnectionElement getFistElement() {
		return fistElement;
	}
	
	public void setFistElement(OspConnectionElement fistElement) {
		this.fistElement = fistElement;
	}
	
	public OspConnectionElement getLastElement() {
		return lastElement;
	}
	
	public void setLastElement(OspConnectionElement lastElement) {
		this.lastElement = lastElement;
	}
	
	public Set<String> getSpliceTrays() {
		return spliceTrays;
	}
	
	public void setSpliceTrays(Set<String> spliceTrays) {
		this.spliceTrays = spliceTrays;
	}
	
}
