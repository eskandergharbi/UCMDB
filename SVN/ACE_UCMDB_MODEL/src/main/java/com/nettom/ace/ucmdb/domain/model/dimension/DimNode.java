package com.nettom.ace.ucmdb.domain.model.dimension;

import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficNode;

/**
 * @author gmarta
 * Defines all the nodes in routing
 * Interface for the nodes classes
 * having id, name and nodeType
 */
public interface DimNode {
	
	public abstract String getId();// the node id
	
	public abstract String getName();// node name for traffic unit name
	
	public abstract TrafficNode getTrafficNode();// the traffic type
}