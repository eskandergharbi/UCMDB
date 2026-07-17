package com.nettom.ace.ucmdb.domain.model.network;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficNode;

public abstract class TrafficDestination<T extends Followed> extends Node<T> {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	protected String parentNodeID = null;
	protected TrafficNode parentNode = null;
	
	// Constructors
	/** default constructor */
	public TrafficDestination() {
	}
	
	/** minimal constructor */
	public TrafficDestination(String id) {
		this.id = id;
	}
}
