package com.nettom.ace.ucmdb.domain.service;

import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.validator.routines.InetAddressValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.RoutingProtocolType;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPDataV6;
import com.nettom.ace.ucmdb.domain.model.network.Route;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Router;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.AbstractInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeSlot;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeSlot;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VirtualInterface;
import com.nettom.ace.ucmdb.domain.model.npt.StaticRouteValidationObject;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.GlobalStaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.QStaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.StaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.utils.ipmpls.IPSubnetUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.repository.version.StaticRoutingProtocolRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
@Transactional(readOnly = true)
public class StaticRoutingProtocolService
		extends UcmdbGenericEntityService<StaticRoutingProtocol, String, StaticRoutingProtocolRepository> {

	@Autowired
	private NodeSlotService nodeSlotService;

	public List<StaticRoutingProtocol> findByGlobalStaticRoutingProtocolIdAndVersionId(
			String globalStaticRoutingProtocolI, String versionId) {
		return getRepository().findByGlobalStaticRoutingProtocolIdAndVersionId(globalStaticRoutingProtocolI, versionId);
	}

	@Transactional
	public void deleteStaticRoute(String staticRouteId, GlobalStaticRoutingProtocol globalStaticRoutingProtocol,
			String versionId) {
		List<StaticRoutingProtocol> staticRoutingInstances = new ArrayList<StaticRoutingProtocol>();

		if (globalStaticRoutingProtocol != null)
			staticRoutingInstances = findByGlobalStaticRoutingProtocolIdAndVersionId(
					globalStaticRoutingProtocol.getId(), globalStaticRoutingProtocol.getVersionId());

		if (staticRouteId != null && globalStaticRoutingProtocol != null && staticRoutingInstances != null) {

			StaticRoutingProtocol staticRoute = null;

			for (StaticRoutingProtocol routingProtocol : staticRoutingInstances)
				if (staticRouteId.equals(routingProtocol.getId()))
					staticRoute = routingProtocol;

			if (staticRoute != null)
				delete(staticRoute);
		}
	}

//	public StaticRoutingProtocol saveStaticRoute(StaticRoutingProtocol staticRoutingProtocol, String versionId)
//			throws UcmdbException {
//		GlobalStaticRoutingProtocol globalStaticRoutingProtocolToSave = null;
//
//		if (staticRoutingProtocol != null && staticRoutingProtocol.getGlobalStaticRoutingProtocolId() != null)
//			globalStaticRoutingProtocolToSave = UcmdbServiceProvider.getInstance()
//					.getGlobalStaticRoutingProtocolService()
//					.loadById(staticRoutingProtocol.getGlobalStaticRoutingProtocolId());
//
//		if (globalStaticRoutingProtocolToSave == null) {
//			globalStaticRoutingProtocolToSave = new GlobalStaticRoutingProtocol();
//			globalStaticRoutingProtocolToSave.setId(getIdStatic());
//		}
//
//		InvNetworkElement node = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
//				.loadById(staticRoutingProtocol.getNodeId());
//
//		if (node == null)
//			throw new UcmdbException(
//					UcmdbI18nManager.getTextParam("ucmdb.exception.existing.node.not.found", "InvNetworkElement"));
//
//		for (StaticRoutingProtocol staticRoute : findByGlobalStaticRoutingProtocolIdAndVersionId(
//				globalStaticRoutingProtocolToSave.getId(), versionId)) {
//
//			// Validation for Next Hop IP in case of router
//			if (node.getNodeType().equals(PossibleNodeType.Router)) {
//			}
//
//		}
//		return null;
//	}
	@Transactional
	public StaticRoutingProtocol saveStaticRoute(StaticRoutingProtocol staticRoutingProtocol,
			boolean processRoutingTable, String versionId) throws UcmdbWarning, UcmdbException {
		List<Integer> invalidRows = new ArrayList<Integer>();
		int i = 0;
		List<StaticRouteValidationObject> staticRouteValidationObjects = new ArrayList<StaticRouteValidationObject>();

		InvNetworkElement node = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
				.loadById(staticRoutingProtocol.getNodeId());

		if (node == null)
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("ucmdb.exception.existing.node.not.found", "InvNetworkElement"));

		GlobalStaticRoutingProtocol globalProtocolToSave = null;

		if (staticRoutingProtocol != null && staticRoutingProtocol.getGlobalStaticRoutingProtocolId() != null)
			globalProtocolToSave = UcmdbServiceProvider.getInstance().getGlobalStaticRoutingProtocolService()
					.loadById(staticRoutingProtocol.getGlobalStaticRoutingProtocolId());
		else {
			globalProtocolToSave = new GlobalStaticRoutingProtocol();
			globalProtocolToSave.setId(getIdStatic());
		}

		if (globalProtocolToSave == null)
			throw new UcmdbException("Static Routing Protocols not found for node: " + node.getNodeName());

		// Validation for Next Hop IP in case of router
		if (node.getNodeType().equals(PossibleNodeType.Router)) {
			AbstractInterface nodeInterface = getInterfaceByIp(versionId, staticRoutingProtocol.getNextHopIpAddress());
			if (nodeInterface == null) {
				invalidRows.add(i);
				staticRoutingProtocol.setValid(false);
				StaticRouteValidationObject object = new StaticRouteValidationObject(null, staticRoutingProtocol, i);
				staticRouteValidationObjects.add(object);
			}
			if (nodeInterface != null) {
				staticRoutingProtocol.setNextHopName(nodeInterface.getInterfaceName());
				String nextHopId = null;
				if (nodeInterface instanceof NodeInterface)
					nextHopId = getNodeIdByNodeBoardId(versionId, ((NodeInterface) nodeInterface).getNodeBoardId());
				else if (nodeInterface instanceof LogicalInterface)
					nextHopId = ((LogicalInterface) nodeInterface).getNodeId();
				else if (nodeInterface instanceof VirtualInterface)
					nextHopId = ((VirtualInterface) nodeInterface).getNodeId();
				// Router destination =
				// NepRegistry.getVersion().getRouterRepository().findOne(versionId, nextHopId);
				TelecomNodeBean<?> destination = versionService.getTelecomNode(versionId, nextHopId);
				if (destination != null) {
					StaticRouteValidationObject object = new StaticRouteValidationObject(nextHopId,
							staticRoutingProtocol, i);
					staticRouteValidationObjects.add(object);
				} else {
					invalidRows.add(i);
					staticRoutingProtocol.setValid(false);
					StaticRouteValidationObject object = new StaticRouteValidationObject(null, staticRoutingProtocol,
							i);
					staticRouteValidationObjects.add(object);
				}
			}
		} else {
			// Validation for Next Hop IP in case of other nodes
			boolean valid = validateAddressFormat(staticRoutingProtocol.getNextHopIpAddress())
					? validateNextHopIpV6(node, staticRoutingProtocol.getNextHopIpAddress())
					: validateNextHopIp(node, staticRoutingProtocol.getNextHopIpAddress());
			if (!valid) {
				invalidRows.add(i);
				staticRoutingProtocol.setValid(false);
			}
			StaticRouteValidationObject object = new StaticRouteValidationObject(null, staticRoutingProtocol, i);
			staticRouteValidationObjects.add(object);
		}
		i++;

		if (node.getNodeType().equals(PossibleNodeType.Router) && processRoutingTable)
			validateStaticRoutes(staticRoutingProtocol.getNodeId(), staticRouteValidationObjects, invalidRows,
					versionId);
		GlobalStaticRoutingProtocol oldGlobalStaticProtocol = UcmdbServiceProvider.getInstance()
				.getGlobalStaticRoutingProtocolService()
				.findByNodeIdAndVersionId(staticRoutingProtocol.getNodeId(), versionId);

		List<String> listIds = new ArrayList<String>();

		if (oldGlobalStaticProtocol != null)
			for (StaticRoutingProtocol srp : findAnyMatching(
					QStaticRoutingProtocol.staticRoutingProtocol.globalStaticRoutingProtocolId
							.eq(oldGlobalStaticProtocol.getId())))
				listIds.add(srp.getId());

		Set<StaticRoutingProtocol> validatedSrp = new LinkedHashSet<StaticRoutingProtocol>();

		deleteStaticRoute(listIds, globalProtocolToSave, versionId);

		String message = "";

		for (StaticRouteValidationObject object : staticRouteValidationObjects) {
			StaticRoutingProtocol staticRoute = object.getStaticRoutingProtocol();

			if (staticRoute.getDestIpAddress() == null || staticRoute.getDestIpAddress().trim().isEmpty()
					|| staticRoute.getDestSubnetMask() == null || staticRoute.getDestSubnetMask().trim().isEmpty()
					|| staticRoute.getNextHopIpAddress() == null
					|| staticRoute.getNextHopIpAddress().trim().isEmpty()) {
				message = UcmdbI18nManager.getTextParam("exception.staticRouteException.notSaved",
						(node.getNodeName() + "/" + node.getObjectId()));
				continue;
			}

			staticRoute.setId(getIdStatic());
//			staticRoute.setGlobalStaticRoutingProtocolId(globalProtocolToSave.getId());
			validatedSrp.add(staticRoute);
		}

//		globalProtocolToSave.setListOfRecords(validatedSrp);
		globalProtocolToSave.setNodeId(staticRoutingProtocol.getNodeId());
		globalProtocolToSave.setNodeType(node.getNodeType());
		globalProtocolToSave.setVersionId(versionId);
//		globalProtocolToSave.setCommandLine(gsrp.getCommandLine());
//		globalProtocolToSave.setDumpsScript(gsrp.getDumpsScript());
//		getAddPersister().addGlobalStaticRoutingProtocol(globalProtocolToSave);
//		NepRegistry.getVersion().getGlobalStaticRoutingProtocolRepository().load(versionId, globalProtocolToSave);

		UcmdbServiceProvider.getInstance().getGlobalStaticRoutingProtocolService().save(globalProtocolToSave);

		if (staticRoutingProtocol.getGlobalStaticRoutingProtocolId() == null)
			staticRoutingProtocol.setGlobalStaticRoutingProtocolId(globalProtocolToSave.getId());

		if (processRoutingTable)
			processRoutingTable(RoutingProtocolType.STATICPROTOCOL, versionId);

//		if (invalidRows.size() != 0 || !message.trim().isEmpty()) {
//			UcmdbException e = new UcmdbException(message);
//			e.setCat(Category.UNSUCCESSFULLY_SAVED);
//			throw e;
//		}

		save(staticRoutingProtocol);
		return staticRoutingProtocol;
	}

	private void processRoutingTable(RoutingProtocolType protocolType, String versionId) throws UcmdbException {
//		log.info("Start processing routing table");
		List<RoutingProtocolType> protocolsForReRouting = new ArrayList<RoutingProtocolType>();
		protocolsForReRouting.add(protocolType);
//		routingTableManager.updateRoutingTables(protocolsForReRouting, null, false, versionId);
//		log.info("End processing routing table");
	}
	@Transactional
	public void deleteStaticRoute(List<String> listStaticRouteId, GlobalStaticRoutingProtocol globalProtocol,
			String versionId) throws UcmdbException {
		for (String staticRouteId : listStaticRouteId)
			deleteStaticRoute(staticRouteId, globalProtocol, versionId);
	}

	public AbstractInterface getInterfaceByIp(String versionId, String ip) {
		if (ip == null)
			return null;

		AbstractInterface interfaceToReturn = null;
		boolean isIpV6 = false;

		try {
			isIpV6 = validateIp(ip, null, null, true);
		} catch (Exception e) {
			// TODO nothing to do
		}

		if (!isIpV6) {

			interfaceToReturn = versionService.getNodeInterfaceByIp(versionId, ip);

			if (interfaceToReturn == null)
				interfaceToReturn = versionService.getLogicalInterfacesByIP(versionId, ip);
			if (interfaceToReturn == null)
				interfaceToReturn = versionService.getInterfaceFromHsrpIp(versionId, ip);
			if (interfaceToReturn == null)
				interfaceToReturn = versionService.getVirtualInterfacesByIP(versionId, ip);
		} else {

			interfaceToReturn = versionService.getNodeInterfaceByIp(versionId, ip);

			if (interfaceToReturn == null)
				interfaceToReturn = versionService.getLogicalInterfacesByIPV6(versionId, ip);
			// TODO fill when HSRP is added for IPV6
			if (interfaceToReturn == null)
				interfaceToReturn = versionService.getVirtualInterfacesByIPV6(versionId, ip);
		}

		return interfaceToReturn;
	}

	public static boolean validateIp(String ipAddress, Integer prefix, String gatewayAddress,
			boolean isVirtualInterface) throws UcmdbException {
		String errorMessage = "";
		try {
			validateIpAndPrefix(ipAddress, prefix, isVirtualInterface);
		} catch (Exception e) {
			errorMessage = e.getMessage();
			throw new UcmdbException(errorMessage);
		}
		if (ipAddress != null && ipAddress.equals("0000:0000:0000:0000:0000:0000:0000:0000") && prefix != null
				&& gatewayAddress != null && gatewayAddress.equals("0000:0000:0000:0000:0000:0000:0000:0000"))
			return true;
		if (ipAddress != null && prefix != null && gatewayAddress != null && !gatewayAddress.trim().isEmpty()) {
			if (!validateAddressFormat(gatewayAddress)) {
				errorMessage += "\n" + UcmdbI18nManager.getTextParam("exception.gateway.wrongFormat", gatewayAddress);
				throw new UcmdbException(errorMessage);
			}
			if (ipAddress.equals(gatewayAddress)) {
				errorMessage += "\n" + UcmdbI18nManager.getText("exception.ipandGateway.couldntbe.same");
				throw new UcmdbException(errorMessage);
			}

		}
		if (errorMessage.isEmpty())
			return true;
		else
			throw new UcmdbException(errorMessage);
	}

	public static boolean validateIpAndPrefix(String ipAddress, Integer prefix, boolean isVirtualInterface)
			throws Exception {

		String errorMessage = "";

		if ((ipAddress == null || ipAddress.trim().isEmpty()))
			return true;

		if (!validateAddressFormat(ipAddress) && !ipAddress.equals("")) {
			errorMessage += "\n" + UcmdbI18nManager.getTextParam("exception.ipaddress.wrongFormat", ipAddress);
			throw new Exception(errorMessage);
		}

		if (prefix == null) {
			errorMessage += "\n" + UcmdbI18nManager.getText("exception.prefix.wrongentry");
			throw new Exception(errorMessage);
		}

		if (prefix < 0 || prefix > 128) {
			errorMessage += "\n IP V6 Prefix must be between 0 and 128";
			throw new Exception(errorMessage);
		}

		if (errorMessage.isEmpty())
			return true;
		else
			throw new Exception(errorMessage);
	}

	public static boolean validateAddressFormat(String strAddress) {
		return InetAddressValidator.getInstance().isValidInet6Address(strAddress);
	}

	public String getNodeIdByNodeBoardId(String versionId, String nodeBoardId) {
		List<NodeBoard> nodeBoards = new ArrayList<NodeBoard>();
		if (nodeSlotService.countAnyMatching(QNodeSlot.nodeSlot.versionId.eq(versionId)) > 0)
			for (NodeSlot nodeSlot : nodeSlotService.findAnyMatching(QNodeSlot.nodeSlot.versionId.eq(versionId))) {
				nodeBoards = UcmdbServiceProvider.getInstance().getNodeBoardService()
						.findAnyMatching(QNodeBoard.nodeBoard.slotId.eq(nodeSlot.getId()));

				if (nodeBoards != null && nodeBoards.size() > 0)
					for (NodeBoard board : nodeBoards)
						if (board.getId() != null && board.getId().equals(nodeBoardId))
							return nodeSlot.getNodeId();
			}

		return null;
	}

	private boolean validateNextHopIpV6(InvNetworkElement node, String nextHopIpAddress) {
		boolean valid = false;
		InvNode invNode = versionService.findByVersionIdAndNodeId(node.getVersionId(), node.getId());

		if (invNode != null) {
//			if (UcmdbServiceProvider.getInstance().getNodeInterfaceService().getManagementInterface1(invNode) != null
//					&& UcmdbServiceProvider.getInstance().getNodeInterfaceService().getManagementInterface1(invNode).getIpDataV6() != null) {
//				if (equalsAndValid(nextHopIpAddress,
//						UcmdbServiceProvider.getInstance().getNodeInterfaceService().getManagementInterface1(invNode).getIpDataV6().getIpAddress()))
//					;
//				valid = true;
//			}
//			if (UcmdbServiceProvider.getInstance().getNodeInterfaceService().getManagementInterface2(invNode) != null
//					&& UcmdbServiceProvider.getInstance().getNodeInterfaceService().getManagementInterface2(invNode).getIpDataV6() != null) {
//				if (equalsAndValid(nextHopIpAddress,
//						UcmdbServiceProvider.getInstance().getNodeInterfaceService()..getManagementInterface2(invNode).getIpDataV6().getIpAddress()))
//					;
//				valid = true;
//			}
			for (NodeInterfaceBean nodeInterface : UcmdbServiceProvider.getInstance().getNodeInterfaceService()
					.getNodeInterfacesList(node)) {
				if (nodeInterface.getIpDataV6() != null) {
					IPDataV6 ipDataV6 = UcmdbServiceProvider.getInstance().getIpDataV6Service()
							.loadById(nodeInterface.getIpDataV6());

					if (ipDataV6 != null && ipDataV6.getId() != null)
						if (equalsAndValid(nextHopIpAddress, ipDataV6.getIpAddress()))
							valid = true;
				}
			}
		}
		return valid;
	}

	private boolean validateNextHopIp(InvNetworkElement node, String nextHopIpAddress) {
		boolean valid = false;
		InvNode invNode = versionService.findByVersionIdAndNodeId(node.getVersionId(), node.getId());

		if (invNode != null) {
			IPSubnetUtils nxtHopIpSubnetUtils, interfaceIpSubnetUtils;

//			if (UcmdbServiceProvider.getInstance().getNodeInterfaceService().getManagementInterface1(invNode) != null
//					&& UcmdbServiceProvider.getInstance().getNodeInterfaceService().getManagementInterface1(invNode)
//							.getIpData() != null) {
//				IPData ipData = UcmdbServiceProvider.getInstance().getIpDataService().loadById(UcmdbServiceProvider
//						.getInstance().getNodeInterfaceService().getManagementInterface1(invNode).getIpData());
//
//				if (ipData != null && ipData.getId() != null) {
//					interfaceIpSubnetUtils = new IPSubnetUtils(ipData.getIpAddress(), ipData.getMask());
//					nxtHopIpSubnetUtils = new IPSubnetUtils(nextHopIpAddress, ipData.getMask());
//					if (nxtHopIpSubnetUtils.getInfo().getNetworkAddress()
//							.equals(interfaceIpSubnetUtils.getInfo().getNetworkAddress()))
//						valid = true;
//				}
//			}
//
//			if (UcmdbServiceProvider.getInstance().getNodeInterfaceService().getManagementInterface2(invNode) != null
//					&& UcmdbServiceProvider.getInstance().getNodeInterfaceService().getManagementInterface2(invNode)
//							.getIpData() != null) {
//				interfaceIpSubnetUtils = new IPSubnetUtils(
//						UcmdbServiceProvider.getInstance().getNodeInterfaceService().getManagementInterface2(invNode)
//								.getIpData().getIpAddress(),
//						UcmdbServiceProvider.getInstance().getNodeInterfaceService().getManagementInterface2(invNode)
//								.getIpData().getMask());
//				nxtHopIpSubnetUtils = new IPSubnetUtils(nextHopIpAddress, UcmdbServiceProvider.getInstance()
//						.getNodeInterfaceService().getManagementInterface2(invNode).getIpData().getMask());
//				if (nxtHopIpSubnetUtils.getInfo().getNetworkAddress()
//						.equals(interfaceIpSubnetUtils.getInfo().getNetworkAddress()))
//					valid = true;
//			}

			for (NodeInterfaceBean nodeInterface : UcmdbServiceProvider.getInstance().getNodeInterfaceService()
					.getNodeInterfacesList(node)) {
				IPData ipData = UcmdbServiceProvider.getInstance().getIpDataService()
						.loadById(nodeInterface.getIpData());

				if (ipData != null && ipData.getId() != null) {
					if (nodeInterface.getIpData() != null) {
						interfaceIpSubnetUtils = new IPSubnetUtils(ipData.getIpAddress(), ipData.getMask());
						nxtHopIpSubnetUtils = new IPSubnetUtils(nextHopIpAddress, ipData.getMask());
						if (nxtHopIpSubnetUtils.getInfo().getNetworkAddress()
								.equals(interfaceIpSubnetUtils.getInfo().getNetworkAddress()))
							valid = true;
					}
				}
			}
		}
		return valid;
	}

	public void validateStaticRoutes(String nodeId, List<StaticRouteValidationObject> staticRouteValidationObjects,
			List<Integer> invalidRows, String versionId/* , RoutingGraph routingGraph */) {
		Router source = UcmdbServiceProvider.getInstance().getRouterService().findByVersionIdAndElementId(versionId,
				nodeId);

//		RoutingDataManager routingDataManager = fillRoutingDataManager(source, null, versionId/*, routingGraph*/);
//		StaticRouteProtocol p = new StaticRouteProtocol(routingDataManager, false);
		for (StaticRouteValidationObject object : staticRouteValidationObjects) {
			String nextHopId = object.getNxtHopId();
			if (nextHopId == null)
				continue;
			StaticRoutingProtocol staticRoute = object.getStaticRoutingProtocol();
			int i = object.getIndex();
			if (source == null) {
				invalidRows.add(i);
				staticRoute.setValid(false);
				continue;
			}
			Router destination = UcmdbServiceProvider.getInstance().getRouterService()
					.findByVersionIdAndElementId(versionId, nextHopId);
			if (destination == null) {
				staticRoute.setValid(false);
				continue;
			}

//			routingDataManager.setNodeSource(source);
//			routingDataManager.setNodeDestination(destination);

			Route route = null;
//			try {
//				List<Route> routes = p.findRoute();
//				if (routes.size() > 0)
//					route = routes.get(0);
//			} catch (Exception e) {
//				if (route == null) {
//					invalidRows.add(i);
//					staticRoute.setValid(false);
//				}
//			}
			if (route == null) {
				invalidRows.add(i);
				staticRoute.setValid(false);
			}
		}
	}

	public static boolean equalsAndValid(String ip1, String ip2) {
		Inet6Address inet1 = null, inet2 = null;

		try {
			inet1 = (Inet6Address) InetAddress.getByName(ip1);
			inet2 = (Inet6Address) InetAddress.getByName(ip2);
		} catch (UnknownHostException e) {
			return false;
		}

		return inet1 != null && inet2 != null && inet1.getHostAddress().equals(inet1.getHostAddress());

	}
	
	public void deleteStaticRoutingProtocol(StaticRoutingProtocol staticRoutingProtocol) throws UcmdbException {
		if(staticRoutingProtocol != null) {
			delete(staticRoutingProtocol);
		}
		else
		{
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.object.notFound"));
		}
	}
	
}
