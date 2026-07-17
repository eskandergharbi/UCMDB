package com.nettom.ace.ucmdb.domain.model.dto.failure;

public class NodeImpactDto {
	private String nodeName;
	private String nodeType;
	private String nodeSite; // site name
	
	public NodeImpactDto() {
	}

	public NodeImpactDto(String nodeName, String nodeType, String nodeSite) {
		super();
		this.nodeName = nodeName;
		this.nodeType = nodeType;
		this.nodeSite = nodeSite;
	}

	public String getNodeName() {
		return nodeName;
	}

	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}

	public String getNodeType() {
		return nodeType;
	}

	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}

	public String getNodeSite() {
		return nodeSite;
	}

	public void setNodeSite(String nodeSite) {
		this.nodeSite = nodeSite;
	}
}
