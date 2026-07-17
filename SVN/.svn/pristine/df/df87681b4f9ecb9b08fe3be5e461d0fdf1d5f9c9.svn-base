package com.nettom.ace.ucmdb.domain.model.network.gsm;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.dimension.DimTrafficNode;
import com.nettom.ace.ucmdb.domain.model.network.TrafficSourceNode;

public abstract class BtsOrNodeBPiece<T extends Followed> extends TrafficSourceNode<T> implements DimTrafficNode {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
	protected String bscOrRncPiece;
	protected String parentBeforeLoop;
	protected boolean hasLoop = false;
	
	// Constructors
	/** Default Constructor */
	public BtsOrNodeBPiece() {
		super();
	}
	
	/** Minimal Constructor */
	public BtsOrNodeBPiece(String id) {
		super(id);
	}
	
	public String getParentSite(boolean breakLoop) {
		if((this.hasLoop == true) && (breakLoop == false))
		{
			if(this.getParentBeforeLoop() != null)
				return this.getParentBeforeLoop();
		}
		
		return bscOrRncPiece;
	}
	
	public String getParentNode(boolean breakLoop) {
		if((this.hasLoop == true) && (breakLoop == false))
		{
			if(this.getParentBeforeLoop() != null)
				return this.getParentBeforeLoop();
		}
		
		return bscOrRncPiece;
	}
	
	public String getParentBeforeLoop() {
		return parentBeforeLoop;
	}
	
	public void setParentBeforeLoop(String parentBeforeLoop) {
		this.parentBeforeLoop = parentBeforeLoop;
	}
	
	public boolean isHasLoop() {
		return hasLoop;
	}
	
	public void setHasLoop(boolean hasLoop) {
		this.hasLoop = hasLoop;
	}
	
	public boolean isLocked() {
		return false;
	}
}