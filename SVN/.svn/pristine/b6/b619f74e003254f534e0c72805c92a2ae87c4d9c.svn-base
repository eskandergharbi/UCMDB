package com.nettom.ace.ucmdb.domain.model.dto;


import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.dimension.DimTraffic;


/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author gmarta The model to carry all the routing information. Describe data from links Describe data from node Describe data from group Id = traffic node id Organize data to define for each
 *         traffic node hop info, his previous and his next traffic node hop Organize data on link by active nodes and hop extremities.
 */
public class TrafficCommunicationTable implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private Map<Long, TrafficCommunicationTableRow> trafficCommunicationTables = new HashMap<Long, TrafficCommunicationTableRow>();
	private Map<String, NodeTrafficCommunicationTable> nodeTrafficCommunicationTables = new HashMap<String, NodeTrafficCommunicationTable>();
	private Map<String, Set<Long>> trafficCommunicationTablesByLink = new HashMap<String, Set<Long>>();
	private Map<Long, Set<Long>> precedantTraffics = new HashMap<Long, Set<Long>>();
	private Map<Long, Set<Long>> nextTraffics = new HashMap<Long, Set<Long>>();
	private Map<String, Set<Long>> trafficCommunicationTablesByGroupId = new HashMap<String, Set<Long>>();
	private Map<String, Map<String, Set<Long>>> trafficByLinkGroupedByRouteKey = new HashMap<String, Map<String, Set<Long>>>();// <linkId, <routekey, Set<row>>>
	
	public TrafficCommunicationTable() {
		
	}
	
	/**
	 * @param traffic
	 * @param precedant
	 *            add precedent row as precedent to traffic row
	 */
	private void addtoPrecedantMap(Long traffic, Long precedent) {
		Set<Long> precedants = precedantTraffics.get(traffic);
		if(precedants == null)
		{
			precedants = new HashSet<>();
			precedantTraffics.put(traffic, precedants);
		}
		precedants.add(precedent);
	}
	
	/**
	 * @param traffic
	 * @param next
	 *            add next row as next for traffic row
	 */
	private void addtoNextMap(Long traffic, Long next) {
		Set<Long> nexts = nextTraffics.get(traffic);
		if(nexts == null)
		{
			nexts = new HashSet<>();
			nextTraffics.put(traffic, nexts);
		}
		nexts.add(next);
	}
	
	/**
	 * @param traffic
	 *            Add to link map
	 */
	private void addToLinkMap(TrafficCommunicationTableRow traffic) {
		String linkId = "";
		if(traffic.getNextLink() != null)
			linkId = traffic.getNextLink();
		Set<Long> traffics = trafficCommunicationTablesByLink.get(linkId);
		if(traffics == null)
		{
			traffics = new HashSet<>();
			trafficCommunicationTablesByLink.put(linkId, traffics);
		}
		traffics.add(traffic.getId());
	}
	
	/**
	 * @param traffic
	 *            add to groupId map
	 */
	private void addToGroupMap(TrafficCommunicationTableRow traffic) {
		DimTraffic dimTraffic = traffic.getDimTraffic();
		if(dimTraffic != null)
		{
			Set<Long> traffics = trafficCommunicationTablesByGroupId.get(dimTraffic.getGroupId());
			if(traffics == null)
			{
				traffics = new HashSet<>();
				trafficCommunicationTablesByGroupId.put(dimTraffic.getGroupId(), traffics);
			}
			// traffics.remove(traffic);
			traffics.add(traffic.getId());
		}
	}
	
	/**
	 * @param traffic
	 *            Add to node map
	 */
	private void addToNodeMap(TrafficCommunicationTableRow traffic) {
		NodeTrafficCommunicationTable nodeTraffic = nodeTrafficCommunicationTables.get(traffic.getDimNode().getId());
		if(nodeTraffic == null)
		{
			nodeTraffic = new NodeTrafficCommunicationTable(traffic.getDimNode().getId(), new HashMap<String, Set<Long>>());
			nodeTrafficCommunicationTables.put(traffic.getDimNode().getId(), nodeTraffic);
		}
		DimTraffic dimTraffic = traffic.getDimTraffic();
		if(dimTraffic != null)
		{
			Set<Long> rows = nodeTraffic.getTrafficCommunicationMap().get(dimTraffic.getTrafficNodeId());
			if(rows == null)
				rows = new HashSet<>();
			// rows.remove(traffic);
			rows.add(traffic.getId());
			nodeTraffic.getTrafficCommunicationMap().put(dimTraffic.getTrafficNodeId(), rows);
		}
	}
	
	/**
	 * @param traffic
	 *            Add to route key map by link id route key and route key inverse are the same key, as the traffic unit is bidirectional , represents traffic between node1traffic and node2traffic from
	 *            the two directions
	 */
	private void addToRouteKeyMap(TrafficCommunicationTableRow traffic) {
		String linkId = "";
		if(traffic.getNextLink() != null)
			linkId = traffic.getNextLink();
		Map<String, Set<Long>> linkTraffic = trafficByLinkGroupedByRouteKey.get(linkId);
		if(linkTraffic == null)
		{
			linkTraffic = new HashMap<String, Set<Long>>();
			trafficByLinkGroupedByRouteKey.put(linkId, linkTraffic);
		}
		Set<Long> rows = linkTraffic.get(traffic.getRouteKey());
		Set<Long> rowsInv = linkTraffic.get(traffic.getInverseRouteKey());
		if(rows == null && rowsInv == null)
		{
			rows = new HashSet<>();
			rows.add(traffic.getId());
			linkTraffic.put(traffic.getRouteKey(), rows);
		}
		else if(rows != null)
		{
			rows.add(traffic.getId());
			linkTraffic.put(traffic.getRouteKey(), rows);
		}
		else if(rowsInv != null)
		{
			rowsInv.add(traffic.getId());
			linkTraffic.put(traffic.getInverseRouteKey(), rowsInv);
		}
		
	}
	
	/**
	 * @param traffic
	 * @param precedantTraffic
	 *            Add traffic to all maps(node, link, groupId, route key) Add the precedantTraffic as precedent for traffic Add traffic as next for precedantTraffic
	 */
	public void addTraffic(TrafficCommunicationTableRow traffic, Long precedantTraffic) {
		trafficCommunicationTables.put(traffic.getId(), traffic);
		// precedant
		addtoPrecedantMap(traffic.getId(), precedantTraffic);
		// next
		addtoNextMap(precedantTraffic, traffic.getId());
		// node
		addToNodeMap(traffic);
		// routekey
		addToRouteKeyMap(traffic);
		// link
		addToLinkMap(traffic);
		DimTraffic dimTraffic = traffic.getDimTraffic();
		if(dimTraffic != null)
			if(dimTraffic.getGroupId() != null)
				addToGroupMap(traffic);
	}
	
	/**
	 * @param rows
	 *            remove the rows ids from precedents and next maps
	 */
	public void removeTrafficFromNextAndPrecedantsMap(Set<Long> rows) {
		nextTraffics.keySet().removeAll(rows);
		precedantTraffics.keySet().removeAll(rows);
		for (Set<Long> next : nextTraffics.values())
			next.removeAll(rows);
		for (Set<Long> precedant : precedantTraffics.values())
			precedant.removeAll(rows);
	}
	
	/**
	 * @param trafficRow
	 *            remove the row with id "trafficRow" from link, node, groupId, link route key from all maps without precedent and next as they are removed in their own method
	 */
	public void removeTraffic(Long trafficRow) {
		
		TrafficCommunicationTableRow tableRow = trafficCommunicationTables.get(trafficRow);
		if(tableRow != null)
		{
			Map<String, Set<Long>> nodeRows = nodeTrafficCommunicationTables.get(tableRow.getDimNode().getId()).getTrafficCommunicationMap();
			if(nodeRows != null)
			{
				for (Set<Long> row : nodeRows.values())
					row.remove(trafficRow);
			}
			// link
			if(tableRow.getNextLink() != null)
			{
				Set<Long> linkRows = trafficCommunicationTablesByLink.get(tableRow.getNextLink());
				if(linkRows != null)
					linkRows.remove(trafficRow);
			}
			// GroupId
			DimTraffic dimTraffic = tableRow.getDimTraffic();
			if(dimTraffic != null)
			{
				if(dimTraffic.getGroupId() != null)
				{
					Set<Long> groupRows = trafficCommunicationTablesByGroupId.get(dimTraffic.getGroupId());
					if(groupRows != null)
						groupRows.remove(trafficRow);
				}
			}
			// link & route key
			String linkId = "";
			if(tableRow.getNextLink() != null)
				linkId = tableRow.getNextLink();
			Map<String, Set<Long>> linkMap = trafficByLinkGroupedByRouteKey.get(linkId);
			if(linkMap != null)
			{
				Set<Long> routekeyMap = linkMap.get(tableRow.getRouteKey());
				if(routekeyMap != null)
					routekeyMap.remove(tableRow.getId());
				Set<Long> routeIkeyMap = linkMap.get(tableRow.getInverseRouteKey());
				if(routeIkeyMap != null)
					routeIkeyMap.remove(tableRow.getId());
			}
		}
		trafficCommunicationTables.remove(trafficRow);
	}
	
	/**
	 * @param nodeId
	 * @return map filled by traffic rows for each big parent traffic node(bts, nodeb...) passing through the node with id "nodeId"
	 */
	public Map<String, Set<TrafficCommunicationTableRow>> getNodeTrafficRows(String nodeId) {
		NodeTrafficCommunicationTable nodeTraffics = nodeTrafficCommunicationTables.get(nodeId);
		Map<String, Set<TrafficCommunicationTableRow>> nodeRows = new HashMap<String, Set<TrafficCommunicationTableRow>>();
		if(nodeTraffics != null)
			if(nodeTraffics.getTrafficCommunicationMap() != null)
			{
				Set<Map.Entry<String, Set<Long>>> trafficSet = nodeTraffics.getTrafficCommunicationMap().entrySet();
				for (Map.Entry<String, Set<Long>> trafficMap : trafficSet)
				{
					Map<Long, TrafficCommunicationTableRow> rows = new HashMap<Long, TrafficCommunicationTableRow>();
					for (Long key : trafficMap.getValue())
					{
						TrafficCommunicationTableRow row = trafficCommunicationTables.get(key);
						if(row != null)
							rows.put(row.getId(), row);
					}
					nodeRows.put(trafficMap.getKey(), new HashSet<TrafficCommunicationTableRow>(rows.values()));
				}
			}
		return nodeRows;
	}
	
	/**
	 * @param nodeId
	 * @param isDestination
	 * @return the traffic rows going from the node with id equals "nodeId" or having the previous traffic node Id equals to nodeId or having the next traffic nodeId equals to nodeId we start from the
	 *         node traffic rows and go back to all rows with previous traffic nodeId till no traffic found with previous traffic equals to nodeId. we start from the node traffic rows and go forward
	 *         to all rows with next traffic nodeId till no traffic found with next traffic equals to nodeId. we insist on previous and next traffic id as this method is used on renaming node. the
	 *         renaming impacts only the traffic unit naming which is taken from the previous traffic node and next traffic node for a row
	 */
	public Set<TrafficCommunicationTableRow> getNodeUsedTraffic(String nodeId, boolean isDestination) {
		Set<TrafficCommunicationTableRow> rows = new HashSet<TrafficCommunicationTableRow>();
		Map<String, Set<TrafficCommunicationTableRow>> trafficNode = getNodeTrafficRows(nodeId);
		Set<TrafficCommunicationTableRow> nexts = new HashSet<TrafficCommunicationTableRow>();
		Set<TrafficCommunicationTableRow> precedants = new HashSet<TrafficCommunicationTableRow>();
		for (Set<TrafficCommunicationTableRow> set : trafficNode.values())
		{
			rows.addAll(set);
			nexts.addAll(set);
			precedants.addAll(set);
		}
		if(!isDestination)
		{
			while (nexts.size() != 0)
			{
				Set<TrafficCommunicationTableRow> currentNexts = new HashSet<TrafficCommunicationTableRow>();
				for (TrafficCommunicationTableRow r : nexts)
				{
					Set<Long> nextForRow = nextTraffics.get(r.getId());
					if(nextForRow != null)
					{
						for (Long key : nextForRow)
						{
							TrafficCommunicationTableRow rw = getTrafficCommunicationTables().get(key);
							if(rw != null)
								if(rw.getPreviousTrafficNode() != null)
									if(rw.getPreviousTrafficNode().getId().equals(nodeId))
										currentNexts.add(rw);
						}
					}
				}
				rows.addAll(currentNexts);
				nexts = currentNexts;
			}
		}
		while (precedants.size() != 0)
		{
			Set<TrafficCommunicationTableRow> currentPrecedants = new HashSet<TrafficCommunicationTableRow>();
			for (TrafficCommunicationTableRow r : precedants)
			{
				Set<Long> nextForRow = precedantTraffics.get(r.getId());
				if(nextForRow != null)
				{
					for (Long key : nextForRow)
					{
						TrafficCommunicationTableRow rw = getTrafficCommunicationTables().get(key);
						if(rw != null)
							if(rw.getNextTrafficNode() != null)
								if(rw.getNextTrafficNode().getId().equals(nodeId))
									currentPrecedants.add(rw);
					}
				}
			}
			rows.addAll(currentPrecedants);
			precedants = currentPrecedants;
		}
		return rows;
	}
	
	public Map<Long, TrafficCommunicationTableRow> getTrafficCommunicationTables() {
		return trafficCommunicationTables;
	}
	
	public void setTrafficCommunicationTables(Map<Long, TrafficCommunicationTableRow> trafficCommunicationTables) {
		this.trafficCommunicationTables = trafficCommunicationTables;
	}
	
	public Map<String, Set<Long>> getTrafficCommunicationTablesByLink() {
		return trafficCommunicationTablesByLink;
	}
	
	public void setTrafficCommunicationTablesByLink(Map<String, Set<Long>> trafficCommunicationTablesByLink) {
		this.trafficCommunicationTablesByLink = trafficCommunicationTablesByLink;
	}
	
	public Map<Long, Set<Long>> getNextTraffics() {
		return nextTraffics;
	}
	
	public void setNextTraffics(Map<Long, Set<Long>> nextTraffics) {
		this.nextTraffics = nextTraffics;
	}
	
	public Map<Long, Set<Long>> getPrecedantTraffics() {
		return precedantTraffics;
	}
	
	public void setPrecedantTraffics(Map<Long, Set<Long>> precedantTraffics) {
		this.precedantTraffics = precedantTraffics;
	}
	
	public Map<String, NodeTrafficCommunicationTable> getNodeTrafficCommunicationTables() {
		return nodeTrafficCommunicationTables;
	}
	
	public void setNodeTrafficCommunicationTables(Map<String, NodeTrafficCommunicationTable> nodeTrafficCommunicationTables) {
		this.nodeTrafficCommunicationTables = nodeTrafficCommunicationTables;
	}
	
	public Map<String, Set<Long>> getTrafficCommunicationTablesByGroupId() {
		return trafficCommunicationTablesByGroupId;
	}
	
	public Map<String, Map<String, Set<Long>>> getTrafficByLinkGroupedByRouteKey() {
		return trafficByLinkGroupedByRouteKey;
	}
}
