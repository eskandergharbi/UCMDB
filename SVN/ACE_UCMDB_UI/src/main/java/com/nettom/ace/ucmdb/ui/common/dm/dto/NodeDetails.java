package com.nettom.ace.ucmdb.ui.common.dm.dto;

import java.util.List;


public class NodeDetails {
	private String nodeType;
	private String nodeId;
	private String nodeName;
	private List<FileInformation> filesToAdd;
	private List<byte[]> fileBytesToAdd;
	private List<FileInformation> filesToDelete;
	public NodeDetails() {
		super();
	}
	public NodeDetails(String nodeType, String nodeId,String nodeName, List<FileInformation> filesToAdd, List<byte[]> fileBytesToAdd,
			List<FileInformation> filesToDelete) {
		super();
		this.nodeType = nodeType;
		this.nodeId = nodeId;
		this.nodeName=nodeName;
		this.filesToAdd = filesToAdd;
		this.fileBytesToAdd = fileBytesToAdd;
		this.filesToDelete = filesToDelete;
	}
	public String getNodeType() {
		return nodeType;
	}

	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}

	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	public List<FileInformation> getFilesToAdd() {
		return filesToAdd;
	}

	public void setFilesToAdd(List<FileInformation> filesToAdd) {
		this.filesToAdd = filesToAdd;
	}

	public List<byte[]> getFileBytesToAdd() {
		return fileBytesToAdd;
	}

	public void setFileBytesToAdd(List<byte[]> fileBytesToAdd) {
		this.fileBytesToAdd = fileBytesToAdd;
	}

	public List<FileInformation> getFilesToDelete() {
		return filesToDelete;
	}

	public void setFilesToDelete(List<FileInformation> filesToDelete) {
		this.filesToDelete = filesToDelete;
	}
	public String getNodeName() {
		return nodeName;
	}
	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}
	
}

