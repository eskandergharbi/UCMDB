package com.nettom.ace.ucmdb.domain.model.network;

import java.io.Serializable;
import java.util.LinkedList;

import com.nettom.ace.ucmdb.domain.model.dimension.DimNode;
import com.nettom.ace.ucmdb.domain.model.dimension.DimRouteLink;

public class Level1linkRoute implements Serializable {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private LinkedList<DimNode> nodes;//nodes from source to dest, order is necessary
	private LinkedList<DimRouteLink> links;//level1link from the first hop going from the source to the level1link going to the destination
	
	// Constructors
	
	// default constructor
	public Level1linkRoute() {
		super();
		nodes = new LinkedList<DimNode>();
		links = new LinkedList<DimRouteLink>();
	}
	
	public Level1linkRoute(LinkedList<DimNode> nodes, LinkedList<DimRouteLink> links) {
		super();
		this.nodes = nodes;
		this.links = links;
	}
	
	// Getters & Setters
	/** @return the nodes */
	public LinkedList<DimNode> getNodes() {
		return nodes;
	}
	
	/**
	 * @param nodes
	 *            the nodes to set
	 */
	public void setNodes(LinkedList<DimNode> nodes) {
		this.nodes = nodes;
	}
	
	/** @return the links */
	public LinkedList<DimRouteLink> getLinks() {
		return links;
	}
	
	/**
	 * @param links
	 *            the links to set
	 */
	public void setLinks(LinkedList<DimRouteLink> links) {
		this.links = links;
	}
}
