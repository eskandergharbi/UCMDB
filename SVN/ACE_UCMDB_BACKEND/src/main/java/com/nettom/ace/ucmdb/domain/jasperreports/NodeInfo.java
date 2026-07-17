package com.nettom.ace.ucmdb.domain.jasperreports;



import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;



public class NodeInfo implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = -1218825207656809648L;
	private String nodeNeId;
	private String nodeId;
	private String nodeName;
	private String model;
	private PossibleNodeType type;
	private String site;
	
	public NodeInfo() {
		
	}
	
	public String getNodeNeId() {
		return nodeNeId;
	}
	
	public void setNodeNeId(String nodeNeId) {
		this.nodeNeId = nodeNeId;
	}
	
	public String getNodeId() {
		return nodeId;
	}
	
	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}
	
	public String getNodeName() {
		return nodeName;
	}
	
	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}
	
	public String getModel() {
		return model;
	}
	
	public void setModel(String model) {
		this.model = model;
	}
	
	public PossibleNodeType getType() {
		return type;
	}
	
	public void setType(PossibleNodeType type) {
		this.type = type;
	}
	
	public String getTypeStr() {
		if(type != null)
			return type.toString();
		return "";
	}
	
	public String getSite() {
		return site;
	}
	
	public void setSite(String site) {
		this.site = site;
	}
}

