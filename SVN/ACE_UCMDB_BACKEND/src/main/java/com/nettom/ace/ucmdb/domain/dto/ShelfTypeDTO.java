package com.nettom.ace.ucmdb.domain.dto;

public class ShelfTypeDTO {
	
	private String shelfTypeId;
	
	private String shelfTypeCode;

	
	public ShelfTypeDTO(String shelfTypeId, String shelfTypeCode) {
		super();
		this.shelfTypeId = shelfTypeId;
		this.shelfTypeCode = shelfTypeCode;
	}

	public String getShelfTypeId() {
		return shelfTypeId;
	}

	public void setShelfTypeId(String shelfTypeId) {
		this.shelfTypeId = shelfTypeId;
	}

	public String getShelfTypeCode() {
		return shelfTypeCode;
	}

	public void setShelfTypeCode(String shelfTypeCode) {
		this.shelfTypeCode = shelfTypeCode;
	}

}
