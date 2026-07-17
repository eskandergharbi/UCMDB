package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance.INodeSlot;

@Entity
@Table(name = "NODESLOT")
public class NodeSlot extends Followed implements INodeSlot {

	private static final long serialVersionUID = 1L;

	private Integer slotIndex;
	private String nodeId;
	private String nodeType;
	private String versionId;
	private String shelf;
	private String shelfTypeSlot;
	
	private Collection<NodeBoard> nodeBoards = new ArrayList<NodeBoard>();

	public NodeSlot() {
		super();
	}

	public NodeSlot(String slotId) {
		super();
		this.id = slotId;
	}

	// Property accessors
	@Id
	@Column(name = "slotid", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "slotindex")
	public Integer getSlotIndex() {
		return slotIndex;
	}

	public void setSlotIndex(Integer slotIndex) {
		this.slotIndex = slotIndex;
	}

	@Column(name = "nodeid")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "nodetype")
	public String getNodeType() {
		return nodeType;
	}

	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}

	@Column(name = "versionid")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "shelfid")
	@XmlIDREF
	public String getShelf() {
		return shelf;
	}

	public void setShelf(String shelf) {
		this.shelf = shelf;
	}

	@Column(name = "shelfTypeSlotId")
	public String getShelfTypeSlot() {
		return shelfTypeSlot;
	}

	public void setShelfTypeSlot(String shelfTypeSlot) {
		this.shelfTypeSlot = shelfTypeSlot;
	}



	@Transient
	public int getCabinetIndex() {

		int cabinetIndex = 1;

		return cabinetIndex;
	}

	@Override
	public String toString() {
		return "NodeSlot [slotIndex=" + slotIndex + ", nodeId=" + nodeId + ", nodeType=" + nodeType + ", shelf=" + shelf
				+ ", shelfTypeSlot=" + shelfTypeSlot + "]";
	}
	
	@SuppressWarnings("unchecked")
	@Transient
	public Collection<NodeBoard> getNodeBoards() {
		return nodeBoards;
	}
	
	public void setNodeBoards(Collection<NodeBoard> nodeBoards) {
		this.nodeBoards = nodeBoards;
	}
	
}
