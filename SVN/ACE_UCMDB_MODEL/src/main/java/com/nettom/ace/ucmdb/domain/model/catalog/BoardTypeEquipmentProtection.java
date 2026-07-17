package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "BoardTypeEquipmentProtection")
public class BoardTypeEquipmentProtection extends NepObject {

	private static final long serialVersionUID = 1L;
	String catalogId;
	//BoardType boardType;
	private String boardTypeId;
	private String equipmentModel;
	
	@Id
	@Column(name = "id", nullable = false)
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "BoardTypeId", nullable=false)
//	@XmlIDREF
//	public BoardType getBoardType() {
//		return boardType;
//	}
//	
//	public void setBoardType(BoardType boardType) {
//		this.boardType = boardType;
//	}
	
	@Column(name = "BoardTypeId", nullable = false)
	public String getBoardTypeId() {
		return boardTypeId;
	}
	
	public void setBoardTypeId(String boardTypeId) {
		this.boardTypeId = boardTypeId;
	}
	
	
	@Column(name = "EquipmentModelId", nullable=false)
	
	public String getEquipmentModel() {
		return equipmentModel;
	}
	
	public void setEquipmentModel(String equipmentModel) {
		this.equipmentModel = equipmentModel;
	}

	@Column(name = "catalogId")
	public String getCatalogId() {
		return catalogId;
	}

	public void setCatalogId(String catalogId) {
		this.catalogId = catalogId;
	}

	@Override
	public String toString() {
	    return equipmentModel + "";
	}
}

