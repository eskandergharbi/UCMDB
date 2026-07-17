package com.nettom.ace.ucmdb.domain.model.logicalview;

import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

public class LVNode extends LVObject {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private String name;
	private PossibleNodeType nodeType;
	private String category;
	
	@XmlTransient
	public LVCluster cluster;
	
	private double x;
	private double y;
	private double gisX;
	private double gisY;
	private String model;
	private String ip;
	private String nptId;//nptId
	private NetStatus status;
	
	public LVNode(String nptId, String objectId, String name, PossibleNodeType nodeType, String model, String ip) {
		this(nptId, objectId, name, null, nodeType, model, ip); 
	}
	
	public LVNode(String nptId, String objectId, String name, LVCluster cluster, PossibleNodeType nodeType, String model, String ip) {
		super(objectId);
		this.name = name;
		this.cluster = cluster;
		this.nodeType = nodeType;
		this.model = model;
		this.ip = ip;
		this.nptId = nptId;
	}
	
	public LVNode() {
		
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public double getX() {
		return x;
	}
	
	public void setX(double x) {
		this.x = x;
	}
	
	public double getY() {
		return y;
	}
	
	public void setY(double y) {
		this.y = y;
	}
	
	public double getGisX() {
		return gisX;
	}
	
	public void setGisX(double gisX) {
		this.gisX = gisX;
	}
	
	public double getGisY() {
		return gisY;
	}
	
	public void setGisY(double gisY) {
		this.gisY = gisY;
	}
	
	public PossibleNodeType getNodeType() {
		return nodeType;
	}
	
	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}
	
	public String getModel() {
		return model;
	}
	
	public void setModel(String model) {
		this.model = model;
	}

	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}

	public String getNptId() {
		return nptId;
	}

	public void setNptId(String nptId) {
		this.nptId = nptId;
	}
	
	public NetStatus getStatus() {
		return status;
	}
	
	public void setStatus(NetStatus status) {
		this.status = status;
	}
	
	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	@Override
	public String toString() {
		if(name != null)
			return name;
		else
			return super.toString();
	}
	
	public void copy(LVNode node){
		this.name = node.getName();
		this.nodeType = node.getNodeType();
		this.model = node.getModel();
		this.ip = node.getIp();
		this.nptId = node.getNptId();
		this.status = node.getStatus(); 
		this.category = node.getCategory();
	}
	
	
}
