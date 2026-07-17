package com.nettom.ace.ucmdb.domain.model.dimension;


import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.dto.TrafficCommunicationTable;



/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author gmarta
 * It is the network data needed for dimensioning
 * A small network contains only the nodes and link with their types and the traffic communication table
 *  which holds all the routing information
 */
public class DimensionNetwork implements Serializable{
	
	/**
     * 
     */
    private static final long serialVersionUID = 1L;
	protected Map<String, DimNode> nodesMap;//all network nodes
	protected Map<String, DimTrafficNode> trafficNodeMap;// the nodes that can be routed
	protected Map<String, DimLink> linksMap;//all physical links: transmission link, internal link, E1 cable
	protected Map<String, DimLinkType> linkTypesMap;//link types to get the link capacity and mode
	protected TrafficCommunicationTable trafficCommunicationTable;// the table for all routing information
	private int muxMinorNb = 2;
	private boolean applyFirstMux = false;
	
	public DimensionNetwork() {
		
		nodesMap = new HashMap<String, DimNode>();
		linksMap = new HashMap<String, DimLink>();
		linkTypesMap = new HashMap<String, DimLinkType>();
		trafficNodeMap = new HashMap<String, DimTrafficNode>();
		trafficCommunicationTable = new TrafficCommunicationTable();
	}
	
	public DimensionNetwork(boolean applyFirstMux)
	{
		this();
		this.applyFirstMux = applyFirstMux;
	}
    public void addLinkType(DimLinkType dimLinkType)
    {
    	linkTypesMap.put(dimLinkType.getId(), dimLinkType);
    }
    public DimLinkType getLinkType(String id)
    {
    	return linkTypesMap.get(id);
    }
	public void addNode(DimNode dNode)
	{
		nodesMap.put(dNode.getId(), dNode);//add to all nodes map
		if(dNode instanceof DimTrafficNode)//if is traffic for routing
			trafficNodeMap.put(dNode.getId(), (DimTrafficNode)dNode);
	}
	
	public void addLink(DimLink dLink)
	{
		linksMap.put(dLink.getId(), dLink);
	}
	
	public Map<String, DimNode> getNodesMap() {
    	return nodesMap;
    }
	public void setNodesMap(Map<String, DimNode> nodesMap) {
    	this.nodesMap = nodesMap;
    }
	public Map<String, DimLink> getLinksMap() {
    	return linksMap;
    }
	public void setLinksMap(Map<String, DimLink> linksMap) {
    	this.linksMap = linksMap;
    }
	

	public int getMuxMinorNb() {
		return muxMinorNb;
	}

	public void setMuxMinorNb(int muxMinorNb) {
		this.muxMinorNb = muxMinorNb;
	}

	public boolean isApplyFirstMux() {
		return applyFirstMux;
	}

	public void setApplyFirstMux(boolean applyFirstMux) {
		this.applyFirstMux = applyFirstMux;
	}

	public TrafficCommunicationTable getTrafficCommunicationTable() {
    	return trafficCommunicationTable;
    }

	public void setTrafficCommunicationTable(TrafficCommunicationTable trafficCommunicationTable) {
    	this.trafficCommunicationTable = trafficCommunicationTable;
    }
	public Map<String, DimTrafficNode> getTrafficNodeMap() {
		return trafficNodeMap;
	}
	public void setTrafficNodeMap(Map<String, DimTrafficNode> trafficNodeMap) {
		this.trafficNodeMap = trafficNodeMap;
	}
	public Map<String, DimLinkType> getLinkTypesMap() {
    	return linkTypesMap;
    }

}
