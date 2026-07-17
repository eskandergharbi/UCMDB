package com.nettom.ace.ucmdb.domain.model.network;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.customer.data.element.ElementTributary;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;

public class Route implements Serializable {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 2L;
	
	// Attributes
	private Node source;
	private Node destination;
	private LinkedList<RouteHop> hops = new LinkedList<RouteHop>();
	
	private int e1Demands = 0;
	private float kbps = 0;
//	private TraceDebugResult traceDebugResult = new TraceDebugResult();
	
	private String cost;
	private String inPortKey;
	private String outPortKey;
	
	private List<ElementTributary> tributaries = new ArrayList<>();
	private String inTrib, outTrib;
	private String routeName;
	
	// Default Constructor
	public Route() {
	}
	
	// Getters & Setters
	/**
	 * @return the source
	 */
	public Node getSource() {
		return source;
	}
	
	/**
	 * @param source
	 *            the source to set
	 */
	public void setSource(Node source) {
		this.source = source;
	}
	
	/**
	 * @return the destination
	 */
	public Node getDestination() {
		return destination;
	}
	
	/**
	 * @param destination
	 *            the destination to set
	 */
	public void setDestination(Node destination) {
		this.destination = destination;
	}
	
	/**
	 * @return the hops
	 */
	public LinkedList<RouteHop> getHops() {
		return hops;
	}
	
	/**
	 * @param hops
	 *            the hops to set
	 */
	public void setHops(LinkedList<RouteHop> hops) {
		this.hops = hops;
	}
	
	/**
	 * MDhaybi Changes
	 * 
	 * @param value
	 */
	
	public int getE1Demands() {
		return e1Demands;
	}
	
	public void setE1Demands(int e1Demands) {
		this.e1Demands = e1Demands;
	}
	
	/**
	 * MDhaybi Changes
	 * 
	 * @param value
	 */
	
	public void setKbps(float value) {
		kbps = value;
	}
	
	public float getKbps() {
		return kbps;
	}
	
	public Route copy() {
		
		Route route = new Route();
		
		for (RouteHop hop : hops)
			route.getHops().add(hop.copy());
		
		return route;
	}
	
	public List<TransmissionLink> getRouteTrLinks() {
		
		List<TransmissionLink> trLinks = new ArrayList<TransmissionLink>();
		
		for (RouteHop hop : hops)
		{
			if(hop.getTransmissionLinks() != null)
				trLinks.addAll(hop.getTransmissionLinks());
		}
		
		return trLinks;
	}
	
	public boolean equals(Object o) {
		
		if(o != null && o instanceof Route)
		{
			Route r1 = this;
			Route r2 = (Route) o;
			
			if((r1.getHops().size() != r2.getHops().size()))
				return false;
			
			for (int i = 0; i < r1.getHops().size(); i++)
			{
				RouteHop hop1 = r1.getHops().get(i);
				RouteHop hop2 = r2.getHops().get(i);
				
				if(!hop1.getFromNode().getId().equals(hop2.getFromNode().getId()) || !hop1.getToNode().getId().equals(hop2.getToNode().getId()))
					return false;
				
				List<TransmissionLink> links1 = hop1.getTransmissionLinks();
				List<TransmissionLink> links2 = hop2.getTransmissionLinks();
				
				Set<String> links1Ids = new HashSet<String>();
				Set<String> links2Ids = new HashSet<String>();
				
				if(links1 != null)
				{
					for (TransmissionLink trLink : links1)
						if(trLink != null)
							links1Ids.add(trLink.getId());
						
					for (TransmissionLink trLink : links2)
						if(trLink != null)
							links2Ids.add(trLink.getId());
						
					if(!links1Ids.equals(links2Ids))
						return false;
				}
			}
			return true;
		}
		else
			return false;
	}
	
	@Override
	public int hashCode() {
		return getHops().hashCode();
	}
	
	@Deprecated
	/**
	 * 
	 * @param nodes
	 * @param transmissionLinks
	 * @return a route with (0..1) transmission link per hop 
	 */
	public static Route buildRoute(List<Node> nodes, List<RouteHop> transmissionLinks) {
		
		Route route = new Route();
		
		if(nodes != null && transmissionLinks != null && nodes.size() > 0 && transmissionLinks.size() > 0)
		{
			LinkedList<RouteHop> hops = new LinkedList<RouteHop>();
			for (int i = 0; i < transmissionLinks.size(); i++)
			{
				RouteHop hop = transmissionLinks.get(i);
				hop.setFromNode(nodes.get(i));
				hop.setToNode(nodes.get(i + 1));
				hops.add(hop);
			}
			route.setHops(hops);
		}
		
		return route;
	}
	
	@Deprecated
	public LinkedList<Node> getRouteNodes() {
		
		LinkedList<Node> res = new LinkedList<Node>();
		
		for (RouteHop routeHop : hops)
		{
			if(!res.contains(routeHop.getFromNode()))
			{
				res.add(routeHop.getFromNode());
			}
			if(!res.contains(routeHop.getToNode()))
			{
				res.add(routeHop.getToNode());
			}
		}
		return res;
	}
	
//	public TraceDebugResult getTraceDebugResult() {
//		return traceDebugResult;
//	}
//	
//	public void setTraceDebugResult(TraceDebugResult traceDebugResult) {
//		this.traceDebugResult = traceDebugResult;
//	}
	
	public String getCost() {
		return cost;
	}
	
	public void setCost(String cost) {
		this.cost = cost;
	}
	
	@SuppressWarnings("deprecation")
	public String toString() {
		StringBuffer oStringBuffer = new StringBuffer();
		for (RouteHop oHopBean : getHops())
		{
			oStringBuffer.append(oHopBean.getFromNode() + " -> " + oHopBean.getFirstTransmissionLink() + " -> " + oHopBean.getToNode() + "\n");
		}
		return oStringBuffer.toString();
	}
	
	public String getInPortKey() {
		return inPortKey;
	}
	
	public void setInPortKey(String inPortKey) {
		this.inPortKey = inPortKey;
	}
	
	public String getOutPortKey() {
		return outPortKey;
	}
	
	public void setOutPortKey(String outPortKey) {
		this.outPortKey = outPortKey;
	}
	
	public List<ElementTributary> getTributaries() {
		return tributaries;
	}
	
	public void setTributaries(List<ElementTributary> tributaries) {
		this.tributaries = tributaries;
	}
	
	public void reverse() {
		
		Node temp = source;
		source = destination;
		destination = temp;
		
		Collections.reverse(hops);
		
		for (RouteHop hop : hops)
			hop.reverse();
		
		String temp2 = inPortKey;
		inPortKey = outPortKey;
		outPortKey = temp2;
	}
	
	public void updateSrcAndDest() {
		
		if(getHops().size() > 0)
		{
			setSource(getHops().getFirst().getFromNode());
			setDestination(getHops().getLast().getToNode());
		}
		
	}
	
	public String getInTrib() {
		return inTrib;
	}
	
	public void setInTrib(String inTrib) {
		this.inTrib = inTrib;
	}
	
	public String getOutTrib() {
		return outTrib;
	}
	
	public void setOutTrib(String outTrib) {
		this.outTrib = outTrib;
	}
	
	public String getRouteName() {
		return routeName;
	}
	
	public void setRouteName(String routeName) {
		this.routeName = routeName;
	}
	
}