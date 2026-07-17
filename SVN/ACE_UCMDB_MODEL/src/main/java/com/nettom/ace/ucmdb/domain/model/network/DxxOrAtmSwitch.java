package com.nettom.ace.ucmdb.domain.model.network;

import com.nettom.ace.ucmdb.domain.model.Followed;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
public abstract class DxxOrAtmSwitch<T extends Followed> extends Node<T> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Constructors

	/** Default Constructor */
	public DxxOrAtmSwitch() {
		super();
	}

	/** Minimal Constructor */
	public DxxOrAtmSwitch(String id) {
		super(id);
	}
}
