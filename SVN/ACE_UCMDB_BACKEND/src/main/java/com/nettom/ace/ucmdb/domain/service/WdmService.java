package com.nettom.ace.ucmdb.domain.service;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.dto.LightWdmDTO;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.WdmType;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRoute;
import com.nettom.ace.ucmdb.domain.model.logicalCircuit.LogicalCircuit;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.SupportedProtocols;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.QWdm;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.Wdm;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.GlobalStaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.RoutingTableRecord;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.StaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.view.network.InvWdm;
import com.nettom.ace.ucmdb.domain.repository.version.WdmRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.WdmTypeService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class WdmService extends NetworkElementService<Wdm, String, WdmRepository> {

	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
	@Autowired
	private SiteService siteService; 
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
	private WdmTypeService wdmTypeService;

	@Transactional
	public Wdm saveWdm(InvWdm invNode, String versionId) throws UcmdbException {

		Wdm wdm = null;

		if (invNode.getId() != null) {
			wdm = versionService.getWdm(versionId, invNode.getId());
			if (wdm == null)
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Adm"));
		} else {
			wdm = new Wdm();
			wdm.setId(getIdStatic());

		}
		validateNameAndObjectId(invNode, versionId);
		wdm.setName(invNode.getName());
		wdm.setObjectId(invNode.getObjectId());
		wdm.setVersionId(versionId);
		wdm.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		netStatusService.setStatus(wdm, invNode.getInvNetStatus(), invNode.getProvisionedDate());
		boolean oldAggregation = false;
		boolean newAggregation = false;
		WdmType newWdmType = null;
		if (invNode.getTypeId() != null)
			newWdmType = wdmTypeService.loadById(invNode.getTypeId());
		if (newWdmType != null)
			oldAggregation = newWdmType.getAggregationCapability();

		WdmType currentType = null;
		if (wdm.getType() != null) {
			currentType = wdmTypeService.loadById(wdm.getType());
		}
		if (newWdmType == null) {
			throw new NoElementFoundException(UcmdbI18nManager.getTextParam("ucmdb.exception.admType.undefined.adm",
					invNode.getType().getName(), invNode.getName()));
		}

		physicalConfigurationService.removePhysicalConfiguration(invNode, currentType, newWdmType);
		Boolean isTypeChanged = false;
		if(currentType == null || !currentType.getId().equals(newWdmType.getId())) {
			isTypeChanged = true;
		}
		invNode.setId(wdm.getId());
		if (!newWdmType.equals(currentType)) {
			wdm.setType(newWdmType.getId());
		}

		newAggregation = newWdmType.getAggregationCapability();

		Site currentSite = versionService.getSite(versionId, wdm.getSite());
		Site newSite = null;
		if (invNode.getSiteId() != null && !invNode.getSiteId().isEmpty())
			newSite = siteService.loadById(invNode.getSiteId());
		siteService.updateSiteBean(wdm, currentSite, newSite);
		if (newSite != null) {
			wdm.setSite(newSite.getId());
			wdm.setVersionId(newSite.getVersionId());
		}

		if (newWdmType != null) {

			String type = newWdmType.getName();

			boolean hasRoutingTable, hasStatic, hasOspf, hasIsis, isTunnelNode;
			if (invNode.getRoutingTableAbility() != null)
				hasRoutingTable = invNode.getRoutingTableAbility();
			else
				hasRoutingTable = wdmTypeService.isSupportedProtocol(newWdmType.getId(),
						SupportedProtocols.IPROUTINGTABLE);

			if (invNode.getStaticRoutingAbility() != null)
				hasStatic = invNode.getStaticRoutingAbility();

			else
				hasStatic = wdmTypeService.isSupportedProtocol(newWdmType.getId(),
						SupportedProtocols.STATICROUTINGPROTOCOL);

			if (invNode.getOspfRoutingAbility() != null)
				hasOspf = invNode.getOspfRoutingAbility();

			else
				hasOspf = wdmTypeService.isSupportedProtocol(newWdmType.getId(),
						SupportedProtocols.OSPFROUTINGPROTOCOL);

			if (invNode.getIsisRoutingAbility() != null)
				hasIsis = invNode.getIsisRoutingAbility();

			else
				hasIsis = wdmTypeService.isSupportedProtocol(newWdmType.getId(),
						SupportedProtocols.ISISROUTINGPROTOCOL);

			if (invNode.getIsTunnelNode() != null)
				isTunnelNode = invNode.getIsTunnelNode();

			else
				isTunnelNode = wdmTypeService.isSupportedProtocol(newWdmType.getId(), SupportedProtocols.TUNNEL);

			List<RoutingTableRecord> records = new ArrayList<RoutingTableRecord>();
			records.addAll(versionService.getValidRoutingTableRecordsByNodeId(versionId, wdm.getID_NPT()));
			GlobalStaticRoutingProtocol globalStaticRoutingProtocol = versionService
					.getGlobalStaticRoutingProtocolByNodeId(versionId, wdm.getID_NPT());
			Collection<OspfRoutingProtocol> ospfProtocols = versionService.getOspfRoutingByNodeId(versionId,
					wdm.getID_NPT());
			Collection<IsisRoutingProtocol> isisProtocols = versionService.getIsisProtocolByNodeId(versionId,
					wdm.getID_NPT());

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
			wdm.setRoutingTableAbility(hasRoutingTable);
			wdm.setStaticRoutingAbility(hasStatic);
			wdm.setOspfRoutingAbility(hasOspf);
			wdm.setIsisRoutingAbility(hasIsis);
			wdm.setTunnelNode(isTunnelNode);
		}
		/*
		 * if (!csvImport) wdmBean.fillCapacityPlanningInfo(new
		 * CapacityPlanningInfo(data[9], data[10], data[11], data[12]));
		 * 
		 * Iterator<WdmPiece> admiter = wdmBean.getPieces().iterator(); while
		 * (admiter.hasNext()) { WdmPiece admpiece = admiter.next(); if (admpiece !=
		 * null) { String newAdmPieceName = admpiece.getName() != null ?
		 * admpiece.getName().replace(name, data[1]) : ""; if (newAdmPieceName != null
		 * && newAdmPieceName.length() > 100) { NptException e = new NptException(
		 * UcmdbI18nManager.getText("exception.wdm.piece.name.less.characters"));
		 * e.setCat(Category.LESS_CHARACTTERS); throw e;
		 * 
		 * } String newAdmPieceId = admpiece.getObjectId() != null ?
		 * admpiece.getObjectId().replace(objectid, data[0]) : ""; if (newAdmPieceId !=
		 * null && newAdmPieceId.length() > 100) { NptException e = new NptException(
		 * UcmdbI18nManager.getText("exception.wdm.piece.id.less.characters"));
		 * e.setCat(Category.LESS_CHARACTTERS); throw e;
		 * 
		 * } admpiece.setName(newAdmPieceName); admpiece.setObjectId(newAdmPieceId);
		 * VersionUpdateManager.getInstance().addNode(versionId, admpiece); } }
		 */

		// redimension
		/*
		 * VersionUpdateManager.getInstance().addNode(versionId, wdmBean); if
		 * (oldAggregation != newAggregation) { Map<String, DimNode> nodesToRedimension
		 * = findWdmEthTraffic(wdmBean); RoutingNetwork routingNetwork =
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
		
		wdm= save(wdm);
		if(isTypeChanged)
		{
			physicalConfigurationService.useTemplateAndSave(invNode, versionId, newWdmType.getTypeModel(), newWdmType.getDefaultBoardType());

		}
		return wdm;

	}

	@Transactional
	public void deleteWdm(InvWdm node, String versionId) throws UcmdbException {

		Wdm wdm=loadById(node.getId());
		if(wdm!=null) {
			historyDeletedItemService.considerItem(wdm);
			warehouseHistoryTrackerService.considerItem(wdm);
			decomissionedItemService.considerDeleteNode(node, versionId);
			List<TelecomNodeBean> nodesToDeleteRoute = trafficManager.getDownstramNodes(wdm, wdm.getVersionId());
			trafficManager.deleteTrafficForNodes(nodesToDeleteRoute, wdm.getVersionId());
			trafficManager.deleteLevel1Link(wdm, wdm.getVersionId());
			logicalCircuitService.deleteRelatedLogicalCircuits(wdm.getId(),  wdm.getVersionId());
			
			for (TelecomNodeBean<?> circuit : nodesToDeleteRoute)
			{
				if(circuit instanceof CircuitTraffic)
				{
					circuitTrafficService.deleteCircuitTraffic(circuit.getID_NPT(), true, wdm.getVersionId());
				}
			}
			
			// delete provisionned routes related
			Collection<LambdaRoute> col = lambdaRouteService.getStartingOrEndingLambdaRoutes(wdm.getID_NPT(), wdm.getVersionId());
			for (LambdaRoute route : col)
				lambdaRouteService.deleteLambdaRoute(route, wdm.getVersionId());
		
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(node, wdm.getVersionId());
			pointTemplateElementsService.deleteRelatedPointTemplateElements(wdm.getId());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(node.getId(), node.getVersionId(),wdm.getNeType());
			elementAdditionalInfoService.deleteElementAdditionalInfo(wdm, wdm.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(wdm.getVersionId(), wdm.getId());
			delete(wdm);
			siteComponentService.saveSiteComponent(wdm, wdm.getVersionId());
		}
	}
	
	public Wdm createWdm(String id, String name, String siteId, String type, String externalCode , String versionId) throws UcmdbException {
		Site site = UcmdbServiceProvider.getInstance().getSiteService()
				.findAnyMatching(QSite.site.objectId.eq(siteId).and(QSite.site.versionId.eq(versionId))).stream()
				.findFirst().orElse(null);
		if (site == null)
			site = new Site(0, 0);

		InvWdm invNode = new InvWdm();
        
		invNode.setName(name);
		invNode.setObjectId(id);
		invNode.setVersionId(versionId);
		
		if (site.getNptView() != null) {
			invNode.setSiteId(site.getNptView().getId());
			invNode.setSiteObjectId(site.getNptView().getObjectId());
			invNode.setSiteName(site.getNptView().getName());
			invNode.setVersionId(site.getVersionId());
		}

		WdmType nodeType = wdmTypeService.findByName(type);

		if (nodeType != null) {
			invNode.setTypeCategory(nodeType.getTypeCategory());
			invNode.setTypeId(nodeType.getId());
		} else{
			UcmdbException e = new UcmdbException(I18nManager.getTextParam("exception.wdmType.undefined.wdm", type, id));
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;
			
			}
		
		return saveWdm(invNode, versionId);	
		
		
	}


    public List<LightWdmDTO> findWdmsBySiteId(String versionId, String siteId, String filter, int offset, int limit) {
        if (StringUtils.isAnyBlank(versionId, siteId)) {
            return new ArrayList<>();
        }

        QWdm qWdm = QWdm.wdm;

        BooleanExpression predicate = qWdm.versionId.eq(versionId)
            .and(qWdm.site.eq(siteId));

        if (StringUtils.isNotBlank(filter) && !"%".equals(filter)) {
            predicate = predicate.and(qWdm.name.likeIgnoreCase(filter));
        }

        return getJPAQueryFactory()
            .select(Projections.constructor(LightWdmDTO.class, qWdm.id, qWdm.objectId, qWdm.name))
            .from(qWdm)
            .where(predicate)
            .offset(offset)
            .limit(limit)
            .fetch();
    }

    public long countWdmsBySiteId(String versionId, String siteId, String filter) {
        if (StringUtils.isAnyBlank(versionId, siteId)) {
            return 0;
        }

        QWdm qWdm = QWdm.wdm;

        BooleanExpression predicate = qWdm.versionId.eq(versionId)
            .and(qWdm.site.eq(siteId))
            .and(qWdm.name.isNotNull());

        if (StringUtils.isNotBlank(filter) && !"%".equals(filter)) {
            predicate = predicate.and(qWdm.name.likeIgnoreCase(filter));
        }

        Long count = getJPAQueryFactory()
            .select(qWdm.id.count())
            .from(qWdm)
            .where(predicate)
            .fetchOne();

        return count != null ? count : 0;
    }


}
