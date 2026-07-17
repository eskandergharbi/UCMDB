package com.nettom.ace.ucmdb.domain.model.network.service;

import com.nettom.ace.ucmdb.domain.model.InstanceType;

public abstract class Service extends InstanceType {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Constructors
	
	/** Default Constructor */
	public Service() {
		super();
	}
	
	/** Minimal Constructor */
	public Service(String id) {
		super(id);
	}
	
}
