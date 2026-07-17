package com.nettom.ace.ucmdb.domain.model.network;

import com.nettom.ace.ucmdb.domain.model.Followed;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
public abstract class BscOrRnc<T extends Followed> extends Node<T> {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
	protected String sgsn;
	protected String msc;
	protected Float avgNbErlangPerSub;
	
	
 	
	// Constructors
	/** Default Constructor */
	public BscOrRnc() {
		super();
	}
	
	/** Minimal Constructor */
	public BscOrRnc(String id) {
		super(id);
	}
 
	
}
