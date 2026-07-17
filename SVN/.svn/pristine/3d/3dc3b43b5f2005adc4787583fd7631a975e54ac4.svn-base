package com.nettom.ace.ucmdb.domain.model.common.serviceaccount;

import java.io.Serializable;

public class TransferredServiceTypeBoardType implements Serializable{

	private static final long serialVersionUID = -1099220833335171815L;
	private String boardTypeId;
	private String name;

	
	public TransferredServiceTypeBoardType() {
		super();
	}


	public TransferredServiceTypeBoardType(String boardTypeId,String name) {
		this.boardTypeId = boardTypeId;
		this.name = name;
	}
	

	public String getBoardTypeId() {
		return boardTypeId;
	}

	public void setBoardTypeId(String boardTypeId) {
		this.boardTypeId = boardTypeId;
	}


	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	public TransferredServiceTypeBoardType clone(){
		return new TransferredServiceTypeBoardType(boardTypeId, name);
	}
}