package com.nettom.ace.ucmdb.domain.model.dto;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

public class CircuitTrafficDto {

	private String id;
	private String versionId;
	private String name;
	private String objectId;
	private String detinationId;
	private String capacity;
	private String nodeId;
	private String insertBy;
	private String changedBy;
//	private LocalDateTime insertDate;
//	private LocalDateTime updateDate;
	private String inInterface;
	private String outInterface;
	private String description;
	private String groupName;
	private PossibleNodeType nodeType;

	public CircuitTrafficDto() {
		super();
	}

	public CircuitTrafficDto(String id) {
		super();
		this.id = id;
	}

	public CircuitTrafficDto(String id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	public CircuitTrafficDto(String id, String name, String objectId, String nodeId) {
		super();
		this.id = id;
		this.name = name;
		this.objectId = objectId;
		this.nodeId = nodeId;
	}

	public CircuitTrafficDto(String id, String name, String objectId, String nodeId, PossibleNodeType nodeType) {
		super();
		this.id = id;
		this.name = name;
		this.objectId = objectId;
		this.nodeId = nodeId;
		this.nodeType = nodeType;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	public String getDetinationId() {
		return detinationId;
	}

	public void setDetinationId(String detinationId) {
		this.detinationId = detinationId;
	}

	public String getCapacity() {
		return capacity;
	}

	public void setCapacity(String capacity) {
		this.capacity = capacity;
	}

	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	public String getInsertBy() {
		return insertBy;
	}

	public void setInsertBy(String insertBy) {
		this.insertBy = insertBy;
	}

	public String getChangedBy() {
		return changedBy;
	}

	public void setChangedBy(String changedBy) {
		this.changedBy = changedBy;
	}

	public String getInInterface() {
		return inInterface;
	}

	public void setInInterface(String inInterface) {
		this.inInterface = inInterface;
	}

	public String getOutInterface() {
		return outInterface;
	}

	public void setOutInterface(String outInterface) {
		this.outInterface = outInterface;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getGroupName() {
		return groupName;
	}

	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}

	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}
}
