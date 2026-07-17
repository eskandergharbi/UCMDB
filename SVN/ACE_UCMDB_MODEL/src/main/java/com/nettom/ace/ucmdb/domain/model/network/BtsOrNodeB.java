package com.nettom.ace.ucmdb.domain.model.network;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TransmissionArchitecture;

public abstract class BtsOrNodeB<T extends Followed> extends Node<T>  {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
	protected String bscOrRnc;
	protected Boolean hasDownStreamNode;
	protected TransmissionArchitecture transmissionArchitectureMode = TransmissionArchitecture.ALL_OVER_LEGACY;
	
	
	
	// Constructors
	/** Default Constructor */
	public BtsOrNodeB() {
		super();
	}
	
	/** Minimal Constructor */
	public BtsOrNodeB(String id) {
		super(id);
	}
	
	 
}
