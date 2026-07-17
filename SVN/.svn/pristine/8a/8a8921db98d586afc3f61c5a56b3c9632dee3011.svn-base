package com.nettom.ace.ucmdb.domain.model;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PhysicalConnectivityLinkType;

public class OspConnectionLink implements Serializable {
	
	/**
     * 
     */
	private static final long serialVersionUID = 1L;
	
	private String linkId;
	private String linkName;
	
	private String label;
	
	private OspConnectionNode fromNode;
	private OspConnectionNode toNode;
	
	private PhysicalConnectivityLinkType linkType;
	
	private String colorString;
	
	public OspConnectionLink() {
	}
	
	public OspConnectionLink(String linkId, String linkName, OspConnectionNode fromNode, OspConnectionNode toNode, PhysicalConnectivityLinkType linkType, String label) {
		super();
		this.linkId = linkId;
		this.linkName = linkName;
		this.fromNode = fromNode;
		this.toNode = toNode;
		this.linkType = linkType;
		this.label = label;
	}
	
	public String getLinkId() {
		return linkId;
	}
	
	public void setLinkId(String linkId) {
		this.linkId = linkId;
	}
	
	public String getLinkName() {
		return linkName;
	}
	
	public void setLinkName(String linkName) {
		this.linkName = linkName;
	}
	
	public OspConnectionNode getFromNode() {
		return fromNode;
	}
	
	public void setFromNode(OspConnectionNode fromNode) {
		this.fromNode = fromNode;
	}
	
	public OspConnectionNode getToNode() {
		return toNode;
	}
	
	public void setToNode(OspConnectionNode toNode) {
		this.toNode = toNode;
	}
	
	public PhysicalConnectivityLinkType getLinkType() {
		return linkType;
	}
	
	public void setLinkType(PhysicalConnectivityLinkType linkType) {
		this.linkType = linkType;
	}
	
	public String getLabel() {
		return label;
	}
	
	public void setLabel(String label) {
		this.label = label;
	}

	public String getColorString() {
	    return colorString;
    }

	public void setColorString(String colorString) {
	    this.colorString = colorString;
    }
}
