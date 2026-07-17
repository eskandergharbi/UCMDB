package com.nettom.ace.ucmdb.domain.model.network;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.dimension.DimTrafficNode;

public abstract class TrafficSource<T extends Followed> extends TrafficSourceNode<T> implements DimTrafficNode {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Attributes
	protected float capacity;// TS or Kbps
	
	protected String destination;
	
	// Constructors
	/** default constructor */
	public TrafficSource() {
	}
	
	/** minimal constructor */
	public TrafficSource(String id) {
		this.id = id;
	}

}
