package com.nettom.ace.ucmdb.domain.model.dto;



import java.io.Serializable;
import java.util.Map;
import java.util.Set;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * This class to organize the rows for the node
 * Each node has the NodeTrafficCommunication instance
 * @author gmarta
 */
public class NodeTrafficCommunicationTable implements Serializable{
	
	/**
     * 
     */
    private static final long serialVersionUID = 1L;
	private String nodeId;
	private Map<String, Set<Long>> trafficCommunicationMap;//map to organize traffic row by traffic node parent(bts, nodeb...)
	
	public NodeTrafficCommunicationTable(String nodeId, Map<String, Set<Long>> trafficCommunicationMap) {
	    super();
	    this.nodeId = nodeId;
	    this.trafficCommunicationMap = trafficCommunicationMap;
    }

	public String getNodeId() {
    	return nodeId;
    }

	public void setNodeId(String nodeId) {
    	this.nodeId = nodeId;
    }

    public float getIncomingTraffic()
    {
    	return 0;
    }
    public float getOutgoingTraffic()
    {
    	return 0;
    }

	public Map<String, Set<Long>> getTrafficCommunicationMap() {
    	return trafficCommunicationMap;
    }

	public void setTrafficCommunicationMap(Map<String, Set<Long>> trafficCommunicationMap) {
    	this.trafficCommunicationMap = trafficCommunicationMap;
    }
}
