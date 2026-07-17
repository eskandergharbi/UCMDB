package com.nettom.ace.ucmdb.domain.manager;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.LightNptObject;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.FailureLevel;
import com.nettom.ace.ucmdb.domain.model.UserTypes.FailuresCategory;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dimension.DimNode;
import com.nettom.ace.ucmdb.domain.model.dto.failure.AffectedLinksDto;
import com.nettom.ace.ucmdb.domain.model.dto.failure.NodeImpactDto;
import com.nettom.ace.ucmdb.domain.model.dto.failure.ServiceDependentNEsDto;
import com.nettom.ace.ucmdb.domain.model.dto.failure.SiteImpactDto;
import com.nettom.ace.ucmdb.domain.model.dto.failure.TopologyDependentNEsDto;
import com.nettom.ace.ucmdb.domain.model.dto.failure.TrafficImpactDto;
import com.nettom.ace.ucmdb.domain.model.failure.ElementFailureImpactAnalysisDP;
import com.nettom.ace.ucmdb.domain.model.failure.ElementFailureInput;
import com.nettom.ace.ucmdb.domain.model.failure.ElementFailureInput.FailerMode;
import com.nettom.ace.ucmdb.domain.model.failure.ElementFailureResult;
import com.nettom.ace.ucmdb.domain.model.failure.FailedNe;
import com.nettom.ace.ucmdb.domain.model.failure.FailedNeResource;
import com.nettom.ace.ucmdb.domain.model.failure.NepRiaRequestResult;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn;
import com.nettom.ace.ucmdb.domain.model.network.Circuit;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTrafficDestination;
import com.nettom.ace.ucmdb.domain.model.network.Route;
import com.nettom.ace.ucmdb.domain.model.network.RouteHop;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.gsm.BtsPiece;
import com.nettom.ace.ucmdb.domain.model.rsvp.Rsvp;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvBoard;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.service.RoutingManager;
import com.nettom.ace.ucmdb.domain.service.TrafficManager;
import com.nettom.ace.ucmdb.domain.service.TransmissionLinkService;
import com.nettom.ace.ucmdb.domain.service.VersionService;
import com.nettom.ace.ucmdb.domain.service.VpnService;
import com.nettom.ace.ucmdb.domain.service.view.InvBoardService;
import com.nettom.ace.ucmdb.domain.service.view.InvNetworkElementService;
import com.nettom.ace.ucmdb.domain.service.view.InvNodeInterfaceService;
import com.nettom.ace.ucmdb.domain.service.view.InvRouterService;
import com.nettom.ace.ucmdb.domain.service.view.InvSiteService;
import com.nettom.ace.ucmdb.domain.service.view.InvTransmissionLinkService;
import com.nettom.ace.ucmdb.utils.ImpactAnalysisUtils;

@Service
public class ElementFailureImpactAnalysisManager {
	private static final String SITE = "SITE";
	private static final String NE = "NE";
	private static final String BOARD = "BOARD";
	private static final String TRANSMISSIONLINK = "TRANSMISSIONLINK";
	private static final String NODEINTERFACE = "NODEINTERFACE";

	@Autowired
	private VersionService versionService;
	@Autowired
	private InvSiteService invSiteService;
	@Autowired
	private InvTransmissionLinkService invTransmissionLinkService;
	@Autowired
	private InvBoardService invBoardService;
	@Autowired
	private InvNodeInterfaceService invNodeInterfaceService;
	@Autowired
	private TransmissionLinkService transmissionLinkService;
	@Autowired
	private VpnService vpnService;
	@Autowired
	private InvRouterService invRouterService;
	@Autowired
	private InvNetworkElementService invNetworkElementService;
	@Autowired
	private TrafficManager trafficManager;
	@Autowired
	private RoutingManager routingManager;

	public ElementFailureImpactAnalysisManager() {
	}

	// start the process of getting result of the impact analysis for an element
	// failure input
	public ElementFailureResult startTrLinkSiteFailureRCA(ElementFailureInput input, String versionId)
			throws UcmdbException {
		ElementFailureResult result = new ElementFailureResult();
		// get the dp
		ElementFailureImpactAnalysisDP elementFailureImpactAnalysisDP = getElementFailureImpactAnalysisDP(input,
				versionId);
		// generate the report
		result = generateImpactAnalysisResult(elementFailureImpactAnalysisDP, versionId);

		for (Map<String, FailuresCategory> value : elementFailureImpactAnalysisDP.getElementsAffectingTraffic()
				.values())
			result.getElementsAffectingTraffic().putAll(value);

		result.getServiceDependentLinks().addAll(elementFailureImpactAnalysisDP.getServiceDependentLinks());
		result.getTopologyDependentLinks().addAll(elementFailureImpactAnalysisDP.getTopologyDependentLinks());;
		return result;
	}

	// function that generates the impact analysis report of an element failure
	private ElementFailureResult generateImpactAnalysisResult(
			ElementFailureImpactAnalysisDP elementFailureImpactAnalysisDP, String versionId) {
		ElementFailureResult failureImpactAnalysisResult = new ElementFailureResult();

		for (Entry<String, TelecomNodeBean<?>> e : elementFailureImpactAnalysisDP.getTrafficPerDimNode().entrySet()) {
			failureImpactAnalysisResult.getTrafficPerDimNode().add(e.getKey());
			String realNodeId = null;
			if (e.getValue() instanceof Circuit)
				realNodeId = ((Circuit) e.getValue()).getNodeId();
			else if (e.getValue() instanceof CircuitTraffic)
				realNodeId = ((CircuitTraffic) e.getValue()).getNodeId();
			else if (e.getValue() instanceof BtsPiece)
				realNodeId = ((BtsPiece) e.getValue()).getBts();

			if (realNodeId != null)
				failureImpactAnalysisResult.getTrafficPerNode().add(realNodeId);
		}

		// Creating DTO result for affected links
		Set<String> direclyAffectedLinks = getAllAffectedLinks(elementFailureImpactAnalysisDP);
		List<InvTransmissionLink> trLinks = invTransmissionLinkService.findbyIdsAndVersionId(direclyAffectedLinks,
				versionId);
		for (InvTransmissionLink trLink : trLinks) {
			AffectedLinksDto affectedLink = new AffectedLinksDto(trLink.getName(), trLink.getTypeName(),
					trLink.isInternalTrLink(), "Directly Affected");
			failureImpactAnalysisResult.getAffectedLinks().add(affectedLink);
		}
		// adding also service dependent links
		trLinks = invTransmissionLinkService
				.findbyIdsAndVersionId(elementFailureImpactAnalysisDP.getServiceDependentLinks(), versionId);
		for (InvTransmissionLink trLink : trLinks) {
			AffectedLinksDto affectedLink = new AffectedLinksDto(trLink.getName(), trLink.getTypeName(),
					trLink.isInternalTrLink(), "Deduced From Service");
			failureImpactAnalysisResult.getAffectedLinks().add(affectedLink);
		}
		// adding also topology dependent links
		trLinks = invTransmissionLinkService
				.findbyIdsAndVersionId(elementFailureImpactAnalysisDP.getServiceDependentLinks(), versionId);
		for (InvTransmissionLink trLink : trLinks) {
			AffectedLinksDto affectedLink = new AffectedLinksDto(trLink.getName(), trLink.getTypeName(),
					trLink.isInternalTrLink(), "Deduced From Topology");
			failureImpactAnalysisResult.getAffectedLinks().add(affectedLink);
		}

		// getting the traffics counter (count of affected traffics per type)
		Map<String, Integer> trafficsCounter = ImpactAnalysisUtils
				.generateAffectedTrafficsCounter(elementFailureImpactAnalysisDP.getTrafficPerDimNode());
		failureImpactAnalysisResult.setImpactedTrafficsPerTypeCount(trafficsCounter);

		// filling element impact failure data
		boolean isGrouped = elementFailureImpactAnalysisDP.getElementFailureInput().isGroupElementsPerTraffic();
		fillElementFailureData(failureImpactAnalysisResult, elementFailureImpactAnalysisDP, isGrouped, versionId);

		// filling the result with service dependent NEs data
		fillServiceDependentNEsData(failureImpactAnalysisResult, elementFailureImpactAnalysisDP);
		// filling the result with topology dependent NEs data
		fillTopologyRelatedNEData(failureImpactAnalysisResult);

		return failureImpactAnalysisResult;
	}

	public ElementFailureImpactAnalysisDP getElementFailureImpactAnalysisDP(ElementFailureInput elementFailureInput,
			String versionId) throws UcmdbException {
		ElementFailureImpactAnalysisDP elementFailureImpactAnalysisDP = new ElementFailureImpactAnalysisDP(
				elementFailureInput);

		// getting necessary data
		// for now I will just print the stack trace in case of exception
		validateData(elementFailureInput, elementFailureImpactAnalysisDP, versionId);

		// getting affected links per element failure
		Map<String, Set<String>> affectedLinksPerSitesFailure = getAffectedLinksPerElementFailure(
				elementFailureImpactAnalysisDP.getFailedSites(), FailuresCategory.SITE, versionId);
		Map<String, Set<String>> affectedLinksPerNEFailure = getAffectedLinksPerElementFailure(
				elementFailureImpactAnalysisDP.getFailedNodes(), FailuresCategory.NE, versionId);
		Map<String, Set<String>> affectedLinksPerBoardFailure = getAffectedLinksPerElementFailure(
				elementFailureImpactAnalysisDP.getFailedBoards(), FailuresCategory.BOARD, versionId);
		Map<String, Set<String>> affectedLinksPerNodeInterfaceFailure = getAffectedLinksPerElementFailure(
				elementFailureImpactAnalysisDP.getFailedNodeInterfaces(), FailuresCategory.NODEINTERFACE, versionId);

		elementFailureImpactAnalysisDP.setAffectedLinksBySiteFailure(affectedLinksPerSitesFailure);
		elementFailureImpactAnalysisDP.setAffectedLinksByNEFailure(affectedLinksPerNEFailure);
		elementFailureImpactAnalysisDP.setAffectedLinksByBoardFailure(affectedLinksPerBoardFailure);
		elementFailureImpactAnalysisDP.setAffectedLinksByNodeInterfaceFailure(affectedLinksPerNodeInterfaceFailure);

		// getting the affected traffics per element failure
		// for now I will just print the stack trace in case of exception
		fillAffectedTrafficsPerElementFailure(elementFailureImpactAnalysisDP, versionId);

		// Filling end to end routes
		fillRoutes(elementFailureImpactAnalysisDP, versionId);

		if (elementFailureInput.isGroupElementsPerTraffic()) {
			// Grouping elements per traffic
			groupElementsPerTraffic(elementFailureImpactAnalysisDP);
			// Getting the failure status for each traffic
			for (String trafficId : elementFailureImpactAnalysisDP.getElementsAffectingTraffic().keySet()) {
				Map<String, FailuresCategory> failures = elementFailureImpactAnalysisDP.getElementsAffectingTraffic()
						.get(trafficId);
				propagateFailures(elementFailureImpactAnalysisDP, failures);

				FailureLevel failureLevel = ImpactAnalysisUtils.getFailureLevel(
						elementFailureImpactAnalysisDP.getRoutesPerNode().get(trafficId), failures,
						elementFailureInput.getListStatus(), versionId, versionService);

				elementFailureImpactAnalysisDP.getTrafficFailureStatus().put(trafficId, failureLevel);
			}
		}

		// Analyzing failure status: full or partial failure
		// Getting the failure status for each traffic
		fillStatusForElements(elementFailureImpactAnalysisDP, elementFailureInput.getListStatus(), versionId,
				elementFailureInput);

		// Detecting NE/Links topology dependency
		runDependencyDetection(elementFailureInput, elementFailureImpactAnalysisDP, versionId);

		// checking if no affected traffics
		if (validateEmptyData(elementFailureImpactAnalysisDP))
			throw new UcmdbException("No Affected traffics upon failure");

		return elementFailureImpactAnalysisDP;
	}

	private void fillServiceDependentNEsData(ElementFailureResult result,
			ElementFailureImpactAnalysisDP elementFailureImpactAnalysisDP) {
		for (String nodeId : elementFailureImpactAnalysisDP.getServiceDependentNEs().keySet()) {
			InvNode node = elementFailureImpactAnalysisDP.getServiceDependentNEs().get(nodeId);
			ServiceDependentNEsDto serviceDependentNEsDto = new ServiceDependentNEsDto(node.getTypeCategory(),
					node.getTypeModel(), node.getName(), node.getSiteName());
			result.getServiceDependentNEsData().put(nodeId, serviceDependentNEsDto);
		}
	}

	// it fills the traffic impact data, node impact data and site impact data
	private void fillElementFailureData(ElementFailureResult result,
			ElementFailureImpactAnalysisDP elementFailureImpactAnalysisDP, boolean group, String versionId) {
		Set<String> processedNodeIds = new HashSet<String>();
		Set<String> processedSiteIds = new HashSet<String>();
		// Site
		for (String siteId : elementFailureImpactAnalysisDP.getAffectedTrafficsBySiteFailure().keySet()) {
			InvSite site = elementFailureImpactAnalysisDP.getFailedSites().get(siteId);
			Map<String, FailureLevel> pieceFailure = elementFailureImpactAnalysisDP.getAffectedTrafficsBySiteFailure()
					.get(siteId);

			for (String pieceId : pieceFailure.keySet()) {
				elementFailureImpactAnalysisDP.getPieceMappedToSiteFailure().put(pieceId, siteId);
				fillRowData(result, elementFailureImpactAnalysisDP, site.getName(), FailuresCategory.SITE, pieceFailure,
						pieceId, group, processedNodeIds, processedSiteIds);
			}
		}
		// NE
		for (String neId : elementFailureImpactAnalysisDP.getAffectedTrafficsByNEFailure().keySet()) {
			InvNode node = elementFailureImpactAnalysisDP.getFailedNodes().get(neId);
			Map<String, FailureLevel> pieceFailure = elementFailureImpactAnalysisDP.getAffectedTrafficsByNEFailure()
					.get(neId);

			for (String pieceId : pieceFailure.keySet()) {
				elementFailureImpactAnalysisDP.getPieceMappedToSiteFailure().put(pieceId, node.getSiteId());
				fillRowData(result, elementFailureImpactAnalysisDP, node.getName(), FailuresCategory.NE, pieceFailure,
						pieceId, group, processedNodeIds, processedSiteIds);
			}
		}
		// Board
		for (String boardId : elementFailureImpactAnalysisDP.getAffectedTrafficsByBoardFailure().keySet()) {
			InvBoard board = elementFailureImpactAnalysisDP.getFailedBoards().get(boardId);
			Map<String, FailureLevel> pieceFailure = elementFailureImpactAnalysisDP.getAffectedTrafficsByBoardFailure()
					.get(boardId);
			TelecomNodeBean<?> nodeBoard = versionService.getTelecomNode(versionId, board.getNodeId());

			for (String pieceId : pieceFailure.keySet()) {
				elementFailureImpactAnalysisDP.getPieceMappedToSiteFailure().put(pieceId, nodeBoard.getSite());
				fillRowData(result, elementFailureImpactAnalysisDP, board.getNodeName(), FailuresCategory.BOARD,
						pieceFailure, pieceId, group, processedNodeIds, processedSiteIds);
			}
		}
		// Node Interface
		for (String nodeInterfaceId : elementFailureImpactAnalysisDP.getAffectedTrafficsByNodeInterfaceFailure()
				.keySet()) {
			InvNodeInterface nodeInterface = elementFailureImpactAnalysisDP.getFailedNodeInterfaces()
					.get(nodeInterfaceId);
			Map<String, FailureLevel> pieceFailure = elementFailureImpactAnalysisDP
					.getAffectedTrafficsByNodeInterfaceFailure().get(nodeInterfaceId);
			TelecomNodeBean<?> nodeBoard = versionService.getTelecomNode(versionId, nodeInterface.getNodeId());

			for (String pieceId : pieceFailure.keySet()) {
				elementFailureImpactAnalysisDP.getPieceMappedToSiteFailure().put(pieceId, nodeBoard.getSite());
				fillRowData(result, elementFailureImpactAnalysisDP, nodeInterface.getPortCaption(),
						FailuresCategory.NODEINTERFACE, pieceFailure, pieceId, group, processedNodeIds,
						processedSiteIds);
			}
		}
		// Transmission Link
		for (String linkId : elementFailureImpactAnalysisDP.getAffectedTrafficsByTrLinkFailure().keySet()) {
			InvTransmissionLink ndLink = elementFailureImpactAnalysisDP.getFailedLinks().get(linkId);
			Map<String, FailureLevel> pieceFailure = elementFailureImpactAnalysisDP.getAffectedTrafficsByTrLinkFailure()
					.get(linkId);

			for (String pieceId : pieceFailure.keySet()) {
				elementFailureImpactAnalysisDP.getPieceMappedToLinkFailure().put(pieceId, linkId);
				fillRowData(result, elementFailureImpactAnalysisDP, ndLink.getName(), FailuresCategory.TRANSMISSIONLINK,
						pieceFailure, pieceId, group, processedNodeIds, processedSiteIds);
			}
		}
	}

	private void fillRowData(ElementFailureResult result, ElementFailureImpactAnalysisDP elementFailureImpactAnalysisDP,
			String sourceObject, FailuresCategory failuresCategory, Map<String, FailureLevel> pieceFailure,
			String pieceId, boolean group, Set<String> nodeFailureIds, Set<String> siteFailureIds) {
		// getting the dimension node
		TelecomNodeBean<?> piece = elementFailureImpactAnalysisDP.getTrafficPerDimNode().get(pieceId);
		// creating light object that we will use later to set the traffic
		LightNptObject oPiece = new LightNptObject(piece.getID_NPT(), piece.getNptName(),
				piece.getNeType())/* piece.getName() */;
		oPiece.setSiteId(piece.getSite());

		// DTO to fill
		TrafficImpactDto trafficImpactDto = new TrafficImpactDto();
		trafficImpactDto.setFailureCategory(failuresCategory.toString());
		trafficImpactDto.setElement(sourceObject);

		String nodeType = ImpactAnalysisUtils.getPieceType(piece).toString();
		String nodeSite = null;
		String nodeName = null;

		// finding node type, name and site
		if (piece instanceof Rsvp) {
			Rsvp rsvpBean = (Rsvp) piece;
			if (rsvpBean.getVpnId() != null) {
				Vpn vpn = vpnService.getVpnBeanById(rsvpBean.getVersionId(), rsvpBean.getVpnId());
				if (vpn != null)
					nodeType = vpn.getName();
			}
			if (rsvpBean.getRouter() != null) {
				InvRouter router = invRouterService.findByVersionIdAndElementId(rsvpBean.getVersionId(),
						rsvpBean.getRouter());
				if (router != null) {
					nodeSite = router.getSiteName();
					nodeName = router.getName();
				}
			}
		} else if (piece instanceof Circuit) {
			Circuit circuit = (Circuit) piece;
			if (circuit.getNodeId() != null) {
				TelecomNodeBean<?> node = versionService.getTelecomNode(circuit.getVersionId(), circuit.getNodeId());
				if (node != null) {
					nodeSite = node.getSite();
					nodeName = node.getNptName();
				}
			}
		} else if (piece instanceof CircuitTraffic) {
			CircuitTraffic circuit = (CircuitTraffic) piece;
			if (circuit.getNodeId() != null) {
				TelecomNodeBean<?> node = versionService.getTelecomNode(circuit.getVersionId(), circuit.getNodeId());
				if (node != null) {
					nodeSite = node.getSite();
					nodeName = node.getNptName();
				}
			}
		} else if (piece instanceof BtsPiece) {
			BtsPiece circuit = (BtsPiece) piece;
			if (circuit.getBts() != null) {
				TelecomNodeBean<?> node = versionService.getTelecomNode(circuit.getVersionId(), circuit.getBts());
				if (node != null) {
					nodeSite = node.getSite();
					nodeName = node.getNptName();
				}
			}
		}

		trafficImpactDto.setNodeType(nodeType);
		trafficImpactDto.setNodeSite(nodeSite);
		trafficImpactDto.setNodeName(nodeName);
		String traffic = oPiece == null ? "" : ImpactAnalysisUtils.getFormatedServiceId(oPiece.toString());
		trafficImpactDto.setTraffic(traffic);

		// getting level based if we are grouping traffics or nah
		String level = null;
		if (!group) {
			level = pieceFailure.get(pieceId) == null ? "" : pieceFailure.get(pieceId).toString();
		} else {
			FailureLevel failureLevel = elementFailureImpactAnalysisDP.getTrafficFailureStatus().get(pieceId);
			if (failureLevel != null)
				level = failureLevel.toString();
		}
		trafficImpactDto.setComments(ImpactAnalysisUtils.getVlan(piece));

		// put it in the result
		result.getTrafficImpactData().add(trafficImpactDto);
		// old legacy code, weird check tbh
//		String oldLevel = siteRowData.get(nodeSite);
//		if (oldLevel != null) {
//			if (level.equals(FailureLevel.Partial))
//				siteRowData.put(nodeSite, level);
//		} else
//			siteRowData.put(nodeSite, level);

		// creating node impact DTO and adding it
		if (nodeType != null && !nodeType.isEmpty() && nodeName != null && !nodeName.isEmpty() && nodeSite != null
				&& !nodeSite.isEmpty()) {
			if (!nodeFailureIds.contains(nodeName + "_" + nodeType)) {
				NodeImpactDto nodeImpactDto = new NodeImpactDto(nodeName, nodeType, nodeSite);
				result.getNodeImpactData().add(nodeImpactDto);
				nodeFailureIds.add(nodeName + "_" + nodeType);
			}
		}

		// create site impact dto
		if (nodeSite != null && !nodeSite.isEmpty() && level != null) {
			if (!siteFailureIds.contains(piece.getSite())) {
				result.getSiteImpactData().add(new SiteImpactDto(nodeSite, level));
				siteFailureIds.add(piece.getSite());
			}
		}
	}

	// we are checking of there are no affected traffics nor topology dependent NEs
	private boolean validateEmptyData(ElementFailureImpactAnalysisDP elementFailureImpactAnalysisDP) {
		boolean noAffectedTraffics = elementFailureImpactAnalysisDP.getAffectedTrafficsBySiteFailure().isEmpty()
				&& elementFailureImpactAnalysisDP.getAffectedTrafficsByNEFailure().isEmpty()
				&& elementFailureImpactAnalysisDP.getAffectedTrafficsByBoardFailure().isEmpty()
				&& elementFailureImpactAnalysisDP.getAffectedTrafficsByNodeInterfaceFailure().isEmpty()
				&& elementFailureImpactAnalysisDP.getAffectedTrafficsByTrLinkFailure().isEmpty();

		return noAffectedTraffics && elementFailureImpactAnalysisDP.getTrafficFailureStatus().isEmpty()
				&& elementFailureImpactAnalysisDP.getTopologyDependentNEs().isEmpty();
	}

	private void propagateFailures(ElementFailureImpactAnalysisDP elementFailureImpactAnalysisDP,
			Map<String, FailuresCategory> failures) {
		for (String elementId : failures.keySet()) {
			FailuresCategory category = failures.get(elementId);

			switch (category) {
			case SITE:
				Set<String> affectedLinksBySite = elementFailureImpactAnalysisDP.getAffectedLinksBySiteFailure()
						.get(elementId);
				for (String id : affectedLinksBySite)
					failures.put(id, FailuresCategory.TRANSMISSIONLINK);
				break;
			case NE:
				Set<String> affectedLinksByNE = elementFailureImpactAnalysisDP.getAffectedLinksByNEFailure()
						.get(elementId);
				for (String id : affectedLinksByNE)
					failures.put(id, FailuresCategory.TRANSMISSIONLINK);
				break;
			case BOARD:
				Set<String> affectedLinksByBoard = elementFailureImpactAnalysisDP.getAffectedLinksByBoardFailure()
						.get(elementId);
				for (String id : affectedLinksByBoard)
					failures.put(id, FailuresCategory.TRANSMISSIONLINK);
				break;
			case NODEINTERFACE:
				Set<String> affectedLinksByPort = elementFailureImpactAnalysisDP
						.getAffectedLinksByNodeInterfaceFailure().get(elementId);
				for (String id : affectedLinksByPort)
					failures.put(id, FailuresCategory.TRANSMISSIONLINK);
				break;
			default:
				break;
			}
		}
	}

	private void fillStatusForElements(ElementFailureImpactAnalysisDP elementFailureImpactAnalysisDP,
			List<NetStatus> listStatus, String versionId, ElementFailureInput elementFailureInput) {
		Set<String> links = new HashSet<>();
		if (elementFailureInput.getFailerMode() == FailerMode.AND)
			links = collectAllAffectedLinks(elementFailureImpactAnalysisDP);

		// Site
		for (String siteId : elementFailureImpactAnalysisDP.getAffectedTrafficsBySiteFailure().keySet()) {
			if (elementFailureInput.getFailerMode() == FailerMode.OR)
				links = elementFailureImpactAnalysisDP.getAffectedLinksBySiteFailure().get(siteId);

			fillStatusPerElement(elementFailureImpactAnalysisDP.getAffectedTrafficsBySiteFailure().get(siteId),
					elementFailureImpactAnalysisDP.getRoutesPerNode(), links, listStatus, versionId);
		}

		// NE
		for (String neId : elementFailureImpactAnalysisDP.getAffectedTrafficsByNEFailure().keySet()) {
			if (elementFailureInput.getFailerMode() == FailerMode.OR)
				links = elementFailureImpactAnalysisDP.getAffectedLinksByNEFailure().get(neId);

			fillStatusPerElement(elementFailureImpactAnalysisDP.getAffectedTrafficsByNEFailure().get(neId),
					elementFailureImpactAnalysisDP.getRoutesPerNode(), links, listStatus, versionId);
		}

		// Board
		for (String boardId : elementFailureImpactAnalysisDP.getAffectedTrafficsByBoardFailure().keySet()) {
			if (elementFailureInput.getFailerMode() == FailerMode.OR)
				links = elementFailureImpactAnalysisDP.getAffectedLinksByBoardFailure().get(boardId);

			fillStatusPerElement(elementFailureImpactAnalysisDP.getAffectedTrafficsByBoardFailure().get(boardId),
					elementFailureImpactAnalysisDP.getRoutesPerNode(), links, listStatus, versionId);
		}

		// Node Interface
		for (String nodeInterfaceId : elementFailureImpactAnalysisDP.getAffectedTrafficsByNodeInterfaceFailure()
				.keySet()) {
			if (elementFailureInput.getFailerMode() == FailerMode.OR)
				links = elementFailureImpactAnalysisDP.getAffectedLinksByBoardFailure().get(nodeInterfaceId);

			fillStatusPerElement(
					elementFailureImpactAnalysisDP.getAffectedTrafficsByNodeInterfaceFailure().get(nodeInterfaceId),
					elementFailureImpactAnalysisDP.getRoutesPerNode(), links, listStatus, versionId);
		}

		// Transmission Link
		for (String linkId : elementFailureImpactAnalysisDP.getAffectedTrafficsByTrLinkFailure().keySet()) {
			if (elementFailureInput.getFailerMode() == FailerMode.OR) {
				links = new HashSet<>();
				links.add(linkId);
			}

			fillStatusPerElement(elementFailureImpactAnalysisDP.getAffectedTrafficsByTrLinkFailure().get(linkId),
					elementFailureImpactAnalysisDP.getRoutesPerNode(), links, listStatus, versionId);
		}
	}

	private void fillStatusPerElement(Map<String, FailureLevel> affectedTrafficsPerElementFailure,
			Map<String, List<Route>> routesPerNode, Set<String> affectedLinks, List<NetStatus> listStatus,
			String versionId) {
		Map<String, FailuresCategory> elements = new HashMap<String, FailuresCategory>();
		if (affectedLinks != null)
			for (String id : affectedLinks) {
				elements.put(id, FailuresCategory.TRANSMISSIONLINK);
			}
		if (affectedTrafficsPerElementFailure != null)
			for (String id : affectedTrafficsPerElementFailure.keySet()) {
				FailureLevel failureLevel = ImpactAnalysisUtils.getFailureLevel(routesPerNode.get(id), elements,
						listStatus, versionId, versionService);
				affectedTrafficsPerElementFailure.put(id, failureLevel);
			}
	}

	private Set<String> collectAllAffectedLinks(ElementFailureImpactAnalysisDP dp) {
		Set<String> affectedLinks = new HashSet<>();
		// adding the affected links by each element and grouping them all together
		dp.getAffectedLinksBySiteFailure().values().forEach(affectedLinks::addAll);
		dp.getAffectedLinksByNEFailure().values().forEach(affectedLinks::addAll);
		dp.getAffectedLinksByBoardFailure().values().forEach(affectedLinks::addAll);
		dp.getAffectedLinksByNodeInterfaceFailure().values().forEach(affectedLinks::addAll);
		affectedLinks.addAll(dp.getAffectedTrafficsByTrLinkFailure().keySet());

		return affectedLinks;
	}

	private void groupElementsPerTraffic(ElementFailureImpactAnalysisDP elementFailureImpactAnalysisDP) {
		// Site
		for (String siteId : elementFailureImpactAnalysisDP.getAffectedTrafficsBySiteFailure().keySet()) {
			Map<String, FailureLevel> traffics = elementFailureImpactAnalysisDP.getAffectedTrafficsBySiteFailure()
					.get(siteId);
			fillGroup(siteId, FailuresCategory.SITE, traffics, elementFailureImpactAnalysisDP);
		}
		// NE
		for (String nodeId : elementFailureImpactAnalysisDP.getAffectedTrafficsByNEFailure().keySet()) {
			Map<String, FailureLevel> traffics = elementFailureImpactAnalysisDP.getAffectedTrafficsByNEFailure()
					.get(nodeId);
			fillGroup(nodeId, FailuresCategory.NE, traffics, elementFailureImpactAnalysisDP);
		}
		// Board
		for (String boardId : elementFailureImpactAnalysisDP.getAffectedTrafficsByBoardFailure().keySet()) {
			Map<String, FailureLevel> traffics = elementFailureImpactAnalysisDP.getAffectedTrafficsByBoardFailure()
					.get(boardId);
			fillGroup(boardId, FailuresCategory.BOARD, traffics, elementFailureImpactAnalysisDP);
		}
		// Node Interface
		for (String interfaceId : elementFailureImpactAnalysisDP.getAffectedTrafficsByNodeInterfaceFailure().keySet()) {
			Map<String, FailureLevel> traffics = elementFailureImpactAnalysisDP
					.getAffectedTrafficsByNodeInterfaceFailure().get(interfaceId);
			fillGroup(interfaceId, FailuresCategory.NODEINTERFACE, traffics, elementFailureImpactAnalysisDP);
		}

		// Transmission Link
		for (String interfaceId : elementFailureImpactAnalysisDP.getAffectedTrafficsByTrLinkFailure().keySet()) {
			Map<String, FailureLevel> traffics = elementFailureImpactAnalysisDP.getAffectedTrafficsByTrLinkFailure()
					.get(interfaceId);
			fillGroup(interfaceId, FailuresCategory.TRANSMISSIONLINK, traffics, elementFailureImpactAnalysisDP);
		}
	}

	private void fillGroup(String elementId, FailuresCategory failuresCategory, Map<String, FailureLevel> traffics,
			ElementFailureImpactAnalysisDP elementFailureImpactAnalysisDP) {
		if (traffics != null)
			for (String trafficId : traffics.keySet()) {
				if (!elementFailureImpactAnalysisDP.getElementsAffectingTraffic().containsKey(trafficId))
					elementFailureImpactAnalysisDP.getElementsAffectingTraffic().put(trafficId,
							new HashMap<String, FailuresCategory>());
				elementFailureImpactAnalysisDP.getElementsAffectingTraffic().get(trafficId).put(elementId,
						failuresCategory);
			}
	}

	// note: this function has a function related the routing manager regarding
	// getting the list of routes
	// I won't do it the same, because there is nonsense logic of fetching all
	// traffic nodes in DB to group them for a simple fetch
	// objective is to also get the service dependent NEs and Links
	private void fillRoutes(ElementFailureImpactAnalysisDP elementFailureImpactAnalysisDP, String versionId) {
		for (TelecomNodeBean<?> piece : elementFailureImpactAnalysisDP.getTrafficPerDimNode().values()) {
			// getting the routes of the piece
			List<Route> routes = routingManager.getPieceRoute(piece);
			// storing the routes for this piece
			elementFailureImpactAnalysisDP.getRoutesPerNode().put(piece.getID_NPT(), routes);
			for (Route route : routes) {
				boolean isFirstHop = true;

				for (RouteHop hop : route.getHops()) {
					// I need those because later I will need the site name, the telecom node bean
					// has the site id
					InvNode invFromNode = null, invToNode = null;
					TelecomNodeBean<?> fromNode = null, toNode = null;

					if (hop.getFromNode() instanceof TelecomNodeBean<?>) {
						fromNode = hop.getFromNode();
						invFromNode = versionService.getTelecomNode(fromNode.getID_NPT(), fromNode.getNeType(),
								versionId);
					}

					if (hop.getToNode() instanceof TelecomNodeBean<?>) {
						toNode = hop.getToNode();
						invToNode = versionService.getTelecomNode(toNode.getID_NPT(), toNode.getNeType(), versionId);
					}

					if (fromNode != null && isFirstHop) {
						elementFailureImpactAnalysisDP.getServiceDependentNEs().put(fromNode.getID_NPT(), invFromNode);
					}

					if (toNode != null && !(toNode instanceof CircuitTrafficDestination)) {
						ElementFailureInput input = elementFailureImpactAnalysisDP.getElementFailureInput();
						if (input.getFailedSites().contains(toNode.getSite()))
							break;

						if (input.getFailedNodes().contains(toNode.getID_NPT()))
							break;

						// we can also here maybe use inv Transmission link
						TransmissionLink link = hop.getFirstTransmissionLink();

						if (link != null) {
							elementFailureImpactAnalysisDP.getServiceDependentLinks().add(link.getID_NPT());

							if (input.getFailedLinks().contains(link.getID_NPT())) {
								if (fromNode != null)
									elementFailureImpactAnalysisDP.getServiceDependentNEs().put(fromNode.getID_NPT(),
											invFromNode);
								break;
							}

							// TODO
//							if(failedBoards.contains(link.getNodeInterface1().getBoardBean().getId_Npt()) || failedBoards.contains(link.getNodeInterface2().getBoardBean().getId_Npt()))
//								break;

							if (input.getFailedNodeInterfaces().contains(link.getNodeInterface1Id())
									|| input.getFailedNodeInterfaces().contains(link.getNodeInterface2Id()))
								break;
						}

						elementFailureImpactAnalysisDP.getServiceDependentNEs().put(toNode.getID_NPT(), invToNode);
						isFirstHop = false;
					}
				}

				if (route.getHops() != null && !route.getHops().isEmpty()
						&& route.getHops().getLast().getToNode() != null) {
					TelecomNodeBean<?> lastNode = (TelecomNodeBean<?>) route.getHops().getLast().getToNode();

					elementFailureImpactAnalysisDP.getAffectedDestinationNode().put(lastNode.getID_NPT(), lastNode);

				}
			}
		}
	}

	private void fillAffectedTrafficsPerElementFailure(ElementFailureImpactAnalysisDP elementFailureImpactAnalysisDP,
			String versionId) throws UcmdbException {
		// Site
		for (String siteId : elementFailureImpactAnalysisDP.getAffectedLinksBySiteFailure().keySet())
			elementFailureImpactAnalysisDP.getAffectedTrafficsBySiteFailure().put(siteId,
					getAffectedTrafficsPerLinks(
							elementFailureImpactAnalysisDP.getAffectedLinksBySiteFailure().get(siteId),
							elementFailureImpactAnalysisDP, versionId));
		// NE
		for (String neId : elementFailureImpactAnalysisDP.getAffectedLinksByNEFailure().keySet())
			elementFailureImpactAnalysisDP.getAffectedTrafficsByNEFailure().put(neId,
					getAffectedTrafficsPerLinks(elementFailureImpactAnalysisDP.getAffectedLinksByNEFailure().get(neId),
							elementFailureImpactAnalysisDP, versionId));

		// Board
		for (String boardId : elementFailureImpactAnalysisDP.getAffectedLinksByBoardFailure().keySet())
			elementFailureImpactAnalysisDP.getAffectedTrafficsByBoardFailure().put(boardId,
					getAffectedTrafficsPerLinks(
							elementFailureImpactAnalysisDP.getAffectedLinksByBoardFailure().get(boardId),
							elementFailureImpactAnalysisDP, versionId));

		// Node Interface
		for (String boardId : elementFailureImpactAnalysisDP.getAffectedLinksByNodeInterfaceFailure().keySet())
			elementFailureImpactAnalysisDP.getAffectedTrafficsByNodeInterfaceFailure().put(boardId,
					getAffectedTrafficsPerLinks(
							elementFailureImpactAnalysisDP.getAffectedLinksByNodeInterfaceFailure().get(boardId),
							elementFailureImpactAnalysisDP, versionId));

		// Transmission Link
		for (String linkId : elementFailureImpactAnalysisDP.getElementFailureInput().getFailedLinks()) {
			Set<String> links = new HashSet<String>();
			links.add(linkId);
			elementFailureImpactAnalysisDP.getAffectedTrafficsByTrLinkFailure().put(linkId,
					getAffectedTrafficsPerLinks(links, elementFailureImpactAnalysisDP, versionId));
		}
	}

	// affected traffics upon links failure
	private Map<String, FailureLevel> getAffectedTrafficsPerLinks(Set<String> trLinkIds,
			ElementFailureImpactAnalysisDP elementFailureImpactAnalysisDP, String versionId) throws UcmdbException {
		Map<String, FailureLevel> traffics = new HashMap<String, FailureLevel>();
		for (String linkId : trLinkIds) {
			// check if dimension node exists for this link
			if (!elementFailureImpactAnalysisDP.getDimensionNodesPerLink().containsKey(linkId)) {
				Collection<DimNode> dimNodes = getTrafficNodesPassingByTransmissionLink(linkId, versionId);
				// if not , we create a new set for this link to start filling it
				elementFailureImpactAnalysisDP.getDimensionNodesPerLink().put(linkId, new HashSet<String>());

				for (DimNode node : dimNodes) {
					TelecomNodeBean<?> telNode = versionService.getTelecomNode(versionId, node.getId());
					String protectedId = null;
					if (telNode instanceof BtsPiece) {
						BtsPiece piece = (BtsPiece) telNode;
						if (piece.getNptView().getProtectedPieceId() != null) {
							protectedId = piece.getProtectedPieceId();
						}
					}

					else if (telNode instanceof CircuitTraffic) {
						CircuitTraffic piece = (CircuitTraffic) telNode;
						if (piece.getProtectedId() != null) {
							protectedId = piece.getProtectedId();
						}
					} else if (telNode instanceof Circuit) {
						Circuit piece = (Circuit) telNode;
						if (piece.getProtectedId() != null) {
							protectedId = piece.getProtectedId();
						}
					}
					
					if (protectedId != null) {
						telNode = versionService.getTelecomNode(versionId, protectedId);
					}
					elementFailureImpactAnalysisDP.getTrafficPerDimNode().put(telNode.getID_NPT(), telNode);
					elementFailureImpactAnalysisDP.getDimensionNodesPerLink().get(linkId).add(telNode.getID_NPT());
					traffics.put(telNode.getID_NPT(), FailureLevel.Unknown);
				}

			} else {
				for (String id : elementFailureImpactAnalysisDP.getDimensionNodesPerLink().get(linkId))
					traffics.put(id, FailureLevel.Unknown);
			}
		}

		return traffics;
	}

	// getting all the traffic nodes that are passing by this tr link (explaining
	// water with water)
	private Collection<DimNode> getTrafficNodesPassingByTransmissionLink(String linkId, String versionId)
			throws UcmdbException {
		return trafficManager.getTrafficNodesPassByTransmissionLink(linkId, versionId);
	}

	// basically just filling elementFailureImpactAnalysisDP with info
	// I think the part regarding validating each element should be removed
	// because we are filling with the real object as value then never using it
	// again
	private void validateData(ElementFailureInput elementFailureInput,
			ElementFailureImpactAnalysisDP elementFailureImpactAnalysisDP, String versionId) throws UcmdbException {
		if (elementFailureInput == null) {
			throw new UcmdbException("Element failure impact analysis input cannot be null");
		}

//		if(elementFailureInput.getFmObjects() != null && elementFailureInput.getFmObjects().size() != 0)
//		{
//			Map<String, NptObject<?>> nodes = ImpactAnalysisUtils.findFMNodes(elementFailureInput.getFmObjects(), networkService,NepServices.getVersionService(), versionId);
//			
//			if(nodes != null)
//			{
//				for (NptObject<?> node : nodes.values())
//				{
//					if(node instanceof TelecomNodeBean<?>)
//						elementFailureInput.addNE(node.getID_NPT());
//					else if(node instanceof Site)
//						elementFailureInput.addSite(node.getID_NPT());
//				}
//			}
//		}
		if (elementFailureInput.getFailedLinks() != null && !elementFailureInput.getFailedLinks().isEmpty()) {
			for (String transmissionLinkId : elementFailureInput.getFailedLinks()) {
				validateLink(elementFailureImpactAnalysisDP, versionId, transmissionLinkId);
			}
		}
		if (elementFailureInput.getFailedSites() != null && !elementFailureInput.getFailedSites().isEmpty()) {
			for (String id : elementFailureInput.getFailedSites()) {
				validateSite(elementFailureImpactAnalysisDP, versionId, id);
			}
		}
		if (elementFailureInput.getFailedNodes() != null && !elementFailureInput.getFailedNodes().isEmpty()) {
			for (String id : elementFailureInput.getFailedNodes()) {
				validateNode(elementFailureImpactAnalysisDP, versionId, id);
			}
		}
		if (elementFailureInput.getFailedBoards() != null && !elementFailureInput.getFailedBoards().isEmpty()) {
			for (String ndBoardId : elementFailureInput.getFailedBoards()) {
				validateBoard(elementFailureImpactAnalysisDP, versionId, ndBoardId);
			}
		}
		if (elementFailureInput.getFailedNodeInterfaces() != null
				&& !elementFailureInput.getFailedNodeInterfaces().isEmpty()) {
			for (String nodeInterfaceId : elementFailureInput.getFailedNodeInterfaces()) {
				validateNodeInterface(elementFailureImpactAnalysisDP, versionId, nodeInterfaceId);
			}
		}
	}

	private void validateNodeInterface(ElementFailureImpactAnalysisDP elementFailureImpactAnalysisDP, String versionId,
			String nodeInterfaceId) throws UcmdbException {
		InvNodeInterface nodeInterface = invNodeInterfaceService.findByIdAndVersionId(nodeInterfaceId, versionId);
		if (nodeInterface == null) {
			throw new UcmdbException("Board not found!");
		}
		elementFailureImpactAnalysisDP.getFailedNodeInterfaces().put(nodeInterfaceId, nodeInterface);
	}

	private void validateBoard(ElementFailureImpactAnalysisDP elementFailureImpactAnalysisDP, String versionId,
			String boardId) throws UcmdbException {
		InvBoard board = invBoardService.findByIdAndVersionId(boardId, versionId);
		if (board == null) {
			throw new UcmdbException("Board not found!");
		}
		elementFailureImpactAnalysisDP.getFailedBoards().put(boardId, board);
	}

	private void validateNode(ElementFailureImpactAnalysisDP elementFailureImpactAnalysisDP, String versionId,
			String id) throws UcmdbException {
		InvNode node = versionService.findByVersionIdAndNodeId(versionId, id);
		if (node == null) {
			throw new UcmdbException("Node not found!");
		}
		elementFailureImpactAnalysisDP.getFailedNodes().put(id, node);
	}

	private void validateSite(ElementFailureImpactAnalysisDP elementFailureImpactAnalysisDP, String versionId,
			String id) throws UcmdbException {
		InvSite site = invSiteService.loadById(id);
		if (site == null) {
			throw new UcmdbException("Site not found!");
		}
		elementFailureImpactAnalysisDP.getFailedSites().put(id, site);
	}

	private void validateLink(ElementFailureImpactAnalysisDP elementFailureImpactAnalysisDP, String versionId,
			String id) throws UcmdbException {
		InvTransmissionLink transmissionLink = invTransmissionLinkService.loadById(id);
		if (transmissionLink == null) {
			throw new UcmdbException("Transmission link not found!");
		}
		elementFailureImpactAnalysisDP.getFailedLinks().put(id, transmissionLink);
	}

	private Map<String, Set<String>> getAffectedLinksPerElementFailure(Map<String, ?> elements,
			FailuresCategory category, String versionId) {
		Map<String, Set<String>> affectedLinksPerElement = new HashMap<String, Set<String>>();
		switch (category) {
		case SITE:
			for (String siteId : elements.keySet()) {
				Set<String> affectedLinks = getAffectedLinksPerSiteFailure(siteId, versionId);
				affectedLinksPerElement.put(siteId, affectedLinks);
			}
			break;
		case NE:
			for (String neId : elements.keySet()) {
				Set<String> affectedLinks = getAffectedLinksPerNEFailure(neId, versionId);
				affectedLinksPerElement.put(neId, affectedLinks);
			}
			break;
		case BOARD:
			for (String id : elements.keySet()) {
				Set<String> affectedLinks = getAffectedLinksPerBoardFailure(id, versionId);
				affectedLinksPerElement.put(id, affectedLinks);
			}
			break;
		case NODEINTERFACE:
			for (String id : elements.keySet()) {
				Set<String> affectedLinks = getAffectedLinksPerNodeInterfaceFailure(id, versionId);
				affectedLinksPerElement.put(id, affectedLinks);
			}
			break;

		default:
			break;
		}

		return affectedLinksPerElement;
	}

	private Set<String> getAffectedLinksPerNodeInterfaceFailure(String id, String versionId) {
		Set<String> trLinkIds = new HashSet<String>();
		InvNodeInterface nodeInterface = invNodeInterfaceService.findByIdAndVersionId(id, versionId);
		trLinkIds.addAll(nodeInterface.getTrlinkIds());
		return trLinkIds;
	}

	private Set<String> getAffectedLinksPerBoardFailure(String boardId, String versionId) {
		Set<String> trLinkIds = new HashSet<String>();
		List<InvNodeInterface> nodeInterfaceList = invNodeInterfaceService.findByBoardIdAndVersionId(boardId,
				versionId);
		for (InvNodeInterface nodeInterface : nodeInterfaceList)
			trLinkIds.addAll(nodeInterface.getTrlinkIds());
		return trLinkIds;
	}

	private Set<String> getAffectedLinksPerNEFailure(String nodeId, String versionId) {
		Set<String> trLinkIds = new HashSet<String>();
		List<InvNodeInterface> nodeInterfaceList = invNodeInterfaceService.findByNodeIdAndVersionId(nodeId, versionId);
		for (InvNodeInterface nodeInterface : nodeInterfaceList)
			trLinkIds.addAll(nodeInterface.getTrlinkIds());
		return trLinkIds;
	}

	// getting the ids of Transmission links for site failure
	public Set<String> getAffectedLinksPerSiteFailure(String siteId, String versionId) {
		Set<String> trLinkIds = new HashSet<String>();
		InvSite site = invSiteService.findByIdAndVersionId(siteId, versionId);
		if (site == null)
			return trLinkIds;
		List<InvTransmissionLink> trLinkList = invTransmissionLinkService.findBySiteIdAndVersionId(site.getId(),
				versionId);

		// collect only the IDs
		if (trLinkList != null)
			trLinkIds = trLinkList.stream().map(InvTransmissionLink::getId).collect(Collectors.toSet());

		return trLinkIds;
	}

	// basically getting all the links due to failure of site, ne, board, node
	// interface and the tr links themselves lol
	private Set<String> getAllAffectedLinks(ElementFailureImpactAnalysisDP elementFailureImpactAnalysisDP) {
		Set<String> affectedLinks = getAffectedLinks(elementFailureImpactAnalysisDP.getAffectedLinksBySiteFailure());
		affectedLinks.addAll(getAffectedLinks(elementFailureImpactAnalysisDP.getAffectedLinksByNEFailure()));
		affectedLinks.addAll(getAffectedLinks(elementFailureImpactAnalysisDP.getAffectedLinksByBoardFailure()));
		affectedLinks.addAll(getAffectedLinks(elementFailureImpactAnalysisDP.getAffectedLinksByNodeInterfaceFailure()));
		affectedLinks.addAll(elementFailureImpactAnalysisDP.getElementFailureInput().getFailedLinks());

		return affectedLinks;
	}

	private Set<String> getAffectedLinks(Map<String, Set<String>> affectedLinks) {
		Set<String> links = new HashSet<String>();

		for (Set<String> values : affectedLinks.values())
			links.addAll(values);

		return links;
	}

	// topology detector related things, but implemented here for now
	// failed ne id -> failed ne
	private Map<String, FailedNe> failedNEs = new HashMap<String, FailedNe>();
	private Set<String> failedLinks = new HashSet<String>();
	// failed ne id -> failed ne resource
	private Map<String, FailedNeResource> failedNesResourceIdById = new HashMap<>();

	private synchronized void runDependencyDetection(ElementFailureInput elementFailureInput,
			ElementFailureImpactAnalysisDP elementFailureImpactAnalysisDP, String versionId) {
		failedNEs.clear();
		failedLinks.clear();
		failedNesResourceIdById.clear();

		for (String siteId : elementFailureInput.getFailedSites()) {
			// site should exist because the dp is already filled from the input in the prev
			// steps
			// (same things for other fields but I will the check just in case, it can be
			// removed later)
			InvSite site = elementFailureImpactAnalysisDP.getFailedSites().get(siteId);
			if (site != null)
				detectDependency(siteId, getSiteFailedNeResource(site), versionId);
		}

		for (String neId : elementFailureInput.getFailedNodes()) {
			InvNode ne = elementFailureImpactAnalysisDP.getFailedNodes().get(neId);
			if (ne != null) {
				detectDependency(ne.getSiteId(), getNeFailedNeResource(ne), versionId);
			}
		}

		for (String boardId : elementFailureInput.getFailedBoards()) {
			InvBoard board = elementFailureImpactAnalysisDP.getFailedBoards().get(boardId);
			if (board != null) {
				InvNode node = versionService.getTelecomNode(board.getNodeId(),
						PossibleNodeType.valueOfType(board.getNodeType()), versionId);
				detectDependency(node.getSiteId(), getBoardFailedResource(board), versionId);
			}
		}

		for (String nodeInterfaceId : elementFailureInput.getFailedNodeInterfaces()) {
			InvNodeInterface nodeInterface = elementFailureImpactAnalysisDP.getFailedNodeInterfaces()
					.get(nodeInterfaceId);
			if (nodeInterface != null) {
				String site = nodeInterface.getSiteId();
				detectDependency(site, getNodeInterfaceFailedNeResource(nodeInterface), versionId);
			}
		}

		for (String linkId : elementFailureInput.getFailedLinks()) {
			InvTransmissionLink link = elementFailureImpactAnalysisDP.getFailedLinks().get(linkId);
			if (link != null && link.getToSiteId() != null) {
				detectDependency(link.getFromSiteId(), getTransmissionLinkFailedNeResource(link), versionId);
			}
		}

	}

	private FailedNeResource getSiteFailedNeResource(InvSite site) {
		return new FailedNeResource(site != null ? site.getName() : "", SITE);
	}

	private FailedNeResource getNeFailedNeResource(InvNode ne) {
		return new FailedNeResource(ne != null ? ne.getName() : "", NE);
	}

	private FailedNeResource getBoardFailedResource(InvBoard board) {
		try {
			String resourceName = "";
			if (board != null && board.getNodeId() != null)
				resourceName = board.getNodeName() + " " + board.getNodeType() + " : " + board.getBoardCaption();
			return new FailedNeResource(resourceName, BOARD);
		} catch (Exception ex) {
			return new FailedNeResource("", BOARD);
		}
	}

	private FailedNeResource getNodeInterfaceFailedNeResource(InvNodeInterface nodeInterface) {
		try {
			String resourceName = "";
			if (nodeInterface != null)
				resourceName = nodeInterface.getNodeType() + " " + nodeInterface.getNodeName() + " : "
						+ nodeInterface.getPortCaption();
			return new FailedNeResource(resourceName, NODEINTERFACE);
		} catch (Exception ex) {
			return new FailedNeResource("", NODEINTERFACE);
		}
	}

	private FailedNeResource getTransmissionLinkFailedNeResource(InvTransmissionLink link) {
		return new FailedNeResource(link != null ? link.getLinkName() : "", TRANSMISSIONLINK);
	}

	private void detectDependency(String siteId, FailedNeResource neResource, String versionId) {
		try {
			FailureLevel failureStatus = FailureLevel.Full;
			// all NE on this site are failed
			List<InvNetworkElement> networkElements = invNetworkElementService.findBySiteIdAndVersionId(siteId,
					versionId);
			for (InvNetworkElement ne : networkElements)
				addFailedNe(new FailedNe(NepRiaRequestResult.newInstance(ne), failureStatus), neResource);

			// group the connected link (only having direction detected by site for the
			// parallel link detection
			Map<String, List<InvTransmissionLink>> connectedSitesLinks = new HashMap<String, List<InvTransmissionLink>>();

			// get the external links of a site
			List<InvTransmissionLink> externalSites = invTransmissionLinkService.getExternalLinksOfSite(siteId);
			for (InvTransmissionLink link : externalSites) {
				if (siteId.equals(link.getSite2Id())) {
					if (!connectedSitesLinks.containsKey(link.getSite1Id()))
						connectedSitesLinks.put(link.getSite1Id(), new ArrayList<InvTransmissionLink>());

					connectedSitesLinks.get(link.getSite1Id()).add(link);
				}
			}

			// if more than one link is connected then it is partial
			for (Entry<String, List<InvTransmissionLink>> e : connectedSitesLinks.entrySet()) {
				if (e.getValue().size() > 1)
					failureStatus = FailureLevel.Partial;
				else
					failureStatus = FailureLevel.Full;

				String failedSiteId = e.getKey();

				for (InvTransmissionLink rcaLink : e.getValue())
					addFailedLink(rcaLink.getId());

				List<InvTransmissionLink> internalSites = invTransmissionLinkService.getInternalLinksOfSite(siteId);
				for (InvTransmissionLink rcaLink : internalSites)
					addFailedLink(rcaLink.getId());

				networkElements = invNetworkElementService.findBySiteIdAndVersionId(failedSiteId, versionId);
				for (InvNetworkElement ne : networkElements)
					addFailedNe(new FailedNe(NepRiaRequestResult.newInstance(ne), failureStatus), neResource);

				detectDependency(failedSiteId, neResource, versionId);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void addFailedLink(String failedLinkId) {
		if (failedLinkId != null) {
			failedLinks.add(failedLinkId);
		}
	}

	private void addFailedNe(FailedNe failedNe, FailedNeResource neResource) {
		if (failedNe != null) {
			failedNEs.put(failedNe.getId(), failedNe);
			failedNesResourceIdById.put(failedNe.getId(), neResource);
		}
	}

	private void fillTopologyRelatedNEData(ElementFailureResult result) {
		for (FailedNe failedNe : failedNEs.values()) {
			NepRiaRequestResult ne = failedNe.getNe();
			if (ne != null) {
				FailedNeResource failedNeResource = getFailedNesResourceById(ne.getNeId());
				TopologyDependentNEsDto neDTO = new TopologyDependentNEsDto(ne.getNeType(), ne.getNeModel(),
						ne.getNeName(), ne.getSiteName(), failedNeResource.getResourceType(),
						failedNeResource.getResourceName(), ne.getStatus());
				result.getTopologyDependentNEsData().put(ne.getNeId(), neDTO);
			}
		}
	}

	public FailedNeResource getFailedNesResourceById(String id) {
		return failedNesResourceIdById.get(id);
	}
}
