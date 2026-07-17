package com.nettom.ace.ucmdb.domain.model.network;

public class CreateIduNodeParameters extends CreateNodeParameters{

	/**
	 * 
	 */
	private static final long serialVersionUID = -4652933658981491763L;
	
private Boolean xpicCapability = false;
	
	public CreateIduNodeParameters(Boolean hasRoutingTable, Boolean hasStaticProtocol, Boolean hasOspfProtocol, Boolean hasIsisProtocol, Boolean xpicCapability) {
		super(hasRoutingTable, hasStaticProtocol, hasOspfProtocol, hasIsisProtocol);
		this.setXpicCapability(xpicCapability);
    }

	public CreateIduNodeParameters(){
		super();		
	}
	public Boolean getXpicCapability() {
	    return xpicCapability;
    }

	public void setXpicCapability(Boolean xpicCapability) {
	    this.xpicCapability = xpicCapability;
    }

}
