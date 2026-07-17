package com.nettom.ace.ucmdb.domain.manager.dwdm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.AceException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.OSPConnectionRoute;
import com.nettom.ace.ucmdb.domain.model.OspConnectionLink;
import com.nettom.ace.ucmdb.domain.model.OspConnectionNode;
import com.nettom.ace.ucmdb.domain.model.PhysicalConnectivityRoute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PhysicalConnectivityLinkType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dto.PhysicalConnectivityDTO;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxPair;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxSubUnit;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperPair;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperSubUnit;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoBufferTube;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoStrand;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType;
import com.nettom.ace.ucmdb.domain.model.dwdm.QOspConnection;
import com.nettom.ace.ucmdb.domain.model.dwdm.TubePair;
import com.nettom.ace.ucmdb.domain.model.logicalview.LVNode;
import com.nettom.ace.ucmdb.domain.model.logicalview.LVOspLink;
import com.nettom.ace.ucmdb.domain.model.network.SpliceModule;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.view.LogicalViewLayerBean;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvBoard;
import com.nettom.ace.ucmdb.domain.service.VersionService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class PhysicalConnectivityManager implements HasLogger {

	@Autowired
	VersionService versionService;

	/**
	 * @param ospConnectionNodeId can be an OSPConnectionId
	 *                            (FoStrand,CopperPair,ODFPort,MdfPort,NodeInterface)
	 *                            or
	 *                            (FoCable,FoBufferTube,CopperCable,CopperSubUnit,SpliceModule).
	 * @param versionId
	 * @return the Map of physical Connectivity for the selected Element. the key of
	 *         the map is the OSP connection Element Id. The inner Map key is the
	 *         connection side (Front or Back). The Physical connectivity route
	 *         represents an end to end path starting from a certain OSP connection
	 *         Element.
	 */
	public Map<String, Map<String, PhysicalConnectivityRoute>> getPhysicalConnectivity(String ospConnectionNodeId,
			String versionId,Map<String, Map<String, OspConnection>> adjacencyMap,Map<String, OspConnectionElement> cashedElements ) throws UcmdbException {
 
		
		Map<String, Map<String, PhysicalConnectivityRoute>> ospConnectionRoutes = new LinkedHashMap<String, Map<String, PhysicalConnectivityRoute>>();
		Set<String> siteIds = new HashSet<>();

		// ospConnectionNodeId is not an OSPConnection --> check if
		// (FoCable,FoBufferTube,CopperCable,CopperSubUnit,SpliceModule).

		Set<OspConnectionElement> elementsToFindConnectivity = getElementsToFindConnectivity(ospConnectionNodeId,
				versionId);

		// get the Physical Connectivity Routes for the Back and Front End of an
		// OSPConnectionElement.

		for (OspConnectionElement element : elementsToFindConnectivity) {
			List<OspConnection> connectionsList= UcmdbServiceProvider.getInstance().getOspConnectionService()
					.findAnyMatching(QOspConnection.ospConnection.element1Id.eq(element.getId()).or(QOspConnection.ospConnection.element2Id.eq(element.getId()))); 
			OspConnection back = connectionsList.stream().filter(
					el -> {
						return 
								(el.getElement1End().equals(OspConnection.BACK) && el.getElement1Id().equals(element.getId()))
					||  (el.getElement2End().equals(OspConnection.BACK)
							&& el.getElement2Id().equals(element.getId())) ;
					})
					.findFirst().orElse(null);
			OspConnection front =connectionsList.stream().filter(
					el -> {
						return 
								(el.getElement1End().equals(OspConnection.FRONT) && el.getElement1Id().equals(element.getId()))
					||  (el.getElement2End().equals(OspConnection.FRONT)
							&& el.getElement2Id().equals(element.getId())) ;
					})
					.findFirst().orElse(null);

			element.setFrontConnection(front);
			element.setBackConnection(back);
			String backId = element.getBackConnectionId();
			String frontId = element.getFrontConnectionId();

			// get Back connectivity
			if (back != null) {
				String sideId = null;

				sideId = backId;

				Set<String> connections = new LinkedHashSet<String>();

				connections.add(element.getId());
				connections.add(sideId);
				PhysicalConnectivityRoute route = getPhysicalConnectivity(back, sideId, connections, adjacencyMap,
						versionId, cashedElements);

				if (!ospConnectionRoutes.containsKey(element.getId())) {
					Map<String, PhysicalConnectivityRoute> ospMap = new LinkedHashMap<String, PhysicalConnectivityRoute>();
					ospMap.put(OspConnection.BACK, route);
					ospConnectionRoutes.put(element.getId(), ospMap);
				} else {
					ospConnectionRoutes.get(element.getId()).put(OspConnection.BACK, route);
				}
			}

			// get Front Connectivity
			if (front != null) {
				String sideId = null;

				sideId = frontId;

				Set<String> connections = new LinkedHashSet<String>();
				connections.add(element.getId());
				connections.add(sideId);

				PhysicalConnectivityRoute route = getPhysicalConnectivity(front, sideId, connections, adjacencyMap,
						versionId, cashedElements);

				if (!ospConnectionRoutes.containsKey(element.getId())) {
					Map<String, PhysicalConnectivityRoute> ospMap = new LinkedHashMap<String, PhysicalConnectivityRoute>();
					ospMap.put(OspConnection.FRONT, route);
					ospConnectionRoutes.put(element.getId(), ospMap);
				} else {
					ospConnectionRoutes.get(element.getId()).put(OspConnection.FRONT, route);
				}
			}

		}
		return ospConnectionRoutes;

	}

	private Set<OspConnectionElement> getElementsToFindConnectivity(String ospConnectionNodeId, String versionId) {
		Set<OspConnectionElement> elementsToFindConnectivity = new LinkedHashSet<OspConnectionElement>();

		// Check if ospConnectionNodeId is an OSPConnection

		OspConnectionElement connection = versionService.getOspConnectionElement(versionId, ospConnectionNodeId);

		if (connection != null) {
			elementsToFindConnectivity.add(connection);
			return elementsToFindConnectivity;
		} else {
			FoCable cable = versionService.getFoCable(versionId, ospConnectionNodeId);

			// FOCable
			if (cable != null) {
				Collection<FoStrand> strands = versionService.getFoStrandsForCable(versionId, cable.getId());

				if (strands != null && strands.size() > 0)
					elementsToFindConnectivity.addAll(strands);
				return elementsToFindConnectivity;
			}

			// FO Buffer Tube
			FoBufferTube foBufferTube = versionService.getFoBufferTube(versionId, ospConnectionNodeId);

			if (foBufferTube != null) {
				Collection<FoStrand> strands = versionService.getFoStrandsForTube(versionId, foBufferTube.getId());

				if (strands != null && strands.size() > 0)
					elementsToFindConnectivity.addAll(strands);
				return elementsToFindConnectivity;
			}

			// Copper Cable
			CopperCable copperCable = versionService.getCopperCable(versionId, ospConnectionNodeId);

			if (copperCable != null) {
				Collection<CopperPair> pairs = versionService.getCopperPairsForCopperCable(versionId,
						copperCable.getId());

				if (pairs != null && pairs.size() > 0)
					elementsToFindConnectivity.addAll(pairs);
			}

			// Copper Sub Unit
			CopperSubUnit copperSubUnit = versionService.getCopperSubUnitById(versionId, ospConnectionNodeId);

			if (copperSubUnit != null) {
				Collection<CopperPair> pairs = versionService.getCopperPairsForSubUnit(versionId,
						copperSubUnit.getId());

				if (pairs != null && pairs.size() > 0)
					elementsToFindConnectivity.addAll(pairs);
			}

			// Coax Cable
			CoaxCable coaxCable = versionService.getCoaxCable(versionId, ospConnectionNodeId);

			if (coaxCable != null) {
				Collection<CoaxPair> pairs = versionService.getCoaxPairsForCoaxCable(versionId, coaxCable.getId());

				if (pairs != null && pairs.size() > 0)
					elementsToFindConnectivity.addAll(pairs);
			}

			// Coax Sub Unit
			CoaxSubUnit coaxSubUnit = versionService.getCoaxSubUnitById(versionId, ospConnectionNodeId);

			if (coaxSubUnit != null) {
				Collection<CoaxPair> pairs = versionService.getCoaxPairsForSubUnit(versionId, coaxSubUnit.getId());

				if (pairs != null && pairs.size() > 0)
					elementsToFindConnectivity.addAll(pairs);
			}

			// Splice Module
			SpliceModule spliceModule = versionService.getSpliceModule(versionId, ospConnectionNodeId);

			if (spliceModule != null) {
				List<OspConnection> connections = versionService.getOspConnectionBySpliceModuleId(versionId,
						spliceModule.getId());

				if (connections != null) {
					for (OspConnection ospConnection : connections) {
						OspConnectionElement connectionElement1 = null;
						OspConnectionElement connectionElement2 = null;

						if (ospConnection.getElement1Id() != null)
							connectionElement1 = versionService.getOspConnectionElement(versionId,
									ospConnection.getElement1Id());

						if (ospConnection.getElement2Id() != null)
							connectionElement2 = versionService.getOspConnectionElement(versionId,
									ospConnection.getElement2Id());

						if (connectionElement1 != null && connectionElement2 != null) {
							elementsToFindConnectivity.add(connectionElement1);
							elementsToFindConnectivity.add(connectionElement2);
						}
					}
				}
			}

			return elementsToFindConnectivity;
		}
	}

	private PhysicalConnectivityRoute getPhysicalConnectivity(OspConnection initialConnection, String sideId,
			Set<String> connections, Map<String, Map<String, OspConnection>> adjacencyMap, String versionId,
			Map<String, OspConnectionElement> cashedElements) throws UcmdbException {

		PhysicalConnectivityRoute route = new PhysicalConnectivityRoute();

		LinkedList<OspConnection> ospConnections = new LinkedList<OspConnection>();

		LinkedHashSet<String> visitedConnections = new LinkedHashSet<String>();

		ospConnections.add(initialConnection);

		OspConnectionElement element = versionService.getOspConnectionElement(versionId, sideId);
		if (cashedElements.containsKey(sideId))
			element = cashedElements.get(sideId);

		if (!(element instanceof NodeInterface))
			breadthFirst(ospConnections, connections, initialConnection, sideId, visitedConnections, versionId,
					cashedElements, adjacencyMap);

		route = fillPhysicalConnectivityRoute(connections, versionId, cashedElements);

		return route;
	}

	/**
	 * @param currentConnection
	 * @param sideId
	 * @param visitedConnections
	 * @param adjacency
	 * @return this method is used to get the next OspConnection.
	 */
	private List<OspConnection> breadthFirst(List<OspConnection> ospConnections, Set<String> connections,
			OspConnection currentConnection, String sideId, Set<String> visitedConnections, String versionId,
			Map<String, OspConnectionElement> cashedElements, Map<String, Map<String, OspConnection>> adjacencyMap) {

		Map<String, OspConnection> adjacentConnections = getAdjacencyMap(currentConnection,versionId,cashedElements);

		boolean connected = false;
		boolean isNodeInterfae = false;

		if (!visitedConnections.contains(currentConnection.getId()))
			if (adjacentConnections != null && adjacentConnections.size() > 0) {
				for (OspConnection connection : adjacentConnections.values()) {
					if (connection.getElement1Id().equals(sideId)) {
						OspConnectionElement element1 = PhysicalConnectivityUtils.getOspConnectionElement(versionId,
								cashedElements, sideId);

						visitedConnections.add(currentConnection.getId());
						currentConnection = connection;
						sideId = connection.getElement2Id();

						OspConnectionElement element2 = PhysicalConnectivityUtils.getOspConnectionElement(versionId,
								cashedElements, sideId);

						connected = true;
						ospConnections.add(connection);

						connections.add(sideId);
						if (element2 instanceof NodeInterface || element1 instanceof NodeInterface)
							isNodeInterfae = true;

						break;
					}

					if (connection.getElement2Id().equals(sideId)) {
						OspConnectionElement element1 = PhysicalConnectivityUtils.getOspConnectionElement(versionId,
								cashedElements, sideId);

						visitedConnections.add(currentConnection.getId());
						currentConnection = connection;
						sideId = connection.getElement1Id();

						OspConnectionElement element2 = PhysicalConnectivityUtils.getOspConnectionElement(versionId,
								cashedElements, sideId);

						connected = true;
						ospConnections.add(connection);

						connections.add(sideId);
						if (element2 instanceof NodeInterface || element1 instanceof NodeInterface)
							isNodeInterfae = true;
						break;
					}
				}
			}

		if (connected && !isNodeInterfae)
			breadthFirst(ospConnections, connections, currentConnection, sideId, visitedConnections, versionId,
					cashedElements, adjacencyMap);

		return ospConnections;
	}

	private Map<String, OspConnection> getAdjacencyMap(OspConnection connection, String versionId,Map<String, OspConnectionElement> cashedElements) {
		// get the first Adjacent OSP Connection
				String element1Id = connection.getElement1Id();
				String element1Side = connection.getElement1End();

				Map<String, OspConnection> adjacent = new LinkedHashMap<String, OspConnection>();

				if (element1Id != null && element1Side != null) {
					OspConnectionElement ospConnectionElement = PhysicalConnectivityUtils.getOspConnectionElement(versionId,
							cashedElements, element1Id,connection.getElement1Type());
					if(ospConnectionElement!=null)
						
					{
						List<OspConnection> connections=UcmdbServiceProvider.getInstance().getOspConnectionService().findAnyMatching(QOspConnection.ospConnection.element1Id.eq(ospConnectionElement.getId()).or(QOspConnection.ospConnection.element2Id.eq(ospConnectionElement.getId())));
						if (ospConnectionElement != null) {
							if (element1Side.equals(OspConnection.FRONT)) {
								OspConnection backConnection = connections.stream().filter(el-> el.getElement2End().equals(OspConnection.BACK)).findAny().orElse(null);

								if (backConnection != null)
									adjacent.put(backConnection.getId(), backConnection);
							} else if (element1Side.equals(OspConnection.BACK)) {
								OspConnection frontConnection =connections.stream().filter(el-> el.getElement2End().equals(OspConnection.FRONT)).findAny().orElse(null);

								if (frontConnection != null)
									adjacent.put(frontConnection.getId(), frontConnection);
							}
						}
					}
				}

				// get the Second Adjacent OSP Connection
				String element2Id = connection.getElement2Id();
				String element2Side = connection.getElement2End();

				if (element2Id != null && element2Side != null) {
					OspConnectionElement ospConnectionElement = PhysicalConnectivityUtils.getOspConnectionElement(versionId,
							cashedElements, element2Id,connection.getElement2Type());
					if(ospConnectionElement!=null)
					{
						List<OspConnection> connections=UcmdbServiceProvider.getInstance().getOspConnectionService().findAnyMatching(QOspConnection.ospConnection.element1Id.eq(ospConnectionElement.getId()).or(QOspConnection.ospConnection.element2Id.eq(ospConnectionElement.getId())));

						if (ospConnectionElement != null) {
							if (element2Side.equals(OspConnection.FRONT)) {
								OspConnection backConnection = connections.stream().filter(el-> el.getElement2End().equals(OspConnection.BACK)).findAny().orElse(null);

								if (backConnection != null)
									adjacent.put(backConnection.getId(), backConnection);
							} else if (element2Side.equals(OspConnection.BACK)) {
								OspConnection frontConnection = connections.stream().filter(el-> el.getElement2End().equals(OspConnection.FRONT)).findAny().orElse(null);

								if (frontConnection != null)
									adjacent.put(frontConnection.getId(), frontConnection);
							}
						}
					}
		            
				}

				 return adjacent;
	}

	private PhysicalConnectivityRoute fillPhysicalConnectivityRoute(Set<String> connections, String versionId,
			Map<String, OspConnectionElement> cashedElements) {
		PhysicalConnectivityRoute route = new PhysicalConnectivityRoute();
		LinkedList<String> strands = new LinkedList<String>();
		Map<String, OspConnectionElement> connectionsElements = new LinkedHashMap<String, OspConnectionElement>();

		for (int i = 0; i < connections.size(); i++) {
			String id = (String) connections.toArray()[i];

			OspConnectionElement element = PhysicalConnectivityUtils.getOspConnectionElement(versionId, cashedElements,
					id);

			connectionsElements.put(element.getId(), element);

			if (element instanceof TubePair)
				strands.add(element.getId());

			if (i == 0)
				route.setFistElement(element);

			if (i == connections.size() - 1)
				route.setLastElement(element);
		}

		route.setStrands(strands);
		route.setConnections(connectionsElements);

		return route;
	}

	/**
	 * @param versionId
	 * @return this method is used to get the adjacent OspConnection for all
	 *         OspConnections the Front OSP Connection and The Back OSP Connection.
	 *         This method is used to store the graph of OSP connections adjacency
	 *         to be used to auto-deduce physical connectivity starting from an OSP
	 *         Connection Element.
	 */
	public void fillGraph(Map<String, Map<String, OspConnection>> adjacencyMap,
			Map<String, OspConnectionElement> cashedElements, String versionId) {

		adjacencyMap = new LinkedHashMap<String, Map<String, OspConnection>>();

		Map<String, OspConnection> ospconnections = new LinkedHashMap<String, OspConnection>();

//		ospconnections.putAll(versionService.getOspConnectionMap(versionId));
		toLinkedMap(versionService.getOspConnections(versionId), ospconnections);

		for (OspConnection connection : ospconnections.values()) {
			getLogger().info("caching osp cnnection : "+connection.getId());
			addOspConnectionToAdjacent(connection, false, versionId, cashedElements, adjacencyMap);
		}
	}

	public static void toLinkedMap(Iterable<OspConnection> ospConnectionList, Map<String, OspConnection> result) {
		for (OspConnection c : ospConnectionList) {
			result.put(c.getId(), c);
		}
	}

	public void addOspConnectionToAdjacent(OspConnection connection, boolean fake, String versionId,
			Map<String, OspConnectionElement> cashedElements, Map<String, Map<String, OspConnection>> adjacencyMap) {

		// get the first Adjacent OSP Connection
		String element1Id = connection.getElement1Id();
		String element1Side = connection.getElement1End();

		Map<String, OspConnection> adjacent = new LinkedHashMap<String, OspConnection>();

		if (element1Id != null && element1Side != null) {
			OspConnectionElement ospConnectionElement = PhysicalConnectivityUtils.getOspConnectionElement(versionId,
					cashedElements, element1Id,connection.getElement1Type());
			if(ospConnectionElement==null)
				return ;
            List<OspConnection> connections=UcmdbServiceProvider.getInstance().getOspConnectionService().findAnyMatching(QOspConnection.ospConnection.element1Id.eq(ospConnectionElement.getId()).or(QOspConnection.ospConnection.element2Id.eq(ospConnectionElement.getId())));
			if (ospConnectionElement != null) {
				if (element1Side.equals(OspConnection.FRONT)) {
					OspConnection backConnection = connections.stream().filter(
							el -> {
								return 
										(el.getElement1End().equals(OspConnection.BACK) && el.getElement1Id().equals(ospConnectionElement.getId()))
							||  (el.getElement2End().equals(OspConnection.BACK)
									&& el.getElement2Id().equals(ospConnectionElement.getId())) ;
							})
							.findFirst().orElse(null);

					if (backConnection != null)
						adjacent.put(backConnection.getId(), backConnection);
				} else if (element1Side.equals(OspConnection.BACK)) {
					OspConnection frontConnection =connections.stream().filter(
							el -> {
								return 
										(el.getElement1End().equals(OspConnection.BACK) && el.getElement1Id().equals(ospConnectionElement.getId()))
							||  (el.getElement2End().equals(OspConnection.BACK)
									&& el.getElement2Id().equals(ospConnectionElement.getId())) ;
							})
							.findFirst().orElse(null);

					if (frontConnection != null)
						adjacent.put(frontConnection.getId(), frontConnection);
				}
			}
		}

		// get the Second Adjacent OSP Connection
		String element2Id = connection.getElement2Id();
		String element2Side = connection.getElement2End();

		if (element2Id != null && element2Side != null) {
			OspConnectionElement ospConnectionElement = PhysicalConnectivityUtils.getOspConnectionElement(versionId,
					cashedElements, element2Id,connection.getElement2Type());
			if(ospConnectionElement==null)
				return ;
            List<OspConnection> connections=UcmdbServiceProvider.getInstance().getOspConnectionService().findAnyMatching(QOspConnection.ospConnection.element1Id.eq(ospConnectionElement.getId()).or(QOspConnection.ospConnection.element2Id.eq(ospConnectionElement.getId())));

			if (ospConnectionElement != null) {
				if (element2Side.equals(OspConnection.FRONT)) {
					OspConnection backConnection = connections.stream().filter(el-> el.getElement2End().equals(OspConnection.BACK)).findAny().orElse(null);

					if (backConnection != null)
						adjacent.put(backConnection.getId(), backConnection);
				} else if (element2Side.equals(OspConnection.BACK)) {
					OspConnection frontConnection = connections.stream().filter(el-> el.getElement2End().equals(OspConnection.FRONT)).findAny().orElse(null);

					if (frontConnection != null)
						adjacent.put(frontConnection.getId(), frontConnection);
				}
			}
		}

		if (!adjacencyMap.containsKey(connection.getId())) {
			adjacencyMap.put(connection.getId(), new LinkedHashMap<String, OspConnection>());
		}
		if (adjacent != null && adjacent.size() > 0) {
			adjacencyMap.get(connection.getId()).putAll(adjacent);
		}

	}

	void getPhysicalConnectivityView(String versionId, String sourceId, Set<String> siteIds) {
		Map<String, Map<String, OspConnection>> adjacencyMap = null;
		Map<String, OspConnectionElement> cashedElements = new HashMap<String, OspConnectionElement>();

		fillGraph(adjacencyMap, cashedElements, versionId);

		Set<String> idsToRunAlgo = new HashSet<>();
		idsToRunAlgo.add(sourceId);

		NodeInterfaceBean oInterface = versionService.getNodeInterfaceBean(versionId, sourceId);
		if (oInterface != null && oInterface.hasConnection()) {
			TransmissionLink link = versionService.getTrLink(versionId, oInterface.getFirstLinkId());
			if (link != null) {
				if (link.getNodeInterface1Id().equals(oInterface.getId()))
					oInterface = versionService.getNodeInterfaceBean(versionId, link.getNodeInterface2Id());
			}
			if (oInterface.getNode() instanceof InvOpticalSplitter) {
				sourceId = oInterface.getId();
			}
		}
		Map<String, Set<String>> splitterInterfacesStart = new HashMap<>();
		fillSplitterInterfaces(splitterInterfacesStart, versionId, versionService, sourceId);
		if (splitterInterfacesStart.size() > 0) {
			idsToRunAlgo.addAll(splitterInterfacesStart.values().iterator().next());
		}

		for (String idToRun : idsToRunAlgo) {
			Map<String, Set<String>> splitterInterfaces = null;// fillData( idToRun, siteIds,versionId);

		}

	}

	private void fillSplitterInterfaces(Map<String, Set<String>> splitterInterfaces, String versionId,
			VersionService versionService, String ospNodeId) {
		NodeInterfaceBean nodeInterfaceBean = versionService.getNodeInterfaceBean(versionId, ospNodeId);
		if (nodeInterfaceBean != null) {
			InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
					.findAnyMatching(QInvNetworkElement.invNetworkElement.id.eq(nodeInterfaceBean.getId())
					.and(QInvNetworkElement.invNetworkElement.nodeType.eq(nodeInterfaceBean.getNodeType())))
					.stream().findFirst().orElse(null);
					
					
					
			if (nodeInterfaceBean.getInterfaceType() == NodeInterfaceType.ONT) {
				// Find all OLT
				for (NodeInterfaceBean o : UcmdbServiceProvider.getInstance().getNodeInterfaceService()
						.getNodeInterfacesList(invNetworkElement)) {
					if (o.getInterfaceType() == NodeInterfaceType.OLT) {
						Set<String> setInterfaces = splitterInterfaces.get(invNetworkElement.getId());
						if (setInterfaces == null) {
							setInterfaces = new HashSet<>();
							splitterInterfaces.put(invNetworkElement.getId(), setInterfaces);
						}
						setInterfaces.add(o.getID_NPT());
					}
				}
			} else if (nodeInterfaceBean.getInterfaceType() == NodeInterfaceType.OLT) {
				// Find all ONT
				for (NodeInterfaceBean o : UcmdbServiceProvider.getInstance().getNodeInterfaceService()
						.getNodeInterfacesList(invNetworkElement)) {
					if (o.getInterfaceType() == NodeInterfaceType.ONT) {
						Set<String> setInterfaces = splitterInterfaces.get(invNetworkElement.getId());
						if (setInterfaces == null) {
							setInterfaces = new HashSet<>();
							splitterInterfaces.put(invNetworkElement.getId(), setInterfaces);
						}
						setInterfaces.add(o.getID_NPT());
					}
				}
			}
		}
	}

	private Map<String, Set<String>> fillData(String id, Set<String> siteIds,LogicalViewLayerBean copper, LogicalViewLayerBean external, LogicalViewLayerBean jumper,
			LogicalViewLayerBean telecomNodesLayer, String versionId,
			Map<String, OspConnectionElement> updatedElements,Map<String, Map<String, OspConnection>> adjacencyMap) throws UcmdbException {
		Map<String, Map<String, OSPConnectionRoute>> routes = getPhysicalConnectivityRoute(id, versionId,
				updatedElements,adjacencyMap);
		
		Map<String, Set<String>> splitterInterfaces = new HashMap<>();

		for (Map<String, OSPConnectionRoute> oMap : routes.values()) {
			for (OSPConnectionRoute route : oMap.values()) {
				splitterInterfaces.putAll(fillDataRoute(route, siteIds, copper, external, jumper, telecomNodesLayer,versionId));
			}
		}
		return splitterInterfaces;
	}

	private Map<String, Set<String>> fillDataRoute(OSPConnectionRoute route, Set<String> siteIds,
			LogicalViewLayerBean copper, LogicalViewLayerBean external, LogicalViewLayerBean jumper,
			LogicalViewLayerBean telecomNodesLayer, String versionId)
			throws UcmdbException {
		Map<String, Set<String>> splitterInterfaces = new HashMap<>();

		for (OspConnectionLink link : route.getLinks()) {
			OspConnectionNode fromNodeOsp = link.getFromNode();
			OspConnectionNode toNodeOsp = link.getToNode();

			if (fromNodeOsp.getNodeType() == OspConnectionNodeType.NodeInterface
					&& fromNodeOsp.getParentType() == PossibleNodeType.Optical_Splitter) {
				fillSplitterInterfaces(splitterInterfaces, versionId, versionService, fromNodeOsp.getNodeId());
			}

			if (toNodeOsp.getNodeType() == OspConnectionNodeType.NodeInterface
					&& toNodeOsp.getParentType() == PossibleNodeType.Optical_Splitter) {
				fillSplitterInterfaces(splitterInterfaces, versionId, versionService, toNodeOsp.getNodeId());
			}

			LVNode fromNode = createLvNode(fromNodeOsp, versionId, versionService);
			LVNode toNode = createLvNode(toNodeOsp, versionId, versionService);

			siteIds.add(fromNodeOsp.getSiteId());
			siteIds.add(toNodeOsp.getSiteId());

			telecomNodesLayer.getVertexes().put(fromNode.getNptId(), fromNode);
			telecomNodesLayer.getVertexes().put(toNode.getNptId(), toNode);

			LVOspLink lvLink = new LVOspLink();
			lvLink.setFrom(fromNode);
			lvLink.setTo(toNode);
			lvLink.setObjectId(link.getLabel());
			lvLink.setLabel(link.getLabel());
			lvLink.setOspElementId1(fromNodeOsp.getNodeId());
			lvLink.setOspElementId2(toNodeOsp.getNodeId());
			lvLink.setParentType1(fromNodeOsp.getParentType());
			lvLink.setParentType2(toNodeOsp.getParentType());
			lvLink.setNodeType1(fromNodeOsp.getNodeType());
			lvLink.setNodeType2(toNodeOsp.getNodeType());

			if (link.getLinkId() == null) {
				String key = fromNodeOsp.getParentObjectId() + " - " + toNodeOsp.getParentObjectId();
				if (fromNodeOsp.getParentObjectId().compareTo(toNodeOsp.getParentObjectId()) > 0)
					key = toNodeOsp.getParentObjectId() + " - " + fromNodeOsp.getParentObjectId();
				lvLink.setObjectId(key);
				lvLink.setLabel(key);
			}

			String key = lvLink.getLabel();

			if (link.getLinkType() == PhysicalConnectivityLinkType.EXTERNALCONNECTION) {
				if (!external.getEdges().containsKey(key))
					external.getEdges().put(key, lvLink);
			} else if (link.getLinkType() == PhysicalConnectivityLinkType.JUMPERING) {
				if (!jumper.getEdges().containsKey(key))
					jumper.getEdges().put(key, lvLink);
			} else {
				if (!copper.getEdges().containsKey(key))
					copper.getEdges().put(key, lvLink);
			}
		}
		return splitterInterfaces;
	}

	/**
	 * @param connectedNodes
	 * @param versionService
	 * @return this method get the OSPConnectionRoute from OSPConnections
	 */
	public Map<String, Map<String, OSPConnectionRoute>> getPhysicalConnectivityRoute(String ospConnectionNodeId,
			String versionId, Map<String, OspConnectionElement> updatedElements,Map<String, Map<String, OspConnection>> adjacencyMap) throws UcmdbException {
		Map<String, Map<String, PhysicalConnectivityRoute>> routes = getPhysicalConnectivity(ospConnectionNodeId,
				versionId,adjacencyMap,updatedElements);

		Map<String, Map<String, List<PhysicalConnectivityRoute>>> fullRoutes = includeOpticalSplitter(routes,
				versionId);

		PhysicalConnectivityRouteBuilder routeBuilder = new PhysicalConnectivityRouteBuilder(updatedElements);
		return routeBuilder.fillRoutes(fullRoutes, versionId);
	}

	private Map<String, Map<String, List<PhysicalConnectivityRoute>>> includeOpticalSplitter(
			Map<String, Map<String, PhysicalConnectivityRoute>> routes, String versionId) throws UcmdbException {

		// Full routes including Optical Splitter in the middle
		Map<String, Map<String, List<PhysicalConnectivityRoute>>> fullRoutes = new HashMap<String, Map<String, List<PhysicalConnectivityRoute>>>();

		for (String key : routes.keySet()) {
			Map<String, PhysicalConnectivityRoute> connections = routes.get(key);
			Set<String> splitters = new HashSet<String>();
			include(splitters, connections, fullRoutes, key, versionId);
		}
		return fullRoutes;
	}

	private void include(Set<String> opticalSplitters, Map<String, PhysicalConnectivityRoute> connections,
			Map<String, Map<String, List<PhysicalConnectivityRoute>>> fullRoutes, String key, String versionId)
			throws UcmdbException {

		if (connections != null) {
			if (!fullRoutes.containsKey(key))
				fullRoutes.put(key, new HashMap<String, List<PhysicalConnectivityRoute>>());
			for (String connectionDirection : connections.keySet()) {
				PhysicalConnectivityRoute connection = connections.get(connectionDirection);

				if (!fullRoutes.get(key).containsKey(connectionDirection))
					fullRoutes.get(key).put(connectionDirection, new ArrayList<PhysicalConnectivityRoute>());
				fullRoutes.get(key).get(connectionDirection).add(connection);

				if (connection != null) {
					if (connection.getLastElement().getConnectionNodeType() == OspConnectionNodeType.NodeInterface) {
						NodeInterface nodeInterface=(NodeInterface) connection.getLastElement() ;
						InvBoard board=UcmdbServiceProvider.getInstance().getInvBoardService().loadById(nodeInterface.getNodeBoardId());

						NodeInterfaceBean interface2 = versionService.getNodeInterfaceBean(versionId,
								board.getNodeId()+"-"+nodeInterface.getInterfaceName());
						InvNode telNode2 = interface2.getNode();

						if (telNode2.getNodeType() == PossibleNodeType.Optical_Splitter) {
							if (opticalSplitters.contains(telNode2.getId()))
								continue;
							includeInterface(interface2, fullRoutes, opticalSplitters, key, connectionDirection,
									versionId);
						}
					}
				}
			}
		}

	}

	@ToBeImplemented
	private void includeInterface(NodeInterfaceBean inter,
			Map<String, Map<String, List<PhysicalConnectivityRoute>>> fullRoutes, Set<String> opticalSplitters,
			String key, String connectionDirection, String versionId) throws UcmdbException {

	}

	@Transactional(readOnly = true)
	public PhysicalConnectivityDTO fillLayer(String versionId, String sourceId) {
		if (sourceId == null)
			return new PhysicalConnectivityDTO();

		try {
			return getPhysicalConnectivityView(versionId, sourceId);
		} catch (AceException e) {
			e.printStackTrace();
		} catch (UcmdbException e) {
			e.printStackTrace();
		}
		return new PhysicalConnectivityDTO();
	}
	@Transactional(readOnly = true)
	public PhysicalConnectivityDTO getPhysicalConnectivityView(String versionId, String sourceId) throws UcmdbException {
		Map<String, Map<String, OspConnection>> adjacencyMap = new LinkedHashMap<String, Map<String, OspConnection>>();
		Map<String, OspConnectionElement> ospconnections = new HashMap<String, OspConnectionElement>();
		Set<String> siteIds = new HashSet<>();
		
		PhysicalConnectivityDTO connectivityDTO=new PhysicalConnectivityDTO();
		
		LogicalViewLayerBean jumper = new LogicalViewLayerBean("Jumpering");
		LogicalViewLayerBean external = new LogicalViewLayerBean("External Connection");
		LogicalViewLayerBean copper = new LogicalViewLayerBean("CopperPair/FoStrand"); 
		LogicalViewLayerBean internal = new LogicalViewLayerBean("Internal"); 
		LogicalViewLayerBean telecomNodesLayer = new LogicalViewLayerBean("Node");
		
		//fillGraph(adjacencyMap, ospconnections, versionId);

		fillData(sourceId, siteIds,copper, external, jumper, telecomNodesLayer,  versionId, ospconnections,adjacencyMap);
        connectivityDTO.setTelecomNodeLayer(telecomNodesLayer);
		return connectivityDTO;
	}

	private LVNode createLvNode(OspConnectionNode cNode, String versionId, VersionService versionService) {
		LVNode node = new LVNode(cNode.getParentId(), cNode.getParentObjectId(), cNode.getParentObjectId(),
				cNode.getParentType(), null, null);

		return node;
	}

	private LVNode createLvNode(TelecomNodeBean<?> nodeBean) {
		LVNode node = new LVNode(nodeBean.getID_NPT(), nodeBean.getObjectId(), nodeBean.getObjectId(),
				nodeBean.getNeType(), null, null);

		return node;

	}
}
