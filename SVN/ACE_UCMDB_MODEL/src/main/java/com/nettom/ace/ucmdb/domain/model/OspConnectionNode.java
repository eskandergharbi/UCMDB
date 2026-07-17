package com.nettom.ace.ucmdb.domain.model;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType;

public class OspConnectionNode implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String nodeId;
	private String nodeName;

	private String parentId;
	private String parentObjectId;
	private PossibleNodeType parentType;

	private String siteId;
	private String siteName;

	private OspConnectionNodeType nodeType;

	public OspConnectionNode() {
	}

	public OspConnectionNode(String nodeId, String nodeName, String parentId, String parentObjectId,
			PossibleNodeType parentType, String siteId, String siteName, OspConnectionNodeType nodeType) {
		super();
		this.nodeId = nodeId;
		this.nodeName = nodeName;
		this.parentId = parentId;
		this.parentObjectId = parentObjectId;
		this.parentType = parentType;
		this.siteId = siteId;
		this.siteName = siteName;
		this.nodeType = nodeType;
	}

	@Override
	public String toString() {
		return "OspConnectionNode [nodeName=" + nodeName + "]";
	}

	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	public String getParentId() {
		return parentId;
	}

	public void setParentId(String parentId) {
		this.parentId = parentId;
	}

	public String getParentObjectId() {
		return parentObjectId;
	}

	public void setParentObjectId(String parentObjectId) {
		this.parentObjectId = parentObjectId;
	}

	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public OspConnectionNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(OspConnectionNodeType nodeType) {
		this.nodeType = nodeType;
	}

	public String getNodeName() {
		return nodeName;
	}

	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}

	public PossibleNodeType getParentType() {
		return parentType;
	}

	public void setParentType(PossibleNodeType parentType) {
		this.parentType = parentType;
	}
}