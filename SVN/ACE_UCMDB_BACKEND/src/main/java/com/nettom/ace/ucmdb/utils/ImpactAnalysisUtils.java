package com.nettom.ace.ucmdb.utils;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.FailureLevel;
import com.nettom.ace.ucmdb.domain.model.UserTypes.FailuresCategory;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.UserDemandsTrafficTypes;
import com.nettom.ace.ucmdb.domain.model.network.Circuit;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTrafficDestination;
import com.nettom.ace.ucmdb.domain.model.network.Route;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.gsm.BtsPiece;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvInterfaceAssociation;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.service.VersionService;

// this class serves as a util class for the impact analysis of the failure of an element
// (node, site, node interface, board, transmission link)
public class ImpactAnalysisUtils {

	public static PossibleNodeType getPieceType(TelecomNodeBean<?> piece) {
		if (piece instanceof CircuitTrafficDestination) {
			CircuitTrafficDestination circuitBean = (CircuitTrafficDestination) piece;
			return circuitBean.getNodeType();
		}
		if (piece instanceof Circuit) {
			Circuit circuitBean = (Circuit) piece;
			return circuitBean.getNodeType();
		}
		return piece.getNeType();
	}

	public static String getFormatedServiceId(String id) {
		if (id == null)
			return null;
		if (id.contains("_" + UserDemandsTrafficTypes.BESTEFFORT.toString())) {
			return id.replace("_" + UserDemandsTrafficTypes.BESTEFFORT.toString(), "");
		}
		if (id.contains("_" + UserDemandsTrafficTypes.CONTROL.toString())) {
			return id.replace("_" + UserDemandsTrafficTypes.CONTROL.toString(), "");
		}
		if (id.contains("_" + UserDemandsTrafficTypes.REALTIME.toString())) {
			return id.replace("_" + UserDemandsTrafficTypes.REALTIME.toString(), "");
		}
		return id;
	}

	// return the count of affected traffics by node type
	public static Map<String, Integer> generateAffectedTrafficsCounter(Map<String, TelecomNodeBean<?>> pieces) {
		Map<PossibleNodeType, Set<String>> nodesPerTypeMap = new HashMap<PossibleNodeType, Set<String>>();

		Set<String> sites = new HashSet<>();
		for (TelecomNodeBean<?> piece : pieces.values()) {
			sites.add(piece.getSite());

			// getting the node type and parent node (id)
			PossibleNodeType nodeType = null;
			String parentNode = null;

			if (piece instanceof BtsPiece) {
				BtsPiece btspiece = (BtsPiece) piece;
				nodeType = PossibleNodeType.BTS;
				parentNode = btspiece.getBts();
			} else if (piece instanceof Circuit) {
				Circuit circuit = (Circuit) piece;
				nodeType = circuit.getNodeType();
				parentNode = circuit.getNodeId();
			} else if (piece instanceof CircuitTraffic) {
				CircuitTraffic circuitTraffic = (CircuitTraffic) piece;
				nodeType = circuitTraffic.getNeType();
				parentNode = circuitTraffic.getId();
			}

			// if found. we store it
			if (nodeType != null && parentNode != null) {
				Set<String> nodesPerType = nodesPerTypeMap.get(nodeType);
				if (nodesPerType == null) {
					nodesPerType = new HashSet<String>();
					nodesPerTypeMap.put(nodeType, nodesPerType);
				}
				nodesPerType.add(parentNode);
			}
		}

		// count for each type
		Map<String, Integer> trafficsCounter = new HashMap<String, Integer>();
		for (Entry<PossibleNodeType, Set<String>> e : nodesPerTypeMap.entrySet())
			trafficsCounter.put(e.getKey().toString(), e.getValue().size());

		// we add count for site type
		trafficsCounter.put("Site", sites.size());
		return trafficsCounter;
	}

	// seeing if we have none status among the list
	private static boolean considerNullStatus(List<NetStatus> netStatuses) {
		if (netStatuses == null)
			return true;
		for (NetStatus netStatus : netStatuses)
			if (netStatus.getId() == null)
				return true;
		return false;
	}

	// either full failure or partial failure
	public static FailureLevel getFailureLevel(List<Route> routes, Map<String, FailuresCategory> elements,
			List<NetStatus> listStatus, String versionId, VersionService versionService) {
		// check if we have none status
		boolean hasNoneStatus = considerNullStatus(listStatus);
		FailureLevel failureLevel = FailureLevel.Full;
		for (Route route : routes) {
			// if the route doesn't fully fail on element failure, then it is a partial
			// failures
			if (!checkIfRouteFailOnElementFailure(route, elements, hasNoneStatus, listStatus, versionId,
					versionService)) {
				failureLevel = FailureLevel.Partial;
			}
		}
		return failureLevel;
	}

	// we check if the route fail fully on an element failure
	private static boolean checkIfRouteFailOnElementFailure(Route route, Map<String, FailuresCategory> elements,
			boolean hasNoneStatus, List<NetStatus> listStatus, String versionId, VersionService versionService) {
		Set<String> links = new HashSet<String>();

		for (TransmissionLink link : route.getRouteTrLinks()) {
			if (link != null) {
				// fails if: net status is null and we have none status
				// or if the net status of the link is among the selected net statuses
				if ((link.getNetStatus() == null && hasNoneStatus))
					return true;
				for (NetStatus netStatus : listStatus) {
					if (netStatus.getId().equals(link.getNetStatus()))
						return true;
				}
				// otherwise we add the link for another check later
				links.add(link.getId());
			}
		}

		for (String id : elements.keySet()) {
			TransmissionLink link = versionService.getTrLink(versionId, id);
			FailuresCategory failuresCategory = elements.get(id);
			// check if the failure is of transmission link
			if (failuresCategory.equals(FailuresCategory.TRANSMISSIONLINK)) {
				// if the link list contains the link, we check for the protection link
				if (links.contains(id)) {
					String protectionLinkId = getProtectionTrLinkId(link.getNodeInterface1Id(), versionId,
							versionService);
					if (protectionLinkId == null)
						protectionLinkId = getProtectionTrLinkId(link.getNodeInterface2Id(), versionId, versionService);

					if (protectionLinkId != null && !links.contains(protectionLinkId))
						return false;
					return true;
				}
			}
		}

		return false;
	}

	// note this was in the port protection utils, in case that was implemented we
	// should move it there
	private static String getProtectionTrLinkId(String nodeInterfaceId, String versionId,
			VersionService versionService) {
		InvNodeInterface nodeInterface = versionService.getInvNodeInterface(versionId, nodeInterfaceId);
		if (nodeInterface == null)
			return null;
		List<InvInterfaceAssociation> interfaceAssociations = versionService
				.findInterfaceAssociationsByNodId(nodeInterface.getNodeId(), versionId);
		for (InvInterfaceAssociation interfaceAssociation : interfaceAssociations) {
			// main one
			if (interfaceAssociation.getMainInterfaceKey() != null
					&& interfaceAssociation.getMainInterfaceKey().equals(nodeInterface.getKey()))
				return nodeInterface.getFirstLinkId();
			// associated one
			if (interfaceAssociation.getAssociatedInterfaceKey() != null
					&& interfaceAssociation.getMainInterfaceKey().equals(nodeInterface.getKey()))
				return null;
		}

		return null;
	}

	public static String getVlan(TelecomNodeBean<?> piece) {
		String vlan = null;
		if (piece instanceof BtsPiece) {
			BtsPiece pieceBean = (BtsPiece) piece;
			vlan = pieceBean.getVlan() == null ? null : pieceBean.getVlan() + "";
		} else if (piece instanceof Circuit) {
			vlan = ((Circuit) piece).getVlan() == null ? null : ((Circuit) piece).getVlan().toString();
		} else if (piece instanceof CircuitTraffic) {
			vlan = ((CircuitTraffic) piece).getVlan() == null ? null : ((CircuitTraffic) piece).getVlan().toString();
		}
		if (vlan != null && vlan.equals("0")) {
			vlan = null;
		}
		return vlan;
	}
}
