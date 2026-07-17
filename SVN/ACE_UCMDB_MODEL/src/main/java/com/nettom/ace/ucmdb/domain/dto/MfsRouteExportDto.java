package com.nettom.ace.ucmdb.domain.dto;

public class MfsRouteExportDto {

    private String mfsObjectId;
    private String pieceObjectId;
    private String node1Type;
    private String node1;
    private String node2Type;
    private String node2;
    private String trLinks;

    private String parentSgsnObjectId;
    private String nbPcmBeforeSfAlloc;
    private String routeType; // MAIN or SPARE

    // Optional fields: only added when withTributaries == true
    private String tributariesDisplay;

    // Optional fields: only when withConfiguration == true
    private String nodeInterface1;
    private String nodeInterface2;
	public String getMfsObjectId() {
		return mfsObjectId;
	}
	public void setMfsObjectId(String mfsObjectId) {
		this.mfsObjectId = mfsObjectId;
	}
	public String getPieceObjectId() {
		return pieceObjectId;
	}
	public void setPieceObjectId(String pieceObjectId) {
		this.pieceObjectId = pieceObjectId;
	}
	public String getNode1Type() {
		return node1Type;
	}
	public void setNode1Type(String node1Type) {
		this.node1Type = node1Type;
	}
	public String getNode1() {
		return node1;
	}
	public void setNode1(String node1) {
		this.node1 = node1;
	}
	public String getNode2Type() {
		return node2Type;
	}
	public void setNode2Type(String node2Type) {
		this.node2Type = node2Type;
	}
	public String getNode2() {
		return node2;
	}
	public void setNode2(String node2) {
		this.node2 = node2;
	}
	public String getTrLinks() {
		return trLinks;
	}
	public void setTrLinks(String trLinks) {
		this.trLinks = trLinks;
	}
	public String getParentSgsnObjectId() {
		return parentSgsnObjectId;
	}
	public void setParentSgsnObjectId(String parentSgsnObjectId) {
		this.parentSgsnObjectId = parentSgsnObjectId;
	}
	public String getNbPcmBeforeSfAlloc() {
		return nbPcmBeforeSfAlloc;
	}
	public void setNbPcmBeforeSfAlloc(String nbPcmBeforeSfAlloc) {
		this.nbPcmBeforeSfAlloc = nbPcmBeforeSfAlloc;
	}
	public String getRouteType() {
		return routeType;
	}
	public void setRouteType(String routeType) {
		this.routeType = routeType;
	}
	public String getTributariesDisplay() {
		return tributariesDisplay;
	}
	public void setTributariesDisplay(String tributariesDisplay) {
		this.tributariesDisplay = tributariesDisplay;
	}
	public String getNodeInterface1() {
		return nodeInterface1;
	}
	public void setNodeInterface1(String nodeInterface1) {
		this.nodeInterface1 = nodeInterface1;
	}
	public String getNodeInterface2() {
		return nodeInterface2;
	}
	public void setNodeInterface2(String nodeInterface2) {
		this.nodeInterface2 = nodeInterface2;
	}
    
    
}
