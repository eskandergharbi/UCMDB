package com.nettom.ace.ucmdb.domain.model.transientinfo;

import java.util.HashMap;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.network.fiveg.GNodeB;
import com.nettom.ace.ucmdb.domain.model.network.fourg.MME;
import com.nettom.ace.ucmdb.domain.model.network.fourg.SGW;

public class TransientGNodeB extends TransientBean {

	/**
	 * 
	 */
	private static final long serialVersionUID = -9018112047951267777L;
	
	private HashMap<String,MME> mmeList = new HashMap<String, MME>();
	private HashMap<String,SGW> sgwList = new HashMap<String, SGW>();
	private HashMap<String,String> neConnections = new HashMap<String, String>();
	
	
	private HashMap<String, Set<Float>> fddBandList = new HashMap<String, Set<Float>>();
	private HashMap<String, Set<Float>> tddBandList = new HashMap<String, Set<Float>>();

	private transient HashMap<String, GNodeB> connectedGnodeB = new HashMap<String, GNodeB>();
	
	
	
	public HashMap<String,MME> getMmeList() {
	    return mmeList;
    }

	public void setMmeList(HashMap<String,MME> mmeList) {
	    this.mmeList = mmeList;
    }
	
	public HashMap<String,SGW> getSgwList() {
	    return sgwList;
    }

	
	public void setSgwList(HashMap<String,SGW> sgwList) {
	    this.sgwList = sgwList;
    }
	
	public HashMap<String,String> getNeConnections() {
	    return neConnections;
    }

	public void setNeConnections(HashMap<String,String> neConnections) {
	    this.neConnections = neConnections;
    }
	
	
	public HashMap<String, Set<Float>> getFddBandList() {
		return fddBandList;
	}
	
	public void setFddBandList(HashMap<String, Set<Float>> fddBandList) {
		this.fddBandList = fddBandList;
	}
	
	
	public HashMap<String, Set<Float>> getTddBandList(boolean tddSupported) {
		if(tddSupported)
			return tddBandList;
		else
			return new HashMap<String, Set<Float>>();
	}
	
	public void setTddBandList(HashMap<String, Set<Float>> tddBandList) {
		this.tddBandList = tddBandList;
	}
	
	

	public HashMap<String, GNodeB> getConnectedGnodeB() {
	    return connectedGnodeB;
    }

	public void setConnectedGnodeB(HashMap<String, GNodeB> connectedGnodeB) {
		if(connectedGnodeB == null)
			connectedGnodeB = new HashMap<String, GNodeB>();
		this.connectedGnodeB = connectedGnodeB;
	}
	
}
