package com.nettom.ace.ucmdb.domain.model.logicalview;

import java.awt.Color;
import java.io.Serializable;

public class LVCluster implements Serializable {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	public String id;
	// public Color color;
	public double lg;
	public double lt;
	
	public LVCluster() {
		
	}
	
	public LVCluster(String id, Color color, double lg, double lt) {
		this.id = id;
		// this.color=color;
		this.lg = lg;
		this.lt = lt;
	}
	
	public int hashCode() {
		return id.hashCode();
	}
	
	public boolean equals(Object c) {
		if(!c.getClass().equals(this.getClass()))
			return false;
		
		LVCluster c1 = (LVCluster) c;
		return c1.hashCode() == this.hashCode();
	}
}
