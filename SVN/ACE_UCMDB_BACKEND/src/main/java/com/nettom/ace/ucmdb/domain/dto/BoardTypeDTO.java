package com.nettom.ace.ucmdb.domain.dto;

public class BoardTypeDTO {
	

    private String boardTypeId;
    
    private String boardTypeCode;
    
    private String description;

    
    
	public BoardTypeDTO(String boardTypeId, String boardTypeCode, String description) {
		super();
		this.boardTypeId = boardTypeId;
		this.boardTypeCode = boardTypeCode;
		this.description = description;
	}

	public String getBoardTypeId() {
		return boardTypeId;
	}

	public void setBoardTypeId(String boardTypeId) {
		this.boardTypeId = boardTypeId;
	}

	public String getBoardTypeCode() {
		return boardTypeCode;
	}

	public void setBoardTypeCode(String boardTypeCode) {
		this.boardTypeCode = boardTypeCode;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
    
    

}
