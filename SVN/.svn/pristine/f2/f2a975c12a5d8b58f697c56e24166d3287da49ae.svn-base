package com.nettom.ace.ucmdb.domain.model.routing;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionTechnology;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.InternalLinkType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.TransmissionLinkType;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.IsisInterfaceConfiguration;
import com.nettom.ace.ucmdb.domain.model.network.Level1Link;
import com.nettom.ace.ucmdb.domain.model.network.Node;
import com.nettom.ace.ucmdb.domain.model.network.TrafficUnit;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.gsm.BtsPiece;
import com.nettom.ace.ucmdb.domain.model.network.gsm.TrauBoard;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Router;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.AbstractInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfEntries;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.StaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.utils.ipmpls.IPSubnetUtils;

public class RoutingGraph implements Serializable,Cloneable {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private Map<String, Node<Followed>> nodesMap = new HashMap<String, Node<Followed>>();
	private Map<String, TrauBoard> trauBoardMap = new HashMap<String, TrauBoard>();
	
	private Map<String, BtsPiece> btsPieceMap = new HashMap<String, BtsPiece>();
	private Map<String, TransmissionLink> trLinkMap = new HashMap<String, TransmissionLink>();
	private Map<String, Level1Link> level1LinkMap = new HashMap<String, Level1Link>();
	private Map<String, Node> piecesMap = new HashMap<String, Node>();
	private Map<String, Map<String, TrafficUnit>> trLinkTrafficUnitMapping = new HashMap<String, Map<String, TrafficUnit>>();
	// private Map<String, String> interfacesNodeId = new HashMap<String, String>();
	//private Map<String, PossibleIsisLevel> interfacesLevel = new HashMap<String, PossibleIsisLevel>();
	private Map<String, IsisInterfaceConfiguration> interfacesIsisConfiguration = new HashMap<String, IsisInterfaceConfiguration>();
	private Map<String, Map<Integer, IsisRoutingProtocol>> nodesIsis = new HashMap<String, Map<Integer, IsisRoutingProtocol>>();
	private Map<String, List<OspfRoutingProtocol>> nodesOspf = new HashMap<String, List<OspfRoutingProtocol>>();
	private Map<String, Map<String, TrafficUnit>> level1LinkTrLinks = new HashMap<String, Map<String, TrafficUnit>>();
	private Map<String, TransmissionLinkType> linkTypes;
	private Map<String, List<IPData>> interfacesIpData = new HashMap<String, List<IPData>>();
	private Map<Node, List<TransmissionLink>> nodesLink = new HashMap<Node, List<TransmissionLink>>();
	private List<String> nodeTrafficUnit = new ArrayList<String>();
	private Map<String, Map<String, List<String>>> nodesIpNetworks = new HashMap<String, Map<String, List<String>>>();
	private Map<String, Set<String>> nodesEntriesIpNetworks = new HashMap<String, Set<String>>();
	private Map<String, NodeInterface> nodeInterfacesMap = new HashMap<String, NodeInterface>();
	private Map<String, List<SubInterface>> subinterfacesInterfaceIdMap = new HashMap<String, List<SubInterface>>();
	private Map<String, List<LogicalInterface>> logicalInterfacesMap = new HashMap<String, List<LogicalInterface>>();
	
	private List<InternalLinkType> ethernetInternalLinkTypes = new ArrayList<InternalLinkType>();
	private List<InternalLinkType> stmInternalLinkTypes = new ArrayList<InternalLinkType>();
	private List<InternalLinkType> e1InternalLinkTypes = new ArrayList<InternalLinkType>();
	private Map<String, TransmissionLink> trLinkNeighborMap = new HashMap<String, TransmissionLink>();
	
	// Maps for Static Routing Protocol
	private Map<String, List<StaticRoutingProtocol>> routersStaticProtocolsMap = new HashMap<String, List<StaticRoutingProtocol>>();
	private Map<StaticRoutingProtocol, Map<String, AbstractInterface>> staticRoutingNextHopsMap = new HashMap<StaticRoutingProtocol, Map<String, AbstractInterface>>();
	private Map<StaticRoutingProtocol, List<TransmissionLink>> staticRoutingTrLinksMap = new HashMap<StaticRoutingProtocol, List<TransmissionLink>>();
	
	private Map<String, Map<String, AbstractInterface>> isisInterfacesByNodeId = new HashMap<String, Map<String, AbstractInterface>>();
	private Map<String, Map<String, Double>> linkNodesCost = new HashMap<String, Map<String, Double>>();
	private Set<String> intrusLinks = new HashSet<String>();
	
	public RoutingGraph() {
	}
	
	
	public Map<String, BtsPiece> getBtsPieceMap() {
		return btsPieceMap;
	}
	
	public void setTrauBoardMap(Map<String,TrauBoard> trauBoardMap) {
		this.trauBoardMap = trauBoardMap;
	}
	
	public Map<String, TrauBoard> getTrauBoardMap() {
		return trauBoardMap;
	}
	
	public void setBtsPieceMap(Map<String, BtsPiece> btsPieceMap) {
		this.btsPieceMap = btsPieceMap;
	}
	
	public Map<String, TransmissionLink> getTrLinkMap() {
		return this.trLinkMap;
	}
	
	public void setTrLinkMap(Map<String, TransmissionLink> trLinkMap) {
		this.trLinkMap = trLinkMap;
	}

	public Map<String, Level1Link> getLevel1LinkMap() {
		return level1LinkMap;
	}
	
	public void setLevel1LinkMap(Map<String, Level1Link> level1LinkMap) {
		this.level1LinkMap = level1LinkMap;
	}
	
	public Map<String, Node> getPiecesMap() {
		return piecesMap;
	}
	
	public void setPiecesMap(Map<String, Node> piecesMap) {
		this.piecesMap = piecesMap;
	}
	
	public Map<String, Map<String, TrafficUnit>> getTrLinkTrafficUnitMapping() {
		return trLinkTrafficUnitMapping;
	}
	
	public void setTrLinkTrafficUnitMapping(Map<String, Map<String, TrafficUnit>> trLinkTrafficUnitMapping) {
		this.trLinkTrafficUnitMapping = trLinkTrafficUnitMapping;
	}
	
	public Map<String, TransmissionLinkType> getLinkTypes() {
		return linkTypes;
	}
	
	public void setLinkTypes(Map<String, TransmissionLinkType> linkTypes) {
		this.linkTypes = linkTypes;
		for (TransmissionLinkType linkType : this.linkTypes.values())
		{
			if(linkType instanceof InternalLinkType)
			{
				InternalLinkType internalLinkType = (InternalLinkType) linkType;
				if(internalLinkType.getTransmissionTechnology() == TransmissionTechnology.SDH)
				{
					stmInternalLinkTypes.add(internalLinkType);
				}
				if(internalLinkType.getTransmissionTechnology().hasEthernetRole())
				{
					ethernetInternalLinkTypes.add(internalLinkType);
				}
				if(internalLinkType.getTransmissionMode() == TransmissionMode.E1)
				{
					e1InternalLinkTypes.add(internalLinkType);
				}
			}
		}
	}
	
	public Map<String, Map<Integer, IsisRoutingProtocol>> getNodesIsis() {
		return nodesIsis;
	}
	
	public void setNodesIsis(Map<String, Map<Integer, IsisRoutingProtocol>> nodesIsis) {
		this.nodesIsis = nodesIsis;
	}
	
	public Map<String, Map<String, TrafficUnit>> getLevel1LinkTrLinks() {
		return level1LinkTrLinks;
	}
	
	public void setLevel1LinkTrLinks(Map<String, Map<String, TrafficUnit>> level1LinkTrLinks) {
		this.level1LinkTrLinks = level1LinkTrLinks;
	}
	
	public List<String> getNodeTrafficUnit() {
		return nodeTrafficUnit;
	}
	
	public void setNodeTrafficUnit(List<String> nodeTrafficUnit) {
		this.nodeTrafficUnit = nodeTrafficUnit;
	}

	public Map<Node, List<TransmissionLink>> getNodesLink() {
		return nodesLink;
	}
	
	public void setNodesLink(Map<Node, List<TransmissionLink>> nodesLink) {
		this.nodesLink = nodesLink;
	}
	
	public Map<String, List<OspfRoutingProtocol>> getNodesOspf() {
		return nodesOspf;
	}
	
	public void setNodesOspf(Map<String, List<OspfRoutingProtocol>> nodesOspf) {
		this.nodesOspf = nodesOspf;
		fillNodesOspfEntriesNetwork();
	}
	
	private void fillNodesOspfEntriesNetwork() {
		for (String nodeId : nodesOspf.keySet())
		{
			for (OspfRoutingProtocol ospfRoutingProtocol : nodesOspf.get(nodeId))
			{
				for (OspfEntries entries : ospfRoutingProtocol.getOspfEntries())
				{
					if(nodesEntriesIpNetworks.get(nodeId) == null)
						nodesEntriesIpNetworks.put(nodeId, new HashSet<String>());
					nodesEntriesIpNetworks.get(nodeId).add(entries.getNetworkIp());
				}
			}
		}
		
	}
	
	public Map<String, List<IPData>> getInterfacesIpData() {
		return interfacesIpData;
	}
	
	private void fillNodesNetworkMap() {
		IPSubnetUtils subnetUtils = new IPSubnetUtils();
		
		for(java.util.Map.Entry<String, List<IPData>> entry : interfacesIpData.entrySet()){
			String nodeId = entry.getKey();
			List<IPData> ipDataList = entry.getValue();
			Map<String, List<String>> value = nodesIpNetworks.get(nodeId);
			
			for (IPData ipData : ipDataList)
			{
				if("255.255.255.255".equals(ipData.getMask()))
				{					
					//if(nodesIpNetworks.get(nodeId) == null)
					if(value == null)
					{
						value = new HashMap<String, List<String>>();
						List<String> ipList = new ArrayList<String>();
						ipList.add(ipData.getIpAddress());
						value.put(ipData.getIpAddress(), ipList);
						nodesIpNetworks.put(nodeId, value);
					}
				}
				else
				{
					subnetUtils.init(ipData.getIpAddress(), ipData.getMask());
					String networkIp = subnetUtils.getNetworkAddress();
					if(value == null){
						value = new HashMap<String, List<String>>();
						nodesIpNetworks.put(nodeId, value);
					}
					List<String> ipList = value.get(networkIp);
					if(ipList == null){
						ipList = new ArrayList<String>();
						value.put(networkIp,ipList);
					}
					ipList.add(ipData.getIpAddress());
				}
			}
		}
	}
	
	public void setInterfacesIpData(Map<String, List<IPData>> interfacesIpData) {
		this.interfacesIpData = interfacesIpData;
		fillNodesNetworkMap();
	}
	
	public Map<String, TransmissionLink> getTrLinkNeighborMap() {
		return trLinkNeighborMap;
	}
	
	public void setTrLinkNeighborMap(Map<String, TransmissionLink> trLinkNeighborMap) {
		this.trLinkNeighborMap = trLinkNeighborMap;
	}
	
	public Map<String, Map<String, List<String>>> getNodesIpNetworks() {
		return nodesIpNetworks;
	}
	
	public void setNodesIpNetworks(Map<String, Map<String, List<String>>> nodesIpNetworks) {
		this.nodesIpNetworks = nodesIpNetworks;
	}
	
	public Map<String, Set<String>> getNodesEntriesIpNetworks() {
		return nodesEntriesIpNetworks;
	}
	
	public void setNodesEntriesIpNetworks(Map<String, Set<String>> nodesEntriesIpNetworks) {
		this.nodesEntriesIpNetworks = nodesEntriesIpNetworks;
	}
	
	public void clear() {
		nodesMap = null;
		btsPieceMap = null;
		trLinkMap = null;
		level1LinkMap = null;
		piecesMap = null;
		trLinkTrafficUnitMapping = null;
		interfacesIsisConfiguration = null;
		nodesIsis = null;
		level1LinkTrLinks = null;
		linkTypes = null;
		nodesLink = null;
		nodeTrafficUnit = null;
	}

	public List<InternalLinkType> getEthernetInternalLinkTypes() {
		return ethernetInternalLinkTypes;
	}
	
	public void setEthernetInternalLinkTypes(List<InternalLinkType> ethernetInternalLinkTypes) {
		this.ethernetInternalLinkTypes = ethernetInternalLinkTypes;
	}
	
	public List<InternalLinkType> getStmInternalLinkTypes() {
		return stmInternalLinkTypes;
	}
	
	public void setStmInternalLinkTypes(List<InternalLinkType> stmInternalLinkTypes) {
		this.stmInternalLinkTypes = stmInternalLinkTypes;
	}
	
	public List<InternalLinkType> getE1InternalLinkTypes() {
		return e1InternalLinkTypes;
	}
	
	public void setE1InternalLinkTypes(List<InternalLinkType> e1InternalLinkTypes) {
		this.e1InternalLinkTypes = e1InternalLinkTypes;
	}
	
	public Map<String, List<StaticRoutingProtocol>> getRoutersStaticProtocolsMap() {
		return routersStaticProtocolsMap;
	}
	
	public void setRoutersStaticProtocolsMap(Map<String, List<StaticRoutingProtocol>> routersStaticProtocolsMap) {
		this.routersStaticProtocolsMap = routersStaticProtocolsMap;
	}
	
	public Map<StaticRoutingProtocol, Map<String, AbstractInterface>> getStaticRoutingNextHopsMap() {
		return staticRoutingNextHopsMap;
	}
	
	public void setStaticRoutingNextHopsMap(Map<StaticRoutingProtocol, Map<String, AbstractInterface>> staticRoutingNextHopsMap) {
		this.staticRoutingNextHopsMap = staticRoutingNextHopsMap;
	}
	
	public Map<StaticRoutingProtocol, List<TransmissionLink>> getStaticRoutingTrLinksMap() {
		return staticRoutingTrLinksMap;
	}
	
	public void setStaticRoutingTrLinksMap(Map<StaticRoutingProtocol, List<TransmissionLink>> staticRoutingTrLinksMap) {
		this.staticRoutingTrLinksMap = staticRoutingTrLinksMap;
	}
	
	
	public Map<String, Node<Followed>> getNodesMap() {
		return nodesMap;
	}
	public void fillStaticRoutingTrLinksMap() {
		for (StaticRoutingProtocol staticRoutingProtocol : staticRoutingNextHopsMap.keySet())
		{
			Map<String, AbstractInterface> nxtHopInterfaces = staticRoutingNextHopsMap.get(staticRoutingProtocol);
			staticRoutingTrLinksMap.put(staticRoutingProtocol, new ArrayList<TransmissionLink>());
			String nodeId = staticRoutingProtocol.getNodeId();
			for (String nxtHopId : nxtHopInterfaces.keySet())
			{
				AbstractInterface nxtHopInterface = nxtHopInterfaces.get(nxtHopId);
				Node nxtHop = getNodesMap().get(nxtHopId);
				
				List<TransmissionLink> links = null;
				if(nxtHop != null && nxtHop instanceof Router)
					links = nodesLink.get(nxtHop);
				
				if(links == null)
					continue;
				if(nxtHopInterface instanceof LogicalInterface)
				{
					List<TransmissionLink> links1 = new ArrayList<TransmissionLink>();
					for (TransmissionLink trLink : nodesLink.get(nxtHop))
					{
						if(trLink.getNode1Id().equals(nxtHop.getId()))
						{
							Node node = getNodesMap().get(trLink.getNode2Id());
							
							if(trLink.getNode2Id().equals(nodeId) || (node != null && !(node instanceof Router)))
							{
								links1.add(trLink);
							}
						}
						if(trLink.getNode2Id().equals(nxtHop.getId()))
						{
							Node node = getNodesMap().get(trLink.getNode1Id());
							if(trLink.getNode1Id().equals(nodeId) || (node != null && !(node instanceof Router)))
							{
								links1.add(trLink);
							}
						}
					}
					staticRoutingTrLinksMap.get(staticRoutingProtocol).addAll(links);
				}
				else
				{
					List<TransmissionLink> links2 = new ArrayList<TransmissionLink>();
					for (TransmissionLink link : links)
					{
						if(link.getNodeInterface1Id().equals(nxtHopInterface.getId()) || link.getNodeInterface2Id().equals(nxtHopInterface.getId()))
						{
							links2.add(link);
						}
					}
					staticRoutingTrLinksMap.get(staticRoutingProtocol).addAll(links2);
				}
			}
		}
	}
	
	public Map<String, NodeInterface> getNodeInterfacesMap() {
		return nodeInterfacesMap;
	}
	
	public void setNodeInterfacesMap(Map<String, NodeInterface> nodeInterfacesMap) {
		this.nodeInterfacesMap = nodeInterfacesMap;
	}
	
	public Map<String, List<SubInterface>> getSubinterfacesInterfaceIdMap() {
		return subinterfacesInterfaceIdMap;
	}
	
	public void setSubinterfacesInterfaceIdMap(Map<String, List<SubInterface>> subinterfacesInterfaceIdMap) {
		this.subinterfacesInterfaceIdMap = subinterfacesInterfaceIdMap;
	}
	
	public Map<String, List<LogicalInterface>> getLogicalInterfacesMap() {
		return logicalInterfacesMap;
	}
	
	public void setLogicalInterfacesMap(Map<String, List<LogicalInterface>> logicalInterfacesMap) {
		this.logicalInterfacesMap = logicalInterfacesMap;
	}

	public Map<String, Map<String, AbstractInterface>> getIsisInterfacesByNodeId() {
	    return isisInterfacesByNodeId;
    }

	public void setIsisInterfacesByNodeId(Map<String, Map<String, AbstractInterface>> isisInterfacesByNodeId) {
	    this.isisInterfacesByNodeId = isisInterfacesByNodeId;
    }

	public Map<String, Map<String, Double>> getLinkNodesCost() {
	    return linkNodesCost;
    }

	public void setLinkNodesCost(Map<String, Map<String, Double>> linkNodesCost) {
	    this.linkNodesCost = linkNodesCost;
    }

	public Map<String, IsisInterfaceConfiguration> getInterfacesIsisConfiguration() {
	    return interfacesIsisConfiguration;
    }

	public void setInterfacesIsisConfiguration(Map<String, IsisInterfaceConfiguration> interfacesIsisConfiguration) {
	    this.interfacesIsisConfiguration = interfacesIsisConfiguration;
    }

	public Set<String> getIntrusLinks() {
	    return intrusLinks;
    }

	public void setIntrusLinks(Set<String> intrusLinks) {
	    this.intrusLinks = intrusLinks;
    }
}
