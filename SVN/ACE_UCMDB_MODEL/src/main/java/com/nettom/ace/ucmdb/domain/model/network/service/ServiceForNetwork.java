package com.nettom.ace.ucmdb.domain.model.network.service;

import com.nettom.ace.ucmdb.domain.model.network.Instance;
import com.nettom.ace.ucmdb.domain.model.network.NpsNetwork;

public class ServiceForNetwork extends Instance {
	
	private static final long serialVersionUID = 1L;
	
	// Fields
	protected Service service;
	protected NpsNetwork network;
	
	// Constructors
	/** Default Constructor */
	public ServiceForNetwork() {
	}
	
	/** Minimal Constructor */
	public ServiceForNetwork(String id) {
		super(id);
	}
}
