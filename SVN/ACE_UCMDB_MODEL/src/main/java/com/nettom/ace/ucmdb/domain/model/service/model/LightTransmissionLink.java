package com.nettom.ace.ucmdb.domain.model.service.model;

import com.nettom.ace.ucmdb.domain.model.LightNptObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

public class LightTransmissionLink extends LightNptObject{
	
	private static final long serialVersionUID = 1L;
	
	private String fromNodeId;
	private String toNodeId;
	private String fromNodeName;
	private String toNodeName;
	private String fromSiteId;
	private String toSiteId;
	private boolean isInternalLink;
	private String type;
	private String nodeInterface1Id;
	private String nodeInterface2Id;
	private String nodeInterface1Caption;
	private String nodeInterface2Caption;
	private Float e1Capacity;
	private Long maxE1Capacity;
	private String fromSiteName;
	private String toSiteName;
	private String capacityString;
	private double fromSiteLongitude;
	private double fromSiteLatitude;
	private double toSiteLongitude;
	private double toSitelatitude;
	private PossibleNodeType fromNodeType;
	private PossibleNodeType toNodeType;
	
	private String typeCapacityString;
	
	private boolean isProtectionLink;
	
	private String proposedObjectId;
	private String mediumType;
	
	private String linkTypeAlias;
	
	public String getNodeInterface1Id() {
		return nodeInterface1Id;
	}
	
	public void setNodeInterface1Id(String nodeInterface1Id) {
		this.nodeInterface1Id = nodeInterface1Id;
	}
	
	public String getNodeInterface2Id() {
		return nodeInterface2Id;
	}
	
	public void setNodeInterface2Id(String nodeInterface2Id) {
		this.nodeInterface2Id = nodeInterface2Id;
	}
	
	public String getNodeInterface1Caption() {
		return nodeInterface1Caption;
	}

	public void setNodeInterface1Caption(String nodeInterface1Caption) {
		this.nodeInterface1Caption = nodeInterface1Caption;
	}

	public String getNodeInterface2Caption() {
		return nodeInterface2Caption;
	}

	public void setNodeInterface2Caption(String nodeInterface2Caption) {
		this.nodeInterface2Caption = nodeInterface2Caption;
	}

	public LightTransmissionLink(String id)
	{
		super(id);
	}
	
	public LightTransmissionLink(String id, String name) {
		super(id);
		setName(name);
	}
	
	public LightTransmissionLink(String id, String name,String fromNodeId, String toNodeId,String fromNodeName, String toNodeName,
			String nodeInterface1Caption,String nodeInterface2Caption,String fromSiteId,String toSiteId,String fromSiteName,String toSiteName,
			boolean isInternalLink,String type,Float e1Capacity,Long maxE1Capacity) {
		super(id);
		setName(name);
		this.fromNodeId=fromNodeId;
		this.toNodeId=toNodeId;
		this.fromNodeName=fromNodeName;
		this.toNodeName=toNodeName;
		this.nodeInterface1Caption=nodeInterface1Caption;
		this.nodeInterface2Caption=nodeInterface2Caption;
		this.fromSiteId=fromSiteId;
		this.toSiteId=toSiteId;
		this.fromSiteName=fromSiteName;
		this.toSiteName=toSiteName;
		this.isInternalLink=isInternalLink;
		this.type=type;
		this.e1Capacity=e1Capacity;
		this.maxE1Capacity=maxE1Capacity;
		
	}
	
	
	public LightTransmissionLink(String id, String name, String type, String fromSiteName, String toSiteName, String capacityString, double fromSiteLongitude, double fromSiteLatitude,
	        double toSiteLongitude, double toSitelatitude) {
		super(id);
		setName(name);
		this.type = type;
		this.fromSiteName = fromSiteName;
		this.toSiteName = toSiteName;
		this.capacityString = capacityString;
		this.fromSiteLongitude = fromSiteLongitude;
		this.fromSiteLatitude = fromSiteLatitude;
		this.toSiteLongitude = toSiteLongitude;
		this.toSitelatitude = toSitelatitude;
	}
	
	public LightTransmissionLink(String id, String name, String fromNodeId, String toNodeId, String fromSiteId, String toSiteId, boolean isInternalLink, String type, Float e1Capacity,
	        Long maxE1Capacity) {
		super(id);
		setName(name);
		setFromNodeId(fromNodeId);
		setToNodeId(toNodeId);
		setFromSiteId(fromSiteId);
		setToSiteId(toSiteId);
		setInternalLink(isInternalLink);
		setType(type);
		setE1Capacity(e1Capacity);
		setMaxE1Capacity(maxE1Capacity);
	}
	
	public LightTransmissionLink(String id, String name, String fromNodeId, String toNodeId, String fromSiteId, String toSiteId, boolean isInternalLink, String type) {
		super(id);
		setName(name);
		setFromNodeId(fromNodeId);
		setToNodeId(toNodeId);
		setFromSiteId(fromSiteId);
		setToSiteId(toSiteId);
		setInternalLink(isInternalLink);
		setType(type);
	}
	
	public String getFromNodeId() {
		return fromNodeId;
	}
	
	public void setFromNodeId(String fromNodeId) {
		this.fromNodeId = fromNodeId;
	}
	
	public String getToNodeId() {
		return toNodeId;
	}
	
	public void setToNodeId(String toNodeId) {
		this.toNodeId = toNodeId;
	}

	public String getFromNodeName() {
		return fromNodeName;
	}

	public void setFromNodeName(String fromNodeName) {
		this.fromNodeName = fromNodeName;
	}

	public String getToNodeName() {
		return toNodeName;
	}

	public void setToNodeName(String toNodeName) {
		this.toNodeName = toNodeName;
	}

	public String getFromSiteId() {
		return fromSiteId;
	}
	
	public void setFromSiteId(String fromSiteId) {
		this.fromSiteId = fromSiteId;
	}
	
	public String getToSiteId() {
		return toSiteId;
	}
	
	public void setToSiteId(String toSiteId) {
		this.toSiteId = toSiteId;
	}
	
	public boolean isInternalLink() {
		return isInternalLink;
	}
	
	public void setInternalLink(boolean isInternalLink) {
		this.isInternalLink = isInternalLink;
	}
	
	public String getType() {
		return type;
	}
	
	public void setType(String type) {
		this.type = type;
	}
	
	public Float getE1Capacity() {
		return e1Capacity;
	}
	
	public void setE1Capacity(Float e1Capacity) {
		this.e1Capacity = e1Capacity;
	}
	
	public Long getMaxE1Capacity() {
		return maxE1Capacity;
	}
	
	public void setMaxE1Capacity(Long maxE1Capacity) {
		this.maxE1Capacity = maxE1Capacity;
	}
	
	@Override
	public String toString() {
		return getName() == null ? "" : getName();
	}
	
	public String getFromSiteName() {
		return fromSiteName;
	}
	
	public void setFromSiteName(String fromSiteName) {
		this.fromSiteName = fromSiteName;
	}
	
	public String getToSiteName() {
		return toSiteName;
	}
	
	public void setToSiteName(String toSiteName) {
		this.toSiteName = toSiteName;
	}
	
	public String getCapacityString() {
		return capacityString;
	}
	
	public void setCapacityString(String capacityString) {
		this.capacityString = capacityString;
	}
	
	public double getFromSiteLongitude() {
		return fromSiteLongitude;
	}
	
	public void setFromSiteLongitude(double fromSiteLongitude) {
		this.fromSiteLongitude = fromSiteLongitude;
	}
	
	public double getFromSiteLatitude() {
		return fromSiteLatitude;
	}
	
	public void setFromSiteLatitude(double fromSiteLatitude) {
		this.fromSiteLatitude = fromSiteLatitude;
	}
	
	public double getToSiteLongitude() {
		return toSiteLongitude;
	}
	
	public void setToSiteLongitude(double toSiteLongitude) {
		this.toSiteLongitude = toSiteLongitude;
	}
	
	public double getToSitelatitude() {
		return toSitelatitude;
	}
	
	public void setToSitelatitude(double toSitelatitude) {
		this.toSitelatitude = toSitelatitude;
	}
	
	public String getTypeCapacityString() {
		return typeCapacityString;
	}
	
	public void setTypeCapacityString(String typeCapacityString) {
		this.typeCapacityString = typeCapacityString;
	}

	public boolean isProtectionLink() {
	    return isProtectionLink;
    }

	public void setProtectionLink(boolean isProtectionLink) {
	    this.isProtectionLink = isProtectionLink;
    }

	public PossibleNodeType getFromNodeType() {
		return fromNodeType;
	}

	public void setFromNodeType(PossibleNodeType fromNodeType) {
		this.fromNodeType = fromNodeType;
	}

	public PossibleNodeType getToNodeType() {
		return toNodeType;
	}

	public void setToNodeType(PossibleNodeType toNodeType) {
		this.toNodeType = toNodeType;
	}
	
	public String getProposedObjectId() {
		return proposedObjectId;
	}
	
	public void setProposedObjectId(String proposedObjectId) {
		this.proposedObjectId = proposedObjectId;
	}
	
	public String getMediumType() {
		return mediumType;
	}
	
	public void setMediumType(String mediumType) {
		this.mediumType = mediumType;
	}

	public String getLinkTypeAlias() {
		return linkTypeAlias;
	}

	public void setLinkTypeAlias(String linkTypeAlias) {
		this.linkTypeAlias = linkTypeAlias;
	}
	
}
