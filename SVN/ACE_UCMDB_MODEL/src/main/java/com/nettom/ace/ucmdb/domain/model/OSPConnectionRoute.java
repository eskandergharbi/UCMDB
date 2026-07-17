package com.nettom.ace.ucmdb.domain.model;

import java.io.Serializable;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Map;

public class OSPConnectionRoute implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String routeName;

	private LinkedList<OspConnectionLink> links;
	private Map<String, OspConnectionNode> nodes;

	private LinkedHashSet<String> strands;

	private OspConnectionNode firstNode;
	private OspConnectionNode lastNode;

	private String lastStrandId;

	public LinkedList<OspConnectionLink> getLinks() {
		return links;
	}

	public void setLinks(LinkedList<OspConnectionLink> links) {
		this.links = links;
	}

	public Map<String, OspConnectionNode> getNodes() {
		return nodes;
	}

	public void setNodes(Map<String, OspConnectionNode> nodes) {
		this.nodes = nodes;
	}

	public OspConnectionNode getFirstNode() {
		return firstNode;
	}

	public void setFirstNode(OspConnectionNode firstNode) {
		this.firstNode = firstNode;
	}

	public OspConnectionNode getLastNode() {
		return lastNode;
	}

	public void setLastNode(OspConnectionNode lastNode) {
		this.lastNode = lastNode;
	}

	public LinkedHashSet<String> getStrands() {
		return strands;
	}

	public void setStrands(LinkedHashSet<String> strands) {
		this.strands = strands;
	}

	public String getRouteName() {
		return routeName;
	}

	public void setRouteName(String routeName) {
		this.routeName = routeName;
	}

	public String getLastStrandId() {
		if (strands != null && strands.size() > 0) {
			setLastStrandId((String) strands.toArray()[strands.size() - 1]);
		}
		return lastStrandId;
	}

	public void setLastStrandId(String lastStrandId) {
		this.lastStrandId = lastStrandId;
	}
}
