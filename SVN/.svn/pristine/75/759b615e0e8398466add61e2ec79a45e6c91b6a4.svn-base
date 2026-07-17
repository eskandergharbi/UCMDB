package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.UserTypes.ManufacturerValue;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.AccessList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.ExtendedAccessList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.IfMatchRouteMapCommand;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.IfMatchRouteMapCommand.IfMatchCommand;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.IpPrefixList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.QExtendedAccessList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.QIfMatchRouteMapCommand;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.QIpExtendedAccessList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.QIpPrefixList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.QIpStandardAccessList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.QRouteMap;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.QRouteMapAccessList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.QRouteMapCommand;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.QRouteMapIpPrefix;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.QStandardAccessList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMap;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMap.RouteMapCriteria;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMapAccessList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMapCommand;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMapIpPrefix;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvAccessListRecord;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvIPPrefixRecord;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRoutePolicy;
import com.nettom.ace.ucmdb.domain.repository.version.RouteMapRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class RouteMapService extends UcmdbGenericEntityService<RouteMap, String, RouteMapRepository> {

	@Autowired
	private RouteMapAccessListService routeMapAccessListService;
	@Autowired
	private RouteMapIpPrefixService routeMapIpPrefixService;
	@Autowired
	private ExtendedAccessListService extendedAccessListService;
//	@Autowired
//	private StandardAccessListService standardAccessListService;
//	@Autowired
//	private IpExtendedAccessListService ipExtendedAccessListService;

	public List<RouteMap> findByVersionIdAndNodeId(String versionId, String nodeId) {
		return getRepository().findByVersionIdAndNodeId(versionId, nodeId);
	}

	public RouteMap findByVersionIdAndId(String versionId, String id) {
		return getRepository().findByVersionIdAndId(versionId, id).orElse(null);
	}

	@Transactional
	public void saveRouteMap(InvRoutePolicy routeMap) throws UcmdbException, UcmdbWarning {
		InvNode node = versionService.findByVersionIdAndNodeId(routeMap.getVersionId(), routeMap.getNodeId());

		if (node == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.node.not.found", node));

		StringBuffer msg = new StringBuffer();

		if (routeMap.getIdentifier() == null || routeMap.getIdentifier().isEmpty())
			msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.route.map.identifier.not.found",
					node.getName()));

		if (routeMap.getSequence() == null || routeMap.getSequence().equals(0))
			msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.sequence.not.found", "RouteMap",
					node.getName(), routeMap.getIdentifier()));

		if (routeMap.getStatus() == null)
			msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.status.not.found", "RouteMap",
					node.getName(), routeMap.getIdentifier()));

		if (routeMap.getAction() == null)
			msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.action.not.found", "RouteMap",
					node.getName(), routeMap.getIdentifier()));

		if (routeMap.getId() != null) {
			RouteMap rMap = null;
			List<RouteMap> rMaps = versionService.getRouteMapByNodeId(routeMap.getVersionId(), routeMap.getNodeId());

			for (RouteMap map : rMaps)
				if (map.getId().equals(routeMap.getId())) {
					rMap = map;
					break;
				}

			if (rMap != null) {
				for (RouteMapAccessList routeMapAccessList : UcmdbServiceProvider.getInstance()
						.getRouteMapAccessListService()
						.findAnyMatching(QRouteMapAccessList.routeMapAccessList.routeMap.eq(rMap.getId())))
					UcmdbServiceProvider.getInstance().getRouteMapAccessListService().delete(routeMapAccessList);

				for (RouteMapIpPrefix routeMapIpPrefix : UcmdbServiceProvider.getInstance().getRouteMapIpPrefixService()
						.findAnyMatching(QRouteMapIpPrefix.routeMapIpPrefix.routeMap.eq(rMap.getId())))
					UcmdbServiceProvider.getInstance().getRouteMapIpPrefixService().delete(routeMapIpPrefix);
			}
		}

		RouteMap routeMapToSave = null;

		if (routeMap.getId() != null && !routeMap.getId().toLowerCase().contains(node.getObjectId().toLowerCase()))
			routeMapToSave = routeMap.toRouteMap();
		else {
			routeMapToSave = new RouteMap();
			routeMapToSave.setId(getIdStatic());
		}

		routeMapToSave.setIdentifier(routeMap.getIdentifier());
		routeMapToSave.setSequence(routeMap.getSequence());
		routeMapToSave.setAction(routeMap.getAction());
		routeMapToSave.setDescription(routeMap.getDescription());
		routeMapToSave.setNextHopIp(routeMap.getNextHopIp());
		routeMapToSave.setNodeId(routeMap.getNodeId());
		routeMapToSave.setStatus(routeMap.getStatus());
		routeMapToSave.setVersionId(routeMap.getVersionId());
		routeMapToSave.setCriteria(routeMap.getCriteria());
		routeMapToSave.setPreference(routeMap.getPreference());
		routeMapToSave.setCostType(routeMap.getCostType());
		routeMapToSave.setCostSign(routeMap.getCostSign());
		routeMapToSave.setCostValue(routeMap.getCostValue());
		routeMapToSave.setCommunity(routeMap.getCommunity());
		routeMapToSave.setIp(routeMap.getIp());
//		routeMapToSave.setAccessListIdentifiers(routeMap.getAccessListIdentifiers());
//		routeMapToSave.setIpPrefListNames(routeMap.getIpPrefListNames());
//		routeMapToSave.setIfMatchRouteMapCommands(prepareIfMatchCommands(routeMap.getIfMatchRouteMapCommands()));
//		routeMapToSave.setRouteMapCommands(prepareRouteMapCommands(routeMap.getRouteMapCommands()));
//		routeMapToSave.setDumpsScript(routeMap.getDumpsScript());
		routeMapToSave.setLocalPreference(routeMap.getLocalPreference());
		routeMapToSave.setExtendedCommunity(routeMap.getExtendedCommunity());

		save(routeMapToSave);

		List<IfMatchRouteMapCommand> ipPrefixCommands = new ArrayList<IfMatchRouteMapCommand>();

		if (routeMap != null && routeMap.getId() != null) {
			if (UcmdbServiceProvider.getInstance().getIfMatchRouteMapCommandService().findAnyMatching(
					QIfMatchRouteMapCommand.ifMatchRouteMapCommand.routeMapId.eq(routeMap.getId())) != null)
				for (IfMatchRouteMapCommand command : UcmdbServiceProvider.getInstance()
						.getIfMatchRouteMapCommandService().findAnyMatching(
								QIfMatchRouteMapCommand.ifMatchRouteMapCommand.routeMapId.eq(routeMap.getId())))
					if (command.getIfMatchCommand().equals(IfMatchCommand.IPPREFIX))
						ipPrefixCommands.add(command);
		}

		if (node.getManufacturerName() != null && node.getManufacturerName().equals(ManufacturerValue.Cisco.name()))
			routeMapToSave.setCriteria(routeMap.getCriteria());
		else if (ipPrefixCommands.size() > 0)
			routeMapToSave.setCriteria(RouteMapCriteria.MATCH);

		Set<RouteMapAccessList> rMapAccessList = new HashSet<RouteMapAccessList>();

//		if (routeMap != null && routeMap.getId() != null)
//			rMapAccessList
//					.addAll(routeMapAccessListService.findAnyMatching(QRouteMapAccessList.routeMapAccessList.routeMap
//							.eq(routeMap.getId())));

		for (RouteMapAccessList route : routeMapAccessListService
				.findAnyMatching(QRouteMapAccessList.routeMapAccessList.routeMap.eq(routeMap.getId())))
			routeMapAccessListService.delete(route);

		for (RouteMapIpPrefix route : routeMapIpPrefixService
				.findAnyMatching(QRouteMapIpPrefix.routeMapIpPrefix.routeMap.eq(routeMap.getId())))
			routeMapIpPrefixService.delete(route);

		if (!routeMap.getAccessListIdentifiers().isEmpty() && !"".equals(routeMap.getAccessListIdentifiers())) {
			for (String spliced : routeMap.getAccessListIdentifiers().split(",")) {
				RouteMapAccessList accessList = new RouteMapAccessList();

				List<InvAccessListRecord> accesses = UcmdbServiceProvider.getInstance().getInvAccessListRecordService()
						.findByNodeIdAndVersionId(routeMap.getNodeId(), routeMap.getVersionId());

				String accessId = "";

				if (accesses.get(0).getId() != null)
					accessId = accesses.get(0).getId();

				accessList.setId(getIdStatic());
				accessList.setAccessList(accessId);
				accessList.setRouteMap(routeMap.getId());
				accessList.setVersionId(routeMap.getVersionId());
//			routeMapAccessListsToSave.add(accessList);
				routeMapAccessListService.save(accessList);
				routeMap.setAccessListIdentifiers(accessList.getId());
			}
		}

		for (RouteMapAccessList routeMapAccessList : rMapAccessList) {
			RouteMapAccessList routeMapAccessListToSave = new RouteMapAccessList();
			routeMapAccessListToSave.setId(getIdStatic());
			AccessList accessList = UcmdbServiceProvider.getInstance().getAccessListService()
					.findByVersionIdAndId(routeMap.getVersionId(), routeMapAccessList.getAccessList());
			AccessList accessListInVersion = getAccessListByNodeIdAndId(routeMap.getVersionId(), routeMap.getNodeId(),
					accessList.getId());

			if (accessListInVersion == null) {
				msg.append(UcmdbI18nManager.getTextParam("exception.mplsService.accesslist.assigned.not.found",
						node.getName(), routeMap.getIdentifier()));
				continue;
			}

			routeMapAccessListToSave.setAccessList(accessListInVersion.getId());
			routeMapAccessListToSave.setRouteMap(routeMapToSave.getId());
			routeMapAccessListToSave.setVersionId(routeMap.getVersionId());
			routeMapAccessListService.save(routeMapAccessListToSave);
//			getAddPersister().addRouteMapAccessList(routeMapAccessListToSave);
//			routeMapAccessListsToSave.add(routeMapAccessListToSave);
		}
//		routeMapToSave.setRouteMapAccessLists(routeMapAccessListsToSave);

		Set<RouteMapIpPrefix> rMapIpPrefixs = new HashSet<RouteMapIpPrefix>();

		if (routeMap != null && routeMap.getId() != null)
			rMapIpPrefixs.addAll(routeMapIpPrefixService
					.findAnyMatching(QRouteMapIpPrefix.routeMapIpPrefix.routeMap.eq(routeMap.getId())));

		Set<RouteMapIpPrefix> routeMapIpPrefixsToSave = new HashSet<RouteMapIpPrefix>();
		HashMap<String, RouteMapIpPrefix> existing = new HashMap<String, RouteMapIpPrefix>();

		if (routeMap != null && routeMap.getId() != null)
			for (RouteMapIpPrefix ipPrefix : routeMapIpPrefixService
					.findAnyMatching(QRouteMapIpPrefix.routeMapIpPrefix.routeMap.eq(routeMap.getId())))
				existing.put(ipPrefix.getIpPrefixList(), ipPrefix);

		if (routeMap != null && routeMap.getId() != null)
			for (IfMatchRouteMapCommand command : ipPrefixCommands) {
				IpPrefixList list = UcmdbServiceProvider.getInstance().getIpPrefixListService()
						.findAnyMatching(QIpPrefixList.ipPrefixList.nodeId.eq(routeMap.getNodeId())
								.and(QIpPrefixList.ipPrefixList.versionId.eq(routeMap.getVersionId()))
								.and(QIpPrefixList.ipPrefixList.name.eq(command.getParameter1())))
						.get(0);

				if (list != null && existing.get(list.getId()) == null) {
					RouteMapIpPrefix rIpPrefixList = new RouteMapIpPrefix(routeMapToSave.getId(), list.getId(),
							routeMap.getVersionId());
					rIpPrefixList.setId(getIdStatic());
					routeMapIpPrefixsToSave.add(rIpPrefixList);

					routeMapIpPrefixService.save(rIpPrefixList);
				}
			}

		for (RouteMapIpPrefix routeMapIpPrefix : rMapIpPrefixs) {
			RouteMapIpPrefix routeMapIpPrefixToSave = new RouteMapIpPrefix();
			routeMapIpPrefixToSave.setId(getIdStatic());
			IpPrefixList ipPrefixList = UcmdbServiceProvider.getInstance().getIpPrefixListService()
					.loadById(routeMapIpPrefix.getIpPrefixList());
			IpPrefixList ipPrefixListInVersion = UcmdbServiceProvider.getInstance().getIpPrefixListService()
					.findAnyMatching(QIpPrefixList.ipPrefixList.nodeId.eq(routeMap.getNodeId())
							.and(QIpPrefixList.ipPrefixList.versionId.eq(routeMap.getVersionId()))
							.and(QIpPrefixList.ipPrefixList.name.eq(ipPrefixList.getId())))
					.get(0);

			if (ipPrefixListInVersion == null) {
				msg.append(UcmdbI18nManager.getTextParam("exception.mplsService.ipprefixlist.assigned.not.found",
						node.getName(), routeMap.getIdentifier()));
				continue;
			}

			routeMapIpPrefixToSave.setIpPrefixList(ipPrefixListInVersion.getId());
			routeMapIpPrefixToSave.setRouteMap(routeMapToSave.getId());
			routeMapIpPrefixToSave.setVersionId(routeMap.getVersionId());
//			getAddPersister().addRouteMapIpPrefix(routeMapIpPrefixToSave);
			routeMapIpPrefixsToSave.add(routeMapIpPrefixToSave);
			routeMapIpPrefixService.save(routeMapIpPrefixToSave);
		}

		if (!routeMap.getIpPrefListNames().isEmpty() && !"".equals(routeMap.getIpPrefListNames())) {
			for (String spliced : routeMap.getIpPrefListNames().split(",")) {
				RouteMapIpPrefix ipPrefix = new RouteMapIpPrefix();

				InvIPPrefixRecord prefix = UcmdbServiceProvider.getInstance().getInvIPPrefixRecordService()
						.findByNodeIdAndVersionId(routeMap.getNodeId(), routeMap.getVersionId());

				String prefixId = "";

				if (prefix.getId() != null)
					prefixId = prefix.getId();

				ipPrefix.setId(getIdStatic());
				ipPrefix.setIpPrefixList(prefixId);
				ipPrefix.setRouteMap(routeMap.getId());
				ipPrefix.setVersionId(routeMap.getVersionId());
//			routeMapAccessListsToSave.add(accessList);
				routeMapIpPrefixService.save(ipPrefix);
				routeMap.setIpPrefListNames(ipPrefix.getId());
			}
		}

//		routeMapToSave.setRouteMapIpPrefixs(routeMapIpPrefixsToSave);

//		getAddPersister().addRouteMap(routeMapToSave);
//		getDeletePersister().removeRouteMap(routeMapToSave.getId());

		for (IfMatchRouteMapCommand command : UcmdbServiceProvider.getInstance().getIfMatchRouteMapCommandService()
				.findAnyMatching(QIfMatchRouteMapCommand.ifMatchRouteMapCommand.routeMapId.eq(routeMapToSave.getId())))
			UcmdbServiceProvider.getInstance().getIfMatchRouteMapCommandService().save(command);

		// VersionUpdateManager.getInstance().addRouteMap(versionId, routeMapToSave);
//			ErrorHandler.getInstance().addImportAddedInfo(
//					I18nManager.getTextParam("error.handler.routeMap.successfullyAdded", node.getObjectId(),
//							routeMapToSave.getIdentifier(), routeMapToSave.getSequence()),
//					NeTypes.ROUTE_MAP, "", Category.SUCCESSFULLY_ADDED, "");
//		}

		for (RouteMapCommand command : UcmdbServiceProvider.getInstance().getRouteMapCommandService()
				.findAnyMatching(QRouteMapCommand.routeMapCommand.routeMapId.eq(routeMap.getId())))
			UcmdbServiceProvider.getInstance().getRouteMapCommandService().delete(command);

		for (RouteMapCommand command : routeMap.getRouteMapCommands()) {
			command.setId(getIdStatic());
			command.setRouteMapId(routeMap.getId());
			UcmdbServiceProvider.getInstance().getRouteMapCommandService().save(command);
		}

		for (IfMatchRouteMapCommand command : UcmdbServiceProvider.getInstance().getIfMatchRouteMapCommandService()
				.findAnyMatching(QIfMatchRouteMapCommand.ifMatchRouteMapCommand.routeMapId.eq(routeMap.getId())))
			UcmdbServiceProvider.getInstance().getIfMatchRouteMapCommandService().delete(command);

		for (IfMatchRouteMapCommand command : routeMap.getIfMatchRouteMapCommands()) {
			command.setId(getIdStatic());
			command.setRouteMapId(routeMap.getId());
			UcmdbServiceProvider.getInstance().getIfMatchRouteMapCommandService().save(command);
		}

		save(routeMapToSave);

		if (msg.length() != 0)
			throw new UcmdbWarning(msg.toString());
	}

	public AccessList getAccessListByNodeIdAndId(String versionId, String nodeId, String accessListId) {
		for (AccessList accessList : getAccessListByNodeId(versionId, nodeId))
			if (accessList.getId().equals(accessListId))
				return accessList;
		return null;
	}

	public List<AccessList> getAccessListByNodeId(String versionId, String nodeId) {
		List<AccessList> accessLists = new ArrayList<AccessList>();

		List<AccessList> standardAccessLists = UcmdbServiceProvider.getInstance().getAccessListService()
				.findAnyMatching(QStandardAccessList.standardAccessList.versionId.eq(versionId)
						.and(QStandardAccessList.standardAccessList.nodeId.eq(nodeId)));
		List<AccessList> ipStandardAccessLists = UcmdbServiceProvider.getInstance().getAccessListService()
				.findAnyMatching(QIpStandardAccessList.ipStandardAccessList.versionId.eq(versionId)
						.and(QIpStandardAccessList.ipStandardAccessList.nodeId.eq(nodeId)));
		List<ExtendedAccessList> extendedAccessLists = extendedAccessListService
				.findAnyMatching(QExtendedAccessList.extendedAccessList.versionId.eq(versionId)
						.and(QExtendedAccessList.extendedAccessList.nodeId.eq(nodeId)));
		List<ExtendedAccessList> ipExtendedAccessLists = extendedAccessListService
				.findAnyMatching(QIpExtendedAccessList.ipExtendedAccessList.versionId.eq(versionId)
						.and(QIpExtendedAccessList.ipExtendedAccessList.nodeId.eq(nodeId)));

		accessLists.addAll(standardAccessLists);
		accessLists.addAll(ipStandardAccessLists);
		accessLists.addAll(extendedAccessLists);
		accessLists.addAll(ipExtendedAccessLists);

		return accessLists;
	}

	@Transactional
	public void deleteRouteMaps(String id, boolean isImporter, String versionId) throws UcmdbException, UcmdbWarning {
		RouteMap routeMap = findByVersionIdAndId(versionId, id);

		if (routeMap != null) {
			InvNetworkElement node = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
					.findAnyMatching(QInvNetworkElement.invNetworkElement.versionId.eq(routeMap.getVersionId())
					.and(QInvNetworkElement.invNetworkElement.id.eq(routeMap.getNodeId())))
					.stream().findFirst().orElse(null);
					
			if (node == null)
				throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.node.not.found", node));

			Set<String> routeMapIds = new HashSet<String>();
//		for (RouteMap routeMap : routeMaps)
//		{
//		if (routeMap.getId() == null)
//			continue;

			for (RouteMapAccessList routeMapAccessList : UcmdbServiceProvider.getInstance()
					.getRouteMapAccessListService()
					.findAnyMatching(QRouteMapAccessList.routeMapAccessList.routeMap.eq(routeMap.getId())))
				UcmdbServiceProvider.getInstance().getRouteMapAccessListService().delete(routeMapAccessList);

			for (RouteMapIpPrefix routeMapIpPrefix : UcmdbServiceProvider.getInstance().getRouteMapIpPrefixService()
					.findAnyMatching(QRouteMapIpPrefix.routeMapIpPrefix.routeMap.eq(routeMap.getId())))
				UcmdbServiceProvider.getInstance().getRouteMapIpPrefixService().delete(routeMapIpPrefix);

			if (isImporter)
				delete(routeMap);
//			getDeletePersister().addRouteMapNodeId(nodeId);
			else {
				if (UcmdbServiceProvider.getInstance().getIfMatchRouteMapCommandService().findAnyMatching(
						QIfMatchRouteMapCommand.ifMatchRouteMapCommand.routeMapId.eq(routeMap.getId())) != null)
					for (IfMatchRouteMapCommand command : UcmdbServiceProvider.getInstance()
							.getIfMatchRouteMapCommandService().findAnyMatching(
									QIfMatchRouteMapCommand.ifMatchRouteMapCommand.routeMapId.eq(routeMap.getId())))
						UcmdbServiceProvider.getInstance().getIfMatchRouteMapCommandService().delete(command);

				delete(routeMap);
			}
			if (!routeMapIds.contains(routeMap.getId()))
				routeMapIds.add(routeMap.getId());

			removeRouteMapAssociationInInterfaces(routeMapIds, node, routeMap.getVersionId());
		}
	}

	private void removeRouteMapAssociationInInterfaces(Set<String> routeMapIds, InvNetworkElement node, String versionId) {

		if (node == null)
			return;

		List<NodeInterfaceBean> nodeInterfaces = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
				.getNodeInterfacesList(node);

		if (nodeInterfaces != null) {
			for (NodeInterfaceBean nodeInterface : nodeInterfaces) {
				if (nodeInterface.getRouteMap() != null && routeMapIds.contains(nodeInterface.getRouteMap())) {
					nodeInterface.setRouteMap(null);
					UcmdbServiceProvider.getInstance().getNodeInterfaceService().save(nodeInterface.getNodeInterface());
//					VersionUpdateManager.getInstance().addNodeInterfaceBean(versionId, nodeInterface);
//					getAddPersister().addNodeInterface(nodeInterface.getNodeInterface());
				}
				for (SubInterface subInterface : nodeInterface.getSubInterfaces()) {
					if (subInterface.getRouteMap() != null && routeMapIds.contains(subInterface.getRouteMap())) {
						subInterface.setRouteMap(null);
						UcmdbServiceProvider.getInstance().getSubInterfaceService().save(subInterface);
//						VersionUpdateManager.getInstance().addNodeInterfaceBean(versionId, nodeInterface);
//						getAddPersister().addSubInterface(subInterface);
//						VersionUpdateManager.getInstance().addSubInterface(versionId, subInterface);
					}
				}
			}
		}

		for (LogicalInterface logicalInterface : versionService.getLogicalInterfacesByNodeId(versionId, node.getId())) {
			if (logicalInterface.getRouteMap() != null && routeMapIds.contains(logicalInterface.getRouteMap())) {
				logicalInterface.setRouteMap(null);
				UcmdbServiceProvider.getInstance().getLogicalInterfaceService().save(logicalInterface);
//				VersionUpdateManager.getInstance().addLogicalInterface(versionId, logicalInterface);
//				getAddPersister().addNodeInterface(logicalInterface);
			}
		}
	}
	
	public List<String> getIdentifiersByVersionIdAndNodeId(String versionId, String nodeId) {
		QRouteMap routeMap = QRouteMap.routeMap;
		return getJPAQueryFactory().select(routeMap.identifier).from(routeMap)
        .where(routeMap.versionId.eq(versionId)
                .and(routeMap.nodeId.eq(nodeId)))
         .fetch();
	}
}
