package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.AdmType;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRoute;
import com.nettom.ace.ucmdb.domain.model.logicalCircuit.LogicalCircuit;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.SupportedProtocols;
import com.nettom.ace.ucmdb.domain.model.mpls.QSupportedProtocol;
import com.nettom.ace.ucmdb.domain.model.mpls.SupportedProtocol;
import com.nettom.ace.ucmdb.domain.model.network.Adm;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.network.MultiplexingNode;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.GlobalStaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.RoutingTableRecord;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.StaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAdm;
import com.nettom.ace.ucmdb.domain.repository.version.AdmRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.AdmTypeService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;

@Service
@Transactional(readOnly = true)
public class AdmService extends NetworkElementService<Adm, String, AdmRepository> {

	@Autowired
	private AdmTypeService admTypeService;
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private SupportedProtocolService supportedProtocolService;
	@Autowired
	private RoutingTableRecordService routingTableRecordService;
	@Autowired
	private IsisRoutingProtocolService isisRoutingProtocolService;
	@Autowired
	private OspfRoutingProtocolService ospfRoutingProtocolService;
	@Autowired
	private StaticRoutingProtocolService staticRoutingProtocolService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private TrafficManager trafficManager;
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private PointTemplateElementsService pointTemplateElementsService;
	@Autowired
	private CircuitTrafficService circuitTrafficService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;
	@Autowired
	private LogicalCircuitService logicalCircuitService;
	@Autowired
	private LambdaRouteService lambdaRouteService;
	@Autowired
    private AtmSwitchServcie atmService;
	
	@Transactional
	public Adm saveAdm(InvAdm invNode, String versionId, boolean csvImport) throws UcmdbException {
		Adm admBean = null;

		if (invNode.getId() != null) {
			admBean = versionService.getAdm(versionId, invNode.getId());
			if (admBean == null)
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Adm"));
		} else {
			admBean = new Adm();
			admBean.setId(getIdStatic());
			invNode.setId(admBean.getId());

		}
		validateNameAndObjectId(invNode, versionId);
		admBean.setName(invNode.getName());
		admBean.setObjectId(invNode.getObjectId());
		admBean.setVersionId(versionId);
		admBean.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		netStatusService.setStatus(admBean, invNode.getInvNetStatus(), invNode.getProvisionedDate());
		boolean oldAggregation = false;
		boolean newAggregation = false;
		AdmType aAdmTypeBean = null;
		if (invNode.getTypeId() != null)
			aAdmTypeBean = admTypeService.loadById(invNode.getTypeId());
		if (aAdmTypeBean != null)
			oldAggregation = aAdmTypeBean.getAggregationCapability();

		AdmType currentType = null;
		if (admBean.getType() != null) {
			currentType = admTypeService.loadById(admBean.getType());
		}
		if (aAdmTypeBean == null) {
			throw new NoElementFoundException(UcmdbI18nManager.getTextParam("ucmdb.exception.admType.undefined.adm",
					invNode.getType().getName(), invNode.getName()));
		}

		physicalConfigurationService.removePhysicalConfiguration(invNode, currentType, aAdmTypeBean);
		Boolean isTypeChanged = false;
		if(currentType == null || !currentType.getId().equals(aAdmTypeBean.getId())) {
			isTypeChanged = true;
		}
		if (!aAdmTypeBean.equals(currentType)) {
			admBean.setType(aAdmTypeBean.getId());
 		}

		newAggregation = aAdmTypeBean.getAggregationCapability();

		Site currentSite = versionService.getSite(versionId, admBean.getSite());
		Site newSite = null;
		if (invNode.getSiteId() != null && !invNode.getSiteId().isEmpty())
			newSite = siteService.loadById(invNode.getSiteId());
		siteService.updateSiteBean(admBean, currentSite, newSite);
		if (newSite != null) {
			admBean.setSite(newSite.getId());
			admBean.setVersionId(newSite.getVersionId());
		}

		if (aAdmTypeBean != null) {

			boolean newtypePwAware = getPwAware(aAdmTypeBean.getId());
			if (admBean.getEnablePW() != newtypePwAware) {

				deleteAffectedTrafficByPWChange(versionId, Arrays.asList(admBean));
				admBean.setEnablePW(newtypePwAware);
			}

			String type = aAdmTypeBean.getName();

			boolean hasRoutingTable, hasStatic, hasOspf, hasIsis, isTunnelNode;
			if (invNode.getRoutingTableAbility() != null)
				hasRoutingTable = invNode.getRoutingTableAbility();
			else
				hasRoutingTable = admTypeService.isSupportedProtocol(aAdmTypeBean.getId(),
						SupportedProtocols.IPROUTINGTABLE);

			if (invNode.getStaticRoutingAbility() != null)
				hasStatic = invNode.getStaticRoutingAbility();

			else
				hasStatic = admTypeService.isSupportedProtocol(aAdmTypeBean.getId(),
						SupportedProtocols.STATICROUTINGPROTOCOL);

			if (invNode.getOspfRoutingAbility() != null)
				hasOspf = invNode.getOspfRoutingAbility();

			else
				hasOspf = admTypeService.isSupportedProtocol(aAdmTypeBean.getId(),
						SupportedProtocols.OSPFROUTINGPROTOCOL);

			if (invNode.getIsisRoutingAbility() != null)
				hasIsis = invNode.getIsisRoutingAbility();

			else
				hasIsis = admTypeService.isSupportedProtocol(aAdmTypeBean.getId(),
						SupportedProtocols.ISISROUTINGPROTOCOL);

			if (invNode.getIsTunnelNode() != null)
				isTunnelNode = invNode.getIsTunnelNode();

			else
				isTunnelNode = admTypeService.isSupportedProtocol(aAdmTypeBean.getId(), SupportedProtocols.TUNNEL);

			List<RoutingTableRecord> records = new ArrayList<RoutingTableRecord>();
			records.addAll(versionService.getValidRoutingTableRecordsByNodeId(versionId, admBean.getID_NPT()));
			GlobalStaticRoutingProtocol globalStaticRoutingProtocol = versionService
					.getGlobalStaticRoutingProtocolByNodeId(versionId, admBean.getID_NPT());
			Collection<OspfRoutingProtocol> ospfProtocols = versionService.getOspfRoutingByNodeId(versionId,
					admBean.getID_NPT());
			Collection<IsisRoutingProtocol> isisProtocols = versionService.getIsisProtocolByNodeId(versionId,
					admBean.getID_NPT());

			if (records != null && records.size() > 0 && !hasRoutingTable) {
				for (RoutingTableRecord record : records) {
					routingTableRecordService.delete(record);
				}

			}
			if (globalStaticRoutingProtocol != null && !hasStatic) {
				List<StaticRoutingProtocol> staticProtocols = staticRoutingProtocolService
						.findByGlobalStaticRoutingProtocolIdAndVersionId(globalStaticRoutingProtocol.getId(),
								versionId);

				for (StaticRoutingProtocol record : staticProtocols) {
					staticRoutingProtocolService.deleteStaticRoute(record.getId(), globalStaticRoutingProtocol,
							versionId);
				}
			}
			if (ospfProtocols != null && ospfProtocols.size() > 0 && !hasOspf) {
				for (OspfRoutingProtocol protocol : ospfProtocols) {
					ospfRoutingProtocolService.deleteOspfRoutingProtocol(protocol.getId(), versionId);
				}

			}
			if (isisProtocols.size() > 0 && !hasIsis) {
				for (IsisRoutingProtocol protocol : isisProtocols) {
					isisRoutingProtocolService.deleteIsIsRoutingProtocol(protocol, versionId);
				}
			}
			Collection<LogicalCircuit> circuits = versionService.getLogicalCircuitsPassingByNodeId(versionId,
					invNode.getId());
			if (circuits != null && !circuits.isEmpty() && !isTunnelNode) {
				UcmdbException e = new UcmdbException(UcmdbI18nManager
						.getTextParam("exception.tunnel.protocol.ability.could.not.be.removed", invNode.getName()));
				throw e;
			}
			admBean.setRoutingTableAbility(hasRoutingTable);
			admBean.setStaticRoutingAbility(hasStatic);
			admBean.setOspfRoutingAbility(hasOspf);
			admBean.setIsisRoutingAbility(hasIsis);
			admBean.setTunnelNode(isTunnelNode);
		}
		// admBean.setExternalCode(
		// data.length > 9 && data[9] != null && data[9].length() > 0 ? data[9] :
		// admBean.getExternalCode());
		// admBean.setPreCfg(data.length > 10 ? data[10] : admBean.getPreCfg());
		/*
		 * Iterator<AdmPiece> admiter = admBean.getPieces().iterator(); while
		 * (admiter.hasNext()) { AdmPiece admpiece = admiter.next(); if (admpiece !=
		 * null) { String newAdmPieceName = admpiece.getName() != null ?
		 * admpiece.getName().replace(name, data[1]) : ""; if (newAdmPieceName != null
		 * && newAdmPieceName.length() > 100) { NptException e = new NptException(
		 * UcmdbI18nManager.getText("exception.adm.piece.name.less.characters"));
		 * e.setCat(Category.LESS_CHARACTTERS); throw e;
		 *
		 * } String newAdmPieceId = admpiece.getObjectId() != null ?
		 * admpiece.getObjectId().replace(objectid, data[0]) : ""; if (newAdmPieceId !=
		 * null && newAdmPieceId.length() > 100) { NptException e = new NptException(
		 * UcmdbI18nManager.getText("exception.adm.piece.id.less.characters"));
		 * e.setCat(Category.LESS_CHARACTTERS); throw e;
		 *
		 * } admpiece.setName(newAdmPieceName); admpiece.setObjectId(newAdmPieceId);
		 * VersionUpdateManager.getInstance().addNode(versionId, admpiece); } }
		 */

		// redimension
		/*
		 * VersionUpdateManager.getInstance().addNode(versionId, admBean); if
		 * (oldAggregation != newAggregation) { Map<String, DimNode> nodesToRedimension
		 * = findAdmEthTraffic(admBean); RoutingNetwork routingNetwork =
		 * trafficManager.getNetworkGraphManager().getRoutingNetwork(versionId);
		 * NetworkRoutingManager networkManager = new
		 * NetworkRoutingManager(routingNetwork);
		 *
		 * TrafficDimensionResult deleteResult = new TrafficDimensionResult();
		 * Set<String> modifiedNode = new HashSet<String>(); try { for (DimNode nd :
		 * nodesToRedimension.values()) { DimNode bigNode =
		 * routingNetwork.findNodeParent(nd); modifiedNode.add(bigNode.getId());
		 * modifiedNodes.add(bigNode.getId()); deleteResult.addTraffic(
		 * networkManager.clearDimensionForDeleteNode((DimTrafficNode) nd,
		 * bigNode.getId())); } } catch (TrafficDimensionException e) { log.error(e); }
		 * if (!csvImport) { TrafficDimensionResult deleteRs =
		 * trafficManager.redimensionNodes(modifiedNode, versionId,
		 * deleteResult.getTrafficRows(), deleteResult.getTrafficRowsToDelete());
		 * deleteResult.addTraffic(deleteRs); deleteResult.addTraffic(
		 * trafficManager.deleteTrafficRow(deleteResult.getTrafficRowsToDelete(),
		 * versionId)); trafficManager.processAfterDimension(deleteResult, versionId); }
		 * TrafficDimensionResult result2 = new TrafficDimensionResult(); try { for
		 * (DimNode nd : nodesToRedimension.values()) {
		 * result2.addTraffic(networkManager.updateNodeRouteUseExisting((DimTrafficNode)
		 * nd)); } } catch (TrafficDimensionException e) { log.error(e); } if
		 * (!csvImport) { TrafficDimensionResult rs =
		 * trafficManager.redimensionNodes(modifiedNode, versionId,
		 * result2.getTrafficRows(), result2.getTrafficRowsToDelete());
		 * result2.addTraffic(rs);
		 * result2.addTraffic(trafficManager.deleteTrafficRow(result2.
		 * getTrafficRowsToDelete(), versionId));
		 * trafficManager.processAfterDimension(result2, versionId); }
		 * result.addTraffic(deleteResult); result.addTraffic(result2); }
		 */

	admBean=save(admBean);
	if (isTypeChanged) {
		physicalConfigurationService.useTemplateAndSave(invNode, versionId, aAdmTypeBean.getTypeModel(), aAdmTypeBean.getDefaultBoardType());
	}
	return admBean;
	}

	private void deleteAffectedTrafficByPWChange(String versionId, List<? extends MultiplexingNode> multiplexingNodes) {
		versionService.deleteAffectedTrafficByPWChange(versionId, multiplexingNodes);

	}

	@Transactional
	public void updateAdmType(String id, String admType) {
		Adm adm = loadById(id);
		adm.setType(admType);
		save(adm);
	}

	public boolean getPwAware(String admTypeId) {

		SupportedProtocol supportedProtocol = supportedProtocolService
				.findAnyMatching(QSupportedProtocol.supportedProtocol1.admTypeId.eq(admTypeId)
						.and(QSupportedProtocol.supportedProtocol1.supportedProtocol.eq(SupportedProtocols.PW_AWARE)))
				.stream().findFirst().orElse(null);
		if (supportedProtocol != null)
			return true;
		return false;
	}

	@Transactional
	public void deleteAdm(InvAdm node) throws UcmdbException {

		Adm adm = null;
		if (node != null)
			adm = loadById(node.getId());
		if (adm != null) {
			historyDeletedItemService.considerItem(adm);
			warehouseHistoryTrackerService.considerItem(adm);
			decomissionedItemService.considerDeleteNode(node, node.getVersionId());
			circuitTrafficService.deleteCircuitAndCircuitDestForNode(node);


			List<TelecomNodeBean> nodesToDeleteRoute = trafficManager.getDownstramNodes(adm, adm.getVersionId());
			trafficManager.deleteTrafficForNodes(nodesToDeleteRoute, adm.getVersionId());
			trafficManager.deleteLevel1Link(adm, adm.getVersionId());
			logicalCircuitService.deleteRelatedLogicalCircuits(adm.getId(),  adm.getVersionId());

			for (TelecomNodeBean<?> circuit : nodesToDeleteRoute)
			{
				if(circuit instanceof CircuitTraffic)
				{
					circuitTrafficService.deleteCircuitTraffic(circuit.getID_NPT(), true, adm.getVersionId());
				}
			}
			// delete provisionned routes related
			Collection<LambdaRoute> col = lambdaRouteService.getStartingOrEndingLambdaRoutes(adm.getID_NPT(), adm.getVersionId());
			for (LambdaRoute route : col)
				lambdaRouteService.deleteLambdaRoute(route, adm.getVersionId());

			versionService.deleteRelatedTrLinkToNodeWithConfiguration(node, adm.getVersionId());
			pointTemplateElementsService.deleteRelatedPointTemplateElements(adm.getId());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(node.getId(), node.getVersionId(),adm.getNeType());
			elementAdditionalInfoService.deleteElementAdditionalInfo(adm, adm.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(adm.getVersionId(), adm.getId());
			delete(adm);
			siteComponentService.saveSiteComponent(adm, adm.getVersionId());
		}

	}
	
	public Adm createAdm(String id, String name, String siteObjectId, String type, String externalCode, String preCfg,
			String versionId) throws UcmdbException {

		Site site = siteService.findAnyMatching(QSite.site.objectId.eq(siteObjectId).and(QSite.site.versionId.eq(versionId)))
				.stream()
				.findFirst()
				.orElse(null);
		
		if (site == null)
			site = new Site(0, 0);

		InvAdm invAdm = new InvAdm();
		invAdm.setName(name);
		invAdm.setObjectId(id);

		if (site.getNptView() != null) {
			invAdm.setSiteId(site.getNptView().getId());
			invAdm.setSiteObjectId(site.getNptView().getObjectId());
			invAdm.setSiteName(site.getNptView().getName());
			invAdm.setVersionId(site.getVersionId());
		}

		AdmType aAdmTypeBean = ((AdmType) admTypeService.findByName(type));
		if (aAdmTypeBean != null) {
			invAdm.setTypeCategory(aAdmTypeBean.getTypeCategory());
			invAdm.setTypeId(aAdmTypeBean.getId());
		} else {
			UcmdbException e = new UcmdbException(
					I18nManager.getTextParam("exception.admType.undefined.adm", type, id));
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;
		}

		invAdm.setExternalCode(externalCode);

		if (preCfg != null && preCfg.length() > 20) {
			UcmdbException e = new UcmdbException(I18nManager.getText("exception.adm.preCfg.less20.characters"));
			e.setCat(Category.LESS_CHARACTTERS);
			throw e;
		}

		invAdm.setPreCfg(preCfg);
		return saveAdm(invAdm, versionId, false);
	}
}
