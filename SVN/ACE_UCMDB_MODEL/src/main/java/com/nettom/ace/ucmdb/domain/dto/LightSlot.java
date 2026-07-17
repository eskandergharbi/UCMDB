package com.nettom.ace.ucmdb.domain.dto;

import java.io.Serializable;

public class LightSlot implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -1358924668227773328L;
	
	private String id;
	private Integer slotIndex;
	private String nodeId;
	private String nodeType;
	private String shelf;
	private String shelfTypeSlot;
	
	
	public LightSlot() {}
	
	public LightSlot(String id, String nodeId,Integer slotIndex, String nodeType,String shelf,String shelfTypeSlot) {
		super();
		this.id = id;
		this.slotIndex = slotIndex;
		this.nodeId = nodeId;
		this.nodeType = nodeType;
		this.shelf = shelf;
		this.shelfTypeSlot = shelfTypeSlot;
	}
	
	
	
	
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Integer getSlotIndex() {
		return slotIndex;
	}
	public void setSlotIndex(Integer slotIndex) {
		this.slotIndex = slotIndex;
	}
	public String getNodeId() {
		return nodeId;
	}
	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}
	public String getNodeType() {
		return nodeType;
	}
	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}
	
	public String getShelf() {
		return shelf;
	}

	public void setShelf(String shelf) {
		this.shelf = shelf;
	}

	public String getShelfTypeSlot() {
		return shelfTypeSlot;
	}

	public void setShelfTypeSlot(String shelfTypeSlot) {
		this.shelfTypeSlot = shelfTypeSlot;
	}
	
}
