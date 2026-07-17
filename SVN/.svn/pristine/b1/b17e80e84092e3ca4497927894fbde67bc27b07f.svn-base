package com.nettom.ace.ucmdb.domain.model.routing;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.UserTypes.NodeBTransmissionTechnology;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TransmissionArchitecture;
import com.nettom.ace.ucmdb.domain.model.network.Node;
import com.nettom.ace.ucmdb.domain.model.network.Route;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.pom.POMNodeBoard;

public class RoutingDataManager implements Cloneable {

	private PossibleNodeType nodeType;
	private TransmissionMode transmissionMode = null;
	private Site source;
	private Site destination;
	private String sourceSiteId;
	private String destinationSiteId;
	private Node<?> nodeSource;
	private Node<?> nodeDestination;
	private RoutingGraph routingGraph;
	private Map<String, Set<TransmissionLink>> linksMap;
	private int tsForE1 = 31;

	private long timeLimit;
	private long startTime;
	private long remain;
	private boolean pathWithoutNode;
	private boolean enableDropInsert;
	private boolean allowRouter = true;
	private boolean allowAtmSwitch = true;
	private boolean allowEthernetSwitch = true;
	private boolean allowBtspiece = false;
	private boolean allowDxx = false;
	private boolean allowSmartExtention = true;
	private TransmissionArchitecture trArchit;
	private NodeBTransmissionTechnology trTech;
	private boolean voiceOverAtm;
	private boolean closerRouter = false;
	private String pieceToDropId;
	private Node<?> firstPiece;
	private Node<?> lastPiece;
	private boolean withBackUpRoute;
	private boolean disableInternalEthernetLink;
	private boolean disableE1Cable;
	private boolean isAbisRouting;
	private StringBuffer ospfRoutesUncalculated = new StringBuffer();
	private Map<String, List<Route>> ospfRoutes = new HashMap<String, List<Route>>();
	private Map<String, Set<String>> ospfNodesSameArea = new HashMap<String, Set<String>>();
	private Map<String, Map<String, List<Route>>> ospfRoutesForConcatination = new HashMap<String, Map<String, List<Route>>>();
	private Map<String, Set<String>> routerIdAreasMap = new HashMap<String, Set<String>>();;
	private List<String> cutSites = null;
	private List<String> includedNodeOrSites = new ArrayList<String>();
	private String cutLink = null;

	private Map<String, NodeInterface> nodeInterfacesMap = new HashMap<String, NodeInterface>();
	private Map<String, Map<String, NodeInterface>> mappedNodeToInterfaces = new HashMap<String, Map<String, NodeInterface>>();
	private Map<String, List<NodeInterface>> usedNodeToInterfaces = new HashMap<String, List<NodeInterface>>();
	private Map<String, List<TransmissionLink>> mappedNodesKeyToTrnasmissionLink = new HashMap<String, List<TransmissionLink>>();
	private TrafficType trafficType = TrafficType.E1;
	private int nbE1s = 0;
	private boolean addMissingInternalLinks = false;
	private float capacity = 0f;
	private Map<String, List<String>> pieceE1Cables = new HashMap<String, List<String>>();
	private Map<String, POMNodeBoard> pomNodeBoardMap = new HashMap<String, POMNodeBoard>();;

	private boolean isEthernetTraffic = true;
	private boolean applyConstraintForAbis = false;
	private boolean isUseOnlyIncludedNodeOrSites = false;
	private boolean isGetOnlyBestTrlinkBetweenTwoNodesOrSites = true;
	private boolean orSite = true;

	private int maxNbHops = 16;// Number of hops base on external link
	private int pathsLimit = 2500;

	public RoutingDataManager(RoutingGraph routingGraph, PossibleNodeType trafficNode, int tsForE1) {
		this.routingGraph = routingGraph;
		this.nodeType = trafficNode;
		this.tsForE1 = tsForE1;

		linksMap = new HashMap<String, Set<TransmissionLink>>();
	}

	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	public Site getSource() {
		return source;
	}

	public void setSource(Site source) {
		this.source = source;
	}

	public Site getDestination() {
		return destination;
	}

	public String getSourceSiteId() {
		return sourceSiteId;
	}

	public void setSourceSiteId(String sourceSiteId) {
		this.sourceSiteId = sourceSiteId;
	}

	public String getDestinationSiteId() {
		return destinationSiteId;
	}

	public void setDestinationSiteId(String destinationSiteId) {
		this.destinationSiteId = destinationSiteId;
	}

	public void setDestination(Site destination) {
		this.destination = destination;
	}

	public Node<?> getNodeSource() {
		return nodeSource;
	}

//	public void setNodeSource(Node nodeSource) {
//		this.nodeSource = nodeSource;
//		if(nodeSource == null)
//			return;
//		setSourceSiteId(nodeSource.getSite());
//		if(nodeSource instanceof Rsvp)
//		{
//			this.source = ((Rsvp) nodeSource).getRouter().get;
//		}
//		else
//		{
//			this.source = nodeSource.getSite();
//		}
//	}

	public Node<?> getNodeDestination() {
		return nodeDestination;
	}

//	public void setNodeDestination(Node nodeDestination) {
//		this.nodeDestination = nodeDestination;
//		if(nodeDestination == null)
//			return;
//		
//		setDestinationSiteId(nodeDestination.getSite());
//		if(nodeSource instanceof Rsvp)
//		{
//			this.destination = ((RsvpDestination) nodeDestination).getRouter().getSite();
//		}
//		else
//		{
//			this.destination = nodeDestination.getSite();
//		}
//	}
//	
	public RoutingGraph getRoutingGraph() {
		return routingGraph;
	}

	public void setNetworkGraph(RoutingGraph networkGraph) {
		this.routingGraph = networkGraph;
	}

	public void setLinksMap(Map<String, Set<TransmissionLink>> linksMap) {
		this.linksMap = linksMap;
	}

	public Map<String, Set<TransmissionLink>> getLinksMap() {
		return linksMap;
	}

	public int getTsForE1() {
		return tsForE1;
	}

	public void setTsForE1(int tsForE1) {
		this.tsForE1 = tsForE1;
	}

	public long getTimeLimit() {
		return timeLimit;
	}

	public void setTimeLimit(long timeLimit) {
		this.timeLimit = timeLimit;
	}

	public long getStartTime() {
		return startTime;
	}

	public void setStartTime(long startTime) {
		this.startTime = startTime;
	}

	public long getRemain() {
		return remain;
	}

	public void setRemain(long remain) {
		this.remain = remain;
	}

	public boolean isPathWithoutNode() {
		return pathWithoutNode;
	}

	public void setPathWithoutNode(boolean pathWithoutNode) {
		this.pathWithoutNode = pathWithoutNode;
	}

	public boolean isEnableDropInsert() {
		return enableDropInsert;
	}

	public void setEnableDropInsert(boolean enableDropInsert) {
		this.enableDropInsert = enableDropInsert;
	}

	public boolean isAllowRouter() {
		return allowRouter;
	}

	public void setAllowRouter(boolean allowRouter) {
		this.allowRouter = allowRouter;
	}

	public boolean isAllowAtmSwitch() {
		return allowAtmSwitch;
	}

	public void setAllowAtmSwitch(boolean allowAtmSwitch) {
		this.allowAtmSwitch = allowAtmSwitch;
	}

	public boolean isAllowEthernetSwitch() {
		return allowEthernetSwitch;
	}

	public void setAllowEthernetSwitch(boolean allowEthernetSwitch) {
		this.allowEthernetSwitch = allowEthernetSwitch;
	}

	public boolean isAllowBtspiece() {
		return allowBtspiece;
	}

	public void setAllowBtspiece(boolean allowBtspiece) {
		this.allowBtspiece = allowBtspiece;
	}

	public boolean isAllowDxx() {
		return allowDxx;
	}

	public void setAllowDxx(boolean allowDxx) {
		this.allowDxx = allowDxx;
	}

	public boolean isAllowSmartExtention() {
		return allowSmartExtention;
	}

	public void setAllowSmartExtention(boolean allowSmartExtention) {
		this.allowSmartExtention = allowSmartExtention;
	}

	public void setRoutingGraph(RoutingGraph routingGraph) {
		this.routingGraph = routingGraph;
	}

	public TransmissionArchitecture getTrArchit() {
		return trArchit;
	}

	public void setTrArchit(TransmissionArchitecture trArchit) {
		this.trArchit = trArchit;
	}

	public NodeBTransmissionTechnology getTrTech() {
		return trTech;
	}

	public void setTrTech(NodeBTransmissionTechnology trTech) {
		this.trTech = trTech;
	}

	public boolean isVoiceOverAtm() {
		return voiceOverAtm;
	}

	public void setVoiceOverAtm(boolean voiceOverAtm) {
		this.voiceOverAtm = voiceOverAtm;
	}

	public boolean isCloserRouter() {
		return closerRouter;
	}

	public void setCloserRouter(boolean closerRouter) {
		this.closerRouter = closerRouter;
	}

	public String getPieceToDropId() {
		return pieceToDropId;
	}

	public void setPieceToDropId(String pieceToDropId) {
		this.pieceToDropId = pieceToDropId;
	}

	public Node getFirstPiece() {
		return firstPiece;
	}

	public void setFirstPiece(Node firstPiece) {
		this.firstPiece = firstPiece;
	}

	public Node getLastPiece() {
		return lastPiece;
	}

	public void setLastPiece(Node destinationPiece) {
		this.lastPiece = destinationPiece;
	}

	public boolean isWithBackUpRoute() {
		return withBackUpRoute;
	}

	public void setWithBackUpRoute(boolean withBackUpRoute) {
		this.withBackUpRoute = withBackUpRoute;
	}

	public boolean isMPLS() {
		if (trArchit != null)
			if ((getTrArchit() == TransmissionArchitecture.VOICE_OVER_LEGACY && !isVoiceOverAtm())
					|| getTrArchit() == TransmissionArchitecture.ALL_OVER_MPLS) {
				return true;
			}
		return false;
	}

	public boolean isDisableInternalEthernetLink() {
		return disableInternalEthernetLink;
	}

	public void setDisableInternalEthernetLink(boolean disableInternalEthernetLink) {
		this.disableInternalEthernetLink = disableInternalEthernetLink;
	}

	public boolean isDisableE1Cable() {
		return disableE1Cable;
	}

	public void setDisableE1Cable(boolean disableE1Cable) {
		this.disableE1Cable = disableE1Cable;
	}

	public boolean isAbisRouting() {
		return isAbisRouting;
	}

	public void setAbisRouting(boolean isAbisRouting) {
		this.isAbisRouting = isAbisRouting;
	}

	public StringBuffer getOspfRoutesUncalculated() {
		return ospfRoutesUncalculated;
	}

	public void setOspfRoutesUncalculated(StringBuffer ospfRoutesUncalculated) {
		this.ospfRoutesUncalculated = ospfRoutesUncalculated;
	}

	/**
	 * Initialize parameters to enable/disable some of nodes
	 */
	public void checkRoutingType() {

		if (getNodeType() == PossibleNodeType.CircuitTraffic) {
			setAllowSmartExtention(false);
			setAllowDxx(false);
			setAllowBtspiece(false);
			setAllowRouter(true);
			setAllowEthernetSwitch(true);
			setDisableInternalEthernetLink(false);
			setEthernetTraffic(true);
			if (getTransmissionMode() != null && getTransmissionMode() == TransmissionMode.E1)
				setEthernetTraffic(false);
		} else if (getNodeType() == PossibleNodeType.Router) {
			setAllowSmartExtention(false);
			setAllowAtmSwitch(false);
			setAllowDxx(false);
			setAllowBtspiece(false);
		} else if (getNodeType() == PossibleNodeType.BTS) {
			if (isEnableDropInsert()) {
				if (getRemain() == 0)
					setAllowBtspiece(false);
				else
					setAllowBtspiece(true);
			}
		}

		if (getNodeType() != PossibleNodeType.Router)
			if (getTrArchit() == TransmissionArchitecture.ALL_OVER_LEGACY) {
				if (getTrTech() == NodeBTransmissionTechnology.ATM) {
					setDisableInternalEthernetLink(true);
					setEthernetTraffic(false);
					/*
					 * setAllowRouter(false); setAllowEthernetSwitch(false);
					 */
					setAllowSmartExtention(false);
				} else if (getTrTech() == NodeBTransmissionTechnology.Ethernet) {
					setAllowAtmSwitch(false);
					setDisableE1Cable(true);
					setEthernetTraffic(true);
				} else if (getTrTech() == NodeBTransmissionTechnology.ATM_Ethernet) {
					if (isVoiceOverAtm()) {
						setDisableInternalEthernetLink(true);
						setEthernetTraffic(false);
						setAllowRouter(false);
						setAllowEthernetSwitch(false);
					} else {
						setDisableE1Cable(true);
						setAllowAtmSwitch(false);
					}
				}
				if (getNodeType() == PossibleNodeType.BTS) {
					// setDisableInternalEthernetLink(true);
					/*
					 * setAllowRouter(false); setAllowEthernetSwitch(false);
					 */
					setAllowSmartExtention(false);
					setEthernetTraffic(false);
				} else if (getNodeType() == PossibleNodeType.MiscTraffic
						&& getTrTech() == NodeBTransmissionTechnology.Ethernet) {
					setDisableInternalEthernetLink(false);
					setDisableE1Cable(true);
				}
			} else if (getTrArchit() == TransmissionArchitecture.ALL_OVER_MPLS) {

				if (getTrTech() == NodeBTransmissionTechnology.ATM) {
					setDisableInternalEthernetLink(true);
					setEthernetTraffic(false);
					setAllowRouter(true);
					setAllowEthernetSwitch(true);
				}

				if (getNodeType() == PossibleNodeType.BTS) {
					setDisableInternalEthernetLink(true);
					setEthernetTraffic(false);
					setAllowRouter(true);
					setAllowEthernetSwitch(true);
					setAllowSmartExtention(true);
				}

				if (getTrTech() == NodeBTransmissionTechnology.ATM_Ethernet) {
					if (isVoiceOverAtm()) {
						setDisableInternalEthernetLink(true);
						setEthernetTraffic(false);
						setAllowRouter(true);
						setAllowEthernetSwitch(true);
					} else {
						setDisableE1Cable(true);
						setAllowAtmSwitch(true);
						setEthernetTraffic(true);
					}
				}

				if (getTrTech() == NodeBTransmissionTechnology.Ethernet) {
					setDisableE1Cable(true);
					setAllowAtmSwitch(false);
					setEthernetTraffic(true);
				}

			} else if (getTrArchit() == TransmissionArchitecture.VOICE_OVER_LEGACY) {
				if (isVoiceOverAtm()) {
					setDisableInternalEthernetLink(true);
					setEthernetTraffic(false);
					/*
					 * setAllowRouter(false); setAllowEthernetSwitch(false);
					 */
					setAllowSmartExtention(false);
				} else {
					setDisableE1Cable(true);
					setAllowAtmSwitch(false);
					setEthernetTraffic(true);
				}
			} else if (getTrArchit() == TransmissionArchitecture.NONVOICE_OVER_ETHERNET) {
				if (getTrTech() == NodeBTransmissionTechnology.Ethernet) {
					setDisableE1Cable(true);
					setAllowAtmSwitch(false);
					setEthernetTraffic(true);
				}
			}
	}

	public Map<String, List<Route>> getOspfRoutes() {
		return ospfRoutes;
	}

	public void setOspfRoutes(Map<String, List<Route>> ospfRoutes) {
		this.ospfRoutes = ospfRoutes;
	}

	public Map<String, Set<String>> getOspfNodesSameArea() {
		return ospfNodesSameArea;
	}

	public void addRoutesForSameAreas(String sourceId, Set<String> routers) {
		ospfNodesSameArea.put(sourceId, routers);
	}

	public Map<String, Map<String, List<Route>>> getOspfRoutesForConcatination() {
		return ospfRoutesForConcatination;
	}

	public void setOspfRoutesForConcatination(Map<String, Map<String, List<Route>>> ospfRoutesForConcatination) {
		this.ospfRoutesForConcatination = ospfRoutesForConcatination;
	}

	public void addOspfRouteForConcatination(String sourceId, String destinationId, List<Route> routes) {
		Map<String, List<Route>> routesMap = ospfRoutesForConcatination.get(sourceId);
		if (routesMap == null) {
			routesMap = new HashMap<String, List<Route>>();
			ospfRoutesForConcatination.put(sourceId, routesMap);
		}
		routesMap.put(destinationId, routes);
	}

	public Map<String, Set<String>> getRouterIdAreasMap() {
		return routerIdAreasMap;
	}

	public void setRouterIdAreasMap(Map<String, Set<String>> routerIdAreasMap) {
		this.routerIdAreasMap = routerIdAreasMap;
	}

	public Set<TransmissionLink> getLinks(String element1, String element2) {

		String key = element1 + "-" + element2;

		if (element1.compareTo(element2) > 0)
			key = element2 + "-" + element1;

		return linksMap.get(key);
	}

	public boolean isApplyConstraint() {
		if ((nodeType == PossibleNodeType.MiscTraffic || nodeType == PossibleNodeType.CircuitTraffic
				|| nodeType == PossibleNodeType.BTS || nodeType == PossibleNodeType.NodeB) && !isAbisRouting)
			return true;
		return false;
	}

	public List<String> getCutSites() {
		return cutSites;
	}

	public void setCutSites(List<String> cutSites) {
		this.cutSites = cutSites;
	}

	public List<String> getIncludedNodeOrSites() {
		return includedNodeOrSites;
	}

	public void setIncludedNodeOrSites(List<String> includedSites) {
		this.includedNodeOrSites = includedSites;
	}

	public String getCutLink() {
		return cutLink;
	}

	public void setCutLink(String cutLink) {
		this.cutLink = cutLink;
	}

	public void mapNodeToInterfaces(String nodeId, NodeInterface nodeInterface) {
		Map<String, NodeInterface> nodeInterfaces = mappedNodeToInterfaces.get(nodeId);
		if (nodeInterfaces == null) {
			nodeInterfaces = new HashMap<String, NodeInterface>();
			mappedNodeToInterfaces.put(nodeId, nodeInterfaces);
		}
		NodeInterface oldInterface = nodeInterfaces.get(nodeInterface.getInterfaceName());
		if (oldInterface == null)
			nodeInterfaces.put(nodeInterface.getInterfaceName(), nodeInterface);
		else {
			if (oldInterface.getId() == null)
				nodeInterfaces.put(nodeInterface.getInterfaceName(), nodeInterface);
		}
	}

	public void mapNodeToInterfaces(String nodeId, List<NodeInterface> interfaces) {
		Map<String, NodeInterface> nodeInterfaces = mappedNodeToInterfaces.get(nodeId);
		if (nodeInterfaces == null) {
			nodeInterfaces = new HashMap<String, NodeInterface>();
			mappedNodeToInterfaces.put(nodeId, nodeInterfaces);
		}
		for (NodeInterface nodeInterface : interfaces) {
			nodeInterfaces.put(nodeInterface.getInterfaceName(), nodeInterface);
		}
	}

	/*
	 * public void setInterfaceStatusToUnUsed(String nodeId, NodeInterface
	 * nodeInterface) { List<NodeInterface> nodeInterfaces =
	 * usedNodeToInterfaces.get(nodeId); if(nodeInterfaces != null) {
	 * nodeInterfaces.remove(nodeInterface);
	 * 
	 * mapNodeToInterfaces(nodeId, nodeInterface); } }
	 * 
	 * public void setInterfaceStatusToUsed(String nodeId, NodeInterface
	 * nodeInterface) { List<NodeInterface> nodeInterfaces =
	 * usedNodeToInterfaces.get(nodeId); if(nodeInterfaces == null) { nodeInterfaces
	 * = new ArrayList<NodeInterface>(); usedNodeToInterfaces.put(nodeId,
	 * nodeInterfaces); } nodeInterfaces.add(nodeInterface);
	 * 
	 * Map<String, NodeInterface> currentNodeInterfaces =
	 * mappedNodeToInterfaces.get(nodeId); if(currentNodeInterfaces != null) {
	 * currentNodeInterfaces.remove(nodeInterface.getInterfaceName()); } }
	 */

	public void mapNodesKeyToInternalLink(String node1Id, String node2Id, TransmissionLink transmissionLink) {
		String key = node1Id + "-" + node2Id;
		List<TransmissionLink> internalLink = mappedNodesKeyToTrnasmissionLink.get(key);
		if (internalLink == null) {
			internalLink = new ArrayList<TransmissionLink>();
			mappedNodesKeyToTrnasmissionLink.put(key, internalLink);
		}
		internalLink.add(transmissionLink);
	}

	public void removeMappingNodesKeyFromInternalLink(String node1Id, String node2Id,
			TransmissionLink transmissionLink) {
		String key1 = node1Id + "-" + node2Id;
		String key2 = node2Id + "-" + node1Id;
		List<TransmissionLink> internalLink = mappedNodesKeyToTrnasmissionLink.get(key1);
		if (internalLink != null) {
			internalLink.remove(transmissionLink);
		}
		internalLink = mappedNodesKeyToTrnasmissionLink.get(key2);
		if (internalLink != null) {
			internalLink.remove(transmissionLink);
		}
	}

	public List<TransmissionLink> getInternalLinkByNodesKey(String node1Id, String node2Id) {
		String key1 = node1Id + "-" + node2Id;
		String key2 = node2Id + "-" + node1Id;
		List<TransmissionLink> internalLink = mappedNodesKeyToTrnasmissionLink.get(key1);
		if (internalLink == null)
			internalLink = mappedNodesKeyToTrnasmissionLink.get(key2);
		return internalLink;
	}

	public List<NodeInterface> getNodeInterfaces(String nodeId) {
		Map<String, NodeInterface> interfacesMap = mappedNodeToInterfaces.get(nodeId);
		if (interfacesMap != null) {
			Collection<NodeInterface> interfaces = interfacesMap.values();
			if (interfaces != null) {
				return new ArrayList<NodeInterface>(interfaces);
			}
		}
		return null;
	}

	public void setNodeInterfaces(Map<String, Map<String, NodeInterface>> mappedNodeToInterfaces) {
		this.mappedNodeToInterfaces = mappedNodeToInterfaces;
	}

	public Map<String, List<NodeInterface>> getUsedInterfaces() {
		return usedNodeToInterfaces;
	}

	public TrafficType getTrafficType() {
		return trafficType;
	}

	public void setTrafficType(TrafficType trafficType) {
		this.trafficType = trafficType;
	}

	public int getNbE1s() {
		return nbE1s;
	}

	public void setNbE1s(int nbE1s) {
		this.nbE1s = nbE1s;
	}

	public boolean isAddMissingInternalLinks() {
		return addMissingInternalLinks;
	}

	public void setAddMissingInternalLinks(boolean addMissingInternalLinks) {
		this.addMissingInternalLinks = addMissingInternalLinks;
	}

	public Map<String, NodeInterface> getNodeInterfacesMap() {
		return nodeInterfacesMap;
	}

	public void setNodeInterfacesMap(Map<String, NodeInterface> nodeInterfacesMap) {
		this.nodeInterfacesMap = nodeInterfacesMap;
	}

	public void addNodeInterfaceToMap(NodeInterface nodeInterface) {
		nodeInterfacesMap.put(nodeInterface.getId(), nodeInterface);
	}

	public float getCapacity() {
		return capacity;
	}

	public void setCapacity(float capacity) {
		this.capacity = capacity;
	}

	public void addE1CableToPiece(String pieceId, String linkId) {
		List<String> cables = pieceE1Cables.get(pieceId);
		if (cables == null) {
			cables = new ArrayList<String>();
			pieceE1Cables.put(pieceId, cables);
		}
		if (linkId != null) {
			cables.add(linkId);
		}
	}

	public void addE1CablesToPiece(String pieceId, List<String> linkIds) {
		List<String> cables = pieceE1Cables.get(pieceId);
		if (cables == null) {
			cables = new ArrayList<String>();
			pieceE1Cables.put(pieceId, cables);
		}
		if (linkIds != null) {
			cables.addAll(linkIds);
		}
	}

	public Map<String, List<String>> getPieceE1CablesMap() {
		return pieceE1Cables;
	}

	public List<String> getUsedE1CablesBySourcePiece(String pieceId) {
		List<String> cables = pieceE1Cables.get(pieceId);
		if (cables == null) {
			cables = new ArrayList<String>();
			pieceE1Cables.put(pieceId, cables);
		}
		return cables;
	}

	public List<String> getUsedE1Cables() {
		List<String> cables = new ArrayList<String>();
		for (List<String> oList : pieceE1Cables.values()) {
			cables.addAll(oList);
		}
		return cables;
	}

	public Map<String, POMNodeBoard> getPomNodeBoardMap() {
		return pomNodeBoardMap;
	}

	public void setPomNodeBoardMap(Map<String, POMNodeBoard> pomNodeBoardMap) {
		this.pomNodeBoardMap = pomNodeBoardMap;
	}

	public boolean isEthernetTraffic() {
		return isEthernetTraffic;
	}

	public void setEthernetTraffic(boolean isEthernetTraffic) {
		this.isEthernetTraffic = isEthernetTraffic;
	}

	public boolean isApplyConstraintForAbis() {
		return applyConstraintForAbis;
	}

	public void setApplyConstraintForAbis(boolean applyConstraintForAbis) {
		this.applyConstraintForAbis = applyConstraintForAbis;
	}

	public boolean isUseOnlyIncludedNodeOrSites() {
		return isUseOnlyIncludedNodeOrSites;
	}

	public void setUseOnlyIncludedNodeOrSites(boolean isLambdaRoute) {
		this.isUseOnlyIncludedNodeOrSites = isLambdaRoute;
	}

	public TransmissionMode getTransmissionMode() {
		return transmissionMode;
	}

	public void setTransmissionMode(TransmissionMode transmissionMode) {
		this.transmissionMode = transmissionMode;
	}

	public boolean isOrSites() {
		return orSite;
	}

	public void setOrSites(boolean orSite) {
		this.orSite = orSite;
	}

	public int getMaxNbHops() {
		return maxNbHops;
	}

	public void setMaxNbHops(int maxNbHops) {
		this.maxNbHops = maxNbHops;
	}

	public int getPathsLimit() {
		return pathsLimit;
	}

	public void setPathsLimit(int pathsLimit) {
		this.pathsLimit = pathsLimit;
	}

	public boolean isGetOnlyBestTrlinkBetweenTwoNodesOrSites() {
		return isGetOnlyBestTrlinkBetweenTwoNodesOrSites;
	}

	public void setGetOnlyBestTrlinkBetweenTwoNodesOrSites(boolean isGetOnlyBestTrlinkBetweenTwoNodesOrSites) {
		this.isGetOnlyBestTrlinkBetweenTwoNodesOrSites = isGetOnlyBestTrlinkBetweenTwoNodesOrSites;
	}
}
