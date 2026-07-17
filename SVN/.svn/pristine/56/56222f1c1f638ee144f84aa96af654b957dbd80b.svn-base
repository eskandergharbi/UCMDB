package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.BsMw;
import com.nettom.ace.ucmdb.domain.model.PathMw;
import com.nettom.ace.ucmdb.domain.model.QBsMw;
import com.nettom.ace.ucmdb.domain.model.QLegMw;
import com.nettom.ace.ucmdb.domain.model.QPathMw;
import com.nettom.ace.ucmdb.domain.model.UserTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LinkType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionTechnology;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.InvBoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.InvEquipment;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.TransmissionLinkType;
import com.nettom.ace.ucmdb.domain.model.dimension.DimNode;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxPair;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperPair;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoStrand;
import com.nettom.ace.ucmdb.domain.model.dwdm.TubePair;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRoute;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRouteHop;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaService;
import com.nettom.ace.ucmdb.domain.model.logicalCircuit.LogicalCircuit;
import com.nettom.ace.ucmdb.domain.model.logicalCircuit.QLogicalCircuit;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.network.Clock;
import com.nettom.ace.ucmdb.domain.model.network.Level1Link;
import com.nettom.ace.ucmdb.domain.model.network.LevelXLink;
import com.nettom.ace.ucmdb.domain.model.network.QClock;
import com.nettom.ace.ucmdb.domain.model.network.QLevelXLink;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.QTrafficUnit;
import com.nettom.ace.ucmdb.domain.model.network.QTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.QTransmissionLinkVcCfg;
import com.nettom.ace.ucmdb.domain.model.network.QXpicLinkTraffic;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.TrafficUnit;
import com.nettom.ace.ucmdb.domain.model.network.TrafficUnit.TrafficUnitStatus;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink.LastModifiedModule;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink.ParentProcess;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLinkVcCfg;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.XpicLinkTraffic;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType.PortType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeSlot;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.PortFlowDirection;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeSlot;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SignalFlow;
import com.nettom.ace.ucmdb.domain.model.npt.TrafficNodeInfo;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.preferences.NepGeneralPreferences;
import com.nettom.ace.ucmdb.domain.model.utils.NEInterfaceAssociation;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPData;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLinkType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvWdm;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvBoard;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.QInvNodeInterface;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.repository.version.TransmissionLinkRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.InvBoardTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.InvEquipmentService;
import com.nettom.ace.ucmdb.domain.service.dwdm.CoaxPairService;
import com.nettom.ace.ucmdb.domain.service.dwdm.CopperPairService;
import com.nettom.ace.ucmdb.domain.service.dwdm.FoStrandService;
import com.nettom.ace.ucmdb.domain.service.dwdm.lambda.LambdaServiceService;
import com.nettom.ace.ucmdb.domain.service.network.ClockService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.domain.service.network.TrafficUnitService;
import com.nettom.ace.ucmdb.domain.service.network.TransmissionLinkVcCfgService;
import com.nettom.ace.ucmdb.domain.service.network.XpicLinkTrafficService;
import com.nettom.ace.ucmdb.domain.service.view.InvBoardService;
import com.nettom.ace.ucmdb.domain.service.view.InvNetworkElementService;
import com.nettom.ace.ucmdb.domain.service.view.InvNodeInterfaceService;
import com.nettom.ace.ucmdb.domain.service.view.InvTransmissionLinkTypeService;
import com.nettom.ace.ucmdb.domain.service.view.InvWdmService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.Tuple;
import com.querydsl.core.types.dsl.BooleanExpression;


@Service
public class TransmissionLinkService extends FollowedEntityService<TransmissionLink, String, TransmissionLinkRepository> {

	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private InvNetworkElementService invNetworkElementService;
	@Autowired
	private InvNodeInterfaceService invNodeInterfaceService;
	@Autowired
	private NodeInterfaceService nodeInterfaceService;
	@Autowired
	private NodeBoardService nodeBoardService;
	@Autowired
	private VersionService versionService;
	@Autowired
	private TrafficManager trafficManager;
	@Autowired
	private InvWdmService invWdmService;
	@Autowired
	private LambdaServiceService lamdaServiceService;
	@Autowired
	private FoStrandService foStrandService;
	@Autowired
	private CoaxPairService coaxPairService;
	@Autowired
	private CopperPairService copperPairService;
	@Autowired
	private ClockService clockService;
	@Autowired
	private LevelXLinkService levelxLinkService;
	@Autowired
	private XpicLinkTrafficService xpicLinkTrafficService;
	@Autowired
	private TransmissionLinkVcCfgService transmissionLinkVcCfgService;
	@Autowired
	private LambdaRouteHopService lambdaRouteHopService;
	@Autowired
	private LambdaRouteService lambdaRouteService;
	@Autowired
	private CircuitTrafficService circuitTrafficService;
	@Autowired
	private LogicalCircuitService logicalCircuitService;
	@Autowired
	private PathMwService pathMwService;
	@Autowired
	private BsMwService bsMwService;
	@Autowired
	private LegMwService legMwService;
	@Autowired
	private InvTransmissionLinkTypeService invTransmissionLinkTypeService;
	@Autowired
	private NetStatusService netStatusService;
	@Autowired
	private TrafficUnitService trafficUnitService;
	@Autowired
	private InvEquipmentService invEquipmentService;
	@Autowired
	private InvBoardService invBoardService;
	@Autowired
	private InvBoardTypeService invBoardTypeService;
	@Autowired
	private IPDataService iPDataService;
	@Autowired
	private NepGeneralPreferencesService nepGeneralPreferencesService;
	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;
	
	private static int tsTrafficForE1 = 31;

	public final static String ID_DUMMY_SITE = "-1";
	
	@Transactional
	public void deleteTrLink(String trLinkId, boolean forceDelete, String versionId) throws UcmdbException {

		TransmissionLink trLink = findAnyMatching(QTransmissionLink.transmissionLink.id.eq(trLinkId))
		        .stream()
		        .findFirst()
		        .orElseThrow(() -> new UcmdbException(
		                UcmdbI18nManager.getTextParam("exception.object.does.not.exist", "TransmissionLink " + trLinkId)
		        ));

		if (trLink != null) {
			if (!forceDelete) {
				checkDeleteTrLink(trLink, versionId, null, null);
			} else {
				deleteTrLinkRelatedTraffic(trLink);
			}

			// Delete PathMw and associated BsMw/LegMw entries
			deletePathMwAndAssociatedBs(trLink);

			// Delete LevelXLink and TransmissionLinkVcCfgs
			deleteLevelXLinkAndVcCfgs(trLink, versionId);

			// Delete XpicLinkTraffic entries related to this trLink and version
			deleteXpicLinkTrafficsForVersion(trLink, versionId);

			// Update board captions for interfaces
			InvNodeInterface interface1 = findInvNodeInterfaceById(trLink.getNodeInterface1Id());
			InvNodeInterface interface2 = findInvNodeInterfaceById(trLink.getNodeInterface2Id());

			updateBoardCaptionIfNeeded(trLinkId,interface1, versionId);
			updateBoardCaptionIfNeeded(trLinkId,interface2, versionId);

			// Disconnect strands (FoStrand/CopperPair/CoaxPair)
			_disconnectTrlinkStrands(getStrandsMap(trLink.getLinkId()));

			// Delete Logical Circuits that use this trLink endpoints
			deleteLogicalCircuitsBetweenNodes(trLink);

			// Delete clock if assigned to this trLink
			deleteClockIfExists(trLink);

			// Delete LambdaRoutes related to this trLink
			deleteLambdaRoutesForTrLink(trLink, versionId);
			
			//delete additional info
			deleteElementAdditionalInfo(trLink,versionId);
			
			// Delete the transmission link entity
			delete(trLink);
		} else {
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
			throw e;
		}
	}
	
	public void deleteElementAdditionalInfo(TransmissionLink trLink, String versionId)
	{
		elementAdditionalInfoService.deleteElementAdditionalInfo(trLink, versionId);
	}
	
	public TransmissionLink getHopLink(String versionId, LambdaRouteHop hop) {
		if(hop.getIsHopLink() != null && hop.getIsHopLink())
		{
			InvNodeInterface interfaceBean = UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().findByNodeIdAndNodeIndex(hop.getNode1Id(), hop.getInterface1Key());
			InvNodeInterface interfaceBean2 = UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().findByNodeIdAndNodeIndex(hop.getNode2Id(), hop.getInterface2Key());
			
			if(interfaceBean != null && interfaceBean.hasConnection())
			{
				for (String trLinkId : interfaceBean.getTrlinkIds())
				{
					TransmissionLink link = getRepository().findById(trLinkId).orElse(null);
					if(link != null)
					{
						if((link.getNodeInterface1Id().equals(interfaceBean.getId()) && link.getNodeInterface2Id().equals(interfaceBean2.getId()))
						        || (link.getNodeInterface1Id().equals(interfaceBean2.getId()) && link.getNodeInterface2Id().equals(interfaceBean.getId())))
							return link;
					}
				}
			}
		}
		return null;
	}
	public List<Level1Link> getLevel1LinksByTrLinkId(String versionId, TransmissionLink link) {
		List<Level1Link> level1Links = new LinkedList<Level1Link>();
		
//		TransmissionLink link = getTrLink(versionId, trLinkId);
		
		for (TrafficUnit tu : getTrafficUnitTreeMap(link).values())
		{
			Set<String> sharedLevel1Links = tu.getNptView().getSharedL1LinkList();
			
			for (String level1LinkId : sharedLevel1Links)
			{
				Level1Link level1Link = UcmdbServiceProvider.getInstance().getLevel1LinkService().getRepository().findById(level1LinkId).orElse(null);
				if(level1Link != null)
					level1Links.add(level1Link);
			}
		}
		
		return level1Links;
	}

	private InvNodeInterface findInvNodeInterfaceById(String id) {
		if (id == null)
			return null;
		return invNodeInterfaceService.findAnyMatching(QInvNodeInterface.invNodeInterface.id.eq(id)).stream().findFirst().orElse(null);
	}

	private void deletePathMwAndAssociatedBs(TransmissionLink trLink) {
		PathMw pathMw = pathMwService.findAnyMatching(QPathMw.pathMw.pathidx.eq(trLink.getLinkId())).stream().findFirst().orElse(null);
		if (pathMw != null) {
			List<String> bsMwIds = legMwService.findAnyMatching(QLegMw.legMw.pathMw.eq(pathMw.getId()))
					.stream()
					.map(legMw -> legMw.getBsMwByNodeidx2())
					.collect(Collectors.toList());
			if (pathMw.getBsMwByNodeidx1() != null) {
				bsMwIds.add(pathMw.getBsMwByNodeidx1());
			}
			if (pathMw.getBsMwByNodeidx2() != null) {
				bsMwIds.add(pathMw.getBsMwByNodeidx2());
			}
			List<BsMw> bsMws = bsMwService.findAnyMatching(QBsMw.bsMw.cfgidx.in(bsMwIds));
			bsMws.forEach(bsMw -> {
				bsMwService.delete(bsMw);
			});
		}
	}

	private void deleteLevelXLinkAndVcCfgs(TransmissionLink trLink,String versionId) {
		   if (trLink == null || trLink.getLevelxlink() == null || versionId == null) {
	            return;
	        }

	        String levelxLinkId = trLink.getLevelxlink();

	        // count trlink references excluding the current trLink
	        BooleanExpression trPredicate = QTransmissionLink.transmissionLink.levelxlink.eq(levelxLinkId);

	        if (trLink.getLinkId() != null) {
	            trPredicate = trPredicate.and(QTransmissionLink.transmissionLink.id.ne(trLink.getLinkId()));
	        }

	        long referencingCount = findAnyMatching(trPredicate)
	            .stream()
	            .count();

	        if (referencingCount == 0) {
	            levelxLinkService.deleteById(levelxLinkId);
	        }
	    
		List<TransmissionLinkVcCfg> transmissionLinkVcCfgs = transmissionLinkVcCfgService
				.findAnyMatching(QTransmissionLinkVcCfg.transmissionLinkVcCfg.trLinkId.eq(trLink.getLinkId()));
		if (transmissionLinkVcCfgs != null) {
			transmissionLinkVcCfgs.forEach(trLinkVcCfg -> {
				transmissionLinkVcCfgService.delete(trLinkVcCfg);
			});
		}
	}

	private void deleteXpicLinkTrafficsForVersion(TransmissionLink trLink, String versionId) {
		List<XpicLinkTraffic> xpicLinkTraffics = xpicLinkTrafficService
				.findAnyMatching(QXpicLinkTraffic.xpicLinkTraffic.trLinkId.eq(trLink.getLinkId()).and
						(QXpicLinkTraffic.xpicLinkTraffic.versionId.eq(versionId)));
		if (xpicLinkTraffics != null) {
			xpicLinkTraffics.forEach(xpicLinkTraffic -> {
				xpicLinkTrafficService.delete(xpicLinkTraffic);
			});
		}
	}

	private void updateBoardCaptionIfNeeded(String trLink, InvNodeInterface invNodeInterface, String versionId) {
		if (invNodeInterface == null)
			return;
		
		InvNodeInterface refreshedInterface = invNodeInterfaceService.findAnyMatching(
		        QInvNodeInterface.invNodeInterface.id.eq(invNodeInterface.getId())
		        .and(QInvNodeInterface.invNodeInterface.versionId.eq(versionId))
		    ).stream()
		     .findFirst()
		     .orElse(null);

	    refreshedInterface.removeTrlink(trLink);
	    
		NodeBoard nodeBoard = null;
		if (invNodeInterface.getBoardId() != null)
			nodeBoard = nodeBoardService.loadById(invNodeInterface.getBoardId());
		if (nodeBoard != null) {
			updateOldBoardCaption(nodeBoard, versionId);
		}
	}

//	private void deleteLogicalCircuitsBetweenNodes(TransmissionLink trLink) {
//		List<LogicalCircuit> oCircuits = logicalCircuitService.findAnyMatching(
//				QLogicalCircuit.logicalCircuit.startNodeId.eq(trLink.getNode1Id()).and(QLogicalCircuit.logicalCircuit.endNodeId.eq(trLink.getNode2Id())).or(
//					QLogicalCircuit.logicalCircuit.startNodeId.eq(trLink.getNode2Id()).and(QLogicalCircuit.logicalCircuit.endNodeId.eq(trLink.getNode1Id()))
//				));
//
//		if (oCircuits != null) {
//			oCircuits.forEach(circuit -> {
//				logicalCircuitService.delete(circuit);
//			});
//		}
//	}
	
	public void deleteLogicalCircuitsBetweenNodes(TransmissionLink trLink) {
	    if (trLink == null) {
	        return;
	    }

	    String node1 = trLink.getNode1Id();
	    String node2 = trLink.getNode2Id();

	    QLogicalCircuit logicalCircuit = QLogicalCircuit.logicalCircuit;

	    BooleanExpression p1 = logicalCircuit.startNodeId.eq(node1).and(logicalCircuit.endNodeId.eq(node2));
	    BooleanExpression p2 = logicalCircuit.startNodeId.eq(node2).and(logicalCircuit.endNodeId.eq(node1));
	    BooleanExpression predicate = p1.or(p2);

	    List<LogicalCircuit> oCircuits = logicalCircuitService.findAnyMatching(predicate);

	    // can be added to handle null safley if needed
//	    if (oCircuits == null || oCircuits.isEmpty()) {
//	        return;
//	    }

	    oCircuits.forEach(circuit -> {
	        logicalCircuitService.delete(circuit);
	    });
	}

	private void deleteClockIfExists(TransmissionLink trLink) {
		Clock clock = clockService.findAnyMatching(QClock.clock.trLinkId.eq(trLink.getLinkId())).stream().findFirst().orElse(null);
		if (clock != null) {
			clockService.delete(clock);
		}
	}

	private void deleteLambdaRoutesForTrLink(TransmissionLink trLink, String versionId) {
		InvNodeInterface interface1 = findInvNodeInterfaceById(trLink.getNodeInterface1Id());
		InvNodeInterface interface2 = findInvNodeInterfaceById(trLink.getNodeInterface2Id());
		String interface1Key = null;
		String interface2Key = null;
		if (interface1 != null)
			interface1Key = interface1.getNodeIndex();
		if (interface2 != null)
			interface2Key = interface2.getNodeIndex();

		List<LambdaRouteHop> lambdaRouteHops = lambdaRouteHopService.findByInterface1KeyAndInterface2Key(interface1Key, interface2Key);
		if (lambdaRouteHops == null) {
			lambdaRouteHops = lambdaRouteHopService.findByInterface1KeyAndInterface2Key(interface2Key, interface1Key);
		}
		List<LambdaRoute> lambdaRoutes = new ArrayList<LambdaRoute>();
		if (lambdaRouteHops != null) {
			for (LambdaRouteHop lambdaHopRoute : lambdaRouteHops) {					
				List<LambdaRoute> lambdaRoutesToAdd = lambdaRouteService.findByStartNodeIdAndEndNodeIdAndVersionId(lambdaHopRoute.getNode1Id(), lambdaHopRoute.getNode2Id(), versionId);
				if (lambdaRoutesToAdd == null) {
					lambdaRoutesToAdd = lambdaRouteService.findByStartNodeIdAndEndNodeIdAndVersionId(lambdaHopRoute.getNode2Id(), lambdaHopRoute.getNode1Id(), versionId);
				}
				if (lambdaRoutesToAdd != null) {
					lambdaRoutes.addAll(lambdaRoutesToAdd);
				}
			}
		}
		if (lambdaRoutes != null) {
			for (LambdaRoute lambdaRoute : lambdaRoutes) {
				try {
					lambdaRouteService.deleteLambdaRoute(lambdaRoute, versionId, true);
				} catch (UcmdbException e) {
					e.printStackTrace();
				}
			}
		}
	}

	public void updateOldBoardCaption(NodeBoard nodeBoard, String versionId) {
		if(nodeBoard != null && nodeBoard.getCaption() != null && !nodeBoard.getCaption().isEmpty())
		{
			String board1Caption = nodeBoard.getCaption();

			Pattern pattern1 = Pattern.compile("(T:(.*),\\s)?H:(.*),\\sFS:(.*),\\s((FT:(.*)),\\s)?(S-){0,1}([0-9]*(\\+[0-9]*){0,1})(/([0-9]*)){0,1}");
			Matcher m = pattern1.matcher(board1Caption.trim());
			boolean isMatch = m.matches();
			if(isMatch)
			{
				nodeBoard.setCaption(null);
				nodeBoardService.save(nodeBoard);
			}
		}
	}


	private void _disconnectTrlinkStrands(Map<String, TubePair<?>> strandsMaps) {
		if( strandsMaps != null)
		{
			Collection<TubePair<?>> tubePairs = strandsMaps.values();
			if(tubePairs != null)
			{
				for (TubePair<?> tubePair : tubePairs)
				{

					tubePair.setTrLinkId(null);
					if(tubePair instanceof FoStrand)
						foStrandService.save((FoStrand)tubePair);
					else if(tubePair instanceof CopperPair)
						copperPairService.save((CopperPair)tubePair);
					else
						if(tubePair instanceof CoaxPair)
							coaxPairService.save((CoaxPair)tubePair);


				}
			}
		}
	}
	private boolean checkDeleteTrLink(TransmissionLink trLink, String versionId,StringBuffer message, Collection<DimNode> nodeUsingTrlink) throws UcmdbException {

		boolean canDeleteFromGui = true;
		if(nodeUsingTrlink == null)
			nodeUsingTrlink = trafficManager.getTrafficNodesPassByTransmissionLink(trLink.getLinkId(), versionId);

		if(message == null)
			message = new StringBuffer();

		Map<String, TubePair<?>> nodesusingTrlinks = getStrandsMap(trLink.getLinkId());
		if(nodesusingTrlinks.size() > 0)
		{
			message.append(UcmdbI18nManager.getText("ucmdb.view.trLink.physical.cable"));
		}
		if(nodeUsingTrlink.size() > 0)
		{
			message.append(UcmdbI18nManager.getTextParam("ucmdb.view.following.node.use", trLink.getNptName()));

			for (DimNode aNode : nodeUsingTrlink)
				message.append(aNode.getName() + "\n");
		}
		Map<String, String> lambdaRoutes =  getLambdaRoutes(trLink);
		if(lambdaRoutes.size() > 0)
		{
			canDeleteFromGui = false;
			message.append(UcmdbI18nManager.getTextParam("ucmdb.view.following.lambda.use", trLink.getNptName()));
		}

		for (String entry : lambdaRoutes.values())
		{
			message.append(entry + "\n");
		}

		if(clockService.findAnyMatching(QClock
				.clock.trLinkId.eq(trLink.getLinkId())).stream().findFirst().orElse(null)!=null)
			message.append(UcmdbI18nManager.getText("ucmdb.view.clock.assigned"));

		if(message.length() > 0)
			throw new UcmdbException(message.toString());
		return canDeleteFromGui;
	}

	private Map<String, String> getLambdaRoutes(TransmissionLink trLink) {
		// TODO Auto-generated method stub
		return null;
	}

	private Map<String, TubePair<?>> getStrandsMap(String trLinkId) {
		List<FoStrand> foStrands = foStrandService.findByTrLinkId(trLinkId);

		if (!foStrands.isEmpty()) {
			return Stream.concat(
					foStrands.stream(),
					Stream.concat(
							coaxPairService.findByTrLinkId(trLinkId).stream(),
							copperPairService.findByTrLinkId(trLinkId).stream()
							)
					).collect(Collectors.toMap(TubePair::getId, pair -> pair));
		}

		return Collections.emptyMap();
	}

	@ToBeImplemented(by = "Nouha",comment = " RB related part, to be done once we work on RB ")
	public void deleteTrLink(TransmissionLink transmissionLinkBean, String versionId) throws UcmdbException
	{
		if(true)
			return;
		Map<TransmissionLink,Collection<DimNode>> linkForReRouting = findLinkForReRouting(transmissionLinkBean, false, versionId);

		if(linkForReRouting != null)
		{
			TransmissionLink protectionLink = linkForReRouting.keySet().iterator().next();

			applyReRouting(protectionLink, linkForReRouting.get(protectionLink), versionId);
		}
	}
	@ToBeImplemented(by = "Nouha",comment = " RB related part, to be done once we work on RB ")
	private void applyReRouting(TransmissionLink linkForRouting, Collection<DimNode> nodes, String versionId) throws UcmdbException
	{


	}
	@ToBeImplemented(by = "Nouha",comment = " RB related part, to be done once we work on RB ")
	public Map<TransmissionLink,Collection<DimNode>> findLinkForReRouting(TransmissionLink linkPortForAction, boolean isRoutingOnMainPort, String versionId) throws UcmdbException
	{
		/*InvNetworkElement node1 = invNetworkElementService.loadById(linkPortForAction.getNode1Id());
		InvNetworkElement node2 = invNetworkElementService.loadById(linkPortForAction.getNode2Id());
		InvNodeInterface interface1=invNodeInterfaceService.loadById(linkPortForAction.getNodeInterface1Id());
		InvNodeInterface interface2=invNodeInterfaceService.loadById(linkPortForAction.getNodeInterface1Id());
		NodeInterfaceProtectionResult node1Result = null;
		if(interface1 != null)
			node1Result=versionService.buildNodeInterfaceProtectionResult(node1, interface1);
		NodeInterfaceProtectionResult node2Result = null;
		if(interface2 != null)
			node2Result=versionService.buildNodeInterfaceProtectionResult(node2, interface2);
		Map<String, List<LambdaService>> servicesMap = null;
		if(node1Result != null && node1Result.getPortStatus() == PortStatus.MAIN)
		{
			NodeInterfaceBean protectionInterface = getPhyInfoService().getNodeInterfaceByKey(node1, node1Result.getPortResultKey());// (3)
			if(protectionInterface != null)
			{
				if(protectionInterface.hasConnection())
				{
					TransmissionLink protectionLink = versionService.getTrLink(versionId,protectionInterface.getFirstLinkId());
					if(protectionLink != null)
					{
						return findLinkForReRouting(linkPortForAction, protectionLink, versionId, servicesMap, isRoutingOnMainPort);
					}
				}
			}
		}*/
		return null;
	}
	@ToBeImplemented(by = "Nouha",comment = " RB related part, to be done once we work on RB ")
	private Map<TransmissionLink,Collection<DimNode>> findLinkForReRouting(TransmissionLink mainTrLink, TransmissionLink protectionTrLink, String versionId,  Map<String, List<LambdaService>> servicesMap, boolean isRoutingOnMainLink)
	{


		TransmissionLink linkToFindNodes = mainTrLink;
		if(isRoutingOnMainLink)//to find the nodes passing through the right link
		{
			linkToFindNodes = protectionTrLink;
		}

		Collection<DimNode> nodes = trafficManager.getTrafficNodesPassByTransmissionLink(linkToFindNodes.getID_NPT(), versionId);

		Map<TransmissionLink, Collection<DimNode>> linkWithNodes = null;

		if(nodes.size() > 0)
		{
			Map<TransmissionLink, TransmissionLink> resultMap = getMainAndProtectionAsTwoLinkIncludingService(mainTrLink, protectionTrLink, servicesMap, versionId, versionService);
			if(resultMap != null)
			{
				TransmissionLink linkForRouting = resultMap.keySet().iterator().next();//The main link
				if(!isRoutingOnMainLink)
				{
					linkForRouting = resultMap.values().iterator().next();//Protection link
				}
				linkWithNodes = new HashMap<TransmissionLink, Collection<DimNode>>();
				linkWithNodes.put(linkForRouting, nodes);
				return linkWithNodes;
			}
		}

		return null;
	}
	/**
	 * result is a map that key is the main link and value is the protection link including the WDM service
	 * @param mainTrLink
	 * @param protectionTrLink
	 * @param servicesMap
	 * @param versionService
	 * @return
	 */
	public Map<TransmissionLink, TransmissionLink> getMainAndProtectionAsTwoLinkIncludingService(TransmissionLink mainTrLink, TransmissionLink protectionTrLink, Map<String, List<LambdaService>> servicesMap, String versionId, VersionService versionService)
	{
		TransmissionLink mainLink = mainTrLink.getNptView();
		TransmissionLink protectLink = protectionTrLink.getNptView();

		TransmissionLink olink = findServiceAsLink(protectionTrLink, servicesMap, versionId);
		if(olink != null)
			protectLink = olink;

		olink = findServiceAsLink(mainTrLink, servicesMap, versionId);
		if(olink != null)
			mainLink = olink;

		if(mainLink != null && protectLink != null)
		{
			if(mainLink.getNode1Id().equals(protectLink.getNode1Id()) && mainLink.getNode2Id().equals(protectLink.getNode2Id())
					|| mainLink.getNode1Id().equals(protectLink.getNode2Id()) && mainLink.getNode2Id().equals(protectLink.getNode1Id()))
			{
				HashMap<TransmissionLink, TransmissionLink> resultMap = new HashMap<TransmissionLink, TransmissionLink>();
				resultMap.put(mainLink, protectLink);
				return resultMap;
			}
		}
		return null;
	}
	private TransmissionLink findServiceAsLink(TransmissionLink trLink, Map<String, List<LambdaService>> servicesMap, String versionId )
	{
		if(trLink != null)
		{
			InvWdm invWdm1 = invWdmService.loadById(trLink.getNode1Id());
			InvWdm invWdm2 = invWdmService.loadById(trLink.getNode2Id());
			if(invWdm1!=null || invWdm2!=null)
			{
				//Find service
				if(servicesMap == null)
					servicesMap = fillServicesMap(versionId);
				InvWdm oWdmBean = invWdm1!=null ? invWdm1 : invWdm2;
				TransmissionLink olink = findServiceAsLink(oWdmBean, trLink, versionId, servicesMap);
				if(olink != null)
					return olink;
			}
		}
		return null;
	}

	private TransmissionLink findServiceAsLink(InvWdm oWdmBean, TransmissionLink linkToCheck , String versionId, Map<String, List<LambdaService>> servicesMap)
	{
		List<LambdaService> services = servicesMap.get(oWdmBean.getId());
		if(services != null)
		{
			LambdaService oLambdaService = null;
			for (LambdaService lambdaService : services)
			{
				if(!versionService.checkIfServiceIsODUkMain(lambdaService, versionId))
					continue;
				if(lambdaService.getStartNodeId().equals(oWdmBean.getId()))
				{
					TransmissionLink serviceLink = versionService.getServiceLink(versionId,lambdaService.getStartInterface(), oWdmBean);
					if(serviceLink != null)
					{
						if(serviceLink.getID_NPT().equals(linkToCheck.getID_NPT()))
						{
							oLambdaService = lambdaService;
							break;
						}
					}
				}
				if(lambdaService.getEndNodeId().equals(oWdmBean.getId()))
				{
					TransmissionLink serviceLink = versionService.getServiceLink(versionId,lambdaService.getEndInterface(), oWdmBean);
					if(serviceLink != null)
					{
						if(serviceLink.getID_NPT().equals(linkToCheck.getID_NPT()))
						{
							oLambdaService = lambdaService;
							break;
						}
					}
				}
			}

			if(oLambdaService != null)
			{
				return convertServiceToTrlink(oLambdaService, null, true, false, true, false, versionId);
			}
		}
		return null;
	}
	@ToBeImplemented(by = "Nouha",comment = " RB related part, to be done once we work on RB ")
	public TransmissionLink convertServiceToTrlink(LambdaService lambdaService, String cutLink, boolean removeEmptyHop, boolean withoutProtectionPort,
			boolean useInterfaceKey, boolean filterConnectedServices, String versionId) {
		/*RouteBean routeBean = routingManager.getRouteForLambdaService(lambdaService, true, false, true, versionService.getVersion(versionId).getID_NPT());
		if(routeBean.getRouteHops().size() > 0)
		{
			if(routeBean.getRouteHops().getFirst().getHopLinks().size() == 0 || routeBean.getRouteHops().getLast().getHopLinks().size() == 0)
			{
				if(!removeEmptyHop)
					return null;
				else
				{
					if(routeBean.getRouteHops().getFirst().getHopLinks().size() == 0)
						routeBean.getRouteHops().removeFirst();
					if(routeBean.getRouteHops().getLast().getHopLinks().size() == 0)
						routeBean.getRouteHops().removeLast();
				}
			}
			if(!removeEmptyHop && (routeBean.getRouteHops().getFirst().getHopLinks().get(0).isDWDM() || routeBean.getRouteHops().getLast().getHopLinks().get(0).isDWDM()))
			{
				return null;
			}

			if(filterConnectedServices && ((routeBean.getRouteHops().getFirst().getHopLinks().size() != 0 && !routeBean.getRouteHops().getFirst().getHopLinks().get(0).isDWDM())
					|| (routeBean.getRouteHops().getLast().getHopLinks().size() != 0 && !routeBean.getRouteHops().getLast().getHopLinks().get(0).isDWDM())))
				return null;

			NodeInterfaceType serviceType = versionService.getServiceType(versionId,lambdaService);
			if(serviceType == null || serviceType.getCapacity() == null)
				return null;

			NodeInterfaceBean interface1 = null;
			NodeInterfaceBean interface2 = null;

			HopBean hop1 = routeBean.getRouteHops().getFirst();
			HopBean hop2 = routeBean.getRouteHops().getLast();

			TransmissionLink trlink1 = routeBean.getRouteHops().getFirst().getHopLinks().get(0);
			TransmissionLink trlink2 = routeBean.getRouteHops().getLast().getHopLinks().get(0);

			if(!withoutProtectionPort)
			{
				if(ProtectionPortUtils.isProtectionPort(trlink1.getNodeInterface1()))
					return null;
				if(ProtectionPortUtils.isProtectionPort(trlink1.getNodeInterface2()))
					return null;
			}

			if(cutLink != null && !cutLink.isEmpty())
			{
				for(TransmissionLink transmissionLinkBean : routeBean.getRouteLinks())
				{
					if(cutLink.equals(transmissionLinkBean.getID_NPT()))
						return null;
				}
			}
			if(trlink1.getNode1().getID_NPT().equals(hop1.getFromNode().getID_NPT()))
			{
				interface1 = trlink1.getNodeInterface1();
			}
			else
			{
				interface1 = trlink1.getNodeInterface2();
			}

			if(trlink2.getNode1().getID_NPT().equals(hop2.getToNode().getID_NPT()))
			{
				interface2 = trlink2.getNodeInterface1();
			}
			else
			{
				interface2 = trlink2.getNodeInterface2();
			}

			TransmissionLink newTrLink = new TransmissionLink(lambdaService.getId());
			newTrLink.setType(trlink1.getType());
			newTrLink.setSite1Id(interface1.getNode().getSite().getID_NPT());
			newTrLink.setSite2Id(interface2.getNode().getSite().getID_NPT());
			newTrLink.setCapacity(Float.parseFloat(serviceType.getCapacity().toString()));

			int nb = serviceType.getStm1Capacity();// if STM so we have capacity = STM index and e1 capacity = STM index * 63
			if(nb > 0)
			{
				newTrLink.setCapacity((float) nb);
				newTrLink.setE1Capacity((long) (nb * 63));
			}
			String trName = "Lambda Service : " + lambdaService.getName() + " " + serviceType.toString();

			newTrLink.setName(trName);
			newTrLink.setObjectId(trName);

			newTrLink.setNode1Id(interface1.getNode().getId());
			newTrLink.setNode2Id(interface2.getNode().getId());
			if(interface1 != null)
			{
				if(interface1.getId() != null)
					newTrLink.setNodeInterface1Id(interface1.getId());
				if(useInterfaceKey)
					newTrLink.setNodeInterface1Id(interface1.getKey());
			}
			if(interface2 != null)
			{
				if(interface2.getId() != null)
					newTrLink.setNodeInterface2Id(interface2.getId());
				if(useInterfaceKey)
					newTrLink.setNodeInterface2Id(interface2.getKey());
			}

			LevelXLink levelxlink = new LevelXLink();
			levelxlink.setSite1id(interface1.getNode().getSite().getID_NPT());
			levelxlink.setSite2id(interface2.getNode().getSite().getID_NPT());

			newTrLink.setLevelxlink(levelxlink);

			return newTrLink;

		}*/
		return null;
	}

	private Map<String, List<LambdaService>> fillServicesMap(String versionId)
	{
		Map<String, List<LambdaService>> servicesMap = new HashMap<String, List<LambdaService>>();
		List<LambdaService> lambdaServices = lamdaServiceService.findByVersionId(versionId);
		for(LambdaService lambdaService : lambdaServices)
		{
			List<LambdaService> nodeServices = servicesMap.get(lambdaService.getStartNodeId());
			if(nodeServices == null)
			{
				nodeServices = new ArrayList<LambdaService>();
				servicesMap.put(lambdaService.getStartNodeId(), nodeServices);
			}
			nodeServices.add(lambdaService);

			nodeServices = servicesMap.get(lambdaService.getEndNodeId());
			if(nodeServices == null)
			{
				nodeServices = new ArrayList<LambdaService>();
				servicesMap.put(lambdaService.getEndNodeId(), nodeServices);
			}
			nodeServices.add(lambdaService);
		}
		return servicesMap;
	}
	@Transactional
	public void transmissionLinkSave(InvTransmissionLink invTransmissionLink, String versionId) throws UcmdbException {
		if(invTransmissionLink == null)
			throw new RuntimeException(UcmdbI18nManager.getTextParam("exception.mandatory.field.is.missing", "TransmissionLink"));
		TransmissionLink transmissionLink = null;
		if(invTransmissionLink.getId() != null)
		{
			transmissionLink = loadById(invTransmissionLink.getId());
			if(transmissionLink == null)
			{
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "TransmissionLink"));
			}
		}
		else
		{
			transmissionLink = new TransmissionLink(getIdStatic());
		}
	}
	public void updateStrandsOnTrLinkDeletion(Collection<String> trLinkIds, String versionId) throws UcmdbException {

 
		for (String id : trLinkIds)
		{
			TransmissionLink link = versionService.getTrLink(versionId,id);

			if(link == null)
				throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.existing.node.not.found", "TransmissionLink"));

			for (TubePair<?> strand : getStrandsMap(link.getId()).values())
			{
				strand.setTrLinkId(null);
				if(strand instanceof FoStrand)
				{
				 UcmdbServiceProvider.getInstance().getFoStrandService().save((FoStrand) strand);
				}
				else if(strand instanceof CopperPair)
				{
					UcmdbServiceProvider.getInstance().getCopperPairService().save((CopperPair)strand);
				}
				else if(strand instanceof CoaxPair)
				{
					UcmdbServiceProvider.getInstance().getCoaxPairService().save((CoaxPair)strand);
				}
			}


			save(link);
			 
		}
	}

	public void saveLinkInMaintenanceMode(String linkId, String versionId) throws UcmdbException {
		TransmissionLink trLink = null;
		if(linkId != null) {
			trLink = loadById(linkId);
		}
	
		if(trLink == null)
		{
			getLogger().error("Transmission Link With Id : " + linkId + "Not Found");
			throw new UcmdbException("Transmission Link Not Found");
		}
		trLink.setIsMaintenanceMode(true);
		
		save(trLink);
		
		//setLambdasInMaintenanceMode(trLink, versionId);
		
		}
	
	/*private void setLambdasInMaintenanceMode(TransmissionLink trLink, String versionId) throws UcmdbException {
		Set<String> provIds = new HashSet<String>();
		provIds.addAll(trLink.getLambdaRoutes().keySet());
		
		for (String provId : provIds)
		{
			LambdaRoute lambdaRoute = versionService.getLambdaRoute(versionId,provId);
			if(UcmdbServiceProvider.getInstance().getLambdaRouteService().updateLambdaRouteHop(lambdaRoute, versionId, trLink))
				UcmdbServiceProvider.getInstance().getLambdaRouteService().updateLambdaRouteMode(lambdaRoute, versionId);
		}
	}*/
	public void deleteTrLink(InvTransmissionLink node,String versionId) throws UcmdbException {
		deleteTrLink(node.getId(),true,versionId);

	}
	private void deleteTrLinkRelatedTraffic(TransmissionLink trlink) throws UcmdbException{

		if(trlink != null)
		{
			Map<String, TelecomNodeBean<?>> nodesToDeleteRoutes = new HashMap<String, TelecomNodeBean<?>>();

			for (TelecomNodeBean<?> node : trafficManager.getNodesPassingByTrLink(trlink))
				nodesToDeleteRoutes.put(node.getID_NPT(), node);

			StringBuffer errorMessage = new StringBuffer();

			trafficManager.deleteTrafficForNodes(new ArrayList<>(nodesToDeleteRoutes.values()), trlink.getVersion());

			// delete circuit traffic with route deleted
			for (TelecomNodeBean<?> node : nodesToDeleteRoutes.values())
			{
				CircuitTraffic circuitTraffic = circuitTrafficService.loadById(node.getID_NPT());
				if(circuitTraffic!=null)
				{
					try
					{
						circuitTrafficService.deleteCircuitTraffic(node.getID_NPT(), false, trlink.getVersion());
					}
					catch(UcmdbException e)
					{
						errorMessage.append(e.getMessage());
						errorMessage.append("\n");
					}
				}
			}
			if(errorMessage.length() > 0)
				throw new UcmdbException(errorMessage.toString());
		}

	}
	
	private TransmissionLink loadOrCreateTransmissionLink(InvTransmissionLink invTrLink) throws UcmdbException {
	    if (invTrLink.getId() != null) {
	        TransmissionLink trLink = loadById(invTrLink.getId());
	        if (trLink == null) {
	            throw new NoElementFoundException(UcmdbI18nManager.getTextParam(
	                    "exception.existing.node.not.found", "TransmissionLink"));
	        }
	        return trLink;
	    }
	    return new TransmissionLink(getIdStatic());
	}
	
	private InvTransmissionLinkType resolveLinkType(InvTransmissionLink invTrLink) throws UcmdbException {
	    InvTransmissionLinkType newLinkType = null;
	    if (invTrLink.getType() != null) {
	        newLinkType = invTransmissionLinkTypeService.loadById(invTrLink.getType());
	    }
		if(newLinkType == null)
		{
			throw new UcmdbException(UcmdbI18nManager.getTextParam("Link '" + invTrLink.getObjectId() + "': Link type not found: '" + invTrLink.getTypeName() + "'"));
		}
	    return newLinkType;
	}
	
	private InvNetworkElement loadNode(String nodeId, String label) throws UcmdbException {
	    if (nodeId == null) return null;
	    InvNetworkElement node = invNetworkElementService.loadById(nodeId);
	    if (node == null) {
	        throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.transmissionLink." + label + ".empty"));
	    }
	    return node;
	}

	private InvNodeInterface loadInterface(String interfaceId) {
	    return interfaceId == null ? null : invNodeInterfaceService.loadById(interfaceId);
	}
	
	private void populateTransmissionLinkFields(InvTransmissionLink invTrLink, TransmissionLink trLink,
			String trLinkName, String linkName, String versionId) {

		trLink.setObjectId(invTrLink.getObjectId());
		trLink.setName(trLinkName);
		trLink.setExternalCode(invTrLink.getExternalCode());
		trLink.setNetStatus(invTrLink.getNetStatus());
		trLink.setRequester(invTrLink.getRequester());
		trLink.setLinkName(linkName);
		trLink.setCongestionThreshold(invTrLink.getCongestionThreshold());
		trLink.setVersion(versionId);
		trLink.setType(invTrLink.getType());
		trLink.setSite1Id(invTrLink.getFromSiteId());
		trLink.setSite2Id(invTrLink.getToSiteId());

		if (invTrLink.getLinkDate() != null) {
			trLink.setLinkDate(invTrLink.getLinkDate());
		}
	}

	@Transactional
	public TransmissionLink saveTrLink(InvTransmissionLink invTrLink, String versionId,boolean csvImport, boolean forceDelete, boolean isMwUpdate, PathMw pathMw,Map<String, ?> nodesAddresses,ParentProcess parentProcess) throws UcmdbException {
		if (invTrLink == null)
			throw new RuntimeException(UcmdbI18nManager.getTextParam("exception.mandatory.field.is.missing", "TransmissionLink"));

		//common edit create
		TransmissionLink trLink =null;
		boolean capacityModified = false;
		boolean e1CapacityModified = false;
		boolean enabledRlagModified = false;
		boolean nodesModified = false;

		if (invTrLink.getId() != null) {
			trLink = loadById(invTrLink.getId());
			if (trLink == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "TransmissionLink"));
			}
		} else {
			trLink = new TransmissionLink(getIdStatic());
		}
		    
		InvTransmissionLinkType newLinkType = resolveLinkType(invTrLink);
		
		// get new node1
		InvNetworkElement newNode1 = loadNode(invTrLink.getNode1Id(), "node1");
		InvNetworkElement newNode2 = loadNode(invTrLink.getNode2Id(), "node2");

	    InvNodeInterface newInterface1 = loadInterface(invTrLink.getNodeInterface1Id());
	    InvNodeInterface newInterface2 = loadInterface(invTrLink.getNodeInterface2Id());
	    InvNodeInterface oldInterface1 = loadInterface(trLink.getNodeInterface2Id());
	    InvNodeInterface oldInterface2 = loadInterface(trLink.getNodeInterface2Id());
	    
	    boolean interfacesModified = false;
	    boolean typeModified = false;
	    boolean wasNotConfigured = oldInterface1 == null || oldInterface2 == null;
	    
	    boolean isNotConfigured = 
	            newNode1 == null || 
	            newNode2 == null || 
	            newInterface1 == null || 
	            newInterface2 == null;
	    
	    InvTransmissionLinkType oldLinkType=trLink.getType() == null ? null : invTransmissionLinkTypeService.loadById(trLink.getType());
		
	    
		if(!csvImport)
			if(!invTrLink.getObjectId().equals(trLink.getObjectId()))
				testLink(invTrLink.getObjectId(),invTrLink.getFromSiteId(), invTrLink.getToSiteId(), versionId, !csvImport);
	    
		if(trLink.isE1Cable() &&oldLinkType!=null&& !newLinkType.getId().equals(oldLinkType.getId()))
		{
			throw new UcmdbException(UcmdbI18nManager.getText("It's not allowed to change the type of E1 cable."));
		}
		
	    // check if ports are compatible
		if(!isNotConfigured && (newInterface1 == null || newInterface2 == null))
		{
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.transmissionLink.interfaces.notspecified"));
		}
		//error
		if(!isNotConfigured && !newLinkType.isDWDMLink() && !checkPorts(newInterface1, newInterface2))
		{

			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.transmissionLink.interfaces.notcompatible", trLink.getObjectId()
					, newNode1.getObjectId() + ": "
							+ newInterface1.toString(), newNode2.getObjectId() + ": " + newInterface2.toString()));
		}
		
		
		Boolean isInternal = false;
//		 isInternal = (trLink.getSite1Id().equals(trLink.getSite2Id()));

		if(isInternal && !newLinkType.isInternalLink())
		{

			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.transmissionLink.interfaces.noneInternalLinkType", newLinkType.getName(), newNode1.getObjectId(),
					newInterface1.toString(), newNode2.getObjectId(), newInterface2.toString()));
		}
		
		if(oldLinkType!=null && !newLinkType.getId().equals(oldLinkType.getId()))
			typeModified = true;
		
		boolean interface1IsModified = false, interface2IsModified = false;
		
		if(!isNotConfigured && !wasNotConfigured)
		{
			interface1IsModified = !(oldInterface1.getKey().equals(newInterface1.getKey()));
			interface2IsModified = !(oldInterface2.getKey().equals(newInterface2.getKey()));
		}
		
		if((!isNotConfigured && !wasNotConfigured)
		        && !((oldInterface1.getKey().equals(newInterface1.getKey()) && oldInterface2.getKey().equals(newInterface2.getKey())) || ((oldInterface1.getKey().equals(newInterface2.getKey()) && oldInterface2
		                .getKey().equals(newInterface1.getKey())))))
		{
			interfacesModified = true;
		}
		
		if(!isMwUpdate && !trLink.isE1Cable() && newLinkType.getMediumType() == UserTypes.LinkType.Electrical && newLinkType.getTransmissionMode() == TransmissionMode.E1)
		{
			throw new UcmdbException(UcmdbI18nManager.getText("It's not allowed to change the type of Transmission Link."));
		}
		
		InvNetworkElement oldNode1 = null, oldNode2 = null;
		oldNode1 =trLink.getNode1Id()==null?null: invNetworkElementService.loadById(trLink.getNode1Id());
		oldNode2 = trLink.getNode2Id()==null?null:invNetworkElementService.loadById(trLink.getNode2Id());
		
		InvSite existingSite1 = oldNode1==null?null:UcmdbServiceProvider.getInstance().getInvSiteService().loadById(oldNode1.getSiteId());
		String existingSite1ObjectId = "";
		if(existingSite1!= null && existingSite1.getObjectId()!= null)
			existingSite1ObjectId = existingSite1.getObjectId();

		InvSite existingSite2 =oldNode2==null?null: UcmdbServiceProvider.getInstance().getInvSiteService().loadById(oldNode2.getSiteId());
		String existingSite2ObjectId = "";
		if(existingSite2!= null && existingSite2.getObjectId()!= null)
			existingSite2ObjectId = existingSite2.getObjectId();

		InvSite newSite1 = UcmdbServiceProvider.getInstance().getInvSiteService().loadById(newNode1.getSiteId());
		String newSite1ObjectID = "";
		if(newSite1!= null && newSite1.getObjectId()!= null)
			newSite1ObjectID = newSite1.getObjectId();

		InvSite newSite2 = UcmdbServiceProvider.getInstance().getInvSiteService().loadById(newNode2.getSiteId());
		String newSite2ObjectID = "";
		if(newSite2!= null && newSite2.getObjectId()!= null)
			newSite1ObjectID = newSite2.getObjectId();

		if (!existingSite1ObjectId.equals(newSite1ObjectID) || existingSite2ObjectId.equals(newSite2ObjectID)){
			LevelXLink newLevelX = createOrGetTransmissionLinkLevelX(versionId,newSite1, newSite2);
			if(newLevelX!= null){
				trLink.setLevelxlink(newLevelX.getId());
				trLink.setSite1Id(newSite1.getId());
				trLink.setSite2Id(newSite2.getId());
			}
		}
		// get old nodes
		
		if((!isNotConfigured && !wasNotConfigured)
		        && !((oldNode1.getId().equals(newNode1.getId()) && oldNode2.getId().equals(newNode2.getId())) || ((oldNode1.getId().equals(newNode2.getId()) && oldNode2
		                .getId().equals(newNode1.getId())))))
		{
			nodesModified = true;
		}
		
		// Validate if the nodes boards and interfaces are valid
		if (!isNotConfigured && newNode1.equals(newNode2)) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.transmissionLink.interfaces.samenode",
					trLink.getId(), newNode1.getObjectId() + ": " + newInterface1.toString(),
					newNode2.getObjectId() + ": " + newInterface2.toString()));

		}

		if (isInternal && !newLinkType.isInternalLink()) {

			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("ucmdb.transmissionLink.interfaces.noneInternalLinkType",
							newLinkType.getName(), newNode1.getObjectId(), newInterface1.toString(),
							newNode2.getObjectId(), newInterface2.toString()));
		}
		
		
		//common
		if (!isNotConfigured) {
			try {
				validatePortHomogeneity(newInterface1, newInterface2, invTrLink, null, versionId);
			} catch (UcmdbException e) {
				// if npt warning so the save will complete normaly
			}
			validateMainAndProtectionPorts(newNode1, newInterface1, newNode2, newInterface2, newLinkType, invTrLink, versionId);  //to be reviewed
			validateNodeBoardsAndInterfacesWithTrLinkType(invTrLink.getObjectId(), newNode1, newInterface1, newLinkType, versionId, isInternal, newNode2, newInterface2);
			validateNodeBoardsAndInterfacesWithTrLinkType(invTrLink.getObjectId(), newNode2, newInterface2, newLinkType, versionId, isInternal, newNode1, newInterface1);
			validateLinkConfigurationWithBoard(newInterface1, newLinkType, versionId);
			validateLinkConfigurationWithBoard(newInterface2, newLinkType, versionId);
			validateInterfaceConnectionAbility(invTrLink.getObjectId(), newInterface1, newInterface2);
			validateXpicLinkConfiguration(invTrLink.getObjectId(), newNode1, newNode2, newInterface1, newInterface2, newLinkType, versionId);
			
		}
		
		// metric
		float metric = 0f;
		
		if(invTrLink.getRoutingMetric()!= null)
		{
			try
			{
				metric = Float.valueOf(invTrLink.getRoutingMetric().toString());

				if(trLink.getRoutingMetric() != metric)
				{
					trLink.setRoutingMetric(metric);
				}
			}
			catch(NumberFormatException ne)
			{
				throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.transmissionLink.metric.number"));
			}
		}
		
		List<TelecomNodeBean<?>> affectedNodes = new ArrayList<TelecomNodeBean<?>>();
		if(nodesModified)
		{
			affectedNodes = getNodesPassingByTrLink(trLink);  //tbi

			if(!forceDelete && affectedNodes.size() > 0)
			{
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.transmissionLink.routes.will.be.deleted"));
			}

		}
		LocalDateTime linkDate = null;
		if(invTrLink.getLinkDate() != null)
		{

			linkDate = invTrLink.getLinkDate();
			trLink.setLinkDate(linkDate);

		}
		String linkRequester = null;
		if(invTrLink.getRequester() != null)
		{
			linkRequester = invTrLink.getRequester();
			if(linkRequester.length() > 0)
				trLink.setRequester(linkRequester);
		}
		
		
		PortFlowDirection direction=null;
		List<InvNodeInterface> interfaces=new ArrayList<InvNodeInterface>();
		if(!isNotConfigured)
		{
			interfaces = saveInterfaceConnection(trLink.getId(), newInterface1, newInterface2, versionId);
			direction = checkInterfacesDirection(newInterface1, newInterface2, newLinkType, trLink.getID_NPT(), direction, versionId);

			if(affectedNodes.size() > 0)
				trafficManager.deleteTrafficForNodes(affectedNodes, versionId);
			
			newInterface1 = interfaces.get(0);
			newInterface2 = interfaces.get(1);
			
			trLink.setNodeInterface1Id(newInterface1.getId());
			trLink.setNodeInterface2Id(newInterface2.getId());
			
			trLink.setNode1Id(newInterface1.getNodeId());
			trLink.setNode2Id(newInterface2.getNodeId());
			
			newInterface1.setTrLinkId(trLink.getID_NPT());
			if(newInterface1.isDown())
				newInterface1.setNodeState(InterfaceState.UP);
			newInterface2.setTrLinkId(trLink.getID_NPT());
			if(newInterface2.isDown())
				newInterface2.setNodeState(InterfaceState.UP);

			NodeInterface nodeInterface1 = nodeInterfaceService.saveForTrLink(newInterface1);
			NodeInterface nodeInterface2 = nodeInterfaceService.saveForTrLink(newInterface2);
			trLink.setNodeInterface1Id(nodeInterface1.getId());
			trLink.setNodeInterface2Id(nodeInterface2.getId());
		trLink.setDirection(direction);
		}

		
		String externalCode = "";

		if(invTrLink.getExternalCode() != null && !invTrLink.getExternalCode().toString().isEmpty())
			externalCode = invTrLink.getExternalCode().toString();

		if((externalCode == null || externalCode.isEmpty()) && trLink.getNodeInterface1Id() != null && trLink.getNodeInterface2Id() != null)
		{
			externalCode = generateExternalCode(trLink);
		}
		trLink.setExternalCode(externalCode);

		
		if(typeModified)
		{
			trLink.setEthToMlppp(newLinkType.hasEthToMlppp());

			// delete traffic units that are not operational and
			// remove them
			// from transmission links and l1links
			List<TrafficUnit> trafficToDelete = new ArrayList<TrafficUnit>();
			for (TrafficUnit trafficUnitBean : getTrafficUnitTreeMap(trLink).values())
			{
				TrafficUnit trafficUnit = trafficUnitBean.getNptView();

				if(trafficUnit.getOperationalStatus() != TrafficUnit.OPERATIONAL)
					trafficToDelete.add(trafficUnit);
			}
			for (TrafficUnit unit : trafficToDelete)
			{
				trafficUnitService.delete(unit);
				getTrafficUnitTreeMap(trLink).remove(String.valueOf(unit.getId()));
			}

			// UPDATE NETWORK GRAPH
			trafficManager.removeTrafficUnits(versionId, trafficToDelete);
			/*
				for (TrafficUnit traffic : trafficToDelete)
				{
					getAddPersister().removeTrafficUnit(String.valueOf(traffic.getId()));
					getDeletePersister().addTrafficUnit(traffic);
				}*/
			transmissionLinkVcCfgService.clearVcNodeForTrLink(trLink);
		}
		if(typeModified && newLinkType.getLinkType().equals(LinkType.MW) && invEquipmentService.loadById(newLinkType.getId()) == null)
		{
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.transmissionLink.equipment", newLinkType.getName()));
		}
		trLink.setLastModifiedIn(LastModifiedModule.Capacity);
		if(typeModified && newLinkType.getLinkType().equals(LinkType.MW))
		{
			if(pathMwService.loadById(trLink.getLinkId())!= null && !isMwUpdate)
			{
				pathMwService.save(updateEquipmentForPath(trLink, pathMwService.loadById(trLink.getLinkId()), invEquipmentService.loadById(newLinkType.getId()),versionId));
			}
		}
		if(isMwUpdate)
			trLink.setLastModifiedIn(LastModifiedModule.MW);
		else
			trLink.setLastModifiedIn(LastModifiedModule.Capacity);
		
		trLink.setType(newLinkType.getId());
		
		String linkName = invTrLink.getLinkName();
		String trLinkName = linkName;
		
		if(trLinkName != null && trLinkName.length() > 200)
			trLinkName.substring(0, 200);
		
		trLink.setName(trLinkName);
		
		trLink.setLinkName(linkName);
		
		Float capacity = trLink.getCapacity();
		if(invTrLink.getCapacity() != null && invTrLink.getCapacity() instanceof Float)
			capacity = invTrLink.getCapacity();

		Long maxE1Capacity = trLink.getMaxE1Capacity();

		if(invTrLink.getMaxE1Capacity() != null && invTrLink.getMaxE1Capacity() instanceof Long)
			maxE1Capacity = invTrLink.getMaxE1Capacity();

		if(newLinkType.isSdhLink())
			maxE1Capacity = (long) (trLink.getCapacity() * newLinkType.getTransmissionMode().getE1Number());

		if(capacity == null)
			capacity = newLinkType.getCapacity();

		if(newLinkType.isSdhLink())
			maxE1Capacity = (long) (capacity * newLinkType.getTransmissionMode().getE1Number());

		if(newLinkType.isPdhLink())
			capacity = (float) (maxE1Capacity / newLinkType.getTransmissionMode().getE1Number());
		
		// to be reviewed for mw
//		if(trlink.isMicrowaveLink() && trlink.isConfigured())
//		{
//			TransmissionLinkCapacity transmissionLinkCapacity = calculateLinkCapacity(trlink, pathMw, capacity, maxE1Capacity, versionId, versionService);
//			capacity = transmissionLinkCapacity.getCapacity();
//			maxE1Capacity = transmissionLinkCapacity.getMaxE1Capacity();
//			
//		}
		capacityModified = !compare(trLink.getCapacity(), capacity);
		if(capacityModified)
			trLink.setCapacity(capacity);
		e1CapacityModified = !compare(trLink.getMaxE1Capacity(), maxE1Capacity);
		if(e1CapacityModified)
			trLink.setMaxE1Capacity(maxE1Capacity);
		Boolean enabledRlag = trLink.isEnabledRlag() && newLinkType.isMicrowaveLink();
		if(invTrLink.isEnabledRlag() != null && invTrLink.isEnabledRlag() instanceof Boolean)
			enabledRlag = invTrLink.isEnabledRlag();

		enabledRlagModified = !compare(trLink.isEnabledRlag() && newLinkType.isMicrowaveLink(), enabledRlag);
		if(enabledRlagModified)
			trLink.setEnabledRlag(enabledRlag);

		if(invTrLink.getLinkDate() != null && invTrLink.getLinkDate() instanceof LocalDateTime)
			trLink.setLinkDate(invTrLink.getLinkDate());
		trLink.setRequester(invTrLink.getRequester());
		
		//traffic unit related
//		if(nodesAddresses == null)
//			nodesAddresses = vcCfgService.getNodesAddressAndVcMapping(versionId);
		
		updateTransmissionLink(Arrays.asList(trLink), csvImport, versionId, typeModified, typeModified, capacityModified, e1CapacityModified, typeModified, typeModified, nodesAddresses);

		if(!isInternal && !wasNotConfigured)
		{
			if(invTrLink.getCongestionThreshold() != null && !invTrLink.getCongestionThreshold().toString().isEmpty())
				trLink.setCongestionThreshold(Float.parseFloat(invTrLink.getCongestionThreshold().toString()));
			//to be reviewed
			trafficManager.checkTrLinkForCongestion(trLink);
		}
		
		if(getIpData1(invTrLink) != null || getIpData2(invTrLink)  != null)
			saveIpDataFromTrlink(trLink, getIpData1(invTrLink), getIpData2(invTrLink), versionId);
		
		InvBoard board1ToUpdate = interface1IsModified ? UcmdbServiceProvider.getInstance().getInvBoardService().loadById(oldInterface1.getBoardId()) : null;
		InvBoard board2ToUpdate = interface2IsModified ? UcmdbServiceProvider.getInstance().getInvBoardService().loadById(oldInterface2.getBoardId()) : null;

		if(!isNotConfigured)
		{
			nodeBoardService.updateBoardConfigurations(newInterface1, newInterface2, board1ToUpdate, board2ToUpdate, versionId);
		}
		saveXpicLinkTraffic(trLink, versionId);
		// find levelxLink
		LevelXLink lx = null;
		lx = findLevelXLink(versionId, invTrLink.getFromSite(), invTrLink.getToSite());
		if (lx == null) {
			// no levelxLink is found , a new one is created
			lx = new LevelXLink();
			String idNb = getIdStatic();
			lx.setId(idNb);
			String lvlXLinkId = "LXL_" + idNb;
			if (lvlXLinkId != null && lvlXLinkId.length() > 200) {
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.ddf.piece.name.less200.characters"));

			}
			lx.setObjectId(lvlXLinkId);
			lx.setSite1id(invTrLink.getFromSiteId());
			lx.setSite2id(invTrLink.getToSiteId());
			lx.setVersionId(versionId);
			levelxLinkService.save(lx);
		}

		trLink.setLevelxlink(lx.getId());

		if (newLinkType != null) {
			long trTypeCapacity = newLinkType.getMaxE1Capacity();
			trLink.setType(newLinkType.getId());
			trLink.setNbPcmChanUnused(trTypeCapacity * tsTrafficForE1);
			trLink.setNbPcmLinkUnused(trTypeCapacity);
			trLink.setNbPcmLink(trTypeCapacity);
			trLink.setEthToMLppp(newLinkType.getEthToMLppp());
		}
		if (invTrLink.getFromSiteId().equals(invTrLink.getToSiteId())) {
			trLink.setNode1Id(invTrLink.getNode1Id());
			trLink.setNode2Id(invTrLink.getNode1Id());
		}

		
		trLink.setObjectId(invTrLink.getObjectId());
		trLink.setName(invTrLink.getName());
		trLink.setNetStatus(invTrLink.getNetStatus());
		trLink.setLinkName(invTrLink.getLinkName());
		trLink.setCongestionThreshold(invTrLink.getCongestionThreshold());
		trLink.setVersion(versionId);
		trLink.setType(invTrLink.getType());
		trLink.setSite1Id(invTrLink.getFromSiteId());
		trLink.setSite2Id(invTrLink.getToSiteId());
		trLink.setSourceIndex(null);
		return save(trLink);
		
	}
	



	private LevelXLink findLevelXLink(String versionId, String fromSite, String toSite) {
		BooleanExpression trLinkBe = QLevelXLink.levelXLink.isNotNull().and( QLevelXLink.levelXLink.versionId.eq(versionId))
				.and(QLevelXLink.levelXLink.site1id.isNotNull().and(QLevelXLink.levelXLink.site2id.isNotNull().and(QLevelXLink.levelXLink.site1id.eq(fromSite)
						.and(QLevelXLink.levelXLink.site2id.eq(fromSite).or(QLevelXLink.levelXLink.site1id.eq(fromSite).and(QLevelXLink.levelXLink.site2id.eq(fromSite)))))));

		return levelxLinkService.findAnyMatching(trLinkBe).stream().findFirst().orElse(null);
	}

	private void testInternalLink(String objectId, String site, String versionId, boolean forImport) throws UcmdbException {

		boolean trLinkExist = countAnyMatching(QTransmissionLink.transmissionLink.objectId.equalsIgnoreCase(objectId)) >0;
		if(objectId == null || objectId.trim().isEmpty())
		{
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.node.fillNameAndId"));

		}
		if(trLinkExist)
		{
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.internalLink.same.nameOrId", objectId));
		}
		if(site == null)
		{
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.site.missing", objectId));
		}
		else
		{

			Site site1 =  UcmdbServiceProvider.getInstance().getSiteService().findAnyMatching(QSite.site.id.eq(site)).stream().findFirst().orElse(null);
			if(site1==null)

				throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.site.missing", objectId));
		}
		if(objectId != null && objectId.length() > 200)
		{
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.internalLink.id.less200.characters"));
		}
	}

	public void testLink(String objectId, String fromSiteId, String toSiteId, String versionId, boolean validateId) throws UcmdbException{

		boolean trLinkExist = validateId ? countAnyMatching(QTransmissionLink.transmissionLink.objectId.equalsIgnoreCase(objectId)) >0 : false;
		if(objectId == null || objectId.trim().isEmpty())
		{
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.node.fillNameAndId"));

		}
		if(trLinkExist)
		{
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.transmissionLink.same.nameOrId", objectId));

		}
		if(fromSiteId == null || toSiteId == null)
		{
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.transmissionLink.shouldhave.2sites", objectId));

		}
		else
		{
			if(! ID_DUMMY_SITE.equals(fromSiteId) && UcmdbServiceProvider.getInstance().getSiteService().findAnyMatching(QSite.site.id.eq(fromSiteId)).stream().findFirst().orElse(null) == null)
			{
				throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.transmissionLink.fromsite.notExists", fromSiteId));

			}
			if(!ID_DUMMY_SITE.equals(toSiteId) && UcmdbServiceProvider.getInstance().getSiteService().findAnyMatching(QSite.site.id.eq(toSiteId)).stream().findFirst().orElse(null) == null)
			{
				throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.transmissionLink.tosite.notExists", fromSiteId));

			}
		}
		if(objectId != null && objectId.length() > 200)
		{
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.transmissionLink.id.less200.characters"));

		}

	}

	private void addOrEditTrLink(TransmissionLink trlink, String versionId ) throws UcmdbException{
		Map<TransmissionLink,Collection<DimNode>> linkForReRouting = findLinkForReRouting(trlink, true, versionId);

		if(linkForReRouting != null)
		{
			TransmissionLink mainLink = linkForReRouting.keySet().iterator().next();

			applyReRouting(mainLink, linkForReRouting.get(mainLink), versionId);
		}
	}

	private void saveXpicLinkTraffic(TransmissionLink trLink, String versionId) throws UcmdbException{
		if(!trLink.isConfigured())
			return;

		InvNodeInterface ni1 = invNodeInterfaceService.loadById(trLink.getNodeInterface1Id()) ;
		InvNodeInterface ni2 = invNodeInterfaceService.loadById(trLink.getNodeInterface2Id());
		
		boolean isXpic1 = invBoardService.loadById(ni1.getBoardId()).getXpicBoardId() != null;
		boolean isXpic2 = invBoardService.loadById(ni2.getBoardId()).getXpicBoardId() != null;
		
		if(!isXpic1 || !isXpic2)
		{
			//Delete XpicLink
			List<XpicLinkTraffic> xpicLinkTraffics = xpicLinkTrafficService
					.findAnyMatching(QXpicLinkTraffic.xpicLinkTraffic.trLinkId.eq(trLink.getLinkId()).and
							(QXpicLinkTraffic.xpicLinkTraffic.versionId.eq(versionId)));
			if(xpicLinkTraffics!=null) {
				xpicLinkTraffics.forEach(xpicLinkTraffic->{
					xpicLinkTrafficService.delete(xpicLinkTraffic);
				});
			}
			return;
		}
		InvTransmissionLinkType isSdh = invTransmissionLinkTypeService.loadById(trLink.getType());
		boolean isSdhLink = isSdh.isSdhLink();
		xpicLinkTrafficService.saveXpicLinkTraffic(trLink, versionId,isSdhLink);
	}
	
	
	private boolean isSdhLink(InvTransmissionLinkType newLinkType) {
		return newLinkType.getTransmissionTechnology() == UserTypes.TransmissionTechnology.SDH;
	}
@Transactional
	public void updateTransmissionLink(Collection<TransmissionLink> trlinks, boolean csImport, String versionId,
			boolean technologyModified, boolean modeModified, boolean capacityModified, boolean e1CapacityModfiied,
			boolean congestionThresholdModified, boolean ethToMlpppModified,
			Map<String, ?> nodesAddresses) throws UcmdbException {

		List<TransmissionLink> affectedTrLinks = new ArrayList<TransmissionLink>();

		for (TransmissionLink trlink : trlinks) {
			InvTransmissionLinkType trLinkType = invTransmissionLinkTypeService.loadById(trlink.getType());
			if (ethToMlpppModified)
				trlink.setEthToMlppp(trLinkType.hasEthToMlppp());

			if (technologyModified || modeModified || capacityModified) {
				transmissionLinkVcCfgService.clearVcNodeForTrLink(trlink);
				transmissionLinkVcCfgService.autoUpdateVcCfg(trlink.getID_NPT(), nodesAddresses, versionId);

				List<TrafficUnit> trafficToDelete = new ArrayList<TrafficUnit>();

				for (TrafficUnit trafficUnitBean : getTrafficUnitTreeMap(trlink).values()) {
					TrafficUnit trafficUnit = trafficUnitBean.getNptView();

					if (trafficUnit.getOperationalStatus() != TrafficUnit.OPERATIONAL)
						trafficToDelete.add(trafficUnit);
				}

				for (TrafficUnit unit : trafficToDelete) {
					getTrafficUnitTreeMap(trlink).remove(unit.getId());
				}

				// UPDATE NETWORK GRAPH
				trafficManager.removeTrafficUnits(versionId, trafficToDelete);
				//
				for (TrafficUnit traffic : trafficToDelete) {
					trafficUnitService.delete(traffic);
				}
				affectedTrLinks.add(trlink);
			} else {
				if (e1CapacityModfiied) {
					if (trLinkType.getTransmissionTechnology() == TransmissionTechnology.SDH) {
						transmissionLinkVcCfgService.autoUpdateVcCfg(trlink.getID_NPT(), nodesAddresses, versionId);
					}
					trafficManager.checkTrLinkTributaries(trlink, versionId);
				} else if (congestionThresholdModified)
					trafficManager.checkTrLinkForCongestion(trlink);
			}
		}

		if (affectedTrLinks.size() > 0 && !csImport)
			trafficManager.redimensionTrLinks(affectedTrLinks, versionId);
	}

	private HashMap<String,Float> calculateLinkCapacity(TransmissionLink trlink, PathMw pathMw, Float capacity, Long maxE1Capacity,
			String versionId) {
		/**
		 * General Case N+M RLAG XPIC:
		 *	X is the number of XPIC channels in the link.
		 *	N is deduced from Main or channels.
		 *	E1 Capacity of the Aggregated links = (N+X) * E1 capacity of the link type in catalog.
		 *	Mbps Capacity of the Aggregated links = (N+X) * Mpbs capacity of the link type in catalog.
		 * Special Case 1+1 RLAG:
		 *	E1 Capacity of the Aggregated links = 1 * E1 capacity of the link type in catalog.
		 *	Mbps Capacity of the Aggregated links = 2 * Mpbs capacity of the link type in catalog.
		 */
		HashMap<String,Float>  resultFinal = new HashMap<>();
		/*	boolean isXpicLink = isXpicLink(trlink, pathMw != null ? pathMw :pathMwService.loadById(trlink.getLinkId()));
		int xpicCount = 0;
		if(isXpicLink)
			xpicCount++;

		List<InterfaceChannel> interfaceChannels1 = new ArrayList<>();
		List<InterfaceChannel> interfaceChannels2 = new ArrayList<>();
		TelecomNodeBean<?> node = null;

		if(trlink.getNodeInterface1() != null)
			interfaceChannels1 = getPhyInfoService().getInterfaceChannelList(trlink.getNodeInterface1().getNode());

		if(trlink.getNodeInterface2() != null)
			interfaceChannels2 = getPhyInfoService().getInterfaceChannelList(trlink.getNodeInterface2().getNode());

		List<com.nettom.ace.ucmdb.domain.model.nodeinterfaces.InterfaceChannel> result = interfaceChannels1;

		if(trlink.getNodeInterface1() != null)
			node = trlink.getNodeInterface1().getNode();

		if(interfaceChannels1.size() > interfaceChannels2.size())
		{
			result = interfaceChannels2;
			node = trlink.getNodeInterface2().getNode();
		}

		for(InterfaceAssociation channel : result)
		{
			NodeInterface nodeInterfaceBean = getPhyInfoService().getNodeInterfaceByKey(node, channel.getAssociatedInterfaceKey());
			if(nodeInterfaceBean != null && nodeInterfaceBean.getBoardBean().getXpicBoardInstance() != null)
			{
				xpicCount++;
			}
		}

		int N = result.size() + 1;

		Float capacityFromInfo = null;
		Long maxE1CapacityFromInfo = null;
		for(ElementAdditionalInfo info : NepServices.getAdditionalInfoService().getAdditionalInfos(trlink))
		{
			if(info.getAttribute().equals(NptConstants.UMbpsCapacity) && info.getValue() != null && !info.getValue().isEmpty())
			{
				capacityFromInfo = Float.valueOf(info.getValue());
			}
			if(info.getAttribute().equals(NptConstants.UE1Capacity) && info.getValue() != null && !info.getValue().isEmpty())
			{
				maxE1CapacityFromInfo = Long.valueOf(info.getValue());
			}
		}

		String linkConfiguration = versionService.getLinkConfiguration(versionId,trlink.getID_NPT());
		if(linkConfiguration.equals("1+1 RLAG")/*LinkConfiguration.ONE_PLUS_ONE_RLAG)
{
	if(maxE1Capacity != null)
	{
		if(maxE1CapacityFromInfo != null)
			maxE1Capacity = maxE1CapacityFromInfo;
		else
		{
			maxE1Capacity = trlink.getType().getMaxE1Capacity();

			if(trlink.isSdhLink())
				maxE1Capacity = (long) (capacity * trlink.getType().getTransmissionMode().getE1Number());
		}
	}
	if(capacity != null)
	{
		if(capacityFromInfo != null)
			capacity = capacityFromInfo;
		else
		{
			Float temp = trlink.getType().getCapacity();
			if(trlink.isPdhLink())
				temp = (float) (maxE1Capacity / trlink.getType().getTransmissionMode().getE1Number());
			capacity = temp * 2;
		}
	}
}else
{
	if(maxE1Capacity != null)
	{
		if(maxE1CapacityFromInfo != null)
			maxE1Capacity = (N + xpicCount) * maxE1CapacityFromInfo;
		else
		{
			Long temp = trlink.getType().getMaxE1Capacity();
			if(trlink.isSdhLink())
				temp = (long) (capacity * trlink.getType().getTransmissionMode().getE1Number());
			maxE1Capacity = (N + xpicCount) * temp;
			resultFinal.put("maxE1Capacity", maxE1Capacity.floatValue());
		}
	}
	if(capacity != null)
	{
		if(capacityFromInfo != null)
			capacity = (N + xpicCount) * capacityFromInfo;
		else
		{
			Float temp = trlink.getType().getCapacity();
			if(trlink.isPdhLink())
				temp = (float) (maxE1Capacity / trlink.getType().getTransmissionMode().getE1Number());
			capacity = (N + xpicCount) * temp;
			resultFinal.put("capacity",capacity);

		}
	}
}*/
		return resultFinal;
	}

	private boolean isXpicLink(TransmissionLink trlink, PathMw pathMw) {

		/*	try {
			if(trlink.getNodeInterface1Id()() != null && trlink.getNodeInterface2Id() != null
					&& (trlink.getNodeInterface1().getBoardBean().getXpicBoardInstance() != null && trlink.getNodeInterface2().getBoardBean().getXpicBoardInstance() != null))
				return true;

			if(pathMw != null && pathMw.getBsMwByNodeidx1() != null && pathMw.getBsMwByNodeidx1().getDevtrxes() != null && !pathMw.getBsMwByNodeidx1().getDevtrxes().isEmpty())
			{
				for (Devtrx devtrx : pathMw.getBsMwByNodeidx1().getDevtrxes())
				{
					if(devtrx.getChsequence() != null && devtrx.getChsequence().equals(new BigDecimal(1)))
					{
						if("X".equals(devtrx.getPolarisation()))
							return true;
					}
				}
			}
		}catch (Exception e) {
			// TODO: handle exception
		}*/

		return false;

	}
	public boolean checkPorts(InvNodeInterface interface1, InvNodeInterface interface2) throws UcmdbException {


		if(interface1 == null || interface2 == null)
			return false;
		
		NodeInterfaceType interface1Type = getInterfaceType(interface1);
		NodeInterfaceType interface2Type = getInterfaceType(interface2);
		
		if(interface1Type == null && interface2Type == null)
			return false;
		if((isOlpMain(interface1.getBoardId(),interface1.getInterfaceType()) || isOlpProtection(interface1.getBoardId(),interface1.getInterfaceType())) && interface2Type.getPortType() == PortType.Client)
			return true;
		if((isOlpMain(interface2.getBoardId(),interface2.getInterfaceType()) || isOlpProtection(interface2.getBoardId(),interface2.getInterfaceType())) && interface1Type.getPortType() == PortType.Client)
			return true;
		return interface1Type.isCompatible(interface2Type, isStmCompatible());
	}
	/**
	 * @param nodeInterface
	 * @return
	 */
    private NodeInterfaceType getInterfaceType(InvNodeInterface nodeInterface) {
	    
    	NodeInterfaceType interfaceType = NodeInterfaceType.valueOf(nodeInterface.getInterfaceType());
    	if(interfaceType != null)
    		return interfaceType;
    	
    	return NodeInterfaceType.UNKNOWN;
    }
private List<InvNodeInterface> saveInterfaceConnection(String trlinkId,
                                                       InvNodeInterface int1,
                                                       InvNodeInterface int2,
                                                       String versionId) throws UcmdbException {
    // Result list for updated interfaces
    List<InvNodeInterface> result = new ArrayList<>(2);

    if (trlinkId == null) {
        throw new UcmdbException("TransmissionLink id must not be null when saving interface connection");
    }

    // 1) Find old interfaces currently associated to this trlink and clear them
    // Adjust this call to the actual query method on nodeInterfaceService
    List<InvNodeInterface> oldIfaces =
            nodeInterfaceService.findByTrLinkId(trlinkId);

    if (oldIfaces != null) {
        for (InvNodeInterface oldNi : oldIfaces) {
            // Only clear if the interface is not one of the newly passed ones
            boolean sameAsNew1 = int1 != null && int1.getId() != null && int1.getId().equals(oldNi.getId());
            boolean sameAsNew2 = int2 != null && int2.getId() != null && int2.getId().equals(oldNi.getId());
            if (!sameAsNew1 && !sameAsNew2) {
                oldNi.setTrLinkId(null);
                nodeInterfaceService.saveForTrLink(oldNi);
            }
        }
    }

    // 2) Set trLinkId on new interfaces and save them

    if (int1 != null) {
        int1.setTrLinkId(trlinkId);
        // Keep existing behavior for node state (same logic used later in the code)
        if (int1.isDown()) {
            int1.setNodeState(InterfaceState.UP);
        }
        nodeInterfaceService.saveForTrLink(int1);
        result.add(int1);
    }

    if (int2 != null) {
        int2.setTrLinkId(trlinkId);
        if (int2.isDown()) {
            int2.setNodeState(InterfaceState.UP);
        }
        nodeInterfaceService.saveForTrLink(int2);
        result.add(int2);
    }

    return result;
}

	
	
	private PortFlowDirection checkInterfacesDirection(InvNodeInterface nodeInterface1, InvNodeInterface nodeInterface2, InvTransmissionLinkType linkType, String intrusConnection, PortFlowDirection direction, String versionId)throws UcmdbException{
		/*PortFlowDirection direction1 = getFreePortDirection(nodeInterface1, intrusConnection, versionId);
		PortFlowDirection direction2 = getFreePortDirection(nodeInterface2, intrusConnection, versionId);
		if(direction1 == null)
			throw new NptException(nodeInterface1.getNode()+" "+nodeInterface1.getKey()+" has no free connection!");
		if(direction2 == null)
			throw new NptException(nodeInterface2.getNode()+" "+nodeInterface2.getKey()+" has no free connection!");
		if(direction == null){
			if(!linkType.isDWDMLink())
				direction = PortFlowDirection.TWO_Strands;
			else if(direction1 == PortFlowDirection.ONE_Strand || direction2 == PortFlowDirection.ONE_Strand)
				direction = PortFlowDirection.ONE_Strand;
			else direction = PortFlowDirection.ONE_Strand;
		}
		if(direction == PortFlowDirection.TWO_Strands)
			if(direction1 == PortFlowDirection.ONE_Strand)
				throw new NptException(nodeInterface1.getNode()+" "+nodeInterface1.getKey()+" has only one Strand free!");
			else if(direction2 == PortFlowDirection.ONE_Strand)
				throw new NptException(nodeInterface2.getNode()+" "+nodeInterface2.getKey()+" has only one Strand free!");*/
		return direction;
	}
	public PortFlowDirection getFreePortDirection(NodeInterface interfaceBean, String intrusConnection, String versionId){
		/*TelecomNodeBean<?> node = interfaceBean.getNode();
		Collection<SignalFlow> flows = null;
		if(node instanceof Wdm)
			flows = ((Wdm) node).getSignalFlows().values();
		return getFreePortDirection(interfaceBean, intrusConnection, flows, versionId);*/
		return null;
	}
	public PortFlowDirection getFreePortDirection(NodeInterfaceBean interfaceBean, String intrusConnection, Collection<SignalFlow> flows, String versionId){

		/*if(interfaceBean.isModem() && interfaceBean.getBoardBean().isSupportPmp())
			return PortFlowDirection.TWO_Strands;
		if(interfaceBean.getNode() == null || !(interfaceBean.getNode() instanceof Wdm))
			return PortFlowDirection.TWO_Strands;
		PortFlowDirection direction = catalogViewService.getInterfaceDirection(interfaceBean);
		int nbConnections = 0;
		//check links
		if(interfaceBean.getTrlinkIds()!=null){
			for(String linkId: interfaceBean.getTrlinkIds()){
				if(intrusConnection!=null && intrusConnection.equals(linkId))
					continue;
				TransmissionLink link = NepServices.getVersionService().getTrLink(versionId,linkId);
				if(link!=null)
				{
					PortFlowDirection linkDirection = link.getDirection();
					nbConnections+=(linkDirection == PortFlowDirection.TWO_Strands?2:1);
				}
			}
		}
		//check signal flow
		if(flows!=null && interfaceBean.getId() != null)
		{
			for (SignalFlow flow : flows)
			{
				if(intrusConnection != null && intrusConnection.equals(flow.getId()))
					continue;
				if(flow.getInterface1Id().equals(interfaceBean.getId()) || flow.getInterface2Id().equals(interfaceBean.getId())
						|| flow.getInterface1Id().equals(interfaceBean.getKey()) || flow.getInterface2Id().equals(interfaceBean.getKey())){
					String nextId = (flow.getInterface1Id().equals(interfaceBean.getId()) || flow.getInterface1Id().equals(interfaceBean.getKey()))?flow.getInterface2Id():flow.getInterface1Id();
					NodeInterfaceBean nextInterface = versionService.getNodeInterfaceBean(versionId,nextId);
					if(nextInterface == null)
						nextInterface = NepServices.getPhyInfoService().getNodeInterfaceByKey(interfaceBean.getNode(), nextId);
					if(nextInterface!=null)
						if(interfaceBean.getInterfaceType() != null && nextInterface.getInterfaceType() != null)
							if((interfaceBean.isLambdaClient() || interfaceBean.getInterfaceType().isTranceiver()) && nextInterface.isLambdaLine())
								continue;
							else if((nextInterface.isLambdaClient() || interfaceBean.getInterfaceType().isTranceiver()) && interfaceBean.isLambdaLine())
								continue;
					if(flow.getPossibilityId() != null)
					{
						SignalFlowPossibility possibility = networkService.getSignalFlowPossibilityById(flow.getPossibilityId());
						if(possibility != null)
						{
							nbConnections += (possibility.getDirection() == SignalFlowDirection.BI ? 2 : 1);
						}
					}
					else
						nbConnections++;
				}
			}
		}
		if(nbConnections == 0)
			return direction;
		else if(nbConnections == 1 && direction == PortFlowDirection.TWO_Strands)
			return PortFlowDirection.ONE_Strand;
		else
			return null;*/
		return null;
	}
	
	 public Tuple fetchInterfaceHierarchy(String interfaceId) {
	        QNodeInterface iface = QNodeInterface.nodeInterface;
	        QNodeBoard board = QNodeBoard.nodeBoard;
	        QNodeSlot slot = QNodeSlot.nodeSlot;
	        QNodeShelf shelf = QNodeShelf.nodeShelf;
	        QNodeCabinet cabinet = QNodeCabinet.nodeCabinet;
	        QInvNetworkElement node = QInvNetworkElement.invNetworkElement;

	        return getJPAQueryFactory()
	                .select(iface, board, slot, shelf, cabinet, node)
	                .from(iface)
	                .join(board).on(iface.nodeBoardId.eq(board.id))
	                .join(slot).on(board.slotId.eq(slot.id))
	                .join(shelf).on(slot.id.eq(shelf.id))
	                .join(cabinet).on(shelf.cabinet.eq(cabinet.id))
	                .join(node).on(cabinet.nodeId.eq(node.id))
	                .where(iface.id.eq(interfaceId))
	                .fetchOne();
	    }
	 
	 private String generateExternalCode(TransmissionLink trlink) {

		    if (trlink == null) {
		        return null;
		    }

		    // ========= NODE 1 =========
		    InvNetworkElement node1 =
		            trlink.getNode1Id() != null ? invNetworkElementService.loadById(trlink.getNode1Id()) : null;

		    NodeInterface ni1 =
		            trlink.getNodeInterface1Id() != null ? nodeInterfaceService.loadById(trlink.getNodeInterface1Id()) : null;

		    Tuple t1 =
		            trlink.getNodeInterface1Id() != null ? fetchInterfaceHierarchy(trlink.getNodeInterface1Id()) : null;

		    String extPart1 = buildInterfaceExternalCode(node1, ni1, t1);


		    // ========= NODE 2 =========
		    InvNetworkElement node2 =
		            trlink.getNode2Id() != null ? invNetworkElementService.loadById(trlink.getNode2Id()) : null;

		    NodeInterface ni2 =
		            trlink.getNodeInterface2Id() != null ? nodeInterfaceService.loadById(trlink.getNodeInterface2Id()) : null;

		    Tuple t2 =
		            trlink.getNodeInterface2Id() != null ? fetchInterfaceHierarchy(trlink.getNodeInterface2Id()) : null;

		    String extPart2 = buildInterfaceExternalCode(node2, ni2, t2);


		    // ========= FINAL ORDER =========
		    if (extPart1 == null && extPart2 == null) {
		        return null;
		    }
		    if (extPart1 == null) {
		        return extPart2;
		    }
		    if (extPart2 == null) {
		        return extPart1;
		    }

		    return extPart1.compareTo(extPart2) > 0
		            ? extPart1 + "_" + extPart2
		            : extPart2 + "_" + extPart1;
		}
	 private String buildInterfaceExternalCode(
		        InvNetworkElement node,
		        NodeInterface ni,
		        Tuple tuple) {

		    if (ni == null) {
		        return node != null ? node.getObjectId() : null;
		    }

		    String baseExternalCode = ni.getExternalCode();

		    if (baseExternalCode == null || baseExternalCode.trim().isEmpty()) {
		        baseExternalCode = node != null ? node.getObjectId() : "";
		    }

		    NodeInterface iface = tuple != null ? tuple.get(QNodeInterface.nodeInterface) : null;
		    NodeBoard board = tuple != null ? tuple.get(QNodeBoard.nodeBoard) : null;
		    NodeSlot slot = tuple != null ? tuple.get(QNodeSlot.nodeSlot) : null;
		    NodeShelf shelf = tuple != null ? tuple.get(QNodeShelf.nodeShelf) : null;
		    NodeCabinet cab = tuple != null ? tuple.get(QNodeCabinet.nodeCabinet) : null;

		    StringBuilder sb = new StringBuilder(baseExternalCode);

		    if (cab != null) sb.append("-").append(cab.getCabinetIndex());
		    if (shelf != null) sb.append("-").append(shelf.getShelfIndex());
		    if (slot != null) sb.append("-").append(slot.getSlotIndex());
		    if (board != null) sb.append("-").append(board.getBoardIndexOnSlot());
		    if (iface != null) sb.append("-").append(iface.getInterfaceIndex());

		    String boardExtCode =
		            ni.getNodeBoardId() != null ? nodeBoardService.findExtCode(ni.getNodeBoardId()) : null;

		    if (boardExtCode != null) {
		        sb.append(boardExtCode);
		    }

		    if (ni.getInterfaceIndex() != null) {
		        sb.append(ni.getInterfaceIndex());
		    }

		    return sb.toString();
		}

	public boolean compare(Object object1, Object object2) {

		if(object1 == null && object2 == null)
			return true;

		else if(object1 == null && object2 != null)
			return false;

		else if(object2 == null && object1 != null)
			return false;

		else
		{
			if(object1.equals(object2))
				return true;
			else
				return false;
		}
	}

	public boolean isOlpMain(String nodeBoardId,String interface1Type ){
		NodeInterfaceType interfaceType = NodeInterfaceType.valueOf(interface1Type);
		if(nodeBoardId != null && interfaceType != null)
		{
			if(isOlp(nodeBoardId) && interfaceType.getPortType() == PortType.Main_Line)
				return true;
		}
		return false;
	}

	private boolean isOlp(String nodeBoardId) {
		NodeBoard nodeBoard = nodeBoardService.loadById(nodeBoardId);
		InvBoardType invBoardType = invBoardTypeService.findFirstByBoardTypeId(nodeBoard.getBoardTypeCode());
		return invBoardType.getdType().equals("OpticalProtectionBoardType");
	}
	public boolean isOlpProtection(String nodeBoardId,String interface1Type){
		NodeInterfaceType interfaceType = NodeInterfaceType.valueOf(interface1Type);
		if(nodeBoardId != null && interfaceType != null)
		{
			if(isOlp(nodeBoardId) && interfaceType.getPortType() == PortType.Protection_Line)
				return true;
		}
		return false;
	}

	@ToBeImplemented
	public void validateOnePlusOneCompatibility(TransmissionLink trLink, InvNodeInterface interface1, InvNodeInterface interface2, Boolean hasProtectionInterfaces) throws UcmdbException {
		if(!nepGeneralPreferencesService.getOnePluOneCompatibilityPreferences())
			return;
		if(interface1 == null || interface2 == null)// Trlink not configured
			return;
		if(!pathMwService.isMwConfigured(trLink.getID_NPT()))// path not configured
			return;
		List<NepGeneralPreferences> list = nepGeneralPreferencesService.getMwConfigurationsSettings();
		Map<String, Boolean> protectionConfigurationMap = new HashMap<String, Boolean>();
		for (NepGeneralPreferences nepGeneralPreferences : list)
			if(nepGeneralPreferences.getPreferencesType().isMwConfiguration())
				protectionConfigurationMap.put(nepGeneralPreferences.getPreferencesType().toString(), "1+1".equals(nepGeneralPreferences.getPreferencesValue()));
		/*Map<String, MwPathConfiguration> confMap = mwInternalService.getMwPathsWithConfiguration(trLink.getID_NPT(), versionId);
		String conf = confMap.get(linkBean.getID_NPT()).getConfiguration();
		if(protectionConfigurationMap.get(conf) == null)
			return;
		boolean isProtection1, isProtection2;
		if(hasProtectionInterfaces == null)
		{
			NodeInterfaceProtectionResult result1 = getPhyInfoService().buildNodeInterfaceProtectionResult(interface1.getNode(), interface1);
			NodeInterfaceProtectionResult result2 = getPhyInfoService().buildNodeInterfaceProtectionResult(interface2.getNode(), interface2);
			isProtection1 = result1.getPortStatus().equals(PortStatus.MAIN) || interface1.getBoardBean().getProtectionBoardId() != null;
			isProtection2 = result2.getPortStatus().equals(PortStatus.MAIN) || interface2.getBoardBean().getProtectionBoardId() != null;
		}
		else
		{
			isProtection1 = hasProtectionInterfaces;
			isProtection2 = hasProtectionInterfaces;
		}
		if(isProtection1 && isProtection2)
		{
			// Trlink 1+1
			if(!protectionConfigurationMap.get(conf))
				// path 1+0
				throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.transmissionLink.pathMw.configuration.error1",trLink.getNptName()));
		}
		else
		{
			// Trlink 1+0
			if(protectionConfigurationMap.get(conf))
				// path 1+1
				throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.transmissionLink.pathMw.configuration.error2",trLink.getNptName()));
		}*/
	}
	public void validateOnePlusOneCompatibility(TransmissionLink linkBean, Boolean hasProtectionInterfaces) throws UcmdbException {
		
		if(linkBean == null)
			return;
		
		InvNodeInterface interface1 = invNodeInterfaceService.loadById(linkBean.getNodeInterface1Id());
		InvNodeInterface interface2 = invNodeInterfaceService.loadById(linkBean.getNodeInterface2Id());
		validateOnePlusOneCompatibility(linkBean, interface1, interface2, hasProtectionInterfaces);
	}

	public void editTrLink(TransmissionLink info, String oldInterface, String newInterface, String versionId) {
		// TODO Auto-generated method stub

	}
	@ToBeImplemented
	private void autoUpdateVcCfg(String id_NPT, Map<String, ?> nodesAddresses, String versionId) {
		// TODO Auto-generated method stub

	}
	@ToBeImplemented
	public Map<String, TrafficNodeInfo> getNodesAddressAndVcMapping(String versionId) throws UcmdbException {
		// TODO Auto-generated method stub
		return new HashMap<String, TrafficNodeInfo>();
	}
	@ToBeImplemented
	private PathMw createPathMwDefaultParameters(TransmissionLink trLink, String site1Id, String site2Id,
			Object object) throws UcmdbException {
		// TODO Auto-generated method stub
		return null;
	}
	@ToBeImplemented
	private Set<String> checkPhysicalConnectivity(InvNodeInterface newInterface1, InvNodeInterface newInterface2,
			String versionId) {
		return null;
	}
	@ToBeImplemented
	private void saveIpDataFromTrlink(TransmissionLink trlink, InvIPData ipData1, InvIPData ipData2, String versionId) {
		// TODO Auto-generated method stub

	}

	@ToBeImplemented
	private PathMw updateEquipmentForPath(TransmissionLink trlink, PathMw loadById, InvEquipment loadById2, String versionId) {
		// TODO Auto-generated method stub
		return null;
	}

	@ToBeImplemented
	private void validateXpicLinkConfiguration(String objectId, InvNetworkElement newNode1, InvNetworkElement newNode2,
			InvNodeInterface newInterface1, InvNodeInterface newInterface2, InvTransmissionLinkType newLinkType,
			String versionId) throws UcmdbException{
		if(newInterface1 != null && newInterface2 != null && newInterface1.isModem() && newInterface2.isModem())
		{
			NodeBoard selectedBoard1 = nodeBoardService.loadById(newInterface1.getBoardId());
			if(selectedBoard1 == null)
			{
				throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.transmissionLink.xpicLink.board",objectId ,newNode1.getNodeName()));
			
			}
			
			NodeBoard selectedBoard2 = nodeBoardService.loadById(newInterface2.getBoardId());
			if(selectedBoard2 == null)
			{
				throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.transmissionLink.xpicLink.board",objectId ,newNode2.getNodeName()));
				
			}
			if(selectedBoard1.isXpicBoard())
			{
				throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.transmissionLink.board.site",objectId ,nodeBoardService.getBoardKey(selectedBoard1)));
				
			}
			if(selectedBoard2.isXpicBoard())
			{
				throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.transmissionLink.board.site",objectId ,nodeBoardService.getBoardKey(selectedBoard2)));
				
			}

	}}
	
	//to be reviewed
	private void validateInterfaceConnectionAbility(String objectId, InvNodeInterface nodeInterface1,
			InvNodeInterface nodeInterface2) throws UcmdbException {
		NEInterfaceAssociation neInterfaceAssociation = new NEInterfaceAssociation();
//		UcmdbServiceProvider.getInstance().getInvInterfaceAssociationService().loadById(invNetworkElementService.findInvNodeByNodeInterfaceId(nodeInterface1.getVersionId(), nodeInterface1.getId()).getId());

		if (neInterfaceAssociation != null && (neInterfaceAssociation.isChannel(nodeInterface1.getKey())
				|| neInterfaceAssociation.isXpic(nodeInterface1.getKey()))) {
			UcmdbException e = new UcmdbException("Could not build link: " + objectId + ": NodeInterface : "
					+ nodeInterface1.toString() + " is associated to port "
					+ neInterfaceAssociation.getMainFromAssociatedPort(nodeInterface1.getKey()));
			e.setCat(Category.NOT_SUPPORTED);
			throw e;
		}

//	neInterfaceAssociation = UcmdbServiceProvider.getInstance().getInvInterfaceAssociationService().loadById(invNetworkElementService.findInvNodeByNodeInterfaceId(nodeInterface2.getVersionId(), nodeInterface2.getId()).getId());
		if (neInterfaceAssociation != null && (neInterfaceAssociation.isChannel(nodeInterface2.getKey())
				|| neInterfaceAssociation.isXpic(nodeInterface2.getKey()))) {
			UcmdbException e = new UcmdbException("Could not build link: " + objectId + ": NodeInterface : "
					+ nodeInterface2.toString() + " is associated to port "
					+ neInterfaceAssociation.getMainFromAssociatedPort(nodeInterface2.getKey()));
			e.setCat(Category.NOT_SUPPORTED);
			throw e;
		}

		if (nodeInterfaceService.getNodeInterfaceStatus(nodeInterface1) != null
				&& (nodeInterfaceService.getNodeInterfaceStatus(nodeInterface1).getAllowConnection() == null
						|| !nodeInterfaceService.getNodeInterfaceStatus(nodeInterface1).getAllowConnection())) {
			UcmdbException e = new UcmdbException("Could not build link: " + objectId + ": NodeInterface Status "
					+ nodeInterfaceService.getNodeInterfaceStatus(nodeInterface1).getName() + " for Interface "
					+ nodeInterface1.getPortCaption() + " doesn't have connection ablility");
			e.setCat(Category.NOT_SUPPORTED);
			throw e;
		}
		if (nodeInterfaceService.getNodeInterfaceStatus(nodeInterface2) != null
				&& (nodeInterfaceService.getNodeInterfaceStatus(nodeInterface2).getAllowConnection() == null
						|| !nodeInterfaceService.getNodeInterfaceStatus(nodeInterface2).getAllowConnection())) {
			UcmdbException e = new UcmdbException("Could not build link: " + objectId + ": NodeInterface Status "
					+ nodeInterfaceService.getNodeInterfaceStatus(nodeInterface2).getName() + " for Interface "
					+ nodeInterface2.getPortCaption() + " doesn't have connection ablility");
			e.setCat(Category.NOT_SUPPORTED);
			throw e;
		}

	}
	@ToBeImplemented
	private void validateLinkConfigurationWithBoard(InvNodeInterface newInterface1, InvTransmissionLinkType newLinkType,
			String versionId) {
		// TODO Auto-generated method stub

	}
	@ToBeImplemented
	private void validateNodeBoardsAndInterfacesWithTrLinkType(String objectId, InvNetworkElement newNode1,
			InvNodeInterface newInterface1, InvTransmissionLinkType newLinkType, String versionId, boolean isInternal,
			InvNetworkElement newNode2, InvNodeInterface newInterface2) {
		// TODO Auto-generated method stub

	}
	@ToBeImplemented
	private void validateMainAndProtectionPorts(InvNetworkElement newNode1, InvNodeInterface newInterface1,
			InvNetworkElement newNode2, InvNodeInterface newInterface2, InvTransmissionLinkType newLinkType,
			InvTransmissionLink editedElement, String versionId) {
		// TODO Auto-generated method stub

	}
	@ToBeImplemented
	public void validatePortHomogeneity(InvNodeInterface newInterface1, InvNodeInterface newInterface2,
			InvTransmissionLink editedElement, Object object, String versionId) throws UcmdbException{
		// TODO Auto-generated method stub

	}
	@ToBeImplemented
	public boolean isStmCompatible() {
		return false;
	}
	@ToBeImplemented
	public LevelXLink createOrGetTransmissionLinkLevelX (String versionId,InvSite site1Id, InvSite site2Id) throws UcmdbException {
		return null;
	}
	@ToBeImplemented
	private List<TelecomNodeBean<?>> getNodesPassingByTrLink(TransmissionLink trLink){
		return null;
	}
	@ToBeImplemented(by = "Nouha",comment = "qd on va traviller a TrafficUnit model")
	public TreeMap<String, TrafficUnit> getTrafficUnitTreeMap(TransmissionLink trLink) {
		/* @returns all Traffic Units on this trlink
		 * equivalent to in TransmissionLink
	
	@Transient
	@XmlTransient
	public TreeMap<String, TrafficUnit> getTrafficUnitTreeMap() {
		return transientTrlink.getTrafficUnitTreeMap();
	}
		 */
		 return new TreeMap<>();
	}
	@ToBeImplemented(by = "Nouha",comment = "")
	public InvIPData getIpData1(InvTransmissionLink trLink) {
		return null;
	}
	@ToBeImplemented(by = "Nouha",comment = "")
	public InvIPData getIpData2(InvTransmissionLink trLink) {
		return null;
	} 
	
	public int countByNetStatusAndVersionId(List<String> netStatuses, String versionId){
		QInvTransmissionLink qInvTransmissionLink = QInvTransmissionLink.invTransmissionLink;
		return (int) UcmdbServiceProvider.getInstance().getInvTransmissionLinkService()
				.countAnyMatching(qInvTransmissionLink.netStatus.in(netStatuses)
						.and(qInvTransmissionLink.versionId.eq(versionId)));
	}

	public List<TransmissionLink> findByNetStatusAndVersionId(String netStatus, String versionId) {
		QInvTransmissionLink qInvTransmissionLink = QInvTransmissionLink.invTransmissionLink;
		return findAnyMatching(qInvTransmissionLink.versionId.eq(versionId).and(qInvTransmissionLink.netStatus.eq(netStatus)));
	}
	public TransmissionLink getTrLink(LevelXLink levelXLink, String id) {
		return findAnyMatching(QTransmissionLink.transmissionLink.levelxlink.eq(levelXLink.getId())
				.and(QTransmissionLink.transmissionLink.id.eq(id)))
				.stream()
				.findFirst()
				.orElse(null);
	}
	
	public List<TransmissionLink> findByIds(Collection<String> ids){
		return findAnyMatching(QTransmissionLink.transmissionLink.id.in(ids));
	}
	
	public float getUsedMbpsCapacity(TransmissionLink trLink, InvTransmissionLinkType type) {
		
		float capacity = 0;
		List<TrafficUnit> trafficUnits = trafficUnitService.findByTransmissionLinkId(trLink.getId());
		if(trafficUnits != null)
		{
			for (TrafficUnit tu : trafficUnits)
			{
				if(tu.getStatus() != null && tu.getStatus().equals(TrafficUnitStatus.Operational.toLabel()))
				{
					if(type.isMicrowaveLink() && type.hasEthernetAndE1Mode() && tu.getTrafficType() == TrafficType.E1 && trLink.isEnabledRlag())
						capacity += (tu.getCapacity() * 2);
					else
						capacity += tu.getCapacity();
				}
			}
		}
		return capacity / 1024;
	}
	
	public float getUsedEthernetCapacity(TransmissionLink trLink) {
		
		float lanMB = 0;
		
		for (TrafficUnit apcmLinkBean : trafficUnitService.findByTransmissionLinkId(trLink.getId()))
		{
			if(apcmLinkBean.getTrafficType() != UserTypes.TrafficType.E1)// E1
				// traffic
				// excluded
				lanMB = lanMB + apcmLinkBean.getCapacity();
		}
		return lanMB / 1024;
	}
	
	public void updateTransmissionLinkTypeInstances(String typeId, boolean technologyModified, boolean modeModified,
			boolean capacityModified, boolean e1CapacityModfiied, boolean congestionThresholdModified,
			boolean ethToMlpppModified) throws UcmdbException, UcmdbWarning {

		TransmissionLinkType trLinkTypeBean = versionService.getTrLinkTypeById(typeId);

		StringBuffer warningMessage = new StringBuffer();

		if (trLinkTypeBean != null) {
			for (Version versionBean : versionService.findAnyMatching()) {
				try {
					Collection<TransmissionLink> affectedTrLinks = UcmdbServiceProvider.getInstance()
							.getTransmissionLinkService()
							.findAnyMatching(QTransmissionLink.transmissionLink.isNotNull()
									.and(QTransmissionLink.transmissionLink.type.isNotNull()
											.and(QTransmissionLink.transmissionLink.type.eq(typeId))));

					if (technologyModified || modeModified) {
						for (TransmissionLink link : affectedTrLinks) {
							link.setCapacity(trLinkTypeBean.getCapacity());
							link.setMaxE1Capacity(trLinkTypeBean.getMaxE1Capacity());
						}
					}
					Map<String, TrafficNodeInfo> nodesAddresses = (Map<String, TrafficNodeInfo>) getNodesAddressAndVcMapping(
							versionBean.getIdVersion());

					updateTransmissionLink(affectedTrLinks, versionBean, technologyModified, modeModified,
							capacityModified, e1CapacityModfiied, congestionThresholdModified, ethToMlpppModified,
							nodesAddresses);
				} catch (Exception ex) {
					warningMessage.append(ex.getMessage() + "\n");
				}
			}

			if (warningMessage.length() > 0)
				throw new UcmdbWarning(warningMessage.toString(), null);
		} else
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
	}

	public void updateTransmissionLink(Collection<TransmissionLink> trlinks, Version versionBean,
			boolean technologyModified, boolean modeModified, boolean capacityModified, boolean e1CapacityModfiied,
			boolean congestionThresholdModified, boolean ethToMlpppModified,
			Map<String, TrafficNodeInfo> nodesAddresses) throws UcmdbWarning, UcmdbException {
		updateTransmissionLink(trlinks, false, versionBean, technologyModified, modeModified, capacityModified,
				e1CapacityModfiied, congestionThresholdModified, ethToMlpppModified, nodesAddresses);
	}

	public void updateTransmissionLink(Collection<TransmissionLink> trlinks, boolean csImport, Version versionBean,
			boolean technologyModified, boolean modeModified, boolean capacityModified, boolean e1CapacityModfiied,
			boolean congestionThresholdModified, boolean ethToMlpppModified,
			Map<String, TrafficNodeInfo> nodesAddresses) throws UcmdbWarning, UcmdbException {

		List<TransmissionLink> affectedTrLinks = new ArrayList<TransmissionLink>();
		TransmissionLinkType trlinkType = null;

		for (TransmissionLink trlink : trlinks) {
			if (trlink.getType() != null)
				trlinkType = UcmdbServiceProvider.getInstance().getTransmissionLinkTypeService().loadById(trlink.getType());

			if (ethToMlpppModified)
				trlink.setEthToMlppp(trlinkType.hasEthToMlppp());

			if (technologyModified || modeModified || capacityModified) {
				clearVcNodeForTrLink(trlink);
//				autoUpdateVcCfg(trlink.getID_NPT(), nodesAddresses, versionBean.getIdVersion());

				List<TrafficUnit> trafficToDelete = new ArrayList<TrafficUnit>();

				for (TrafficUnit trafficUnitBean : trafficUnitService
						.findAnyMatching(QTrafficUnit.trafficUnit.transmissionLinkId.eq(trlink.getId()))) {
					TrafficUnit trafficUnit = trafficUnitBean.getNptView();

					if (trafficUnit.getOperationalStatus() != TrafficUnit.OPERATIONAL)
						trafficToDelete.add(trafficUnit);
				}

//				for (TrafficUnit unit : trafficToDelete) {
//					getVersionRegistry().getTrafficUnitRepository().remove(versionBean.getID_NPT(), unit);
//					trlink.getTrafficUnitTreeMap().remove(unit.getId());
//				}

				// UPDATE NETWORK GRAPH
//				VersionUpdateManager.getInstance().removeTrafficUnits(versionBean.getIdVersion(), trafficToDelete);

				for (TrafficUnit traffic : trafficToDelete)
					trafficUnitService.delete(traffic);

				affectedTrLinks.add(trlink);
			} else {
				if (e1CapacityModfiied) {
//					if (trlinkType != null && trlinkType.getTransmissionTechnology() == TransmissionTechnology.SDH)
//						vcCfgService.autoUpdateVcCfg(trlink.getID_NPT(), nodesAddresses, versionBean.getIdVersion());

					trafficManager.checkTrLinkTributaries(trlink, versionBean.getIdVersion());
				} else if (congestionThresholdModified)
					trafficManager.checkTrLinkForCongestion(trlink);
			}
		}

		if (affectedTrLinks.size() > 0 && !csImport)
			trafficManager.redimensionTrLinks(affectedTrLinks, versionBean.getIdVersion());
	}
	
	public List<TransmissionLink> getTransmissionLinksBySiteId(String versionId, String siteId) {
	    List<TransmissionLink> transmissionLinkBeans = getTrLinks(versionId);

	    List<TransmissionLink> filteredTransmissionLinks = new ArrayList<>();

	    for (TransmissionLink trLink : transmissionLinkBeans) {
	        if (trLink.getType() != null &&
	           (siteId.equals(trLink.getSite1Id()) || siteId.equals(trLink.getSite2Id()))) 
	        {
	            filteredTransmissionLinks.add(trLink);
	        }
	    }

	    return filteredTransmissionLinks;
	}
	
	public List<TransmissionLink> getTrLinks(String versionId) {
		return findAll().stream().filter(link -> link.getVersion().equals(versionId)).collect(Collectors.toList());
	}
	
	
	public boolean isSdhLink(TransmissionLink transmissionLink) {
		if (transmissionLink.getType() != null){
			TransmissionLinkType transmissionLinkType = UcmdbServiceProvider.getInstance().getTransmissionLinkTypeService().loadById(transmissionLink.getType());

			if (transmissionLinkType.getTransmissionMode() != null)
				if (transmissionLinkType.getTransmissionTechnology() == UserTypes.TransmissionTechnology.SDH)
					return true;
		}
		return false;
		

	}
	
	public float getTotalMbpsCapacity(TransmissionLink transmissionLink) {
		if (transmissionLink.getType() != null) {
			TransmissionLinkType transmissionLinkType = UcmdbServiceProvider.getInstance()
					.getTransmissionLinkTypeService().loadById(transmissionLink.getType());

			if (UcmdbServiceProvider.getInstance().getTransmissionLinkTypeService().isStm1Link(transmissionLinkType,
					transmissionLink.getCapacity())
					|| UcmdbServiceProvider.getInstance().getTransmissionLinkTypeService()
							.isStmMoreThan1Link(transmissionLinkType, transmissionLink.getCapacity()))
				return (transmissionLink.getE1Capacity() * 155) / 63;

			if (!UcmdbServiceProvider.getInstance().getTransmissionLinkTypeService().isEthernet(transmissionLinkType))
				return transmissionLink.getE1Capacity() * 2;

			if (transmissionLink != null)
				return transmissionLink.getE1Capacity();
		}
		return 0L;
		

	}

	public void clearVcNodeForTrLink(TransmissionLink trlink) {
		List<TransmissionLinkVcCfg> trVcList = new ArrayList<TransmissionLinkVcCfg>();

		if (trlink != null) {
//			if (trlink.getVcNodeMap() != null) {
//				if (trlink.getVcNodeMap().size() > 0) {
			TransmissionLinkVcCfg vc = new TransmissionLinkVcCfg();
			vc.setId(getIdStatic());
			vc.setTrLinkId(trlink.getLinkId());
			vc.setIndex(0);
			vc.setLevel(0);
			vc.setName(trlink.getNptName());
			trVcList.add(vc);
		}

		for (TransmissionLinkVcCfg vc : trVcList)
			transmissionLinkVcCfgService.save(vc);
//			}
//		}
	}


	public TransmissionLink createTrLink(InvTransmissionLink invTrLink, String versionId,InvIPData ipData1, InvIPData ipData2, boolean csvImport,Map<String, TrafficNodeInfo> nodesAddresses ,ParentProcess parentProcess) throws UcmdbException {
		if(ipData1 != null || ipData2 != null)
		{
			UcmdbServiceProvider.getInstance().getIpDataService().testIpData(ipData1, ipData2, versionId);
		}
		if(invTrLink.getNetStatus()==null) {
			invTrLink.setNetStatus(versionService.findDefaultManualByType(PointElementType.trlink));
		}
		TransmissionLink trLink=	saveTrLink(invTrLink, versionId, true, false, false, null, nodesAddresses, parentProcess);
		
		if(ipData1 != null || ipData2 != null)
			saveIpDataFromTrlink(trLink, ipData1, ipData2, versionId);
		return trLink;
	}
	@ToBeImplemented
	public Collection<TransmissionLink> getNotConfiguredTrLinks(String siteIDf, String siteIDt, String versionId) {
		// TODO Auto-generated method stub
		return null;
	}
	
}
