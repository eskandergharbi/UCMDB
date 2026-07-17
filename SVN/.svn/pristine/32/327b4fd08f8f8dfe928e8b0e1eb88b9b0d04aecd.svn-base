package com.nettom.ace.ucmdb.domain.model.dimension;

import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionTechnology;

/**
 * @author gmarta
 *	The interface for the transmission link type class
 *	Used in dimensioning instead of transmission link type model 
 *	Specifies only the attributes needed in dimension.
 */
public interface DimLinkType {
	
	public String getId(); //used to sync data
	
	public abstract Long getMaxE1Capacity(); // used to set E1 number-tributary for trafficunit
	
	public abstract Float getCapacity(); // used to specify the free on link
	
	public abstract TransmissionMode getTransmissionMode(); //find the transport mode
	
	public TransmissionTechnology getTransmissionTechnology();//find the transport mode
	
	public abstract Boolean getEthToMLppp(); // convert ethernet to mlppp ability over pdh link
}
