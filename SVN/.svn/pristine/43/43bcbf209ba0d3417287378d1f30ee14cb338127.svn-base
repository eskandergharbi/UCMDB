package com.nettom.ace.ucmdb.domain.model.dto;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.UserTypes.TransportMode;
import com.nettom.ace.ucmdb.domain.model.dimension.DimNode;
import com.nettom.ace.ucmdb.domain.model.dimension.DimTraffic;

public class TrafficCommunicationTableRow {
	private static final long serialVersionUID = 1L;
	private DimNode dimNode;// the node which route hop is going from
	private DimTraffic traffic;// the traffic type and traffic value, this data is saved to database for reloading
	private DimNode previousTrafficNode;// the last active node
	private String destinationNode;// the route destination
	private DimNode previousNode;// the node from for hop
	private DimNode nextNode;// the node to for hop
	private boolean isCsg; // check if the hop is the first entry for the mpls route
	private boolean isMasg;// check if the hop is the last entry for the mpls route
	private boolean intoLsp;// check if the hop is within the MPLS route
	/*
	 * private float incomingTraffic; private float outgoingTraffic;
	 */// this parameters to be filled later on
	private DimNode nextTrafficNode; // the next active node for hop
	private TransportMode transportMode; // the transport mode: ATM, TDM, MLPPP, Ethernet, SDH_ETH
	private Set<String> pieces = new HashSet<>();// the in piece for level1link created for hop
	private Set<String> routeLinks = new HashSet<>();// the level1link for hop
	private String dropInsertInto = null;// dropped BTS piece in case where the traffic node drops his traffic into another piece
	private long id;// generated id
	private String linkKey; // represents the link id = internal link cable id for E1 cable case and the transmission link id for external and non-E1 internal link.
	private boolean deleted = false;// if this row is update by delete row: to differentiate in traffic unit creation or deletion
	private boolean intoPw = false;// if this row is a hop from the PW route
	private LinkedList<String> trafficUnits = new LinkedList<>();// filled after process after dimension to find the traffic unit used only for the traffic node
	
	public TrafficCommunicationTableRow(long id, DimNode dimNode, DimTraffic traffic) {
		this.id = id;
		this.traffic = traffic;
		this.dimNode = dimNode;
	}
	
	public String getRouteKey() {
		String key = "";
		if(previousTrafficNode != null)
			key = previousTrafficNode.getId();
		key += "-" + linkKey;
		if(nextTrafficNode != null)
			key += "-" + nextTrafficNode.getId();
		return key;
	}
	
	public String getInverseRouteKey() {
		String key = "";
		if(nextTrafficNode != null)
			key = nextTrafficNode.getId();
		key += "-" + linkKey;
		if(previousTrafficNode != null)
			key += "-" + previousTrafficNode.getId();
		return key;
	}
	
	public long getId() {
		return id;
	}
	
	public DimTraffic getDimTraffic() {
		return traffic;
	}
	
	public void setDimTraffic(DimTraffic traffic) {
		this.traffic = traffic;
	}
	
	public String getDestinationNode() {
		return destinationNode;
	}
	
	public void setDestinationNode(String destinationNode) {
		this.destinationNode = destinationNode;
	}
	
	public boolean isCsg() {
		return isCsg;
	}
	
	public void setCsg(boolean isCsg) {
		this.isCsg = isCsg;
	}
	
	public boolean isMasg() {
		return isMasg;
	}
	
	public void setMasg(boolean isMasg) {
		this.isMasg = isMasg;
	}
	
	public boolean isIntoLsp() {
		return intoLsp;
	}
	
	public void setIntoLsp(boolean intoLsp) {
		this.intoLsp = intoLsp;
	}
	
	public DimNode getDimNode() {
		return dimNode;
	}
	
	public void setDimNode(DimNode dimNode) {
		this.dimNode = dimNode;
	}
	
	public String getNextLink() {
		if(traffic != null)
			return traffic.getTrLinkId();
		return null;
	}
	
	public Set<String> getPieces() {
		return pieces;
	}
	
	public Set<String> getRouteLinks() {
		return routeLinks;
	}
	
	public TransportMode getTransportMode() {
		return transportMode;
	}
	
	public void setTransportMode(TransportMode transportMode) {
		this.transportMode = transportMode;
	}
	
	public String getDropInsertInto() {
		return dropInsertInto;
	}
	
	public void setDropInsertInto(String dropInsertInto) {
		this.dropInsertInto = dropInsertInto;
	}
	
	public void setLinkKey(String linkKey) {
		this.linkKey = linkKey;
	}
	
	public String getLinkKey() {
		return linkKey;
	}
	
	public DimNode getPreviousTrafficNode() {
		return previousTrafficNode;
	}
	
	public void setPreviousTrafficNode(DimNode previousTrafficNode) {
		this.previousTrafficNode = previousTrafficNode;
	}
	
	public DimNode getPreviousNode() {
		return previousNode;
	}
	
	public void setPreviousNode(DimNode previousNode) {
		this.previousNode = previousNode;
	}
	
	public DimNode getNextNode() {
		return nextNode;
	}
	
	public void setNextNode(DimNode nextNode) {
		this.nextNode = nextNode;
	}
	
	public DimNode getNextTrafficNode() {
		return nextTrafficNode;
	}
	
	public void setNextTrafficNode(DimNode nextTrafficNode) {
		this.nextTrafficNode = nextTrafficNode;
	}
	
	public boolean isDeleted() {
		return deleted;
	}
	
	public void setDeleted(boolean deleted) {
		this.deleted = deleted;
	}
	
	public int hashCode() {
		return Long.hashCode(id);
	}
	
	public boolean isIntoPw() {
		return intoPw;
	}
	
	public void setIntoPw(boolean intoPw) {
		this.intoPw = intoPw;
	}
	
	public LinkedList<String> getTrafficUnits() {
		return trafficUnits;
	}
	
	public void setTrafficUnits(LinkedList<String> trafficUnits) {
		this.trafficUnits = new LinkedList<>();
		this.trafficUnits.addAll(trafficUnits);
	}
}
