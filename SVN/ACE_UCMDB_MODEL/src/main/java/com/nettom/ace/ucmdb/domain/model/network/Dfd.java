package com.nettom.ace.ucmdb.domain.model.network;

import com.nettom.ace.ucmdb.domain.model.Followed;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
public abstract class Dfd<T extends Followed> extends Node<T> {
	
	/** serialVersionUID */
	
	private static final long serialVersionUID = 1L;
	
	/** 1==> Vertical, 2==> horizontal */
	protected Integer type;
	protected Integer nbOfPoints;
	
	/** Default Constructor */
	public Dfd() {
		super();
	}
	
	/** Minimal Constructor */
	public Dfd(String id) {
		super(id);
	}
}
