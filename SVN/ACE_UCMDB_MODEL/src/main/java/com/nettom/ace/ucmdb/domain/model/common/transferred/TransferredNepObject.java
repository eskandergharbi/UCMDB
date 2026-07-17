package com.nettom.ace.ucmdb.domain.model.common.transferred;

import java.io.Serializable;

public class TransferredNepObject implements Serializable {

	private static final long serialVersionUID = -9217515266051584934L;
	
	protected String id;
	
	public TransferredNepObject() {
		super();
	}
	
	public TransferredNepObject(String id) {
		super();
		this.id = id;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}
	
}
