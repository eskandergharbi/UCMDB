package com.nettom.ace.ucmdb.domain.model.network;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.RoutingTableRecord;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;

public class RouteHop implements Serializable {

	private static final long serialVersionUID = 2L;

	private Node fromNode;
	private Node toNode;
	private List<TransmissionLink> transmissionLinks = new ArrayList<TransmissionLink>();
	private RoutingTableRecord routingTableRecord;

	private String tributariesDetails;

	public RouteHop() {
		super();
	}

	/**
	 * @param fromNode
	 * @param toNode
	 * @param transmissionLinks
	 * @param routingProtocol
	 */
	public RouteHop(Node fromNode, Node toNode, List<TransmissionLink> transmissionLinks,
			RoutingTableRecord routingTableRecord) {
		super();
		this.fromNode = fromNode;
		this.toNode = toNode;
		this.transmissionLinks = transmissionLinks;
		this.routingTableRecord = routingTableRecord;
	}

	public RouteHop(Node fromNode, Node toNode, TransmissionLink transmissionLink) {
		this(fromNode, toNode, Arrays.asList(transmissionLink), null);
	}

	/**
	 * @return the fromNode
	 */
	public Node getFromNode() {
		return fromNode;
	}

	/**
	 * @param fromNode the fromNode to set
	 */
	public void setFromNode(Node fromNode) {
		this.fromNode = fromNode;
	}

	/**
	 * @return the toNode
	 */
	public Node getToNode() {
		return toNode;
	}

	/**
	 * @param toNode the toNode to set
	 */
	public void setToNode(Node toNode) {
		this.toNode = toNode;
	}

	/**
	 * @return the transmissionLinks
	 */
	public List<TransmissionLink> getTransmissionLinks() {
		return transmissionLinks;
	}

	/**
	 * @param transmissionLinks the transmissionLinks to set
	 */
	public void setTransmissionLinks(List<TransmissionLink> transmissionLinks) {
		this.transmissionLinks = transmissionLinks;
	}

	/**
	 * @return the routingProtocol
	 */
	public RoutingTableRecord getRoutingTableRecord() {
		return routingTableRecord;
	}

	/**
	 * @param routingProtocol the routingProtocol to set
	 */
	public void setRoutingTableRecord(RoutingTableRecord routingTableRecord) {
		this.routingTableRecord = routingTableRecord;
	}

	public TransmissionLink getFirstTransmissionLink() {
		if (transmissionLinks != null && transmissionLinks.size() > 0)
			return transmissionLinks.get(0);
		return null;
	}

	public RouteHop copy() {
		RouteHop hop = new RouteHop(fromNode, toNode, transmissionLinks, routingTableRecord);
		hop.setTributariesDetails(tributariesDetails);
		return hop;
	}

	public String getTributariesDetails() {
		return tributariesDetails;
	}

	public void setTributariesDetails(String tributariesDetails) {
		this.tributariesDetails = tributariesDetails;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((fromNode == null) ? 0 : fromNode.hashCode());
		result = prime * result + ((toNode == null) ? 0 : toNode.hashCode());
		result = prime * result + ((transmissionLinks == null) ? 0 : transmissionLinks.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		RouteHop other = (RouteHop) obj;
		if (fromNode == null) {
			if (other.fromNode != null)
				return false;
		} else if (!fromNode.equals(other.fromNode))
			return false;
		if (toNode == null) {
			if (other.toNode != null)
				return false;
		} else if (!toNode.equals(other.toNode))
			return false;
		if (transmissionLinks == null) {
			if (other.transmissionLinks != null)
				return false;
		} else if (!transmissionLinks.equals(other.transmissionLinks))
			return false;
		return true;
	}

	public void reverse() {
		Node temp = fromNode;
		fromNode = toNode;
		toNode = temp;
	}
}