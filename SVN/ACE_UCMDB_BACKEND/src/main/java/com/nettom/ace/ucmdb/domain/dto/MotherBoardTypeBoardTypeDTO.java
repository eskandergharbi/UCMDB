package com.nettom.ace.ucmdb.domain.dto;



public class MotherBoardTypeBoardTypeDTO {
	private String id;
	private String motherBoardTypeBoardTypeId;

	private String boardTypeId;

	private String boardTypeCode;
	private String description;
	private String nodeType;
	private String displayDescription;
	private String startingIndex;
	private String height;
	private String width;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getMotherBoardTypeBoardTypeId() {
		return motherBoardTypeBoardTypeId;
	}

	public void setMotherBoardTypeBoardTypeId(String motherBoardTypeBoardTypeId) {
		this.motherBoardTypeBoardTypeId = motherBoardTypeBoardTypeId;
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

	 public String getNodeType() {
		return nodeType;
	}

	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}

	 public String getDisplayDescription() {
		return displayDescription;
	}

	public void setDisplayDescription(String displayDescription) {
		this.displayDescription = displayDescription;
	}

	 public String getStartingIndex() {
		return startingIndex;
	}

	public void setStartingIndex(String startingIndex) {
		this.startingIndex = startingIndex;
	}

	 public String getHeight() {
		return height;
	}

	public void setHeight(String height) {
		this.height = height;
	}
	public String getWidth() {
		return width;
	}

	public void setWidth(String width) {
		this.width = width;
	}

	public MotherBoardTypeBoardTypeDTO(String id, String motherBoardTypeBoardTypeId, String boardTypeId,
			String boardTypeCode, String description, String nodeType, String displayDescription, String startingIndex,
			String height, String width) {
		super();
		this.id = id;
		this.motherBoardTypeBoardTypeId = motherBoardTypeBoardTypeId;
		this.boardTypeId = boardTypeId;
		this.boardTypeCode = boardTypeCode;
		this.description = description;
		this.nodeType = nodeType;
		this.displayDescription = displayDescription;
		this.startingIndex = startingIndex;
		this.height = height;
		this.width = width;
	}
	
}
