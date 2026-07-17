package com.nettom.ace.ucmdb.domain.model.catalog.template;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;

@Entity
@Table(name = "UCMDB_INTERFACETEMP_VW")
public class InvInterfaceTemplate extends Followed {

	private static final long serialVersionUID = 1L;

	private String boardTemp;
	private int indexOnBoard;
	private NodeInterfaceType nodeInterfaceType;
	private String description;

	public InvInterfaceTemplate() {
		super();
	}

	public InvInterfaceTemplate(String id) {
		super();
		this.id = id;
	}

	@Id
	@Column(name = "interfaceTempId", nullable = false)
	public String getId() {
		return id;
	}

	@Column(name = "boardtempId")
	@XmlIDREF
	public String getBoardTemp() {
		return boardTemp;
	}

	public void setBoardTemp(String boardTemp) {
		this.boardTemp = boardTemp;
	}

	@Column(name = "indexOnBoard")
	public int getIndexOnBoard() {
		return indexOnBoard;
	}

	public void setIndexOnBoard(int indexOnBoard) {
		this.indexOnBoard = indexOnBoard;
	}

	@Column(name = "nodeinterfacetype")
	@Enumerated(value = EnumType.STRING)
	public NodeInterfaceType getNodeInterfaceType() {
		return nodeInterfaceType;
	}

	public void setNodeInterfaceType(NodeInterfaceType nodeInterfaceType) {
		this.nodeInterfaceType = nodeInterfaceType;
	}

	@Column(name = "description")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

}