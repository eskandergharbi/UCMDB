package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.ManufacturerValue;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.RoutingProtocolType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;
import com.nettom.ace.ucmdb.domain.model.anpo.Hop;
import com.nettom.ace.ucmdb.domain.model.anpo.SpecificPath;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.RouterType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.RouterTypeCategory;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRoute;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Vrf;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.CloudTechnology;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.SupportedProtocols;
import com.nettom.ace.ucmdb.domain.model.mpls.SupportedProtocol;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VrfStatus;
import com.nettom.ace.ucmdb.domain.model.neighboring.NeighborRecord;
import com.nettom.ace.ucmdb.domain.model.network.Node;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Route;
import com.nettom.ace.ucmdb.domain.model.network.RouteHop;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.mpls.EquipmentMplsConfiguration;
import com.nettom.ace.ucmdb.domain.model.network.mpls.MplsExplicitPath;
import com.nettom.ace.ucmdb.domain.model.network.routeutils.TrafficUtils;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QRouter;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Router;
import com.nettom.ace.ucmdb.domain.model.network.threeg.RouterPiece;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.possibleroute.PossibleRouteSession;
import com.nettom.ace.ucmdb.domain.model.routing.RoutingDataManager;
import com.nettom.ace.ucmdb.domain.model.routing.RoutingGraph;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.GlobalStaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.StaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.rsvp.Rsvp;
import com.nettom.ace.ucmdb.domain.model.rsvp.RsvpDestination;
import com.nettom.ace.ucmdb.domain.model.service.model.IPCoreResult;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.domain.repository.version.RouterRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.RouterTypeService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
@Transactional(readOnly = true)
public class RouterService extends NetworkElementService<Router, String, RouterRepository> {

	@Autowired
	RouterTypeService routerTypeService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
	@Autowired
	private RouterPieceService routerPieceService;
	@Autowired
	private SupportedProtocolService supportedProtocolService;
	@Autowired
	private LogicalCircuitService logicalCircuitService;
	@Autowired
	private LambdaRouteService lambdaRouteService;
	@Autowired
	private GlobalStaticRoutingProtocolService globalStaticRoutingProtocolService;
	@Autowired
	private StaticRoutingProtocolService staticRoutingProtocolService;
	@Autowired
	private OspfRoutingProtocolService ospfRoutingProtocolService;
	@Autowired
	private IsisRoutingProtocolService isisRoutingProtocolService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private HqCeRelationService hqCeRelationService;
	@Autowired
	private CircuitTrafficService circuitTrafficService;
	@Autowired
	NeighborRecordService neighborRecordService;
	@Autowired
	RsvpService rsvpService;
	@Autowired
	RsvpDestinationService rsvpDestinationService;
	@Autowired
	private BGPRoutingProtocolService bGPRoutingProtocolService;
	@Autowired
	private VpnService vpnService;
	@Autowired
	private VrfService vrfService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private EquipmentMplsConfigurationService equipmentMplsConfigurationService;
	@Autowired
	private MplsExplicitPathService mplsExplicitPathService;
	@Autowired
	private NodeInterfaceService nodeInterfaceService;
	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;

	@Transactional
	public Router editRouter(InvRouter invRouter, String versionId, boolean csImport) throws UcmdbException {
		Router router = null;

		if (invRouter.getId() != null) {
			router = loadById(invRouter.getId());
			if (router == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Router"));
			}
		} else {
			router = new Router(getIdStatic());
			invRouter.setId(router.getId());
		}

		 validateNameAndObjectId(invRouter, versionId);

		router.setName(invRouter.getName());
		router.setObjectId(invRouter.getObjectId());
		router.setExternalCode(
				invRouter.getExternalCode() != null ? invRouter.getExternalCode() : router.getExternalCode());
        router.setVersionId(versionId);  
		try {
			if (invRouter.getTotalPower() != null) {
				router.setTotalPower(invRouter.getTotalPower());
			}
			if (invRouter.getPowerThreshold() != null) {
				router.setPowerThreshold(invRouter.getPowerThreshold());
			}
		} catch (NumberFormatException e) {
			throw new UcmdbException(UcmdbI18nManager.getText("exception.totalPower.wrongFormat"));
		}

		netStatusService.setStatus(router, invRouter.getInvNetStatus(), invRouter.getProvisionedDate());

		RouterType routerType = null;
		RouterType existingType = null;
		if (router.getType() != null) {
			existingType = routerTypeService.loadById(router.getType());
		}

		if (invRouter.getTypeId() != null) {
			routerType = routerTypeService.loadById(invRouter.getTypeId());
		}

		if (routerType == null) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.routerType.undefined.router",
					invRouter.getTypeName(), invRouter.getObjectId()));
		} else {
			boolean newtypePwAware = getPwAware(routerType.getId());
			if (router.getEnablePW() != newtypePwAware) {
				// deleteAffectedTrafficByPWChange(versionId, Arrays.asList(router));
				router.setEnablePW(newtypePwAware);
			}
		}
		physicalConfigurationService.removePhysicalConfiguration(invRouter, existingType, routerType);
		Boolean isTypeChanged = false;
		if(existingType == null || !existingType.getId().equals(routerType.getId())) {
			isTypeChanged = true;
		}
		if (existingType==null || !routerType.getId().equals(existingType.getId())) {
			router.setType(routerType.getId());
 		}

		boolean isTunnelNode = getTunnelSupport(routerType);
		if (invRouter.getIsTunnelNode()) {
			isTunnelNode = true;
		} else if (!invRouter.getIsTunnelNode()) {
			isTunnelNode = false;
		}

		Integer countLogicalCircuit = logicalCircuitService.countByStartNodeIdOrEndNodeIdAndVersionId(invRouter.getId(),
				invRouter.getId(), invRouter.getVersionId());

		if (countLogicalCircuit != null && countLogicalCircuit > 0 && !isTunnelNode) {
			throw new UcmdbException(UcmdbI18nManager.getText("exception.tunnel.protocol.ability.could.not.be.removed"));
		}
		router.setIsTunnelNode(isTunnelNode);

		try {
			router.setEthVCMapping(invRouter.getEthVCMapping());
		} catch (IllegalArgumentException e) {
			router.setEthVCMapping(null); // auto
		}

		if (!csImport) {
			router.setMaxE1Vc12CrossConnection(invRouter.getMaxE1Vc12CrossConnection());
			router.setMaxVc3CrossConnection(invRouter.getMaxVc3CrossConnection());
			router.setMaxVc4CrossConnection(invRouter.getMaxVc4CrossConnection());
			router.setMaxMbpsSwitching(invRouter.getMaxMbpsSwitching());
		}

		Site newSite = null;
		Site currentSite = null;

		if (router.getSite() != null) {
			currentSite = siteService.loadById(router.getSite());
		}
		if (invRouter.getSiteId() != null) {
			newSite = siteService.loadById(invRouter.getSiteId());
		}

		// updateSiteBean(router, currentSite, newSite);

		if (newSite != null) {
			router.setSite(newSite.getId());
			router.setVersionId(newSite.getVersionId());
		}

		/*
		 * List<RouterPiece> routerPieces =
		 * routerPieceService.findByRouter(invRouter.getId());
		 * 
		 * if (routerPieces != null && !routerPieces.isEmpty()) { for (RouterPiece
		 * routerPiece : routerPieces) { if (routerPiece != null) { String newName =
		 * routerPiece.getName() != null ?
		 * routerPiece.getName().replace(router.getName(), invRouter.getName()) : "";
		 * String newObjectId = routerPiece.getObjectId() != null ?
		 * routerPiece.getObjectId().replace(router.getObjectId(),
		 * invRouter.getObjectId()) : "";
		 * 
		 * if (newName.length() > 100) { throw new UcmdbException(UcmdbI18nManager.getText(
		 * "exception.router.piece.name.less.characters")); } if (newObjectId.length() >
		 * 100) { throw new UcmdbException(UcmdbI18nManager.getText(
		 * "exception.router.piece.id.less.characters")); }
		 * 
		 * routerPiece.setName(newName); routerPiece.setObjectId(newObjectId);
		 * 
		 * // VersionUpdateManager.getInstance().addNode(versionId, routerPiece); } } }
		 */

		//
		// VersionUpdateManager.getInstance().addNode(versionId, router);
		// if (!invRouter.getName().equals(router.getName())) {
		// result.addTraffic(trafficManager.renameTrafficUnitForNode(router.getId(),
		// name, invRouter.getName(),
		// versionId, false));
		// if (!csImport)
		// trafficManager.processAfterDimension(result, versionId);
		// }

		// 11. Save Router and Set Followed Attributes
		router.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());

		router= save(router);
		if (isTypeChanged) {
			physicalConfigurationService.useTemplateAndSave(invRouter, versionId, routerType.getTypeModel(), routerType.getDefaultBoardType());
		}
		return router ;
	}

	public boolean getTunnelSupport(RouterType existingType) {

		if(existingType==null)
			return false ;
		SupportedProtocol supportedProtocol = supportedProtocolService
				.findByRouterTypeIdAndSupportedProtocol(existingType.getId(), SupportedProtocols.TUNNEL);
		if (supportedProtocol != null)
			return true;
		return false;
	}

	public boolean getPwAware(String routerTypeId) {

		SupportedProtocol supportedProtocol = supportedProtocolService
				.findByRouterTypeIdAndSupportedProtocol(routerTypeId, SupportedProtocols.PW_AWARE);
		if (supportedProtocol != null)
			return true;
		return false;
	}

	@Transactional
	public void updateRouterType(String routerId, String typeId) {
		Router router = loadById(routerId);
		router.setType(typeId);
		save(router);
	}

	@Transactional
	public void deleteRouter(InvRouter invRouter) throws UcmdbException {

		Router router = null;

		if (invRouter.getId() != null) {
			router = loadById(invRouter.getId());
			if (router == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Router"));
			}
		}

		if (router != null) {

			historyDeletedItemService.considerItem(router);
			warehouseHistoryTrackerService.considerItem(router);
			decomissionedItemService.considerDeleteNode(invRouter, invRouter.getVersionId());

			circuitTrafficService.deleteCircuitAndCircuitDestForNode(invRouter);
			/*
			 * to be completed later => LightVPNRouterInstance List<LightVPNRouterInstance>
			 * vpnInstanceList =
			 * versionService.getVpnRouterInstancesByNodeId(versionId,routerId);
			 * for(LightVPNRouterInstance instance : vpnInstanceList){
			 * VersionUpdateManager.getInstance().deleteVpnRouterInstance(versionId,
			 * instance.getView());
			 * getDeletePersister().addVpnRouterInstance(instance.getView()); }
			 */
			List<NeighborRecord> neighborRecords = neighborRecordService.findByIdAndVersionId(invRouter.getId(),
					invRouter.getVersionId());

			for (NeighborRecord record : neighborRecords) {
				neighborRecordService.delete(record);
			}

			neighborRecordService.considerDeleteNeighborRecords(neighborRecords);// to be completed later in
																					// considerDeleteNeighborRecords

			neighborRecords = neighborRecordService.findByFarNodeAndVersionId(invRouter.getId(),
					invRouter.getVersionId());

			for (NeighborRecord record : neighborRecords) {
				neighborRecordService.delete(record);
			}

			GlobalStaticRoutingProtocol globalStaticRoutingProtocol = globalStaticRoutingProtocolService
					.findByNodeIdAndVersionId(invRouter.getId(), invRouter.getVersionId());

			if (globalStaticRoutingProtocol != null) {
				List<StaticRoutingProtocol> staticRoutes = staticRoutingProtocolService
						.findByGlobalStaticRoutingProtocolIdAndVersionId(invRouter.getId(), invRouter.getVersionId());
				for (StaticRoutingProtocol staticRoute : staticRoutes)
					staticRoutingProtocolService.deleteStaticRoute(staticRoute.getId(), globalStaticRoutingProtocol,
							staticRoute.getVersionId());
				globalStaticRoutingProtocolService.delete(globalStaticRoutingProtocol);
			}

			/*
			 * To be completed later => deleteAllRelatedRoute(this function is commented in
			 * NEP) and deleteTrafficForNodes
			 * 
			 * List<TelecomNodeBean> nodesToDeleteRoute =
			 * trafficManager.getDownstramNodes(router.getPieces(), versionId);
			 * deleteAllRelatedRoute(nodesToDeleteRoute, versionId); to be done later
			 * deleteTrafficForNodes(nodesToDeleteRoute, versionId); to be done later
			 */
			List<RouterPiece> routerPieces = routerPieceService.findByRouter(invRouter.getId());
			deleteLevel1Link(routerPieces, invRouter.getVersionId());// To be completed later for deleteLevel1Link

			deleteRsvpConfigurationByRouter(invRouter);
			;// To be completed later
			logicalCircuitService.deleteRelatedLogicalCircuits(invRouter.getId(), invRouter.getVersionId());// To be
																											// completed
																											// later(deleteRelatedLogicalCircuits)
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invRouter, invRouter.getVersionId());// To be
																											// completed																								// later(deleteRelatedTrLinkToNodeWithConfiguration)
			versionService.deleteIpRecords(invRouter);
			deleteIpProtocolsAndConfigurations(invRouter);

			Site asite = null;
			if (router.getSite() != null) {
				asite = siteService.loadById(router.getSite());
			}

			// MPLS
			EquipmentMplsConfiguration mplsConfiguration = equipmentMplsConfigurationService
					.findByVersionIdAndNodeId(invRouter.getVersionId(), invRouter.getId());

			if (mplsConfiguration != null) {
				equipmentMplsConfigurationService.delete(mplsConfiguration);
			}

			// Delete provisionned routes related
			List<LambdaRoute> lambdaRoutes = lambdaRouteService.findByStartNodeIdAndEndNodeIdAndVersionId(
					invRouter.getId(), invRouter.getId(), invRouter.getVersionId());

			for (LambdaRoute route : lambdaRoutes) {
				lambdaRouteService.delete(route);
			}

			deleteRoutingProtocolInstances(invRouter);
			logicalInterfaceService.deleteLoopbackInterfacesForNode(invRouter.getId(), invRouter.getVersionId(),router.getNeType());
			elementAdditionalInfoService.deleteElementAdditionalInfo(router, router.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(invRouter.getVersionId(), invRouter.getId());
			hqCeRelationService.deleteHqCeRelations(invRouter.getId(), invRouter.getVersionId());

			deleteById(invRouter.getId());

			siteComponentService.saveSiteComponent(invRouter, invRouter.getVersionId());

		} else {

			new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}
	}

	private void deleteAllRelatedRoute(List<Node> nodesToDeleteRoute, String versionId) throws UcmdbException {
		// to be done later
	}

	private void deleteIpProtocolsAndConfigurations(InvRouter invRouter) {

		EquipmentMplsConfiguration mplsConfiguration = equipmentMplsConfigurationService
				.findByVersionIdAndNodeId(invRouter.getVersionId(), invRouter.getId());

		List<MplsExplicitPath> mplsExplicitPathsBean = mplsExplicitPathService
				.findByMplsConfigurationIdAndId(invRouter.getId(), invRouter.getVersionId());
		if (mplsConfiguration != null) {
			if (mplsConfiguration != null)
				for (MplsExplicitPath explicitPath : mplsExplicitPathsBean) {
					mplsExplicitPathService.delete(explicitPath);
					/*
					 * getAddPersister().removeMplsExplicitPath(explicitPath.getId());
					 * getDeletePersister().addMplsExplicitPath(explicitPath);
					 */
				}
			/*
			 * getAddPersister().removeEquipmentMplsConfiguration(mplsConfiguration.getId())
			 * ; getDeletePersister().addEquipmentMplsConfiguration(mplsConfiguration);
			 * VersionUpdateManager.getInstance().deleteEquipmentMplsConfiguration(router.
			 * getVersionId(), mplsConfiguration.getId());
			 */
			equipmentMplsConfigurationService.delete(mplsConfiguration);
		}

		BGPRoutingProtocol bgpRoutingProtocol = bGPRoutingProtocolService.findByRouterIdAndVersionId(invRouter.getId(),
				invRouter.getVersionId());

		if (bgpRoutingProtocol != null) {

			if (bgpRoutingProtocol.getVpnv4Family() != null) {
				/*
				 * getAddPersister().removeVPNV4Family(bgpRoutingProtocol.getVpnv4Family().getId
				 * ());
				 * getDeletePersister().addVPNV4Family(bgpRoutingProtocol.getVpnv4Family());
				 */
				bGPRoutingProtocolService.deleteById(bgpRoutingProtocol.getVpnv4Family());
			}
			if (bgpRoutingProtocol.getVpnFamily() != null) {
				/*
				 * getAddPersister().removeVPNFamily(bgpRoutingProtocol.getVpnFamily().getId());
				 * getDeletePersister().addVPNFamily(bgpRoutingProtocol.getVpnFamily());
				 */
				bGPRoutingProtocolService.deleteById(bgpRoutingProtocol.getVpnFamily());
			}
			if (bgpRoutingProtocol.getVplsAttributesFamily() != null) {
				/*
				 * getAddPersister().removeVPLSAttributesFamily(bgpRoutingProtocol.
				 * getVplsAttributesFamily().getId());
				 * getDeletePersister().addVPLSAttributesFamily(bgpRoutingProtocol.
				 * getVplsAttributesFamily());
				 */
				bGPRoutingProtocolService.deleteById(bgpRoutingProtocol.getVplsAttributesFamily());
			}
			if (bgpRoutingProtocol.getL2vpnFamily() != null) {
				/*
				 * getAddPersister().removeL2VPNFamily(bgpRoutingProtocol.getL2vpnFamily().getId
				 * ());
				 * getDeletePersister().addL2VPNFamily(bgpRoutingProtocol.getL2vpnFamily());
				 */
				bGPRoutingProtocolService.deleteById(bgpRoutingProtocol.getL2vpnFamily());
			}
			if (bgpRoutingProtocol.getUnicastFamily() != null) {
				/*
				 * getAddPersister().removeUnicastFamily(bgpRoutingProtocol.getUnicastFamily().
				 * getId());
				 * getDeletePersister().addUnicastFamily(bgpRoutingProtocol.getUnicastFamily());
				 */
				bGPRoutingProtocolService.deleteById(bgpRoutingProtocol.getUnicastFamily());
			}
			if (bgpRoutingProtocol.getMulticastFamily() != null) {
				/*
				 * getAddPersister().removeMulticastFamily(bgpRoutingProtocol.getMulticastFamily
				 * ().getId());
				 * getDeletePersister().addMulticastFamily(bgpRoutingProtocol.getMulticastFamily
				 * ());
				 */
				bGPRoutingProtocolService.deleteById(bgpRoutingProtocol.getMulticastFamily());
			}

			/*
			 * getAddPersister().removeBGPRoutingProtocol(bgpRoutingProtocol.getId());
			 * getDeletePersister().addBGPRoutingProtocol(bgpRoutingProtocol);
			 * VersionUpdateManager.getInstance().deleteBgpRoutingProtocol(router.
			 * getVersionId(), bgpRoutingProtocol.getId());
			 */
			bGPRoutingProtocolService.delete(bgpRoutingProtocol);
		}
	}

	private void deleteRsvpConfigurationByRouter(InvRouter invRouter) throws UcmdbException {
		// To be completed later
		List<Rsvp> rsvps = new ArrayList<Rsvp>();
		// get all Rsvp: if the current router is the source or destination of Rsvps

		List<Rsvp> rsvpsList = rsvpService.findByRouterAndVersionId(invRouter.getId(), invRouter.getVersionId());
		List<RsvpDestination> rsvpDestionation = rsvpService.findByIdsAndRouter(
				rsvpsList.stream().map(Rsvp::getDestination).collect(Collectors.toList()), invRouter.getId());

		List<RsvpDestination> rsvpDests = new ArrayList<RsvpDestination>();
		List<RsvpDestination> rsvpDestinations = rsvpDestinationService.findByRouterAndVersionId(invRouter.getId(),
				invRouter.getVersionId());
		for (RsvpDestination rsvpDest : rsvpDestinations) {
			if (rsvpDest.getRouter() != null && rsvpDest.getRouter().equals(invRouter.getId()))
				rsvpDests.add(rsvpDest);
		}

		// get all vpn that contains 2 edge routers only: the current router and other
		// router
		List<Vpn> listVpnToDelete = getRelatedVpnToDeleteByRouter(invRouter);

		for (RsvpDestination rsvpDest : rsvpDests) {
			deleteRsvpDest(rsvpDest.getID_NPT(), invRouter.getVersionId());
		}
		for (Rsvp rsvp : rsvps) {
			deleteRsvp(rsvp.getID_NPT(), invRouter.getVersionId());
			// To be completed later
		}

		for (Vpn vpn : listVpnToDelete) {
			deleteVpn(vpn.getId(), invRouter.getVersionId());
		}

	}

	public void deleteVpn(String vpnId, String versionId) {
		if (vpnId != null) {

			Vpn vpnBean = vpnService.findByVersionIdAndVpnId(versionId, vpnId);

			if (vpnBean != null) {
				// AdditionalInfoManager.getInstance().deleteElementAdditionalInfo(vpnBean,
				// versionId);
				/*
				 * getAddPersister().removeVpn(vpnId); getDeletePersister().addVpn(vpnBean);
				 * getVersionRegistry().getVpnRepository().remove(versionId, vpnBean);
				 */
				vpnService.delete(vpnBean);
			}

			try {
				deleteIpInterfaceProtocolByVpn(vpnId, versionId);
			} catch (Exception e) {
				// log.error(e);
			}
		}
	}

	public void deleteIpInterfaceProtocolByVpn(String vpnId, String versionId) throws UcmdbException {
		if (vpnId == null || vpnId.isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getText("exception.deleteIpInterfaceProtocolByVpn.vpnId.notNull"));

		/*
		 * if(getVersionRegistry().getVrfRepository() == null) return;
		 */

		List<Vrf> vrfList = new ArrayList<Vrf>();
		List<Vrf> vrfToRemove = new ArrayList<Vrf>();
		List<Vrf> vrfListBean = vrfService.findByVersionIdAndVrfId(versionId, vpnId);
		if (vrfListBean != null && !vrfListBean.isEmpty()) {
			/*
			 * for (List<Vrf> vrfs : vrfListBean) { vrfList.addAll(vrfs); }
			 */

			vrfList.addAll(vrfListBean);

			for (Vrf vrf : vrfList) {
				if (vrf.getVpn() != null && vrf.getVpn().equals(vpnId)) {
					vrfToRemove.add(vrf);
				}
			}

			for (Vrf vrf : vrfToRemove) {
				try {
					deleteVrf(vrf.getNepInterfaceId(), vrf.getId(), versionId);
				} catch (Exception e) {
					// log.error(e.getMessage());
				}
			}
		}
	}

	public void deleteVrf(String nepInterfaceId, String vrfId, String versionId) throws UcmdbException {

		Vrf vrf = vrfService.findByNepInterfaceIdAndVersionIdAndVrfId(nepInterfaceId, versionId, vrfId);

		String vpnId = vrf.getVpn();
		vrfService.delete(vrf);
		setVrfStatus(vpnId, false, versionId);
	}

	public void setVrfStatus(String vpnId, boolean isUsed, String versionId) {

		if (vpnId == null)
			return;
		if (!isUsed) {
			boolean vpnIsUsed = false;
			List<Vrf> vrfsBean = vrfService.findByVersionIdAndVrfId(versionId, vpnId);
			for (Vrf vrf1 : vrfsBean)
				if (vpnId.equals(vrf1.getVpn()))
					vpnIsUsed = true;
			List<LogicalInterface> logicalInterfacesBean = logicalInterfaceService.findByNodeIdAndVersionId(vpnId,
					versionId);
			for (LogicalInterface logicalInterface : logicalInterfacesBean) {
				if (logicalInterface.getVrf() != null && logicalInterface.getVrf().equals(vpnId))
					vpnIsUsed = true;
			}
			if (!vpnIsUsed) {
				Vpn vpnBean = vpnService.findByVersionIdAndVpnId(versionId, vpnId);
				if (vpnBean != null) {
					vpnBean.setVrfStatus(VrfStatus.Free);
					// getAddPersister().addVpn(vpnBean);
					// VersionUpdateManager.getInstance().addVpn(versionId, vpnBean);
				}
			}
		} else {
			Vpn vpn = vpnService.findByVersionIdAndVpnId(versionId, vpnId);
			vpn.setVrfStatus(VrfStatus.UsedByNetwork);
			// getAddPersister().addVpn(vpn);
			// VersionUpdateManager.getInstance().addVpn(versionId, vpn);
		}
	}

	public void deleteRsvp(String rsvpId, String regionId) throws UcmdbException {
		String methodName = "deleteRsvp";
		long begTime = System.currentTimeMillis();
		// log.info("Start calling " + methodName + "." + " rsvpId: '" + rsvpId + "',
		// regionId: '" + regionId + "'");

		Rsvp rsvpBean = rsvpService.findByVersionIdAndId(regionId, rsvpId);
		String rsvpNameBean = null;
		if (rsvpBean != null)
			rsvpNameBean = rsvpBean.getName();
		if (rsvpBean == null)
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));

		// List<Level1Link> l1list = trafficManager.getL1Link(rsvpBean.getID_NPT(),
		// regionId, regionService);
		// TrafficDimensionResult result = new TrafficDimensionResult();
		Set<String> modifiedNodes = new HashSet<String>();
		modifiedNodes.add(rsvpId);
		// result.addTraffic(trafficManager.deleteRoute(rsvpBean, rsvpId, regionId));

		// redimension
		// result.addTraffic(trafficManager.redimensionNodes(modifiedNodes, regionId,
		// result.getTrafficRows(), result.getTrafficRowsToDelete()));
		// result.addTraffic(trafficManager.deleteTrafficRow(result.getTrafficRowsToDelete(),
		// regionId));
		// trafficManager.processAfterDimension(result, regionId);
		// remove from network
		// VersionUpdateManager.getInstance().removeNode(regionId, rsvpBean);

		/*
		 * Iterator<Level1Link> l1iter = l1list.iterator(); while (l1iter.hasNext()) {
		 * Level1Link l1 = (Level1Link) l1iter.next(); if(l1 != null)
		 * trafficManager.deleteL1Link(l1, regionId, regionService); }
		 * 
		 * l1list = trafficManager.getL1Link(rsvpBean.getID_NPT(), regionId,
		 * regionService); l1iter = l1list.iterator(); while (l1iter.hasNext()) {
		 * Level1Link l1 = (Level1Link) l1iter.next(); if(l1 != null)
		 * trafficManager.deleteL1Link(l1, regionId, regionService); }
		 * 
		 * VersionUpdateManager.getInstance().removeNode(regionId, rsvpBean);
		 */
		Router router = loadById(rsvpId);

		// router.getRsvpsMap().remove(rsvpBean.getID_NPT());

		if (rsvpBean.getVpnId() != null) {
			Vpn vpn = vpnService.findByVersionIdAndVpnId(regionId, rsvpId);

			if (vpn != null) {
				// vpn.getRsvpMap().remove(rsvpBean.getID_NPT());
				vpnService.delete(vpn);
			}
		}

		/*
		 * AdditionalInfoManager.getInstance().deleteElementAdditionalInfo(rsvpBean,
		 * regionId); getVersionRegistry().getRsvpRepository().remove(regionId,
		 * rsvpBean); getVersionRegistry().getRouterRepository().load(regionId, router);
		 * getAddPersister().addRouter(router);
		 */
		rsvpService.delete(rsvpBean);

		// log.info("End of calling " + methodName + " executionTime=\"" +
		// (System.currentTimeMillis() - begTime) + "\" milliseconds ");

	}

	private void deleteRsvpDest(String rsvpDestId, String regionId) throws UcmdbException {
		String methodName = "deleteRsvpDest";
		long begTime = System.currentTimeMillis();
		// log.info("Start calling " + methodName + "." + " rsvpDestId: '" + rsvpDestId
		// + "', regionId: '" + regionId + "'");

		RsvpDestination rsvpDest = rsvpDestinationService.findByVersionIdAndId(regionId, rsvpDestId);

		if (rsvpDest != null) {
			// List<Level1Link> l1list = trafficManager.getL1Link(rsvpDest.getID_NPT(),
			// regionId, regionService);

			// remove from network
			/*
			 * VersionUpdateManager.getInstance().removeNode(regionId, rsvpDest);
			 * 
			 * Iterator<Level1Link> l1iter = l1list.iterator(); while (l1iter.hasNext()) {
			 * Level1Link l1 = (Level1Link) l1iter.next(); if(l1 != null)
			 * trafficManager.deleteL1Link(l1, regionId, regionService); }
			 * 
			 * deleteParentRsvpDestination(rsvpDestId, regionId, regionService);
			 */
			/*
			 * SiteBean asite =
			 * regionService.getSite(regionId,rsvpDest.getNodeSite().getSiteID_NPT());
			 * if(asite != null) { asite.setNbSyncTrafficDest(asite.getNbSyncTrafficDest() -
			 * 1); RegionUpdateManager .getInstance().setRegion(regionService.getRegion
			 * (regionId).getIdRegion()).addSite(asite); }
			 */
			// VersionUpdateManager.getInstance().removeNode(regionId, rsvpDest);

			rsvpDestinationService.delete(rsvpDest);
			// log.info("End of calling " + methodName + " executionTime=\"" +
			// (System.currentTimeMillis() - begTime) + "\" milliseconds ");

		} else {
			// log.info("End of calling " + methodName + " executionTime=\"" +
			// (System.currentTimeMillis() - begTime) + "\" milliseconds ");
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}
	}

	private List<Vpn> getRelatedVpnToDeleteByRouter(InvRouter invRouter) {
		List<Vpn> vpnToDelete = new ArrayList<Vpn>();
		List<Rsvp> rsvpsBean = rsvpService.findByRouterAndVersionId(invRouter.getId(), invRouter.getVersionId());
		List<Vpn> vpns = new ArrayList<Vpn>();

		for (Rsvp rsvp : rsvpsBean) {
			if (rsvp.getVpnId() != null) {
				Vpn vpn = vpnService.findByVersionIdAndVpnId(invRouter.getVersionId(), invRouter.getId());
				if (vpn != null && !vpns.contains(vpn))
					vpns.add(vpn);
			}
		}

		if (vpns.size() > 0) {
			for (Vpn vpn : vpns) {
				List<String> listEdgeRouterId = new ArrayList<String>();
				/*
				 * for (Rsvp r : vpn.getRsvpMap().values()) { String sourceId = null, destId =
				 * null; if (r.getRouter() != null) sourceId = r.getRouter().getId(); if
				 * (r.getDestination() != null && r.getDestination().getRouter() != null) destId
				 * = r.getDestination().getRouter().getId();
				 * 
				 * if (sourceId != null && !listEdgeRouterId.contains(sourceId))
				 * listEdgeRouterId.add(sourceId);
				 * 
				 * if (destId != null && !listEdgeRouterId.contains(destId))
				 * listEdgeRouterId.add(destId); }
				 */
				if ((vpn.getTechnology().equals(CloudTechnology.L2VPWS) || listEdgeRouterId.size() < 3)
						&& !vpnToDelete.contains(vpn)) {
					vpnToDelete.add(vpn);
				}
			}
		}

		return vpnToDelete;
	}

	private void deleteLevel1Link(List<? extends Node> pieces, String versionId) {
		// To be completed later
		for (Node piece : pieces) {
			/*
			 * List<Level1Link> l1list = trafficManager.getL1Link(piece.getId(), versionId,
			 * versionService);
			 * 
			 * Iterator<Level1Link> l1iter = l1list.iterator(); while (l1iter.hasNext()) {
			 * Level1Link l1 = (Level1Link) l1iter.next(); if(l1 != null)
			 * trafficManager.deleteL1Link(l1, versionId, versionService); }
			 * VersionUpdateManager.getInstance().removeNode(versionId, piece);
			 */
		}
	}

	public void deleteTrafficForNodes(List<InvNode> nodes, String versionId) {
		// To be done later.
	}

	public List<NodeInterfaceBean> getNodeInterfacesByPortChannelId(String versionId, String portChannelId) {
		// To be completed later

		LogicalInterface channelInterface = logicalInterfaceService.findByNodeIdAndVersionId(portChannelId, versionId)
				.get(0);
		if (channelInterface == null)
			return null;
		List<NodeInterfaceBean> list = new ArrayList<NodeInterfaceBean>();

		return list;
	}

	public void deleteRoutingProtocolInstances(InvRouter invRouter) {

		/* Static Routing Instances */
		GlobalStaticRoutingProtocol globalStaticRoutingProtocol = globalStaticRoutingProtocolService
				.findByNodeIdAndVersionId(invRouter.getId(), invRouter.getVersionId());
		if (globalStaticRoutingProtocol != null) {
			List<StaticRoutingProtocol> staticRoutingInstances = staticRoutingProtocolService
					.findByGlobalStaticRoutingProtocolIdAndVersionId(globalStaticRoutingProtocol.getId(),
							globalStaticRoutingProtocol.getVersionId());
			for (StaticRoutingProtocol staticRouting : staticRoutingInstances)
				staticRoutingProtocolService.deleteStaticRoute(staticRouting.getId(), globalStaticRoutingProtocol,
						staticRouting.getVersionId());
			globalStaticRoutingProtocolService.delete(globalStaticRoutingProtocol);
		}

		/* Ospf Routing Instances */
		List<OspfRoutingProtocol> ospfRoutingInstances = ospfRoutingProtocolService
				.findByRouterIdAndVersionId(invRouter.getId(), invRouter.getVersionId());

		for (OspfRoutingProtocol ospfRoutingProtocol : ospfRoutingInstances) {
			ospfRoutingProtocolService.deleteOspfRoutingProtocol(ospfRoutingProtocol);
		}

		/* IsIs Routing Instances */
		List<IsisRoutingProtocol> isisRoutingInstance = isisRoutingProtocolService
				.findByRouterIdAndVersionId(invRouter.getId(), invRouter.getVersionId());
		for (IsisRoutingProtocol isisRoutingProtocol : isisRoutingInstance) {
			isisRoutingProtocolService.delete(isisRoutingProtocol);
		}

		if (invRouter.getId() != null) {
			List<RoutingProtocolType> protocolsForReRouting = new ArrayList<RoutingProtocolType>();
			protocolsForReRouting.add(RoutingProtocolType.OSPFPROTOCOL);
			protocolsForReRouting.add(RoutingProtocolType.ISISPROTOCOL);
			protocolsForReRouting.add(RoutingProtocolType.STATICPROTOCOL);
			// routingTableManager.updateRoutingTables(protocolsForReRouting, null, false,
			// versionId);
		}
	}

	public String findRsvpNameByRouterId(String routerId) {
		return getRepository().findRsvpNameById(routerId);
	}

	public Collection<Router> getRoutersByCategory(String versionId, RouterTypeCategory routerTypeCategory) {
		return getRepository().findByRouterCategory(versionId, routerTypeCategory.toString());
	}
	
	public Router findByNameAndVersionId(String name, String versionId) {
		return getRepository().findByNameAndVersionId(name, versionId);
	}
	
	
	public Router createRouter(String id, String name, String siteObjectId, String type, String ethVCMapping, String externalCode, Float totalPower, Float powerThreshold,
	         String versionId) throws UcmdbException {
		Site site = UcmdbServiceProvider.getInstance().getSiteService()
				.findAnyMatching(QSite.site.objectId.eq(siteObjectId).and(QSite.site.versionId.eq(versionId))).stream()
				.findFirst().orElse(null);
		if (site == null)
			site = new Site(0, 0);

		InvRouter invNode = new InvRouter();

		invNode.setName(name);
		invNode.setObjectId(id);
		invNode.setVersionId(versionId);
		invNode.setEthVCMapping(VCMapping.valueOf(ethVCMapping));
		invNode.setExternalCode(externalCode);

		if (site.getNptView() != null) {
			invNode.setSiteId(site.getNptView().getId());
			invNode.setSiteObjectId(site.getNptView().getObjectId());
			invNode.setSiteName(site.getNptView().getName());
			invNode.setVersionId(site.getVersionId());
		}

		RouterType nodeType = routerTypeService.findByName(type);

		if (nodeType != null) {
			invNode.setTypeCategory(nodeType.getTypeCategory());
			invNode.setTypeId(nodeType.getId());
		} else{
			UcmdbException e = new UcmdbException(I18nManager.getTextParam("exception.routerType.undefined.router", type, id));
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;
			
			}

		return editRouter(invNode, versionId, false);	
	}
	
	
	public List<Router> findByVersionId(String versionId, String routerToNotInclude){
		if(routerToNotInclude == null)
			return findAnyMatching(QRouter.router.versionId.eq(versionId));
			
		return findAnyMatching(QRouter.router.versionId.eq(versionId)
				.and(QRouter.router.id.notIn(routerToNotInclude)));
	}
	
	// NOTE: the router must be existing beforehand
	@Transactional
	public Router saveRouterQosProfile(InvRouter invRouter) {
		Router routerToSave = loadById(invRouter.getId());
		
		routerToSave.setAf11BwPriority(invRouter.getAf11BwPriority());
		routerToSave.setAf12BwPriority(invRouter.getAf12BwPriority());
		routerToSave.setBeBwPriority(invRouter.getBeBwPriority());
		routerToSave.setSwitchingProviderEdge(invRouter.isSwitchingProviderEdge());
		
		return save(routerToSave);
	}

	public String getRouterObjectIdbyID(String routerId, ManufacturerValue manufacturer, String versionId) throws UcmdbException{
			
			Router router =loadById(routerId);
			
			if(router != null)
			{
				if(manufacturer == null)
					return router.getObjectId();
				if(manufacturer != null && router.getManufacturer() != null && manufacturer.equals(router.getManufacturer()))
					return router.getObjectId();
			}
			return null;
		
	}
	
	public boolean getIpRoutingTableSupport(String id) {
		SupportedProtocol supportedProtocol = supportedProtocolService
				.findByRouterTypeIdAndSupportedProtocol(id, SupportedProtocols.IPROUTINGTABLE);
		if (supportedProtocol != null)
			return true;
		return false;
	}
	
	public List<IPCoreResult> getIPCoreRoute(List<String> siteIds, String versionId)  throws UcmdbException {
		
		
		List<IPCoreResult> result = new ArrayList<>();
		
		getLogger().info("Fetch Network Position for network");
		Set<String> attributes = new HashSet<>();
		attributes.add("NE_Network_Position");
		Map<String, Map<String, String>> networkPosition = UcmdbServiceProvider.getInstance().getAdditionalInfoAttributeTypeService().getAdditionalInfoAttributesValuesByElementId(attributes, versionId);
		getLogger().info("End fetch Network Position for network");
		if(networkPosition != null && !networkPosition.isEmpty())
		{
			
			getLogger().info("Fetch all PEs");
			Collection<Router> routers =findAnyMatching(QRouter.router.versionId.eq(versionId));
			List<Router> pes = routers != null ? routers.stream()
			        .filter(router -> networkPosition.get("NE_Network_Position").containsKey(router.getID_NPT()) && networkPosition.get("NE_Network_Position").get(router.getID_NPT()).equalsIgnoreCase("PE"))
			        .collect(Collectors.toList()) : null;
		    getLogger().info("End Fetch all PEs");
			
			if(pes != null && !pes.isEmpty())
			{
				
				getLogger().info("PEs number is " + pes.size());
				
				getLogger().info("Init Routing Graph");
				
				PossibleRouteSession possibleRouteSession = new PossibleRouteSession("");
				possibleRouteSession.setNodeType(PossibleNodeType.Router);
				
				RoutingGraph  routingGraph = fillRoutingGraph(null, possibleRouteSession, versionId, false);
				
				RoutingDataManager routingDataManager = new RoutingDataManager(routingGraph, PossibleNodeType.Router, TrafficUtils.tsTrafficForE1);
				routingDataManager.setNodeType(PossibleNodeType.Router);
				routingDataManager.setPathWithoutNode(true);
				
				//TO be implemented (it exist in NPT_ROUTE)
//				IsisRouteProtocol isisRouteProtocol = new IsisRouteProtocol(routingDataManager);
//				
//				BfsSearch pathFinderAlgo = new BfsSearch();
//				pathFinderAlgo.setRoutingDataManager(routingDataManager);
//				pathFinderAlgo.setGraph(isisRouteProtocol.getGraph());
				//TO be implemented (it exist in NPT_ROUTE)
//			
//				nodePossibleRoute nodePossibleRoute = new NodePossibleRoute(pathFinderAlgo);
				
				getLogger().info("End Init Routing Graph");

				
				for (String siteId : siteIds)
				{
					getLogger().info("Get Routes for  "+siteId);

					Site site  =siteService.findByObjectIdAndVersionId(siteId, versionId);
					
					if(site != null)
					{
						for(Router pe : pes)
						{
							IPCoreResult ipCoreResult = new IPCoreResult(siteId, pe.getObjectId());
//							List<Route>  routes = getRoute(site, pe.getSite(), routingDataManager, nodePossibleRoute);
//							if(routes != null && !routes.isEmpty())
//							{
//								for(Route route : routes)
//								{
//								SpecificPath path = new SpecificPath();
//								if(route.getHops() != null)
//								{
//									for(RouteHop routeHop : route.getHops())
//									{
//										Hop hop = new Hop(routeHop.getFirstTransmissionLink().getNode1().getObjectId(), routeHop.getFirstTransmissionLink().getNode1().getObjectId(), routeHop.getFirstTransmissionLink() != null ? routeHop.getFirstTransmissionLink().getObjectId() : "");
//										path.getHops().add(hop);
//									}
//									
//									ipCoreResult.getCorePaths().add(path);
//								}
//								}
//								
//							}
							result.add(ipCoreResult);
						}
					}
					
					getLogger().info("End get Routes for  "+siteId);

				}
			}
			
		}
		return result;
	}
	@ToBeImplemented
	public RoutingGraph fillRoutingGraph(Map<String, Router> routers, PossibleRouteSession possibleRouteSession, String versionId, boolean trafficType) {
		return null;
//		RoutingGraph routingGraph = new RoutingGraph();
////		RoutingNetwork routingNetwork = trafficManager.getNetworkGraphManager().getRoutingNetwork(versionId);
//		
//		routingGraph.getNodesMap().putAll(getAdmViewMap(versionId, versionService, possibleRouteSession.getTunnelType()));
//		routingGraph.getNodesMap().putAll(getWdmViewMap(versionId, versionService, possibleRouteSession.getTunnelType()));
//		routingGraph.getNodesMap().putAll(getIduViewMap(versionId, versionService, possibleRouteSession.getTunnelType()));
//		// routingGraph.getNodesMap().putAll(getDfdViewMap(versionService));
//		routingGraph.getNodesMap().putAll(getOdfViewMap(versionId, versionService));
//		routingGraph.getNodesMap().putAll(getSmartExtensionViewMap(versionId, versionService));
//		routingGraph.getNodesMap().putAll(getAtmSwitchViewMap(versionId, versionService, possibleRouteSession.getTunnelType()));
//		routingGraph.getNodesMap().putAll(getEthernetSwitchViewMap(versionId, versionService, possibleRouteSession.getTunnelType()));
//		
//		routingGraph.getNodesMap().putAll(getMtanViewMap(versionId, versionService));
//		routingGraph.getNodesMap().putAll(getOpticalSplitterViewMap(versionId, versionService));
//		routingGraph.getNodesMap().putAll(getOntViewMap(versionId, versionService));
//		routingGraph.getNodesMap().putAll(getXDSLBoxViewMap(versionId, versionService));
//		routingGraph.getNodesMap().putAll(getXDSLSplitterViewMap(versionId, versionService));
//		
//		if(possibleRouteSession.getNodeType() != PossibleNodeType.Router)
//		{
//			routingGraph.setTrLinkTrafficUnitMapping(routingNetwork.getTrLinkTrafficUnitMapping());
//			routingGraph.setLinkTypes(getLinkTypeMap(versionId));
//			routingGraph.setLevel1LinkTrLinks(routingNetwork.getLevel1LinkTrafficUnitMapping());
//			routingGraph.setLevel1LinkMap(getL1lViewMap(versionId, versionService));
//		}
//		
//		if(possibleRouteSession.getNodeType() == PossibleNodeType.BTS)
//		{
//			routingGraph.setBtsPieceMap(getBtsPieceViewMap(possibleRouteSession.getSourceNodeId(), versionId, versionService));
//			routingGraph.getNodesMap().putAll(getDxxViewMap(versionId, versionService));
//			routingGraph.setPiecesMap(getPiecesMap(versionId));
//		}
//		else if(possibleRouteSession.getNodeType() == PossibleNodeType.BSC)
//		{
//			routingGraph.setTrauBoardMap(getTrauBoardViewMap(versionId, versionService, possibleRouteSession.getSourceNodeId()));
//			routingGraph.getNodesMap().putAll(getTrauViewMap(trafficType, versionId, versionService, possibleRouteSession.getSourceNodeId()));
//			routingGraph.getNodesMap().putAll(getMfsViewMap(trafficType, versionId, versionService, possibleRouteSession.getSourceNodeId()));
//		}
//		
//		if(routers != null)
//			routingGraph.getNodesMap().putAll(routers);
//		else
//			routingGraph.getNodesMap().putAll(getRouterViewMap(versionId, versionService, possibleRouteSession.getTunnelType()));
//		
//		if(possibleRouteSession.isConsiderCopperCable())
//		{
//			routingGraph.getTrLinkMap().putAll(convertCopperCablesToTrlinks(versionId));
//		}
//		
//		if(possibleRouteSession.isConsiderFOCable())
//		{
//			routingGraph.getTrLinkMap().putAll(convertFOCablesToTrlinks(versionId));
//		}
//		
//		if(possibleRouteSession.isConsiderTunnel())
//			routingGraph.getTrLinkMap().putAll(convertTunnelsToTrlinks(possibleRouteSession.getIncludedTunnelTypes(), versionId));
//		
//		if(possibleRouteSession.isConsiderLogicalServices())//possibleRouteSession.isConsiderLogicalServices()
//			routingGraph.getTrLinkMap().putAll(convertServicesToTrlinks(possibleRouteSession.getIntrusServices(), possibleRouteSession.getCutLink(), true, 
//					possibleRouteSession.isProtectRoute(), possibleRouteSession.isFilterUsedServices(), possibleRouteSession.isEmptyServiceHop(), versionId));
//		
//		if(possibleRouteSession.isUseTransmissionLink())
//		{
//			List<TransmissionLink> trLinks = null;
//			if(possibleRouteSession.getTrLinks() != null)
//			{
//				trLinks = new ArrayList<TransmissionLink>();
//				for (LightTransmissionLink lightTransmissionLink : possibleRouteSession.getTrLinks())
//				{
//					TransmissionLink trlink = versionService.getTrLink(versionId,lightTransmissionLink.getID_NPT());
//					if(trlink != null)
//						trLinks.add(trlink);
//				}
//				if(possibleRouteSession.getFakeTrLinks() != null)
//				{
//					trLinks.addAll(possibleRouteSession.getFakeTrLinks().values());
//				}
//			}
//			getTrLinkViewMap(trLinks, routingGraph, versionId, versionService, possibleRouteSession);
//		}
//		
//		if(possibleRouteSession.getIntrusLinks() != null)
//			routingGraph.setIntrusLinks(possibleRouteSession.getIntrusLinks());
//		
//		filterTunnelsForCutLink(routingGraph, versionService, possibleRouteSession.getCutLink(), versionId);
//		
//		return routingGraph;
	}
	
	public List<Router> getRouters(String versionId, Set<String> objectIds) {
		 return  findAnyMatching(QRouter.router.objectId.in(objectIds).and(QRouter.router.versionId.eq(versionId)));
		 }
	
	public List<IPCoreResult> getRoutersRoute(List<String> siteIds, Set<String> pesObjectId , String versionId) {
		List<IPCoreResult> result = new ArrayList<IPCoreResult>();
		try {
			
		if(pesObjectId != null && !pesObjectId.isEmpty())
		{			
			getLogger().info("PEs number is " + pesObjectId.size());
			getLogger().info("Init Routing Graph");		
			RoutingDataManager routingDataManager = getRoutingDataManager(versionId);
//			NodePossibleRoute nodePossibleRoute = getNodePossibleRoute(routingDataManager);		
			getLogger().info("End Init Routing Graph");
			
			for (String siteId : siteIds)
			{
				getLogger().info("Get Routes for  "+siteId);

				Site site  = UcmdbServiceProvider.getInstance().getSiteService().findByObjectIdAndVersionId(siteId, versionId);
				
				if(site != null)
				{
					Collection<Router> allPe =getRouters(versionId, pesObjectId);
					for(Router pe : allPe)
					{
						IPCoreResult ipCoreResult = new IPCoreResult(siteId, pe.getObjectId());
						//To implement 
						List<Route>  routes = new ArrayList<Route>();
//						List<Route>  routes = getRoute(site, pe.getSite(), routingDataManager, nodePossibleRoute);
						if(routes != null && !routes.isEmpty())
						{
							for(Route route : routes)
							{
							SpecificPath path = new SpecificPath();
							if(route.getHops() != null)
							{
								for(RouteHop routeHop : route.getHops())
								{
									InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(routeHop.getFirstTransmissionLink().getNode1Id());
									Hop hop = new Hop(invNetworkElement.getObjectId(),invNetworkElement.getObjectId(), routeHop.getFirstTransmissionLink() != null ? routeHop.getFirstTransmissionLink().getObjectId() : "");
									path.getHops().add(hop);
								}
								
								ipCoreResult.getCorePaths().add(path);
							}
							}
							
						}
						result.add(ipCoreResult);
					}
				}
				
				getLogger().info("End get Routes for  "+siteId);

			}
		}
		} catch (Exception e) {
			getLogger().error("Error occured while getting routes : " + e.getMessage());
			return result;
		}
		return result;
	}
	
	private RoutingDataManager getRoutingDataManager(String versionId) {
		PossibleRouteSession possibleRouteSession = new PossibleRouteSession("");
		possibleRouteSession.setNodeType(PossibleNodeType.Router);
		
		RoutingGraph  routingGraph = fillRoutingGraph(null, possibleRouteSession, versionId, false);
		
		RoutingDataManager routingDataManager = new RoutingDataManager(routingGraph, PossibleNodeType.Router, TrafficUtils.tsTrafficForE1);
		routingDataManager.setNodeType(PossibleNodeType.Router);
		routingDataManager.setPathWithoutNode(true);
		return routingDataManager;
	}
	
	
//	private NodePossibleRoute getNodePossibleRoute(RoutingDataManager routingDataManager) {
//		IsisRouteProtocol isisRouteProtocol = new IsisRouteProtocol(routingDataManager);
//		
//		BfsSearch pathFinderAlgo = new BfsSearch();
//		pathFinderAlgo.setRoutingDataManager(routingDataManager);
//		pathFinderAlgo.setGraph(isisRouteProtocol.getGraph());
//		
//		NodePossibleRoute nodePossibleRoute = new NodePossibleRoute(pathFinderAlgo);
//		return nodePossibleRoute;
//	}


}
