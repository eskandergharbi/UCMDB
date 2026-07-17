package com.nettom.ace.ucmdb.domain.dto;



public class BoardTypeEquipmentProtectionDTO {
	private String id;

	String catalogId;
	//BoardType boardType;
	private String boardTypeId;
	private String equipmentModel;
	
	public BoardTypeEquipmentProtectionDTO(String id, String catalogId, String boardTypeId, String equipmentModel) {
		super();
		this.id = id;
		this.catalogId = catalogId;
		this.boardTypeId = boardTypeId;
		this.equipmentModel = equipmentModel;
	}

	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	public String getBoardTypeId() {
		return boardTypeId;
	}
	
	public void setBoardTypeId(String boardTypeId) {
		this.boardTypeId = boardTypeId;
	}
	
	
	 public String getEquipmentModel() {
		return equipmentModel;
	}
	
	public void setEquipmentModel(String equipmentModel) {
		this.equipmentModel = equipmentModel;
	}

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

