package com.nettom.ace.ucmdb.domain.model.network;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.NetStatus;

public class CreateNodeParameters implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	protected Boolean hasRoutingTable;
	protected Boolean hasStaticProtocol;
	protected Boolean hasOspfProtocol;
	protected Boolean hasIsisProtocol;
	protected Boolean hasTunnelAbility;
	protected NetStatus netStatus; 
	protected MplsAttributes mplsAttributes;
	private CapacityPlanningInfo capacityPlanningInfo;
	
	public CreateNodeParameters() {
		super();
	}
	
	public CreateNodeParameters(Boolean hasRoutingTable, Boolean hasStaticProtocol, Boolean hasOspfProtocol, Boolean hasIsisProtocol) {
		super();
		this.hasRoutingTable = hasRoutingTable;
		this.hasStaticProtocol = hasStaticProtocol;
		this.hasOspfProtocol = hasOspfProtocol;
		this.hasIsisProtocol = hasIsisProtocol;
	}
	
	public Boolean getHasRoutingTable() {
		return hasRoutingTable;
	}
	
	public void setHasRoutingTable(Boolean hasRoutingTable) {
		this.hasRoutingTable = hasRoutingTable;
	}
	
	public Boolean getHasStaticProtocol() {
		return hasStaticProtocol;
	}
	
	public void setHasStaticProtocol(Boolean hasStaticProtocol) {
		this.hasStaticProtocol = hasStaticProtocol;
	}
	
	public Boolean getHasOspfProtocol() {
		return hasOspfProtocol;
	}
	
	public void setHasOspfProtocol(Boolean hasOspfProtocol) {
		this.hasOspfProtocol = hasOspfProtocol;
	}
	
	public Boolean getHasIsisProtocol() {
		return hasIsisProtocol;
	}
	
	public void setHasIsisProtocol(Boolean hasIsisProtocol) {
		this.hasIsisProtocol = hasIsisProtocol;
	}
	
	public Boolean getHasTunnelAbility() {
		return hasTunnelAbility;
	}
	
	public void setHasTunnelAbility(Boolean hasTunnelAbility) {
		this.hasTunnelAbility = hasTunnelAbility;
	}
	
	public MplsAttributes getMplsAttributes() {
		return mplsAttributes;
	}
	
	public void setMplsAttributes(MplsAttributes mplsAttributes) {
		this.mplsAttributes = mplsAttributes;
	}

	public CapacityPlanningInfo getCapacityPlanningInfo() {
	    return capacityPlanningInfo;
    }
	
	public void setCapacityPlanningInfo(CapacityPlanningInfo capacityPlanningInfo) {
	    this.capacityPlanningInfo = capacityPlanningInfo;
    }
	
	public NetStatus getNetStatus() {
		return netStatus;
	}
	
	public void setNetStatus(NetStatus netStatus) {
		this.netStatus = netStatus;
	}


}
