package com.nettom.ace.ucmdb.domain.model.network;

import com.nettom.ace.ucmdb.domain.model.Followed;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
public abstract class CrossConnection<T extends Followed> extends Node<T> {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	/** Default Constructor */
	public CrossConnection() {
		super();
	}
	
	/** Minimal Constructor */
	public CrossConnection(String id) {
		super(id);
	}
}

