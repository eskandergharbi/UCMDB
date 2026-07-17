package com.nettom.ace.ucmdb.domain.manager.dwdm;

import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.OSPConnectionRoute;
import com.nettom.ace.ucmdb.domain.model.OspConnectionLink;
import com.nettom.ace.ucmdb.domain.model.OspConnectionNode;
import com.nettom.ace.ucmdb.domain.model.PhysicalConnectivityRoute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PhysicalConnectivityLinkType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxPair;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperPair;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoStrand;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType;
import com.nettom.ace.ucmdb.domain.model.dwdm.TubePair;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.SpliceModule;
import com.nettom.ace.ucmdb.domain.model.network.mdf.InvMdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfPort;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.odf.OdfPort;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrameMagazine;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvBoard;
import com.nettom.ace.ucmdb.domain.service.VersionService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class PhysicalConnectivityRouteBuilder {

	private static final Log LOG = LogFactory.getLog(PhysicalConnectivityRouteBuilder.class);

	private Map<String, OspConnectionElement> updatedElements;

	public PhysicalConnectivityRouteBuilder(Map<String, OspConnectionElement> updatedElements) {

		this.updatedElements = updatedElements;
	}

	public Map<String, Map<String, OSPConnectionRoute>> fillRoutes(
			Map<String, Map<String, List<PhysicalConnectivityRoute>>> routes, String versionId) throws UcmdbException {

		VersionService versionService = UcmdbServiceProvider.getInstance().getVersionService();

		Map<String, Map<String, OSPConnectionRoute>> ospRoutes = new LinkedHashMap<String, Map<String, OSPConnectionRoute>>();

		Map<String, Integer> externalConnections = new HashMap<String, Integer>();
		Map<String, OspConnectionLink> externalConnectionNodes = new HashMap<String, OspConnectionLink>();

		for (String key : routes.keySet()) {
			Map<String, OSPConnectionRoute> ospconnectionRoutes = new LinkedHashMap<String, OSPConnectionRoute>();

			for (String id : routes.get(key).keySet()) {
				OSPConnectionRoute connectionRoute = null;
				List<PhysicalConnectivityRoute> connections = routes.get(key).get(id);

				for (PhysicalConnectivityRoute route : connections) {
					if (connectionRoute == null)
						connectionRoute = fillRoute(route, externalConnections, externalConnectionNodes, versionId,
								versionService);
					else {
						OSPConnectionRoute tempRoute = fillRoute(route, externalConnections, externalConnectionNodes,
								versionId, versionService);
						if (connectionRoute.getLinks() != null)
							connectionRoute.getLinks().addAll(tempRoute.getLinks());
						if (connectionRoute.getNodes() != null)
							connectionRoute.getNodes().putAll(tempRoute.getNodes());
						if (connectionRoute.getStrands() != null)
							connectionRoute.getStrands().addAll(tempRoute.getStrands());
					}

				}
				ospconnectionRoutes.put(id, connectionRoute);
			}

			ospRoutes.put(key, ospconnectionRoutes);
		}
		return ospRoutes;
	}

	private OSPConnectionRoute fillRoute(PhysicalConnectivityRoute physicalConnectivityRoute,
			Map<String, Integer> externalConnections, Map<String, OspConnectionLink> externalConnectionNodes,
			String versionId, VersionService versionService) throws UcmdbException {

		OSPConnectionRoute connectionRoute = new OSPConnectionRoute();

		Map<String, OspConnectionElement> elements = physicalConnectivityRoute.getConnections();

		Map<Integer, String> splicePosition = generateSpliceTraysPosistions(elements);

		String firstNodeId = null;
		String lastNodeId = null;

		String firstKey = (String) elements.keySet().toArray()[0];
		String nextKey = (String) elements.keySet().toArray()[1];

		OspConnectionElement currentElement = elements.get(firstKey);
		OspConnectionElement nextElement = elements.get(nextKey);

		firstNodeId = generateFirstLastNodeId(currentElement, nextElement, versionId, versionService);

		String lastKey = (String) elements.keySet().toArray()[elements.size() - 1];
		String previousKey = (String) elements.keySet().toArray()[elements.size() - 2];

		OspConnectionElement last = elements.get(lastKey);
		OspConnectionElement previous = elements.get(previousKey);

		lastNodeId = generateFirstLastNodeId(last, previous, versionId, versionService);

		if (firstNodeId != null) {
			Map<Integer, String> newSplicePositions = new LinkedHashMap<Integer, String>();

			for (int key : splicePosition.keySet()) {
				newSplicePositions.put(key + 1, splicePosition.get(key));
			}
		}

		connectionRoute = fillRoute(firstNodeId, lastNodeId, splicePosition, elements, externalConnections,
				externalConnectionNodes, versionId, versionService);

		return connectionRoute;
	}

	private OSPConnectionRoute fillRoute(String firstNodeId, String lastNodeId, Map<Integer, String> splicePosition,
			Map<String, OspConnectionElement> elements, Map<String, Integer> externalConnections,
			Map<String, OspConnectionLink> externalConnectionNodes, String versionId, VersionService versionService)
			throws UcmdbException {
		OSPConnectionRoute route = new OSPConnectionRoute();

		Set<String> nodes = new LinkedHashSet<String>();

		List<TubePair> pairs = new LinkedList<TubePair>();
		List<OspConnectionLink> routeLinks = new LinkedList<OspConnectionLink>();

		OspConnectionElement firstelement = null;
		for (int i = 0; i < elements.keySet().size(); i++) {
			String key = (String) elements.keySet().toArray()[i];
			OspConnectionElement element = elements.get(key);

			if (splicePosition.get(i) != null) {
				nodes.add(splicePosition.get(i));
			}
			if (i == 0)
				firstelement = element;
			if (i == 0 && firstNodeId != null) {
				nodes.add(firstNodeId);
			}

			if (element instanceof TubePair)
				pairs.add((TubePair) element);
			else
				nodes.add(element.getId());

			if (i == elements.keySet().size() - 1 && lastNodeId != null)
				nodes.add(lastNodeId);
		}
		Map<String, OspConnectionNode> ospconnectionNodes = new LinkedHashMap<String, OspConnectionNode>();

		for (String id : nodes) {
			OspConnectionNode node = fillOSPConnectionNode(id, elements, versionId);

			if (node != null) {
				ospconnectionNodes.put(node.getNodeId(), node);
			}
		}

		int linksCount = 0;
		for (int i = 1; i < ospconnectionNodes.values().size(); i++) {

			OspConnectionNode previous = (OspConnectionNode) ospconnectionNodes.values().toArray()[(i - 1)];
			OspConnectionNode current = (OspConnectionNode) ospconnectionNodes.values().toArray()[(i)];

			// case of external connection
			if (current.getSiteId().equals(previous.getSiteId())
					&& ((previous.getNodeType().equals(OspConnectionNodeType.NodeInterface)
							&& (current.getNodeType().equals(OspConnectionNodeType.MdfPort)
									|| current.getNodeType().equals(OspConnectionNodeType.OdfPort)))
							|| (current.getNodeType().equals(OspConnectionNodeType.NodeInterface)
									&& (previous.getNodeType().equals(OspConnectionNodeType.MdfPort)
											|| previous.getNodeType().equals(OspConnectionNodeType.OdfPort))))) {
				String key1 = previous.getParentId() + "-" + current.getParentId();
				String key2 = current.getParentId() + "-" + previous.getParentId();

				if (!externalConnections.containsKey(key1) && !externalConnections.containsKey(key2)) {
					externalConnections.put(key1, 1);
					externalConnections.put(key2, 1);

					OspConnectionLink link = new OspConnectionLink(null,
							PhysicalConnectivityLinkType.EXTERNALCONNECTION.toString(), previous, current,
							PhysicalConnectivityLinkType.EXTERNALCONNECTION, "");

					externalConnectionNodes.put(key1, link);
					externalConnectionNodes.put(key2, link);

					routeLinks.add(link);
				}
			}
			// case of MDF/ODF JUMPERING
			else if (current.getParentId().equals(previous.getParentId())
					&& ((current.getNodeType().equals(OspConnectionNodeType.OdfPort)
							&& previous.getNodeType().equals(OspConnectionNodeType.OdfPort))
							|| (current.getNodeType().equals(OspConnectionNodeType.MdfPort)
									&& previous.getNodeType().equals(OspConnectionNodeType.MdfPort)))) {
				OspConnectionLink link = new OspConnectionLink(null, PhysicalConnectivityLinkType.JUMPERING.toString(),
						previous, current, PhysicalConnectivityLinkType.JUMPERING, "Mdf Jumpering");
				routeLinks.add(link);
			} else {
				TubePair ospLink =null ;
				if(pairs.size()>linksCount)
				 ospLink= pairs.get(linksCount);

				String linkName = "";
				String label = "";
				String color = "";
				if (ospLink instanceof FoStrand) {
					linkName = ((FoStrand) ospLink).getName();
					label = UcmdbServiceProvider.getInstance().getFoStrandService().getFoStrandDescription((FoStrand) ospLink);
					color ="blue" ; //getFoStrandColor((FoStrand) ospLink);
				}
				if (ospLink instanceof CopperPair) {
					linkName = ((CopperPair) ospLink).getName();
					label = ((CopperPair) ospLink).getDescription();
					color = "green";//getCopperPairColor((CopperPair) ospLink);
				}
				if (ospLink instanceof CoaxPair) {
					linkName = ((CoaxPair) ospLink).getName();
					label = ((CoaxPair) ospLink).getDescription();
					color ="red" ; //getCoaxPairColor((CoaxPair) ospLink);
				}
				OspConnectionLink link = new OspConnectionLink(ospLink.getId(), linkName, previous, current,
						PhysicalConnectivityLinkType.CONNECTION, label);
				link.setColorString(color);
				routeLinks.add(link);

				linksCount++;
			}
		}

		route.setLinks((LinkedList<OspConnectionLink>) routeLinks);
		route.setNodes(ospconnectionNodes);
		String desc = versionService.getOspConnectionElementDescirption(versionId, firstelement.getId());

		route.setRouteName(desc);
		return route;
	}

	private OspConnectionNode fillOSPConnectionNode(String id, Map<String, OspConnectionElement> elements,
			String versionId) throws UcmdbException {
		OspConnectionNode connectionNode = null;

		OspConnectionElement connection = elements.get(id);

		if (connection == null)
			connection = PhysicalConnectivityUtils.getOspConnectionElement(versionId, updatedElements,
					id);

		if (connection != null) {
			if (connection instanceof NodeInterface) {
				NodeInterface nodeInterface = (NodeInterface) connection;
				InvBoard board=UcmdbServiceProvider.getInstance().getInvBoardService().loadById(nodeInterface.getNodeBoardId());

				NodeInterfaceBean nodeInterfaceBean = UcmdbServiceProvider.getInstance().getVersionService().getNodeInterfaceBean(versionId,

						board.getNodeId()+"-"+nodeInterface.getInterfaceName());

				if (nodeInterfaceBean == null)
					throw new UcmdbException("Node Not Found !");

				InvNode parentNode = nodeInterfaceBean.getNode();

				connectionNode = new OspConnectionNode(nodeInterface.getId(), nodeInterface.toString(),
						parentNode.getId(), parentNode.getName(), parentNode.getNodeType(),
						parentNode.getSiteId(), parentNode.getSiteName(),
						connection.getConnectionNodeType());
			} else if (connection instanceof OdfPort) {
				OdfPort port = (OdfPort) connection;

				InvFiberDistributionFrameMagazine odfMagazine = UcmdbServiceProvider.getInstance()
						.getInvFiberDistributionFrameMagazineService().loadById(port.getMagazine());
				String odfId = odfMagazine.getOdfId();

				InvFiberDistributionFrame parentNode = UcmdbServiceProvider.getInstance().getInvOdfService().findByVersionIdAndElementId(versionId, odfId);

				if (parentNode == null)
					throw new UcmdbException("Node Not Found !");

				connectionNode = new OspConnectionNode(port.getId(), port.toString(), parentNode.getId(),
						parentNode.getObjectId(), parentNode.getNodeType(), parentNode.getSiteId(),
						parentNode.getSiteName(), OspConnectionNodeType.OdfPort);
			} else if (connection instanceof MdfPort) {
				MdfPort port = (MdfPort) connection;

				InvMdfMagazine mdfMagazine = UcmdbServiceProvider.getInstance().getInvMdfMagazineService()
						.loadById(port.getMagazine());
				String mdfId = mdfMagazine.getNodeId();

				InvCopperDistributionFrame parentNode = UcmdbServiceProvider.getInstance().getInvCopperDistributionFrameService().findByVersionIdAndElementId(versionId, mdfId);

				if (parentNode == null)
					throw new UcmdbException("Node Not Found !");

				connectionNode = new OspConnectionNode(port.getId(), port.toString(), parentNode.getId(),
						parentNode.getObjectId(), parentNode.getNodeType(), parentNode.getSiteId(),
						parentNode.getSiteName(), OspConnectionNodeType.MdfPort);
			}
		} else {
			SpliceModule spliceModule = UcmdbServiceProvider.getInstance().getVersionService().getSpliceModule(versionId, id);

			if (spliceModule != null) {
				Site site = UcmdbServiceProvider.getInstance().getVersionService().getSite(versionId, spliceModule.getSiteId());

				connectionNode = new OspConnectionNode(spliceModule.getId(), spliceModule.toString(),
						spliceModule.getId(), spliceModule.getName(), PossibleNodeType.SpliceModule,
						spliceModule.getSiteId(), site.getName(), OspConnectionNodeType.FoStrand);
			} else {
				Site site = UcmdbServiceProvider.getInstance().getVersionService().getSite(versionId, id);

				if (site == null) {
					LOG.error("OSP Element with Id : " + id + " Not Found");
					throw new UcmdbException("OSP Element Not Found");
				}

				connectionNode = new OspConnectionNode(site.getID_NPT(), site.getObjectId(), site.getID_NPT(),
						site.getName(), PossibleNodeType.Site, site.getID_NPT(), site.getObjectId(),
						OspConnectionNodeType.FoStrand);
			}
		}

		return connectionNode;
	}

	private Map<Integer, String> generateSpliceTraysPosistions(Map<String, OspConnectionElement> elements) {
		Map<Integer, String> splicePosition = new LinkedHashMap<Integer, String>();
		// get Splice Trays
		for (int i = 0; i < elements.size() - 1; i++) {
			String key = (String) elements.keySet().toArray()[i];
			String nextKey = (String) elements.keySet().toArray()[i + 1];
			OspConnectionElement currentElement = elements.get(key);
			OspConnectionElement nextElement = elements.get(nextKey);

			if (currentElement instanceof TubePair && nextElement instanceof TubePair) {
				String spliceId = null;

				if (currentElement.getBackConnection() != null
						&& currentElement.getBackConnection().equals(nextElement.getId())) {
					spliceId = currentElement.getBackConnection().getNodeId();
				} else if (currentElement.getFrontConnection() != null
						&& currentElement.getFrontConnection().equals(nextElement.getId())) {
					spliceId = currentElement.getFrontConnection().getNodeId();
				}

				if (spliceId != null) {
					splicePosition.put(i + 1, spliceId);
				}
			}
		}
		return splicePosition;
	}

	private String generateFirstLastNodeId(OspConnectionElement first, OspConnectionElement next, String versionId,
			VersionService versionService) {

		String firstNodeId = null;
		if (first instanceof TubePair) {
			String nextSite = null;

			if (first.getBackConnection() != null && first.getBackConnectionId().equals(next.getId())) {
				if (first.getFrontConnection() != null) {
					if (first.getFrontConnectionType().equals(OspConnectionNodeType.FoStrand)
							|| first.getFrontConnectionType().equals(OspConnectionNodeType.CopperPair)
							|| first.getFrontConnectionType().equals(OspConnectionNodeType.CoaxPair)) {
						String frontId = first.getFrontConnection().getNodeId();
						if (versionService.getSpliceModule(versionId, frontId) != null)
							return first.getFrontConnection().getNodeId();
						else
							return first.getFrontConnectionId();
					} else
						return first.getFrontConnectionId();
				} else {
					String nodeId = first.getBackConnection().getNodeId();

					nextSite = getSiteforNodeId(nodeId, versionId);
				}
			} else if (first.getFrontConnection() != null && first.getFrontConnectionId().equals(next.getId())) {
				if (first.getBackConnection() != null) {
					if (first.getBackConnectionType().equals(OspConnectionNodeType.FoStrand)
							|| first.getBackConnectionType().equals(OspConnectionNodeType.CopperPair)
							|| first.getBackConnectionType().equals(OspConnectionNodeType.CoaxPair)) {
						String backId = first.getFrontConnection().getNodeId();
						if (versionService.getSpliceModule(versionId, backId) != null)
							return first.getBackConnection().getNodeId();
						else
							return first.getBackConnectionId();
					} else
						return first.getBackConnectionId();
				} else {
					String nodeId = first.getFrontConnection().getNodeId();

					nextSite = getSiteforNodeId(nodeId, versionId);
				}
			}

			Collection<Site> sites = null;

			if (first instanceof FoStrand) {
				FoStrand strand = (FoStrand) first;
				sites = versionService.getFoStrandSites(versionId, strand);

				Site site1 = (Site) sites.toArray()[0];
				Site site2 = (Site) sites.toArray()[1];

				if (site1.getID_NPT().equals(nextSite))
					return site2.getID_NPT();
				else
					return site1.getID_NPT();
			}
		}

		return firstNodeId;
	}

	private String getSiteforNodeId(String nodeId, String versionId) {

		String siteId = UcmdbServiceProvider.getInstance().getVersionService().getPairSite(nodeId, versionId);

		return siteId;
	}
	/*
	private String getFoStrandColor(FoStrand strand) {
		String cableTypeId = strand.getCableTube().getCable().getType().getId();
		FOCableType cableType = catalogViewService.getFoCableType(cableTypeId);
		BufferType subUnit = null;
		if (cableType != null) {
			for (BufferType buffer : cableType.getBufferTypes()) {
				if (buffer.getName().equals(strand.getCableTube().getName())) {
					subUnit = buffer;
					break;
				}
			}
			if (subUnit != null) {
				for (StrandType cableStrand : subUnit.getStrandTypes()) {
					if (strand.getName().equals(cableStrand.getName()))
						return cableStrand.getRingColor();
				}
			}

		}
		return null;
	}

	
	 * private String getCopperPairColor(CopperPair pair) { String cableTypeId =
	 * pair.getCableTube().getCable().getType().getId(); CopperCableType cableType =
	 * catalogViewService.getCopperCableType(cableTypeId); CableGroupType subUnit =
	 * null; for (CableGroupType buffer : cableType.getCableGroupTypes()) { if
	 * (buffer.getName().equals(pair.getCableTube().getName())) { subUnit = buffer;
	 * break; } } if (subUnit != null) { for (CableUnitType strand :
	 * subUnit.getCableUnitTypes()) { if (strand.getName().equals(pair.getName()))
	 * return strand.getRingColor(); } } return null; }
	 * 
	 * private String getCoaxPairColor(CoaxPair pair) { String cableTypeId =
	 * pair.getCableTube().getCable().getType().getId(); CoaxCableType cableType =
	 * catalogViewService.getCoaxCableType(cableTypeId); CableGroupType subUnit =
	 * null; for (CableGroupType buffer : cableType.getCableGroupTypes()) { if
	 * (buffer.getName().equals(pair.getCableTube().getName())) { subUnit = buffer;
	 * break; } } if (subUnit != null) { for (CableUnitType strand :
	 * subUnit.getCableUnitTypes()) { if (strand.getName().equals(pair.getName()))
	 * return strand.getRingColor(); } } return null; }
	 */
}
