package com.nettom.ace.ucmdb.domain.model.network.threeg;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.network.Node;

public abstract class CrossConnectionPiece<T extends Followed> extends Node<T>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** Default Constructor */
	public CrossConnectionPiece() {
		super();
	}
	
	/** Minimal Constructor */
	public CrossConnectionPiece(String id) {
		super(id);
	}
	
}
