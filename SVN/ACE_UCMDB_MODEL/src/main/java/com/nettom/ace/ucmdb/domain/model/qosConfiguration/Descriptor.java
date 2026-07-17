package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Descriptor implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -8392607008165733005L;
	protected List<OS> compatibleOS = new ArrayList<>();
	
	public List<OS> getCompatibleOS() {
		return compatibleOS;
	}

	public void setCompatibleOS(List<OS> compatibleOS) {
		this.compatibleOS = compatibleOS;
	}

}
