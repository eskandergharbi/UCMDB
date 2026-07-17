package com.nettom.ace.ucmdb.domain.model.failure;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.UserTypes.FailureLevel;
import com.nettom.ace.ucmdb.domain.model.UserTypes.FailuresCategory;
import com.nettom.ace.ucmdb.domain.model.network.Route;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvBoard;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;

public class ElementFailureImpactAnalysisDP {
	// I might remove the element value if I see that it is not used
	// element id -> element
	private Map<String, InvSite> failedSites = new HashMap<String, InvSite>();
	private Map<String, InvNode> failedNodes = new HashMap<String, InvNode>();
	private Map<String, InvTransmissionLink> failedLinks = new HashMap<String, InvTransmissionLink>();
	private Map<String, InvBoard> failedBoards = new HashMap<String, InvBoard>();
	private Map<String, InvNodeInterface> failedNodeInterfaces = new HashMap<String, InvNodeInterface>();

	// affected links according to element failure
	// element id -> set of trLink Ids
	private Map<String, Set<String>> affectedLinksBySiteFailure = new HashMap<String, Set<String>>();
	private Map<String, Set<String>> affectedLinksByNEFailure = new HashMap<String, Set<String>>();
	private Map<String, Set<String>> affectedLinksByBoardFailure = new HashMap<String, Set<String>>();
	private Map<String, Set<String>> affectedLinksByNodeInterfaceFailure = new HashMap<String, Set<String>>();

	// failure input passed
	private ElementFailureInput elementFailureInput;

	// element id -> traffic id -> failure level
	private Map<String, Map<String, FailureLevel>> affectedTrafficsBySiteFailure = new HashMap<String, Map<String,FailureLevel>>();
	private Map<String, Map<String, FailureLevel>> affectedTrafficsByTrLinkFailure = new HashMap<String, Map<String,FailureLevel>>();
	private Map<String, Map<String, FailureLevel>> affectedTrafficsByNEFailure = new HashMap<String, Map<String,FailureLevel>>();
	private Map<String, Map<String, FailureLevel>> affectedTrafficsByBoardFailure = new HashMap<String, Map<String,FailureLevel>>();
	private Map<String, Map<String, FailureLevel>> affectedTrafficsByNodeInterfaceFailure = new HashMap<String, Map<String,FailureLevel>>();

	// link id -> set of Dimension Nodes Ids
	private Map<String, Set<String>> dimensionNodesPerLink = new HashMap<String, Set<String>>();

	// dimension node id -> dimension node
	private Map<String, TelecomNodeBean<?>> trafficPerDimNode = new HashMap<String, TelecomNodeBean<?>>();
	// traffic id -> element id -> failure category
	private Map<String, Map<String, FailuresCategory>> elementsAffectingTraffic = new HashMap<String, Map<String,FailuresCategory>>();
	// node id -> routes
	private Map<String, List<Route>> routesPerNode = new HashMap<String, List<Route>>();

	// Transmission links that carry traffic for analyzed service routes
	// set of links Ids
	private Set<String> serviceDependentLinks = new HashSet<String>();

	// Network elements (nodes, sites, etc.) used by analyzed service routes
	// node id -> node
	private Map<String, InvNode> serviceDependentNEs = new HashMap<String, InvNode>();

	private Set<String> topologyDependentLinks = new HashSet<String>();
	private Set<String> topologyDependentNEs = new HashSet<String>();

	// it is just when we want to group all failures together in one place
	// To be Reviewed if we need it or not because of redundant data
	// (data already exists in the affected traffics by X failure)
	// traffic id -> failure status
	private Map<String, FailureLevel> trafficFailureStatus = new HashMap<String, FailureLevel>();
	
	// affected nodes that are at the end of some routes
	// node id -> node
	private Map<String, TelecomNodeBean<?>> affectedDestinationNode;
	
	// piece ID -> site ID
	private Map<String, String> pieceMappedToSiteFailure;
	
	// piece ID -> link id
	private Map<String, String> pieceMappedToLinkFailure;

	public ElementFailureImpactAnalysisDP() {
	}

	public ElementFailureImpactAnalysisDP(ElementFailureInput elementFailureInput) {
		this.setElementFailureInput(elementFailureInput);
	}

	public Map<String, InvSite> getFailedSites() {
		return failedSites;
	}

	public void setFailedSites(Map<String, InvSite> failedSites) {
		this.failedSites = failedSites;
	}

	public Map<String, InvNode> getFailedNodes() {
		return failedNodes;
	}

	public void setFailedNodes(Map<String, InvNode> failedNodes) {
		this.failedNodes = failedNodes;
	}

	public Map<String, InvTransmissionLink> getFailedLinks() {
		return failedLinks;
	}

	public void setFailedLinks(Map<String, InvTransmissionLink> failedLinks) {
		this.failedLinks = failedLinks;
	}

	public Map<String, InvBoard> getFailedBoards() {
		return failedBoards;
	}

	public void setFailedBoards(Map<String, InvBoard> failedBoards) {
		this.failedBoards = failedBoards;
	}

	public Map<String, InvNodeInterface> getFailedNodeInterfaces() {
		return failedNodeInterfaces;
	}

	public void setFailedNodeInterfaces(Map<String, InvNodeInterface> failedNodeInterfaces) {
		this.failedNodeInterfaces = failedNodeInterfaces;
	}

	public Map<String, Set<String>> getAffectedLinksBySiteFailure() {
		return affectedLinksBySiteFailure;
	}

	public void setAffectedLinksBySiteFailure(Map<String, Set<String>> affectedLinksBySiteFailure) {
		this.affectedLinksBySiteFailure = affectedLinksBySiteFailure;
	}

	public Map<String, Set<String>> getAffectedLinksByNEFailure() {
		return affectedLinksByNEFailure;
	}

	public void setAffectedLinksByNEFailure(Map<String, Set<String>> affectedLinksByNEFailure) {
		this.affectedLinksByNEFailure = affectedLinksByNEFailure;
	}

	public Map<String, Set<String>> getAffectedLinksByBoardFailure() {
		return affectedLinksByBoardFailure;
	}

	public void setAffectedLinksByBoardFailure(Map<String, Set<String>> affectedLinksByBoardFailure) {
		this.affectedLinksByBoardFailure = affectedLinksByBoardFailure;
	}

	public Map<String, Set<String>> getAffectedLinksByNodeInterfaceFailure() {
		return affectedLinksByNodeInterfaceFailure;
	}

	public void setAffectedLinksByNodeInterfaceFailure(Map<String, Set<String>> affectedLinksByNodeInterfaceFailure) {
		this.affectedLinksByNodeInterfaceFailure = affectedLinksByNodeInterfaceFailure;
	}

	public ElementFailureInput getElementFailureInput() {
		return elementFailureInput;
	}

	public void setElementFailureInput(ElementFailureInput elementFailureInput) {
		this.elementFailureInput = elementFailureInput;
	}

	public Map<String, Map<String, FailureLevel>> getAffectedTrafficsBySiteFailure() {
		return affectedTrafficsBySiteFailure;
	}

	public void setAffectedTrafficsBySiteFailure(Map<String, Map<String, FailureLevel>> affectedTrafficsBySiteFailure) {
		this.affectedTrafficsBySiteFailure = affectedTrafficsBySiteFailure;
	}

	public Map<String, Map<String, FailureLevel>> getAffectedTrafficsByTrLinkFailure() {
		return affectedTrafficsByTrLinkFailure;
	}

	public void setAffectedTrafficsByTrLinkFailure(
			Map<String, Map<String, FailureLevel>> affectedTrafficsByTrLinkFailure) {
		this.affectedTrafficsByTrLinkFailure = affectedTrafficsByTrLinkFailure;
	}

	public Map<String, Map<String, FailureLevel>> getAffectedTrafficsByNEFailure() {
		return affectedTrafficsByNEFailure;
	}

	public void setAffectedTrafficsByNEFailure(Map<String, Map<String, FailureLevel>> affectedTrafficsByNEFailure) {
		this.affectedTrafficsByNEFailure = affectedTrafficsByNEFailure;
	}

	public Map<String, Map<String, FailureLevel>> getAffectedTrafficsByBoardFailure() {
		return affectedTrafficsByBoardFailure;
	}

	public void setAffectedTrafficsByBoardFailure(
			Map<String, Map<String, FailureLevel>> affectedTrafficsByBoardFailure) {
		this.affectedTrafficsByBoardFailure = affectedTrafficsByBoardFailure;
	}

	public Map<String, Map<String, FailureLevel>> getAffectedTrafficsByNodeInterfaceFailure() {
		return affectedTrafficsByNodeInterfaceFailure;
	}

	public void setAffectedTrafficsByNodeInterfaceFailure(
			Map<String, Map<String, FailureLevel>> affectedTrafficsByNodeInterfaceFailure) {
		this.affectedTrafficsByNodeInterfaceFailure = affectedTrafficsByNodeInterfaceFailure;
	}

	public Map<String, Set<String>> getDimensionNodesPerLink() {
		return dimensionNodesPerLink;
	}

	public void setDimensionNodesPerLink(Map<String, Set<String>> dimensionNodesPerLink) {
		this.dimensionNodesPerLink = dimensionNodesPerLink;
	}

	public Map<String, TelecomNodeBean<?>> getTrafficPerDimNode() {
		return trafficPerDimNode;
	}

	public void setTrafficPerDimNode(Map<String, TelecomNodeBean<?>> trafficPerDimNode) {
		this.trafficPerDimNode = trafficPerDimNode;
	}

	public Map<String, Map<String, FailuresCategory>> getElementsAffectingTraffic() {
		return elementsAffectingTraffic;
	}

	public void setElementsAffectingTraffic(Map<String, Map<String, FailuresCategory>> elementsAffectingTraffic) {
		this.elementsAffectingTraffic = elementsAffectingTraffic;
	}

	public Map<String, List<Route>> getRoutesPerNode() {
		return routesPerNode;
	}

	public void setRoutesPerNode(Map<String, List<Route>> routesPerNode) {
		this.routesPerNode = routesPerNode;
	}

	public Set<String> getServiceDependentLinks() {
		return serviceDependentLinks;
	}

	public void setServiceDependentLinks(Set<String> serviceDependentLinks) {
		this.serviceDependentLinks = serviceDependentLinks;
	}

	public Map<String, FailureLevel> getTrafficFailureStatus() {
		return trafficFailureStatus;
	}

	public void setTrafficFailureStatus(Map<String, FailureLevel> trafficFailureStatus) {
		this.trafficFailureStatus = trafficFailureStatus;
	}

	public Map<String, InvNode> getServiceDependentNEs() {
		return serviceDependentNEs;
	}

	public void setServiceDependentNEs(Map<String, InvNode> serviceDependentNEs) {
		this.serviceDependentNEs = serviceDependentNEs;
	}

	public Set<String> getTopologyDependentLinks() {
		return topologyDependentLinks;
	}

	public void setTopologyDependentLinks(Set<String> topologyDependentLinks) {
		this.topologyDependentLinks = topologyDependentLinks;
	}

	public Set<String> getTopologyDependentNEs() {
		return topologyDependentNEs;
	}

	public void setTopologyDependentNEs(Set<String> topologyDependentNEs) {
		this.topologyDependentNEs = topologyDependentNEs;
	}

	public Map<String, TelecomNodeBean<?>> getAffectedDestinationNode() {
		return affectedDestinationNode;
	}
	public void setAffectedDestinationNode(Map<String, TelecomNodeBean<?>> affectedDestinationNode) {
		this.affectedDestinationNode = affectedDestinationNode;
	}
	
	public Map<String, String> getPieceMappedToSiteFailure() {
	    return pieceMappedToSiteFailure;
    }

	public void setPieceMappedToSiteFailure(Map<String, String> pieceMappedToSiteFailure) {
	    this.pieceMappedToSiteFailure = pieceMappedToSiteFailure;
    }

	public Map<String, String> getPieceMappedToLinkFailure() {
	    return pieceMappedToLinkFailure;
    }

	public void setPieceMappedToLinkFailure(Map<String, String> pieceMappedToLinkFailure) {
	    this.pieceMappedToLinkFailure = pieceMappedToLinkFailure;
    }
}
