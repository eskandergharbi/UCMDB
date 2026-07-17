package com.nettom.ace.ucmdb.domain.dto;

public class RouteExportBtsDto {
	private String  btsObjectId;
	private String routeObjectId;
	private String nodeFromDefType;
	private String nodeFromObjectId;
	private String nodeFromName;
	private String nodeToDefType;
	private String nodeToObjectId;
	private String nodeToName;
	private String siteFromName;
	private String siteFromObjectId;
	private String siteToName;
	private String siteToObjectId;
	private String trLinkObjectId;
	private String trafficType;
	private String allocatedPool;
	private String routeSpec;
	private String valn;
	private String hopType;
	
	// tributaries
	private String tributary;
	
	//physical conf
	private String interface1;
	private String interface2;
	private String ddfPort1;
	private String ddfPort2;
	
	
	private String fromNodeDn;
	private String toNodeDn;
	
	private String actualDemand;

	public String getBtsObjectId() {
		return btsObjectId;
	}

	public void setBtsObjectId(String btsObjectId) {
		this.btsObjectId = btsObjectId;
	}

	public String getRouteObjectId() {
		return routeObjectId;
	}

	public void setRouteObjectId(String routeObjectId) {
		this.routeObjectId = routeObjectId;
	}

	public String getNodeFromDefType() {
		return nodeFromDefType;
	}

	public void setNodeFromDefType(String nodeFromDefType) {
		this.nodeFromDefType = nodeFromDefType;
	}

	public String getNodeFromObjectId() {
		return nodeFromObjectId;
	}

	public void setNodeFromObjectId(String nodeFromObjectId) {
		this.nodeFromObjectId = nodeFromObjectId;
	}

	public String getNodeFromName() {
		return nodeFromName;
	}

	public void setNodeFromName(String nodeFromName) {
		this.nodeFromName = nodeFromName;
	}

	public String getNodeToDefType() {
		return nodeToDefType;
	}

	public void setNodeToDefType(String nodeToDefType) {
		this.nodeToDefType = nodeToDefType;
	}

	public String getNodeToObjectId() {
		return nodeToObjectId;
	}

	public void setNodeToObjectId(String nodeToObjectId) {
		this.nodeToObjectId = nodeToObjectId;
	}

	public String getNodeToName() {
		return nodeToName;
	}

	public void setNodeToName(String nodeToName) {
		this.nodeToName = nodeToName;
	}

	public String getSiteFromName() {
		return siteFromName;
	}

	public void setSiteFromName(String siteFromName) {
		this.siteFromName = siteFromName;
	}

	public String getSiteFromObjectId() {
		return siteFromObjectId;
	}

	public void setSiteFromObjectId(String siteFromObjectId) {
		this.siteFromObjectId = siteFromObjectId;
	}

	public String getSiteToName() {
		return siteToName;
	}

	public void setSiteToName(String siteToName) {
		this.siteToName = siteToName;
	}

	public String getSiteToObjectId() {
		return siteToObjectId;
	}

	public void setSiteToObjectId(String siteToObjectId) {
		this.siteToObjectId = siteToObjectId;
	}

	public String getTrLinkObjectId() {
		return trLinkObjectId;
	}

	public void setTrLinkObjectId(String trLinkObjectId) {
		this.trLinkObjectId = trLinkObjectId;
	}

	public String getTrafficType() {
		return trafficType;
	}

	public void setTrafficType(String trafficType) {
		this.trafficType = trafficType;
	}

	public String getAllocatedPool() {
		return allocatedPool;
	}

	public void setAllocatedPool(String allocatedPool) {
		this.allocatedPool = allocatedPool;
	}

	public String getRouteSpec() {
		return routeSpec;
	}

	public void setRouteSpec(String routeSpec) {
		this.routeSpec = routeSpec;
	}

	public String getValn() {
		return valn;
	}

	public void setValn(String valn) {
		this.valn = valn;
	}

	public String getHopType() {
		return hopType;
	}

	public void setHopType(String hopType) {
		this.hopType = hopType;
	}

	public String getTributary() {
		return tributary;
	}

	public void setTributary(String tributary) {
		this.tributary = tributary;
	}

	public String getInterface1() {
		return interface1;
	}

	public void setInterface1(String interface1) {
		this.interface1 = interface1;
	}

	public String getInterface2() {
		return interface2;
	}

	public void setInterface2(String interface2) {
		this.interface2 = interface2;
	}

	public String getDdfPort1() {
		return ddfPort1;
	}

	public void setDdfPort1(String ddfPort1) {
		this.ddfPort1 = ddfPort1;
	}

	public String getDdfPort2() {
		return ddfPort2;
	}

	public void setDdfPort2(String ddfPort2) {
		this.ddfPort2 = ddfPort2;
	}

	public String getFromNodeDn() {
		return fromNodeDn;
	}

	public void setFromNodeDn(String fromNodeDn) {
		this.fromNodeDn = fromNodeDn;
	}

	public String getToNodeDn() {
		return toNodeDn;
	}

	public void setToNodeDn(String toNodeDn) {
		this.toNodeDn = toNodeDn;
	}

	public String getActualDemand() {
		return actualDemand;
	}

	public void setActualDemand(String actualDemand) {
		this.actualDemand = actualDemand;
	}
	
	
}
