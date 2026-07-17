package com.nettom.ace.ucmdb.domain.model.dimension;

import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MultiplexingMode;

/**
 * @author gmarta
 * The interface for each node applies multiplexing on traffic going through.
 * The multiplexing node: Atm Switch, Ethernet switch, Adm, Idu and Router
 * 
 */
public interface DimMultiplexingNode extends DimNode {
	
	public abstract Long getAf11MuxRatio();//priority mux ratio filled in case mux-er-cos mode
	
	public abstract Long getAf12MuxRatio();//interactive mux ratio filled in case mux-er-cos mode
	
	public abstract Long getBeMuxRatio();//best effort mux ratio filled in case mux-er-cos mode
	
	public abstract Boolean getApplyMux();//apply mux yes or no filled in case mux-er-cos mode
	
	public abstract MultiplexingMode getMultiplexingMode(); //the mux mode: rule based or per COS
	
	public abstract Float getMuxParam1(); //param1 filled in case mux rule based mode 0.2^param1 + 0.8^param2
	
	public abstract Float getMuxParam2();//param2 filled in case mux rule based mode 0.2^param1 +0.8^param2
}
