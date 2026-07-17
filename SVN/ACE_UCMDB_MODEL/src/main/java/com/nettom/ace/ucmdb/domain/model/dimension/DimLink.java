package com.nettom.ace.ucmdb.domain.model.dimension;

/**
 * @author gmarta
 *	The interface for the transmission link class
 *	Used in dimensioning instead of transmission link model 
 *	Specifies only the attributes needed in dimension.
 */
public interface DimLink {
	
	public abstract String getId();//id to save and sync data
	
	public abstract String getType(); // the link type, used to get the link technology, transport mode and capacity
	
	public abstract String getObjectId(); //used in creation traffic unit logging, to know the current link traffic dimension
	
	public Boolean getEthToMLppp(); // convert ethernet traffic to mlppp ability over pdh link 
	
	public abstract Long getMaxE1Capacity(); // link E1 capacity
	
	public abstract Float getCapacity(); //link Mbps capacity
}
