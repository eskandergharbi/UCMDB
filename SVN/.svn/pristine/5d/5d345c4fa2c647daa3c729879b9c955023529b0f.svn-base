package com.nettom.ace.ucmdb.domain.service;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.mobinets.nep.client.backend.support.IterableUtil;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.dto.LightBoardDTO;
import com.nettom.ace.ucmdb.domain.dto.LightInterfaceDTO;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.BoardLogicalRole;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.UserTypes.ManufacturerValue;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardTypePort;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.QBoardTypePort;
import com.nettom.ace.ucmdb.domain.model.ddf.DdfPort;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRoute;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRouteHop;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaService;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.QLambdaRoute;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.QLambdaService;
import com.nettom.ace.ucmdb.domain.model.graphicalportmapping.InterfaceBoardMapping;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPDataV6;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.QTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.TrafficUnit;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.telecomNodePhyInfo.PIUtil;
import com.nettom.ace.ucmdb.domain.model.network.telecomNodePhyInfo.TelecomNodePhyInfoDTO;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.CCInformation;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceStatus;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceTypeData;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeSlot;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ProcessingBoardMapping;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ProcessingBoardMappingSet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeInterfaceStatus;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeSlot;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QSignalFlow;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SignalFlow;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VirtualInterface;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.BoardBean;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceInfo;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceInfo.INFOTYPE;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.QInvBoard;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.QInvNodeInterface;
import com.nettom.ace.ucmdb.domain.repository.catalog.NodeInterfaceTypeDataRepository;
import com.nettom.ace.ucmdb.domain.repository.version.NodeInterfaceRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.BoardTypePortService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.domain.service.network.TrafficUnitService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.core.types.dsl.NumberPath;
import com.querydsl.core.types.dsl.StringExpression;
import com.querydsl.jpa.JPAExpressions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.persistence.EntityNotFoundException;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class NodeInterfaceService extends FollowedEntityService<NodeInterface, String, NodeInterfaceRepository>{

	@Autowired
	private BoardTypePortService boardTypePortService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private TrafficUnitService trafficUnitService;
	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;
	@Autowired
	private CCInformationService ccInformationService;
	@Autowired
	private DdfPortService ddfPortService;
	@Autowired
	private NodeInterfaceStatusService nodeInterfaceStatusService;
	@Autowired
	private NodeInterfaceTypeDataRepository nodeInterfaceTypeDataRepository;
	
	
	public Collection<NodeInterface> findByTelecomNodeIdAndVersionId(String id_NPT, String versionId) {
		return getJPAQueryFactory().select(QNodeInterface.nodeInterface).from(QNodeInterface.nodeInterface)
				.innerJoin(QNodeBoard.nodeBoard)
				.on(QNodeBoard.nodeBoard.id.eq(QNodeInterface.nodeInterface.nodeBoardId)).innerJoin(QNodeSlot.nodeSlot)
				.on(QNodeBoard.nodeBoard.slotId.eq(QNodeSlot.nodeSlot.id))
				.where(QNodeSlot.nodeSlot.nodeId.eq(id_NPT)).fetch();
	}

	public Collection<NodeInterface> findNodeInterfaceByNodeIdAndVersionId(String id_NPT, String versionId) {
		return getJPAQueryFactory().select(QNodeInterface.nodeInterface).from(QNodeInterface.nodeInterface)
				.innerJoin(QInvNodeInterface.invNodeInterface)
				.on(QNodeInterface.nodeInterface.id.eq(QInvNodeInterface.invNodeInterface.id))
				.where(QInvNodeInterface.invNodeInterface.nodeId.eq(id_NPT)
						.and(QInvNodeInterface.invNodeInterface.versionId.eq(versionId)))
				.fetch();
	}

	public Map<Integer, NodeInterface> buildNodeInterfacesMap(InvNode node, NodeBoard board) {

		NodeSlot nodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService().loadById(board.getSlotId());
		NodeShelf nodeShelf = UcmdbServiceProvider.getInstance().getNodeShelfService().loadById(nodeSlot.getShelf());
		NodeCabinet cabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService()
				.loadById(nodeShelf.getCabinet());
		ProcessingBoardMappingSet boardMappingSet=versionService.getProcessingBoardMappingSet(node.getTypeModel());
		BoardType boardType = UcmdbServiceProvider.getInstance().getBoardTypeService()
				.findByBoardTypeCode(board.getBoardTypeCode());
		return buildNodeInterfacesMap(node, board, boardType, nodeSlot, nodeShelf, cabinet,boardMappingSet);
	}

	public NodeInterfaceBean getNodeInterfaceByKey(InvNetworkElement ne, String key) {
		if (key == null)
			return null;

		return getAllInterfacesMap(ne.getId(), ne.getNodeType(), ne.getVersionId()).get(key);
	}

	
	public Map<Integer, NodeInterface> buildNodeInterfacesMap(InvNode node, NodeBoard board, BoardType boardType,
			NodeSlot nodeSlot, NodeShelf shelfBean, NodeCabinet cabinet,ProcessingBoardMappingSet boardMappingSet) {

		Map<Integer, NodeInterface> interfaces = new TreeMap<Integer, NodeInterface>();

		for (BoardTypePort boardtypeport : boardTypePortService.findByBoardTypeCode(board.getBoardTypeCode())) {

			NodeInterface nodeInterface = new NodeInterface(boardtypeport.getPortIndex(), boardtypeport.getPortType(),"");
            NodeInterfaceBean nodeInterfaceBean = new NodeInterfaceBean(new BoardBean(node, board),nodeInterface);
			String name = getPortCaption(node.getType(), nodeInterfaceBean, board, nodeSlot, shelfBean, cabinet,boardMappingSet);
			nodeInterface.setInterfaceName(name);
			nodeInterface.setDescription(boardtypeport.getPortCaption());
			nodeInterface.setNodeBoardId(board.getId());
			interfaces.put(nodeInterface.getInterfaceIndex(), nodeInterface);

		}
		return interfaces;
	}

	public List<NodeInterfaceBean> buildNodeInterfaces(InvNode node, NodeBoard board, NodeSlot nodeSlot,
			NodeShelf shelfBean, NodeCabinet cabinet,ProcessingBoardMappingSet boardMappingSet) {
		List<NodeInterfaceBean> interfaces = new ArrayList<>();

		if (board == null) {
			getLogger().error("Board is null in buildNodeInterfaces");
			return Collections.emptyList();
		}
        
		List<BoardTypePort> boardTypePorts = boardTypePortService.findByBoardTypeCode(board.getBoardTypeCode());
		if (boardTypePorts == null) {
			getLogger().error("No BoardTypePort found for BoardTypeCode: " + board.getBoardTypeCode());
			return Collections.emptyList();
		}
		if(boardMappingSet==null)
			boardMappingSet=versionService.getProcessingBoardMappingSet(node.getTypeModel());
		String name = null;
		for (BoardTypePort boardtypeport : boardTypePorts) {
			if (boardtypeport == null) {
				continue;
			}

			NodeInterfaceBean nodeInterface = new NodeInterfaceBean(new BoardBean(node, board),
					boardtypeport.getPortIndex(), boardtypeport.getPortType());
			name = getPortCaption(node.getType(), nodeInterface, board, nodeSlot, shelfBean,
						cabinet,boardMappingSet);
			

			nodeInterface.setNodeInterfaceName(name);
			nodeInterface.setDescription(boardtypeport.getPortCaption());
			nodeInterface.setBoardId(board.getId());
			nodeInterface.setHasFunctionnality(boardtypeport.isHasFunctionnality());
			nodeInterface.setNode(node);
			interfaces.add(nodeInterface);
		}

		return interfaces;
	}

	public String getPortCaption(NodeInterface nodeInterface) {
		return null;
	}
	public String getPortCaption(NodeType nodeType, NodeInterfaceBean interfaceBean, NodeBoard nodeBoard, NodeSlot nodeSlot,
			NodeShelf shelfBean, NodeCabinet cabinet,ProcessingBoardMappingSet boardMappingSet) {
		Map<String, NodeBoard> boardsMap = new TreeMap<String, NodeBoard>();
		String boardKey=UcmdbServiceProvider.getInstance().getNodeBoardService()
                .getBoardKey(nodeBoard);
		boardsMap.put(boardKey, nodeBoard);
		return getPortCaption(nodeType, interfaceBean, nodeBoard, nodeSlot, shelfBean, cabinet, boardsMap,boardMappingSet);
	}
	@ToBeImplemented
	public String getPortCaption(NodeType nodeType, NodeInterfaceBean interfaceBean, NodeBoard nodeBoard, NodeSlot nodeSlot,
			NodeShelf shelfBean, NodeCabinet cabinet,Map<String, NodeBoard> boardsMap,ProcessingBoardMappingSet boardMappingSet) {

		if (interfaceBean == null)
			return "";

		if (interfaceBean.getNodeInterface().getRealPortName() != null && !interfaceBean.getRealPortName().isEmpty())
			return interfaceBean.getRealPortName();
		else
		{
			
		
		// missing simple
		//return cabinet.getCabinetIndex() + "/" + shelfBean.getShelfIndex() + "/" + nodeSlot.getSlotIndex() + "/"
			//	+ nodeBoard.getBoardIndexOnSlot() + "/" + interfaceBean.getInterfaceIndex();

		
		
			Integer realSlot = UcmdbServiceProvider.getInstance().getNodeSlotService()
					.getRealSlot(nodeType.getTypeModel(), interfaceBean.getNodeInterface(),boardMappingSet);
			NodeBoard realBoardBean = PIUtil.getBoard(nodeBoard.getBoardIndexOnSlot(), realSlot==null ? -1:  realSlot,shelfBean.getShelfIndex() , cabinet.getCabinetIndex(), boardsMap); 
 			
			/**if(realBoardBean == null && shelfBean != null && shelfBean.getBoardBeanList() != null)
			{
				for (BoardBean board : shelfBean.getBoardBeanList())
				{
					if(board.getCabinet() == interfaceBean.getCabinet() && board.getShelf() == interfaceBean.getShelf() && board.getIndexOnSlot() == interfaceBean.getIndexOnSlot()
					        && board.getSlot() == realSlot)
					{
						realBoardBean = board;
						break;
					}
				}
			}**/
			
			if (realBoardBean != null) {
				String specialPortCaption = InterfaceBoardMapping.getPortCaption(nodeType, nodeBoard.getBoardTypeCode(),
						nodeBoard.getBoardIndexOnSlot(), interfaceBean.getInterfaceIndex(),
						interfaceBean.getInterfaceIndex());
				if (specialPortCaption != null)
					return specialPortCaption;
			}
			Integer realPortIdx = getRealInterface(nodeType, interfaceBean,boardMappingSet);
			String portName = String.valueOf(realPortIdx);
			NodeInterfaceType nodeInterfaceType = interfaceBean.getInterfaceType();
			String interfaceType = nodeInterfaceType == null ? "" : nodeInterfaceType.toString();

			if (realBoardBean == null)
				realSlot = interfaceBean.getSlot();

			if (realBoardBean != null) {
				portName = String.valueOf(realPortIdx);
				List<BoardTypePort> boardTypePorts  = boardTypePortService.findByBoardTypeCode(realBoardBean.getBoardTypeCode());
				if (boardTypePorts != null) {
					boolean typeFound = nodeInterfaceType == null ? false : true, portNameFound = true;
					for (BoardTypePort boardporttype : boardTypePorts) {
						if (nodeInterfaceType == null) {
							if (boardporttype.getPortIndex() == interfaceBean.getInterfaceIndex()) {
								nodeInterfaceType = NodeInterfaceType
										.valueOfNodeInterface(boardporttype.getPortType().toString());
								typeFound = true;
							}
						}
						if (boardporttype.getPortIndex() == realPortIdx) {
							String caption = boardporttype.getActivePortCaption() == null ? String.valueOf(realPortIdx)
									: boardporttype.getActivePortCaption();
							if (caption == null || caption.isEmpty()) {
								portName = String.valueOf(boardporttype.getPortIndex());
							}
							portName = caption;
							portNameFound = true;
						}
						if (typeFound && portNameFound)
							break;
					}
				} //
				 
				if (nodeInterfaceType == null) {
					interfaceType = "";
				} else {
					interfaceType = nodeInterfaceType.toString();
				}

			}
			
			String retVal = "";
			if(interfaceBean.getShelf() != 1 || interfaceBean.getCabinet() != 1 || (nodeType != null && ManufacturerValue.Generic.equals(nodeType.getManufacturerValue())))
			{
				if(interfaceBean.getIndexOnCartRidge() != null)
					retVal = interfaceType + " " + interfaceBean.getCabinet() + "/" + interfaceBean.getShelf() + "/" + interfaceBean.getIndexOnCartRidge() + "/" + realSlot + "/"
					        + interfaceBean.getIndexOnSlot() + "/" + portName;
				retVal = interfaceType + " " + interfaceBean.getCabinet() + "/" + interfaceBean.getShelf() + "/" + realSlot + "/" + interfaceBean.getIndexOnSlot() + "/" + portName;
			}
			else
			{
				if(interfaceBean.getIndexOnSlot() == 0 && PIUtil.getBoard(-1, realSlot, interfaceBean.getShelf(), interfaceBean.getCabinet(), boardsMap) == null)
				{
					retVal = interfaceType + " " + realSlot + "/" + portName;
				}
				else
				{
					retVal = interfaceType + " " + realSlot + "/" + interfaceBean.getIndexOnSlot() + "/" + portName;
				}
			}
			
			return retVal;
		}
		 
		
		

	}

	protected Integer getRealInterface(NodeType nodeType, NodeInterfaceBean interfaceBean,ProcessingBoardMappingSet boardMappingSet) {
		if(nodeType == null)
			return interfaceBean.getIndexOnBoard();
		return getRealInterface(nodeType, interfaceBean.getSlot(), interfaceBean.getIndexOnBoard(), interfaceBean.getBoardBean().getBoardType(),boardMappingSet);
	}

	protected Integer getRealInterface(NodeType nodeType, Integer slot, Integer portIdx, String boardType,ProcessingBoardMappingSet boardMappingSet) {
		if (boardMappingSet == null)
			boardMappingSet = versionService.getProcessingBoardMappingSet(nodeType);
		return boardMappingSet.getRealInterface(slot, portIdx, boardType);
	}
	 
	public String getPortCaption(InvNetworkElement networkElement, NodeInterface nodeInterface,ProcessingBoardMappingSet boardMappingSet) {
		return getPortCaption(networkElement.toInvNode(), nodeInterface,boardMappingSet);
	}
	public String getPortCaption(InvNode node, NodeInterface nodeInterface,ProcessingBoardMappingSet boardMappingSet) {

		if(boardMappingSet == null)
        boardMappingSet=versionService.getProcessingBoardMappingSet(node.getTypeModel());

		NodeBoard nodeBoard = UcmdbServiceProvider.getInstance().getNodeBoardService()
				.loadById(nodeInterface.getNodeBoardId());
		NodeSlot nodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService().loadById(nodeBoard.getSlotId());
		NodeShelf	 nodeShelf = UcmdbServiceProvider.getInstance().getNodeShelfService().loadById(nodeSlot.getShelf());
		NodeCabinet cabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService()
				.loadById(nodeShelf.getCabinet());
		BoardBean boardBean=new BoardBean(node, nodeBoard);
		boardBean.setNode(node);
		NodeInterfaceBean interfaceBean=new NodeInterfaceBean(boardBean, nodeInterface);
		interfaceBean.setNode(node);
		 
		return getPortCaption(node.getType(), interfaceBean, nodeBoard, nodeSlot, nodeShelf,
				cabinet,boardMappingSet);

	}
	public List<NodeInterface> findByVersionIdAndId(String versionId, String id) {
		return getRepository().findBySoftwareVersionAndId(versionId, id);
	}
	@Transactional
	public void deleteRelatedObjectsToNodeInterface(InvNode node, Map<String, Set<NodeInterfaceInfo>> interfacesOldInfo, NodeInterface nodeInterface) throws UcmdbException {

		Set<NodeInterfaceInfo> infos = interfacesOldInfo.get(getKey(nodeInterface));
		
		if (infos == null) return;
		
		Map<Object, List<NodeInterfaceInfo>> infosMap = infos.stream().collect(Collectors.groupingBy(f -> f.getType()));
		
		if (infosMap.get(INFOTYPE.CircuitIn) != null)
		for (NodeInterfaceInfo infocircuit : infosMap.get(INFOTYPE.CircuitIn)) {
			UcmdbServiceProvider.getInstance().getCircuitTrafficService().deleteCircuitTraffic((CircuitTraffic)infocircuit.getInfo(),false, node.getVersionId());
		}
		
		if (infosMap.get(INFOTYPE.CircuitOut) != null)
		for (NodeInterfaceInfo infocircuit : infosMap.get(INFOTYPE.CircuitOut)) {
			UcmdbServiceProvider.getInstance().getCircuitTrafficService().deleteCircuitTraffic((CircuitTraffic)infocircuit.getInfo(), false, node.getVersionId());
		}

		
		if (infosMap.get(INFOTYPE.CCInformation) != null)
		for (NodeInterfaceInfo infocc : infosMap.get(INFOTYPE.CCInformation)) {
			ccInformationService.delete((CCInformation)infocc.getInfo());
		}
		if (infosMap.get(INFOTYPE.DfdPORT) != null)
		for (NodeInterfaceInfo infoDDF : infosMap.get(INFOTYPE.DfdPORT)) {
			ddfPortService.delete((DdfPort)infoDDF.getInfo());
		}
		if (infosMap.get(INFOTYPE.SignalFlow) != null && node != null)
		deleteSignalFlowForNodeInterface(infosMap.get(INFOTYPE.SignalFlow), node.getId(), node.getVersionId());

		if (infosMap.get(INFOTYPE.ProvisionedLamdda) != null)
		for (NodeInterfaceInfo infoLambda : infosMap.get(INFOTYPE.ProvisionedLamdda)) {
			LambdaRoute lambdaRoute = UcmdbServiceProvider.getInstance().getLambdaRouteService().getRepository().findById(((LambdaRoute)infoLambda.getInfo()).getId()).orElse(null);
			if (lambdaRoute != null && node != null)
				UcmdbServiceProvider.getInstance().getLambdaRouteService().deleteLambdaRoute(lambdaRoute, node.getVersionId(), true);
		}	
		
		if (infosMap.get(INFOTYPE.Service) != null)
		for (NodeInterfaceInfo infoLambda : infosMap.get(INFOTYPE.Service)) {
			LambdaService lambdaService = UcmdbServiceProvider.getInstance().getLambdaServiceService().getRepository().findById(((LambdaService)infoLambda.getInfo()).getId()).orElse(null);
			if (lambdaService != null && node != null)
				UcmdbServiceProvider.getInstance().getLambdaServiceService().deleteLambdaService(lambdaService, node.getVersionId());
		}
		
		if (infosMap.get(INFOTYPE.TrLink) != null && node != null)
		for (NodeInterfaceInfo infoLink : infosMap.get(INFOTYPE.TrLink)) {
			UcmdbServiceProvider.getInstance().getTransmissionLinkService().deleteTrLink(((TransmissionLink)infoLink.getInfo()).getId(), true, node.getVersionId());
		}	
	}	
	@Transactional
	public void deleteSignalFlowForNodeInterface(List<NodeInterfaceInfo> infos, String nodeId, String versionId)
	{
		boolean result = true;
		if(infos != null)
		{
//			Map<String, Set<LambdaRoute>> lambdaRoutesByFlows = lambdaRouteService.getLambdaRoutesBySignalFlows(versionId,nodeId);
			for(NodeInterfaceInfo info : infos)
			{
    			if(info.getInfo() instanceof SignalFlow)
    			{
    				SignalFlow signalFlow = (SignalFlow) info.getInfo();

					InvNodeInterface int1 = UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().loadById(signalFlow.getInterface1Id());
					InvNodeInterface int2 = UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().loadById(signalFlow.getInterface2Id());
					
					if(int1 != null && int2 != null)
					{
				
						LambdaRouteHop hop = 
								UcmdbServiceProvider.getInstance().getLambdaRouteHopService().findByKey1Key2AndNodeId(int1.getKey(), int2.getKey(), nodeId);

						try
						{
							if (hop == null)
								continue;
							LambdaRoute serverLambdaRoute = versionService.getLambdaRoute(versionId, hop.getLambdaRouteId());
							UcmdbServiceProvider.getInstance().getLambdaRouteService().deleteLambdaRoute(serverLambdaRoute, versionId, true);
						}
						
						catch(UcmdbException e)
						{
								getLogger().error(e.getMessage(), e);
						}

					UcmdbServiceProvider.getInstance().getSignalFlowService().delete(signalFlow);
    			}
			}
		}

	}
	}
	public Map<String, Set<NodeInterfaceInfo>> getNodePortsInfo(String versionId, String nodeId) {

		Map<String, Set<NodeInterfaceInfo>> interfacesInfo = new HashMap<String, Set<NodeInterfaceInfo>>();
		InvNetworkElement node = 
				UcmdbServiceProvider.getInstance().getInvNetworkElementService().
				findAnyMatching(QInvNetworkElement.invNetworkElement.versionId.eq(versionId)
				.and(QInvNetworkElement.invNetworkElement.id.eq(nodeId)))
				.stream().findFirst().orElse(null);
			
		if (node != null) {
			if (UcmdbServiceProvider.getInstance().getNodeInterfaceService().findByTelecomNodeIdAndVersionId(node.getId(), versionId) == null) return null;
			getNodeInterfacesLinkAndTunnel(versionId, node, interfacesInfo); 
			getNodeLambdaInfo(versionId, node, interfacesInfo);
			getNodeSignalFlow(versionId, node, interfacesInfo); 
			getNodeCCInformation(versionId, node, interfacesInfo); 
			getReservedPortsForCircuits(versionId, nodeId, interfacesInfo); 
			getDDFPortOnNode(versionId, node, interfacesInfo); 
			getNodeIpData(versionId, node, interfacesInfo); 
			getNodeOspConnection(versionId, node, interfacesInfo);
			getNodeIpDataV6(versionId, node, interfacesInfo); 
			getNodeLinkLocalAddress(versionId, node, interfacesInfo); 
		}
		return interfacesInfo;

	}

	private void getNodeLinkLocalAddress(String versionId, InvNetworkElement node,
			Map<String, Set<NodeInterfaceInfo>> interfacesInfo) {
		for (NodeInterface interfaceBean : findByTelecomNodeIdAndVersionId(node.getId(), versionId)) {
			if (interfaceBean.getLinkLocalAddress() != null) {
				String key = getKey(interfaceBean);
				Set<NodeInterfaceInfo> infoInterfaces = interfacesInfo.get(key);
				if (infoInterfaces == null) {
					infoInterfaces = new HashSet<NodeInterfaceInfo>();
					interfacesInfo.put(key, infoInterfaces);
				}
				IPDataV6 ipData = UcmdbServiceProvider.getInstance().getIpDataV6Service()
						.loadById(interfaceBean.getLinkLocalAddress());
				infoInterfaces.add(new NodeInterfaceInfo(INFOTYPE.LinkLocal, ipData));
			}
		}

	}

	
	private void getNodeIpDataV6(String versionId, InvNetworkElement node, Map<String, Set<NodeInterfaceInfo>> interfacesInfo) {
		for (NodeInterface interfaceBean : findByTelecomNodeIdAndVersionId(node.getId(), versionId))
		{
			if(interfaceBean.getIpDataV6() != null)
			{
				String key = getKey(interfaceBean);
				Set<NodeInterfaceInfo> infoInterfaces = interfacesInfo.get(key);
				if(infoInterfaces == null)
				{
					infoInterfaces = new HashSet<NodeInterfaceInfo>();
					interfacesInfo.put(key, infoInterfaces);
				}
				infoInterfaces.add(new NodeInterfaceInfo(INFOTYPE.IPDataV6, interfaceBean.getIpDataV6()));
			}
		}
	}

	@ToBeImplemented
	private void getNodeOspConnection(String versionId, InvNetworkElement node,
			Map<String, Set<NodeInterfaceInfo>> interfacesInfo) {
		// TODO Auto-generated method stub
		for (NodeInterface interfaceBean : findByTelecomNodeIdAndVersionId(node.getId(), versionId))
		{
			String key = getKey(interfaceBean);
			if(interfaceBean.getBackConnection() != null)
			{
				Set<NodeInterfaceInfo> infoInterfaces = interfacesInfo.get(key);
				if(infoInterfaces == null)
				{
					infoInterfaces = new HashSet<NodeInterfaceInfo>();
					interfacesInfo.put(key, infoInterfaces);
				}
				String description = null;
				try
				{
					description = versionService.getOspConnectionElementDescirption(versionId, interfaceBean.getBackConnectionId());
				}
				catch(UcmdbException e)
				{
					getLogger().error(e.getMessage(), e);
				}
				
				infoInterfaces.add(new NodeInterfaceInfo(INFOTYPE.OSPConnection, description));
			}
			
			if(interfaceBean.getFrontConnection() != null)
			{
				Set<NodeInterfaceInfo> infoInterfaces = interfacesInfo.get(key);
				if(infoInterfaces == null)
				{
					infoInterfaces = new HashSet<NodeInterfaceInfo>();
					interfacesInfo.put(key, infoInterfaces);
				}
				
				String description = null;
				try
				{
					description = versionService.getOspConnectionElementDescirption(versionId, interfaceBean.getFrontConnectionId());
				}
				catch(UcmdbException e)
				{
					getLogger().error(e.getMessage(), e);
				}
				
				infoInterfaces.add(new NodeInterfaceInfo(INFOTYPE.OSPConnection, description));
			}
		}

	}

	@ToBeImplemented
	private void getNodeIpData(String versionId, InvNetworkElement node, Map<String, Set<NodeInterfaceInfo>> interfacesInfo) {
		
		for (NodeInterface interfaceBean : findByTelecomNodeIdAndVersionId(node.getId(), versionId))
		{
			if(interfaceBean.getIpData() != null)
			{
				String key = getKey(interfaceBean);
				Set<NodeInterfaceInfo> infoInterfaces = interfacesInfo.get(key);
				if(infoInterfaces == null)
				{
					infoInterfaces = new HashSet<NodeInterfaceInfo>();
					interfacesInfo.put(key, infoInterfaces);
				}
				infoInterfaces.add(new NodeInterfaceInfo(INFOTYPE.IPData, interfaceBean.getIpData()));
			}
		}
	}

	private void getDDFPortOnNode(String versionId, InvNetworkElement node, Map<String, Set<NodeInterfaceInfo>> interfacesInfo) {
		List<DdfPort> ddfports = ddfPortService.getByGsmDfd(node.getId(), node.getSiteId(), versionId);

		for (DdfPort port : ddfports)
		{
				Set<NodeInterfaceInfo> infoInterfaces = interfacesInfo.get(port.getNodeInterface());
				if(infoInterfaces == null)
				{
					infoInterfaces = new HashSet<NodeInterfaceInfo>();
					interfacesInfo.put(port.getNodeInterface(), infoInterfaces);
				}
				infoInterfaces.add(new NodeInterfaceInfo(INFOTYPE.DfdPORT, port));
		}
	}
	
	private void getReservedPortsForCircuits(String versionId, String nodeId,
			Map<String, Set<NodeInterfaceInfo>> interfacesInfo) {
		
		Map<String, Set<CircuitTraffic>> map = versionService.getReservedInterfacesForCircuits(versionId, nodeId);
		
		for (Entry<String, Set<CircuitTraffic>> o : map.entrySet())
		{
			Set<NodeInterfaceInfo> value = new HashSet<NodeInterfaceInfo>();
			
			for (CircuitTraffic ct : o.getValue())
			{
				if(ct.getNodeId().equals(nodeId))
				{
					value.add(new NodeInterfaceInfo(INFOTYPE.CircuitIn, ct));
				}
				else if(ct.getParentTelecomComponent().equals(nodeId))
				{
					value.add(new NodeInterfaceInfo(INFOTYPE.CircuitOut, ((CircuitTraffic) ct)));
				}
			}
			
			String startKey = o.getKey();
			Set<NodeInterfaceInfo> circuits = interfacesInfo.get(startKey);
			if(circuits == null)
			{
				circuits = new HashSet<NodeInterfaceInfo>();
				interfacesInfo.put(startKey, circuits);
			}
			
			circuits.addAll(value);
		}
		
	}


	private void getNodeCCInformation(String versionId, InvNetworkElement node,
			Map<String, Set<NodeInterfaceInfo>> interfacesInfo) {
	
		for (CCInformation ccinfo : ccInformationService.findByNodeIdAndVersionId(node.getId(), versionId)) 
		{
			if(ccinfo.getNodeId().equals(node.getId()))
			{
				String startKey = ccinfo.getCc1();
				Set<NodeInterfaceInfo> infoLambdas = interfacesInfo.get(startKey);
				if(infoLambdas == null)
				{
					infoLambdas = new HashSet<NodeInterfaceInfo>();
					interfacesInfo.put(startKey, infoLambdas);
				}
				infoLambdas.add(new NodeInterfaceInfo(INFOTYPE.CCInformation, ccinfo));
				String endKey = ccinfo.getCc2();
				Set<NodeInterfaceInfo> infoLambdas2 = interfacesInfo.get(endKey);
				if(infoLambdas2 == null)
				{
					infoLambdas2 = new HashSet<NodeInterfaceInfo>();
					interfacesInfo.put(endKey, infoLambdas2);
				}
				infoLambdas2.add(new NodeInterfaceInfo(INFOTYPE.CCInformation, ccinfo));
			}
		}

	}


	private void getNodeSignalFlow(String versionId, InvNetworkElement node, Map<String, Set<NodeInterfaceInfo>> interfacesInfo) {
		if(UcmdbServiceProvider.getInstance().getWdmService().getRepository().findById(node.getId()) != null)
		{
			for (SignalFlow sf : UcmdbServiceProvider.getInstance().getSignalFlowService().findAllByNodeIdAndVersionId(node.getId(), versionId).values())
			{

					NodeInterface interfaceBean1 = loadById(sf.getInterface1Id());
					NodeInterface interfaceBean2 = loadById(sf.getInterface2Id());
					
					if(interfaceBean1 != null && interfaceBean2 != null)
					{
						String startKey = getKey(interfaceBean1);
						String endKey = getKey(interfaceBean2);
						
						Set<NodeInterfaceInfo> infoLambdas = interfacesInfo.get(startKey);
						if(infoLambdas == null)
						{
							infoLambdas = new HashSet<NodeInterfaceInfo>();
							interfacesInfo.put(startKey, infoLambdas);
						}
						if(sf.getDescription() == null)
							sf.setDescription(startKey + "_" + endKey);
						infoLambdas.add(new NodeInterfaceInfo(INFOTYPE.SignalFlow, sf));
						
						Set<NodeInterfaceInfo> infoLambdas2 = interfacesInfo.get(endKey);
						if(infoLambdas2 == null)
						{
							infoLambdas2 = new HashSet<NodeInterfaceInfo>();
							interfacesInfo.put(endKey, infoLambdas2);
						}
						if(sf.getDescription() == null)
							sf.setDescription(startKey + "_" + endKey);
						infoLambdas2.add(new NodeInterfaceInfo(INFOTYPE.SignalFlow, sf));
					}
//				}
			}
		}
	}

	private void getNodeLambdaInfo(String versionId, InvNetworkElement node, Map<String, Set<NodeInterfaceInfo>> interfacesInfo) {

			for (LambdaRouteHop hop : UcmdbServiceProvider.getInstance().getLambdaRouteHopService().findByNodeId(node.getId()))
			{
		
					String startInterfaceKey = hop.getInterface1Key();

						Set<NodeInterfaceInfo> infos = interfacesInfo.get(startInterfaceKey);
						if(infos == null)
						{
							infos = new HashSet<NodeInterfaceInfo>();
							interfacesInfo.put(startInterfaceKey, infos);
						}
						boolean exist = false;
						for (NodeInterfaceInfo info : infos)
						{
							if(info.getInfo() instanceof LambdaRoute)
							{
								if(((LambdaRoute) info.getInfo()).getId().equals(hop.getLambdaRouteId()))
								{
									exist = true;
									break;
								}
							}
						}
						if(!exist)
							infos.add(new NodeInterfaceInfo(INFOTYPE.ProvisionedLamdda, 
									UcmdbServiceProvider.getInstance().getLambdaRouteService().loadById(hop.getLambdaRouteId())));

					String endInterfaceKey = hop.getInterface2Key();

						infos = interfacesInfo.get(endInterfaceKey);
						if(infos == null)
						{
							infos = new HashSet<NodeInterfaceInfo>();
							interfacesInfo.put(endInterfaceKey, infos);
						}
						exist = false;
						for (NodeInterfaceInfo info : infos)
						{
							if(info.getInfo() instanceof LambdaRoute)
							{
								if(((LambdaRoute) info.getInfo()).getId().equals(hop.getLambdaRouteId()))
								{
									exist = true;
									break;
								}
							}
						}
						if(!exist)
							infos.add(new NodeInterfaceInfo(INFOTYPE.ProvisionedLamdda, 
									UcmdbServiceProvider.getInstance().getLambdaRouteService().loadById(hop.getLambdaRouteId())));
//					}
				}
//			}
//		}
		
		for (LambdaService lambdaService : UcmdbServiceProvider.getInstance().getLambdaServiceService().findByStartNodeIdOrEndNodeIdAndVersionId(node.getId(), node.getId(), versionId))//getAllServices(versionId))
		{
			if(lambdaService.getStartNodeId().equals(node.getId()))
			{
				String startKey = lambdaService.getStartInterface();
				Set<NodeInterfaceInfo> infoLambdas1 = interfacesInfo.get(startKey);
				if(infoLambdas1 == null)
				{
					infoLambdas1 = new HashSet<NodeInterfaceInfo>();
					interfacesInfo.put(startKey, infoLambdas1);
				}
				infoLambdas1.add(new NodeInterfaceInfo(INFOTYPE.Service, lambdaService));
				// startInterclient
				if(lambdaService.getStartInterClient() != null)
				{
					startKey = lambdaService.getStartInterClient();
					Set<NodeInterfaceInfo> infoLambdas2 = interfacesInfo.get(startKey);
					if(infoLambdas2 == null)
					{
						infoLambdas2 = new HashSet<NodeInterfaceInfo>();
						interfacesInfo.put(startKey, infoLambdas2);
					}
					infoLambdas2.add(new NodeInterfaceInfo(INFOTYPE.Service, lambdaService));
				}
				// startInterLine
				if(lambdaService.getStartInterLine() != null)
				{
					startKey = lambdaService.getStartInterLine();
					Set<NodeInterfaceInfo> infoLambdas3 = interfacesInfo.get(startKey);
					if(infoLambdas3 == null)
					{
						infoLambdas3 = new HashSet<NodeInterfaceInfo>();
						interfacesInfo.put(startKey, infoLambdas3);
					}
					infoLambdas3.add(new NodeInterfaceInfo(INFOTYPE.Service, lambdaService));
				}
			}
			
			if(lambdaService.getEndNodeId().equals(node.getId()))
			{
				String endKey = lambdaService.getEndInterface();
				Set<NodeInterfaceInfo> infoLambdas1 = interfacesInfo.get(endKey);
				if(infoLambdas1 == null)
				{
					infoLambdas1 = new HashSet<NodeInterfaceInfo>();
					interfacesInfo.put(endKey, infoLambdas1);
				}
				infoLambdas1.add(new NodeInterfaceInfo(INFOTYPE.Service, lambdaService));
				// endInterClient
				if(lambdaService.getEndInterClient() != null)
				{
					endKey = lambdaService.getEndInterClient();
					Set<NodeInterfaceInfo> infoLambdas2 = interfacesInfo.get(endKey);
					if(infoLambdas2 == null)
					{
						infoLambdas2 = new HashSet<NodeInterfaceInfo>();
						interfacesInfo.put(endKey, infoLambdas2);
					}
					infoLambdas2.add(new NodeInterfaceInfo(INFOTYPE.Service, lambdaService));
				}
				// endInterline
				if(lambdaService.getEndInterLine() != null)
				{
					endKey = lambdaService.getEndInterLine();
					Set<NodeInterfaceInfo> infoLambdas3 = interfacesInfo.get(endKey);
					if(infoLambdas3 == null)
					{
						infoLambdas3 = new HashSet<NodeInterfaceInfo>();
						interfacesInfo.put(endKey, infoLambdas3);
					}
					infoLambdas3.add(new NodeInterfaceInfo(INFOTYPE.Service, lambdaService));
				}
			}
//		}
		}

	}

	
	private void getNodeInterfacesLinkAndTunnel(String versionId, InvNetworkElement node,
			Map<String, Set<NodeInterfaceInfo>> interfacesInfo) {
		if (node == null) return;
		for (NodeInterface interfaceBean : findByTelecomNodeIdAndVersionId(node.getId(), versionId))//getPhyInfoService().getNodeInterfacesList(node))
		{
			String key = getKey(interfaceBean);
			if(interfaceBean.hasConnection())
			{
				for (String trlinkId : interfaceBean.getTrlinkIds())
				{
					TransmissionLink linkBean = UcmdbServiceProvider.getInstance().getTransmissionLinkService().getRepository().findById(trlinkId).orElse(null);//getTrLink(versionId, trlinkId);
					if(linkBean != null)
					{
						Set<NodeInterfaceInfo> infos = interfacesInfo.get(key);
						if(infos == null)
						{
							infos = new HashSet<NodeInterfaceInfo>();
							interfacesInfo.put(key, infos);
						}
						infos.add(new NodeInterfaceInfo(INFOTYPE.TrLink, linkBean));
						
						for (TrafficUnit traffic : trafficUnitService.findByTransmissionLinkId(trlinkId) )//linkBean.getTrafficUnitTreeMap().values())
						{
							if(!(traffic.isUsedByEthernet() || traffic.isDefected()))
							{
								infos.add(new NodeInterfaceInfo(INFOTYPE.Traffics, traffic.getTrafficName()));
							}
						}
					}
				}
			}
			if(interfaceBean.getId() != null)
			{
				
				//TODO
//				Set<LogicalCircuit> logicaCircuits = getVersionRegistry().getInterfacesLogicalCircuitMapSetRepository().get(versionId, interfaceBean.getId());
//				if(logicaCircuits != null)
//				{
//					Set<NodeInterfaceInfo> infos = interfacesInfo.get(interfaceBean.getKey());
//					if(infos == null)
//					{
//						infos = new HashSet<NodeInterfaceInfo>();
//						interfacesInfo.put(interfaceBean.getKey(), infos);
//					}
//					infos.add(new NodeInterfaceInfo(INFOTYPE.LogicalCircuit, logicaCircuits));
//				}
//				if(interfaceBean.getSubInterfaces() != null)
//				{
//					for (SubInterface subInterface : interfaceBean.getSubInterfaces())
//					{
//						logicaCircuits = getVersionRegistry().getInterfacesLogicalCircuitMapSetRepository().get(versionId, subInterface.getId());
//						if(logicaCircuits != null)
//						{
//							Set<NodeInterfaceInfo> infos = interfacesInfo.get(interfaceBean.getKey());
//							if(infos == null)
//							{
//								infos = new HashSet<NodeInterfaceInfo>();
//								interfacesInfo.put(interfaceBean.getKey(), infos);
//							}
//							infos.add(new NodeInterfaceInfo(INFOTYPE.LogicalCircuit, logicaCircuits));
//						}
//					}
//				}
				
				Collection<ElementAdditionalInfo> info = elementAdditionalInfoService.getElementAdditionalInfo(versionId, interfaceBean.getId());//getElementAdditionalInfo(versionId, interfaceBean.getId());
				
				if(info != null && !info.isEmpty())
				{
					if(info.stream().filter(o -> o.getValue() != null && !o.getValue().trim().isEmpty()).findFirst().isPresent())
					{
						Set<NodeInterfaceInfo> infos = interfacesInfo.get(key);
						if(infos == null)
						{
							infos = new HashSet<NodeInterfaceInfo>();
							interfacesInfo.put(key, infos);
						}
						infos.add(new NodeInterfaceInfo(INFOTYPE.AddditionalInfo, "Port has csutomized configuration"));
					}
				}
			}
		}
	
	}

	
	public List<NodeInterface> checkPortsToDelete(InvNode clientNode, TelecomNodePhyInfoDTO phyInfoImpl,
			String versionId, Map<String, Set<NodeInterfaceInfo>> interfacesOldInfo) throws UcmdbException {
	
		List<NodeInterface> oldInterfaces = new ArrayList<>(findByTelecomNodeIdAndVersionId(clientNode.getId(), versionId));
		List<NodeInterfaceBean> newInterfaces = new ArrayList<>(phyInfoImpl.getNodeInterfacesList());
		
		List<NodeInterface> interfacesToDelete = new ArrayList<NodeInterface>();
		for (NodeInterface oldInterface : oldInterfaces)
		{
			boolean found = false;
			if(oldInterface.getId() != null)
				for (NodeInterfaceBean newInterface : newInterfaces)
				{
					if(newInterface.getId() != null)
						if(newInterface.getId().compareTo(oldInterface.getId()) == 0)
						{
							found = true;
							break;
						}
				}
			// remove Ports
			if(!found)
			{
				// Check if interface is already connected to another interface
				String message = checkInterfacesInfo(oldInterface,clientNode ,interfacesOldInfo);
				if(!message.isEmpty())
				{
					UcmdbException e = new UcmdbException(message);
					e.setCat(Category.TRANS_LINK_ALREADY_CONNECT);
					throw e;
				}
				interfacesToDelete.add(oldInterface);
			}
			
		}
		return interfacesToDelete;
	}

	@ToBeImplemented
	public void checkNodeInterfaceStatus(Collection<NodeInterfaceBean> nodeInterfacesList) {
		// TODO Auto-generated method stub

	}

	public List<NodeInterfaceBean> getNodeInterfacesList(InvNetworkElement clientNode) {
		List<NodeInterfaceBean> interfaceBeans = new ArrayList<NodeInterfaceBean>();
		for (NodeInterface nodeInterfaceBean : findNodeInterfaces(clientNode)) {

			NodeBoard bb = UcmdbServiceProvider.getInstance().getNodeBoardService()
					.loadById(nodeInterfaceBean.getNodeBoardId());
			if (bb != null) {
				NodeInterfaceBean newNodeInterfaceBean = new NodeInterfaceBean(new BoardBean(clientNode, bb),
						nodeInterfaceBean.getInterfaceIndex(), getInterfaceType(nodeInterfaceBean));
				newNodeInterfaceBean.setSfpDescription(nodeInterfaceBean.getSfpDescription());
				newNodeInterfaceBean.setIndexOnBoard(nodeInterfaceBean.getInterfaceIndex());
				interfaceBeans.add(newNodeInterfaceBean);
			}

		}
		return interfaceBeans;
	}

	@ToBeImplemented
	// To be Implemented By Bessem
	public List<NodeInterfaceBean> getNodeInterfacesList(TelecomNodeBean<?> clientNode) {
		List<NodeInterfaceBean> interfaceBeans = new ArrayList<NodeInterfaceBean>();
		// for (NodeInterface nodeInterfaceBean : findNodeInterfaces(clientNode)) {
		//
		// NodeBoard bb = UcmdbServiceProvider.getInstance().getNodeBoardService()
		// .loadById(nodeInterfaceBean.getNodeBoardId());
		// if (bb != null) {
		// NodeInterfaceBean newNodeInterfaceBean = new NodeInterfaceBean(new
		// BoardBean(clientNode, bb),
		// nodeInterfaceBean.getInterfaceIndex(), getInterfaceType(nodeInterfaceBean));
		// newNodeInterfaceBean.setSfpDescription(nodeInterfaceBean.getSfpdescription());
		// newNodeInterfaceBean.setIndexOnBoard(nodeInterfaceBean.getInterfaceIndex());
		// interfaceBeans.add(newNodeInterfaceBean);
		// }
		//
		// }
		return interfaceBeans;
	}

	private NodeInterfaceType getInterfaceType(NodeInterface nodeInterface) {

		NodeInterfaceType interfaceType = nodeInterface.getInterfaceType();
		if (interfaceType != null)
			return interfaceType;

		return NodeInterfaceType.UNKNOWN;
	}

	@ToBeImplemented(by = "Bessem", comment = "need to be revied , may we need ti include not saved interfaces")
	private Collection<NodeInterface> findNodeInterfaces(InvNetworkElement clientNode) {
		List<NodeInterface> interfaces = new ArrayList<NodeInterface>();
		interfaces.addAll(getRepository().findPortsByNodeId(clientNode.getId(), clientNode.getVersionId()));
		return interfaces;
	}
	
	@ToBeImplemented(by = "Bessem", comment = "need to be revied , may we need ti include not saved interfaces")
	private Collection<NodeInterface> findNodeInterfaces(InvNode clientNode) {
		List<NodeInterface> interfaces = new ArrayList<NodeInterface>();
		interfaces.addAll(getRepository().findPortsByNodeId(clientNode.getId(), clientNode.getVersionId()));
		return interfaces;
	}
	
	@ToBeImplemented(by = "abada", comment = "need to be revied , may we need ti include not saved interfaces")
	public List<NodeInterface> findNodeInterfaces(String nodeId ,String versionId) {
		List<NodeInterface> interfaces = new ArrayList<NodeInterface>();
		interfaces.addAll(getRepository().findPortsByNodeId(nodeId, versionId));
		return interfaces;
	}
	
	@ToBeImplemented
	public VirtualInterface getManagementInterface1(InvNode telNode) {
		// TODO Auto-generated method stub
		return null;
	}


	@ToBeImplemented
	private void removeNodeInterface(String nodeId, NodeInterfaceBean interfaceNode, String versionId,
			boolean removeFromBoard) throws UcmdbException {
		historyDeletedItemService.considerItem(interfaceNode.getNodeInterface());
		warehouseHistoryTrackerService.considerItem(interfaceNode.getNodeInterface());

		// if(interfaceNode.isTransceiver())
		// decomissionedItemService.considerDeleteNode(interfaceNode, versionId); to be
		// done later
		// deleteService.considerDeleteTransciever(versionId, nodeId,
		// interfaceNode.getNodeInterface());

		/*
		 * deleteService.removeSubInterfaces(nodeId, interfaceNode.getNodeInterface(),
		 * versionId); mon3.stop();
		 * 
		 * Monitor mon4 = MonitorFactory.start(
		 * "PhysicalConfigurationManager.removeNodeInterface.removeServiceInstanceInterfaces"
		 * ); removeServiceInstanceInterfaces(nodeId,
		 * interfaceNode.getServiceInstances(), versionService); mon4.stop();
		 * 
		 * Monitor mon5 = MonitorFactory.start(
		 * "PhysicalConfigurationManager.removeNodeInterface.getOspConnectionByElementId"
		 * ); List<OspConnection> connections =
		 * versionService.getOspConnectionByElementId(versionId, getPortKey(nodeId,
		 * interfaceNode, "", versionId)); mon5.stop();
		 * 
		 * if(connections != null && !connections.isEmpty()) { Monitor mon6 =
		 * MonitorFactory.start(
		 * "PhysicalConfigurationManager.removeNodeInterface.deleteOspConnection"); for
		 * (OspConnection connection : connections)
		 * portsManager.deleteOspConnection(connection.getId(), isAutoImporter
		 * false,versionId); mon6.stop(); }
		 * 
		 * if(interfaceNode.getIpData() != null ||interfaceNode.getIpDataV6() != null ||
		 * interfaceNode.getLinkLocalAddress() != null) { Monitor mon7 =
		 * MonitorFactory.start(
		 * "PhysicalConfigurationManager.removeNodeInterface.deleteIpNode");
		 * ipAddressingService.deleteIpNode(interfaceNode.getId(), versionId);
		 * mon7.stop(); }
		 * 
		 * if(isSyncVersion) { Monitor mon8 = MonitorFactory.start(
		 * "PhysicalConfigurationManager.removeNodeInterface.deleteRelatedObjectsToNodeInterface"
		 * ); boolean result = deleteRelatedObjectsToNodeInterface(nodeId,
		 * interfaceNode, versionId, versionService); mon8.stop(); if(!result) throw new
		 * NptException("Cannot delete interface : " + interfaceNode.toString()); }
		 * 
		 * if(interfaceNode.getId() != null) {
		 * if(interfaceNode.getNodeInterface().getNodeBoardId() != null &&
		 * removeFromBoard) { Monitor mon9 = MonitorFactory.start(
		 * "PhysicalConfigurationManager.removeNodeInterface.newBoards"); BoardBean bb =
		 * new BoardBean(telNode, interfaceNode.getCabinet(), interfaceNode.getShelf(),
		 * interfaceNode.getSlot(), interfaceNode.getIndexOnSlot(), null, null, null);
		 * BoardBean brd = nodeBoards.get(bb.getKey()); mon9.stop(); if(brd == null)
		 * return; Monitor mon10 = MonitorFactory.start(
		 * "PhysicalConfigurationManager.removeNodeInterface.getNodeInterfaces().remove"
		 * );
		 * brd.getNptView().getNodeInterfaces().remove(interfaceNode.getNodeInterface())
		 * ; mon10.stop(); if(brd != null && brd.getNptView().getSlotId() != null) {
		 * Monitor mon11 = MonitorFactory.start(
		 * "PhysicalConfigurationManager.removeNodeInterface.nodeSlots.get"); NodeSlot
		 * slot = nodeSlots.get(brd.getNptView().getSlotId()); mon11.stop(); if(slot !=
		 * null) { Monitor mon12 = MonitorFactory.start(
		 * "PhysicalConfigurationManager.removeNodeInterface.addNodeSlot"); //
		 * addPersister.addNodeSlot(slot); TelecomNodeBean<?> nodeBean =
		 * NepServices.getVersionService().getTelecomNode(versionId,slot.getNodeId());
		 * VersionUpdateManager.getInstance().addNodeSlot(versionId, slot, nodeBean);
		 * mon12.stop(); } } }
		 * 
		 * try { Monitor mon13 = MonitorFactory.start(
		 * "PhysicalConfigurationManager.removeNodeInterface.deleteIpInterfaceProtocolByInterfaceId"
		 * ); ipAddressingService.deleteIpInterfaceProtocolByInterfaceId(nodeId,
		 * interfaceNode.getId(), versionId); mon13.stop(); } catch(NptException e) {
		 * log.error(e.getMessage()); }
		 * 
		 * Monitor mon14 = MonitorFactory.start(
		 * "PhysicalConfigurationManager.removeNodeInterface.deleteElementAdditionalInfo"
		 * ); AdditionalInfoManager.getInstance().deleteElementAdditionalInfo(
		 * interfaceNode, versionId); mon14.stop();
		 * 
		 * Monitor mon15 = MonitorFactory.start(
		 * "PhysicalConfigurationManager.removeNodeInterface.addPErs.remove");
		 * getAddPersister().removeNodeInterface(interfaceNode.getId()); mon15.stop();
		 * 
		 * Monitor mon16 = MonitorFactory.start(
		 * "PhysicalConfigurationManager.removeNodeInterface.deletePers.add");
		 * getDeletePersister().addNodeInterface(interfaceNode.getNodeInterface());
		 * mon16.stop(); try { Monitor mon17 = MonitorFactory.start(
		 * "PhysicalConfigurationManager.removeNodeInterface.deleteLogicalCircuitForInterface"
		 * ); deleteLogicalCircuitForInterface(versionId, versionService,
		 * interfaceNode.getId()); mon17.stop(); }catch(Exception e) {
		 * e.printStackTrace(); } Monitor mon18 = MonitorFactory.start(
		 * "PhysicalConfigurationManager.removeNodeInterface.vm.deleteNodeInterfaceBean"
		 * ); VersionUpdateManager.getInstance().deleteNodeInterfaceBean(versionId,
		 * interfaceNode.getId()); mon18.stop();
		 */

	}

	public NodeInterface saveForTrLink(InvNodeInterface invNodeInterface) {
		NodeInterface nodeInterface;
		if(invNodeInterface.getNodeInterfaceId()!=null)
		 nodeInterface = loadById(invNodeInterface.getNodeInterfaceId());
		else {
			nodeInterface=InvNodeInterface.toNodeInterface(invNodeInterface);
			nodeInterface.setId(getIdStatic());
		}
		nodeInterface.setTrLinkId(invNodeInterface.getTrLinkId());
		nodeInterface.setNodeState(InterfaceState.UP);
	return 	save(nodeInterface);

	}

	@ToBeImplemented
	public Set<NodeInterfaceType> getTechnologies(String nodeInterfaceId) {
		return new HashSet<NodeInterfaceType>();
	}

	public Map<String, NodeInterfaceBean> getAllInterfacesMap(String nodeId, PossibleNodeType nodeType,
			String versionId) {

		Map<String, NodeInterfaceBean> allinterfaces = new HashMap<String, NodeInterfaceBean>();
		InvNode networkElement = UcmdbServiceProvider.getInstance().getVersionService()
				.findByNodeIdAndNodeTypeAndVersionId(nodeId, nodeType, versionId);
		Map<String, NodeCabinet> nodeCabinets = UcmdbServiceProvider.getInstance().getNodeCabinetService()
				.findByNodeId(nodeId, versionId).stream()
				.collect(Collectors.toMap(NodeCabinet::getId, Function.identity()));
		Map<String, NodeShelf> nodeShelfs = UcmdbServiceProvider.getInstance().getNodeShelfService()
				.findByNodeIdAndNodeTypeAndVersionId(nodeId, nodeType, versionId).stream()
				.collect(Collectors.toMap(NodeShelf::getId, Function.identity()));
		Map<String, NodeSlot> slotsMap = UcmdbServiceProvider.getInstance().getNodeSlotService()
				.findByNodeIdAndNodeTypeAndVersionId(nodeId, nodeType, versionId).stream()
				.collect(Collectors.toMap(NodeSlot::getId, Function.identity()));

		UcmdbServiceProvider.getInstance().getInvBoardService().findAnyMatching(QInvBoard.invBoard.nodeId.eq(nodeId));
		ProcessingBoardMappingSet boardMappingSet=versionService.getProcessingBoardMappingSet(networkElement.getTypeModel());
		for (NodeBoard board : UcmdbServiceProvider.getInstance().getNodeBoardService().findByNodeId(nodeId, versionId)
				.values()) {

			NodeSlot nodeSlot = slotsMap.get(board.getSlotId());
			NodeShelf shelf = nodeShelfs.get(nodeSlot.getShelf());
			NodeCabinet cabinet = nodeCabinets.get(shelf.getCabinet());
			
			getLogger().info(" board index : " + cabinet.getCabinetIndex() + "/" + shelf.getShelfIndex() + "/"
					+ nodeSlot.getSlotIndex() + "/" + board.getBoardIndexOnSlot());
			
			List<BoardTypePort> boardTypePorts = UcmdbServiceProvider.getInstance().getBoardTypePortService()
					.findByBoardTypeCode(board.getBoardTypeCode());
			Collection<NodeInterfaceBean> boardInterfaces = buildNodeInterfaces(networkElement, board, nodeSlot, shelf,
					cabinet,boardMappingSet);

			for (NodeInterfaceBean boardInterface : boardInterfaces) {
				boardInterface.setBoardTypePorts(boardTypePorts);
				boardInterface.setNode(networkElement);
				BoardBean boardBean = new BoardBean(networkElement, board);
				boardBean.setCabinet(cabinet.getCabinetIndex());
				boardBean.setShelf(shelf.getShelfIndex());
				boardBean.setSlot(nodeSlot.getSlotIndex());
				boardInterface.setBoardBean(boardBean);
				allinterfaces.put(boardInterface.getKey(), boardInterface);
			}
		}

		return allinterfaces;
	}

	public BoardTypePort getBoardTypePort(NodeInterfaceBean nodeInterfaceBean) {
		List<BoardTypePort> ports = nodeInterfaceBean.getBoardTypePorts();
		if (ports != null) {
			for (BoardTypePort boardporttype : ports) {
				if (boardporttype.getPortIndex() == nodeInterfaceBean.getIndexOnBoard()) {
					return boardporttype;
				}
			}
		}
		return null;
	}

	@ToBeImplemented
	public boolean isNodeInterfaceCompatibleWithWDM(NodeInterfaceBean nodeinterface) {
		// TODO Auto-generated method stub
		return false;

		/**
		 * 
		 * 
		 * Iterable<WDMLinkPortsPreferences> boardPreferences =
		 * getNetworkRegistry().getWdMLinkPortsPreferencesRepository().findAll();
		 * 
		 * if(boardPreferences.iterator().hasNext()) { BoardBean boardBean =
		 * interfaceBean.getBoardBean();
		 * 
		 * if(boardBean != null) { BoardType boardType =
		 * interfaceBean.getBoardBean().getBoardTypeCode();
		 * 
		 * if(boardType != null) { BoardLogicalRole boardLogicalRole =
		 * boardType.getLogicalRole();
		 * 
		 * if(boardLogicalRole != null) { Manufacturer manufacturerBean = null;
		 * if(interfaceBean.getNode().getCatalogType() != null) manufacturerBean =
		 * interfaceBean.getNode().getCatalogType().getManufacturer();
		 * 
		 * if(manufacturerBean != null) { String manufacturerName =
		 * manufacturerBean.getId();
		 * 
		 * if(manufacturerName != null) { Manufacturer manufacturer =
		 * catalogViewService.getManufacturer(manufacturerName);
		 * 
		 * if(manufacturer != null) { PortType port =
		 * getInterfaceType(interfaceBean).getPortType();
		 * 
		 * if(port != null) { for (WDMLinkPortsPreferences preference :
		 * getNetworkRegistry().getWdMLinkPortsPreferencesRepository().findAll()) {
		 * if(preference.getManufacturer().getId().equals(manufacturer.getId())) {
		 * if(preference.getBoardRole().equals(boardLogicalRole)) {
		 * if(preference.getPortType().equals(port)) return true; } } } } } } } }
		 * 
		 * } } }
		 * 
		 * return false;
		 * 
		 */
	}

	/**
	 * @param nodeInterface
	 * @return the reason to not delete interfaceBean
	 */
	@ToBeImplemented
	public String checkInterfacesInfo(NodeInterface nodeInterface, InvNode clientNode, Map<String, Set<NodeInterfaceInfo>> interfacesOldInfo) {

		StringBuffer message = new StringBuffer();
		
		Set<NodeInterfaceInfo> infos = interfacesOldInfo.get(getKey(nodeInterface));
		
		if(infos != null) //&& mappingInterfaces.get(interfaceBean.getKey()) == null)
		{
			for (NodeInterfaceInfo info : infos)
			{
				if(!info.canBeWithoutBoard() && info.getType() != INFOTYPE.LogicalCircuit)
				{
//					if(info.getType() == INFOTYPE.SignalFlow)
//					{
//						boolean found = false;
//						SignalFlow flow = (SignalFlow) info.getInfo();
//						
//						if(clientNode != null)
//							
////							for (SignalFlow signalFlow : ((InvWdm) clientNode).getSignalFlows().values())
////							{
//						
//								if(signalFlow.getId().equals(flow.getId()))
//								{
//									found = true;
//									break;
//								}
////							}
//						if(!found)
//							continue;
//					}
					
					if(info.getType() != INFOTYPE.IPData && info.getType() != INFOTYPE.IPDataV6 && info.getType() != INFOTYPE.LinkLocal)
					{
						message.append(info.getType()+ " ");
						message.append(info.toString() + "\n");
					}
				}
			}
		}
		if(message.length() > 0)
			return "Cannot delete the interface: \n" + nodeInterface.getIndex() + " for Node: "+ clientNode.getName() +" .This Interface has: "+ message.toString();
		return "";
	}

	public NodeInterface getNodeInterface(String nodeId, PossibleNodeType nodeType, String description,
			String versionId) {
		Collection<NodeInterface> interfaces = findNodeInterfaceByNodeIdAndVersionId(nodeId, versionId);

		for (NodeInterface interfaceBean : interfaces)
			if (interfaceBean.getInterfaceName() != null && description != null
					&& interfaceBean.getInterfaceName().equals(description))
				return interfaceBean;

		int cabinet = getCabinetIndex(nodeId, nodeType, description, versionId);
		int shelf = getShelfIndex(nodeId, nodeType, description, versionId);
		int slot = getSlotIndex(nodeId, nodeType, description, versionId);
		int board = getBoardIndex(nodeId, nodeType, description, versionId);

		List<NodeBoard> nbs = UcmdbServiceProvider.getInstance().getNodeBoardService().findBoardsByNodeId(nodeId,
				versionId);

		Map<String, NodeBoard> map = new HashMap<>();

		for (NodeBoard nodeBoard : nbs) {
			 
			map.put(nodeId, nodeBoard);
		}

		NodeBoard b = PIUtil.getBoard(board, slot, shelf, cabinet, map); // List of Board

		int port = -1;

		String boardTypeCode = null;

		if (b != null)
			boardTypeCode = b.getBoardTypeCode();

		List<NodeInterfaceBean> nodeInterfaceBeans = new ArrayList<NodeInterfaceBean>();

		for (NodeInterface nodeInterface : interfaces) {
			NodeInterfaceBean nIB = new NodeInterfaceBean(nodeInterface.getId());
			nIB.setNodeInterface(nodeInterface);
			nodeInterfaceBeans.add(nIB);
		}

		port = getInterfaceIndex(nodeId, nodeType, description, boardTypeCode, versionId);
		return PIUtil.getNodeInterfaceBean(cabinet, shelf, slot, board, port, nodeInterfaceBeans);
	}

	public int getInterfaceIndex(String nodeId, PossibleNodeType nodeType, String interfaceDescription,
			String boardTypeCode, String versionId) {

		String inter = getIndex(nodeId, nodeType, interfaceDescription, 5, versionId);

		if (inter != null)
			try {
				return Integer.parseInt(inter);
			} catch (Exception e1) {
				try {
					BoardType boardType = UcmdbServiceProvider.getInstance().getBoardTypeService()
							.findByBoardTypeCode(boardTypeCode);
					return PIUtil.getCatalogPortIndexFromCaption(inter, boardType.getId());
				} catch (Exception e2) {
					return -1;
				}
			}
		else
			return -1;
	}

	private String getIndex(String nodeId, PossibleNodeType nodeType, String interfaceDescription, int indexType,
			String versionId) {

		int groupIndex = 0;

		switch (indexType) {
		case 1:
			groupIndex = 3;
			break;
		case 2:
			groupIndex = 5;
			break;

		default:
			groupIndex = indexType + 3;
			break;
		}

		return getGroup(nodeId, nodeType, interfaceDescription, groupIndex, versionId);
	}

	private String getGroup(String nodeId, PossibleNodeType nodeType, String interfaceDescription, int groupIndex,
			String versionId) {
		if (interfaceDescription == null || interfaceDescription.isEmpty())
			return null;
		Pattern patternMatched = Pattern.compile("(.* ){0,1}[0-9]+/[0-9]+/-{0,1}[0-9]+/[0-9]+/[0-9]+");
		if (!(patternMatched.matcher(interfaceDescription)).matches()) {
			interfaceDescription = getPortFromCaption(nodeId, nodeType, interfaceDescription, versionId);
			if (interfaceDescription == null)
				return null;
		}
		Pattern pattern1 = Pattern
				.compile("(.* ){0,1}(([0-9]+)/){0,1}(([0-9]+)/){0,1}(-{0,1}[0-9]+)/(-{0,1}[0-9]+)/([0-9]+)");
		Matcher matcher;
		if ((matcher = pattern1.matcher(interfaceDescription)).matches())
			return matcher.group(groupIndex);

		return null;
	}

	public String getPortFromCaption(String nodeId, PossibleNodeType nodeType, String portCaption, String versionId) {

		if (portCaption == null || portCaption.isEmpty())
			return null;

		InvNetworkElement invNode = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
				.findAnyMatching(QInvNetworkElement.invNetworkElement.versionId.eq(versionId)
				.and(QInvNetworkElement.invNetworkElement.id.eq(nodeId)))
				.stream().findFirst().orElse(null);

		if (invNode != null && invNode.getId() != null) {
			Collection<NodeInterfaceBean> interfaces = getNodeInterfacesList(invNode);
			if (interfaces != null) {
				for (NodeInterfaceBean nodeInterfaceBean : interfaces) {
					if (nodeInterfaceBean.getRealPortName() != null && !nodeInterfaceBean.getRealPortName().isEmpty()
							&& nodeInterfaceBean.getRealPortName().equals(portCaption))
						return nodeInterfaceBean.getKey();
				}
			}

			Integer cabinet = 1, shelf = 1, slot = null, boardIdx = 0, portIdx = null;

			String portName = null, portType = "";

			try {
				Pattern pattern1 = Pattern.compile(
						"(.* ){0,1}(([0-9]+)/([0-9]+)/){0,1}(-{0,1}[0-9]+)/((-{0,1}[0-9]+)/){0,1}([0-9]+[A-D]{0,1})");

				Matcher m = pattern1.matcher(portCaption);
				if (m.matches()) {
					cabinet = m.group(3) == null ? 1 : Integer.parseInt(m.group(3));
					shelf = m.group(4) == null ? 1 : Integer.parseInt(m.group(4));
					slot = m.group(5) == null ? -1 : Integer.parseInt(m.group(5));
					boardIdx = m.group(7) == null ? 0 : Integer.parseInt(m.group(7));
					portName = m.group(8) == null ? null : m.group(8);
					portType = m.group(1) == null ? "" : m.group(1).trim() + " ";
				} else {
					return null;
				}
			}

			catch (NumberFormatException ex) {
				getLogger().error("Error in parsing port caption: " + portCaption);
			}

			List<NodeBoard> nbs = UcmdbServiceProvider.getInstance().getNodeBoardService().findBoardsByNodeId(nodeId,
					versionId);

			Map<String, NodeBoard> map = new HashMap<>();

			for (NodeBoard nodeBoard : nbs) {
				String boardKey=UcmdbServiceProvider.getInstance().getNodeBoardService()
		                .getBoardKey(nodeBoard);
 				map.put(boardKey, nodeBoard);
			}

			NodeBoard board = PIUtil.getBoard(boardIdx, slot, shelf, cabinet, map);
			Integer realSlot = slot;
			if (board != null) {
				portIdx = PIUtil.getCatalogPortIndexFromCaption(portName, board.getBoardTypeCode());
				if (nodeType != null) {
					Set<ProcessingBoardMapping> boardMappings = IterableUtil.toSet(UcmdbServiceProvider.getInstance()
							.getProcessingBoardMappingService().findByModelName(invNode.getTypeName()));
					
					realSlot = PIUtil.getProcessedSlot(slot, portIdx, board.getBoardTypeCode(),boardMappings);
					portIdx = PIUtil.getProcessedInterface(slot, portIdx, board.getBoardTypeCode(),boardMappings);
				}
			}
			return portType + cabinet + "/" + shelf + "/" + realSlot + "/" + boardIdx + "/" + portIdx;
		}
		return "";
	}

	public int getCabinetIndex(String nodeId, PossibleNodeType nodeType, String interfaceDescription,
			String versionId) {

		String cabinet = getIndex(nodeId, nodeType, interfaceDescription, 1, versionId);
		if (cabinet != null)
			return Integer.valueOf(cabinet);
		else
			return 1;
	}

	public int getShelfIndex(String nodeId, PossibleNodeType nodeType, String interfaceDescription, String versionId) {

		String shelf = getIndex(nodeId, nodeType, interfaceDescription, 2, versionId);

		if (shelf != null)
			return Integer.valueOf(shelf);
		else
			return 1;
	}

	public int getSlotIndex(String nodeId, PossibleNodeType nodeType, String interfaceDescription, String versionId) {

		String slot = getIndex(nodeId, nodeType, interfaceDescription, 3, versionId);

		if (slot != null)
			return Integer.valueOf(slot);
		else
			return -1;
	}

	public int getBoardIndex(String nodeId, PossibleNodeType nodeType, String interfaceDescription, String versionId) {

		String board = getIndex(nodeId, nodeType, interfaceDescription, 4, versionId);

		if (board != null) {
			try {
				return Integer.valueOf(board);
			} catch (Exception e) {
				return 0;
			}
		} else
			return -1;
	}

	public NodeInterfaceBean getNodeInterfaceByKey(InvNode ne, String key) {
		if (key == null)
			return null;

		return getAllInterfacesMap(ne.getId(), ne.getNodeType(), ne.getVersionId()).get(key);
	}

	@ToBeImplemented
	public List<NodeInterfaceBean> buildNodeInterfaces(InvNode node, NodeBoard board) {
		NodeSlot slot = UcmdbServiceProvider.getInstance().getNodeSlotService().loadById(board.getSlotId());
		NodeShelf shelf = UcmdbServiceProvider.getInstance().getNodeShelfService().loadById(slot.getShelf());
		NodeCabinet cabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService().loadById(shelf.getCabinet());

		buildNodeInterfaces(node, board, slot, shelf, cabinet,null);
		return new ArrayList<NodeInterfaceBean>();
	}

	public boolean isLambdaClient(String nodeInterface) {
		return isLambdaClient(loadById(nodeInterface));

	}
	
	@ToBeImplemented
	public boolean isLambdaClient(NodeInterface nodeInterface) {
		/*
		 * if(boardBean != null && getInterfaceType() != null) {
		 * if((boardBean.isTransponder() || boardBean.isTributary()) &&
		 * getInterfaceType().getPortType().equals(PortType.Client)) return true; }
		 */
		return false;

	}

	public boolean isLambdaLine(String nodeInterface) {
		return isLambdaLine(loadById(nodeInterface));
	}
	
	@ToBeImplemented
	public boolean isLambdaLine(NodeInterface nodeInterface) {
		/*
		 * if(boardBean != null && getInterfaceType() != null) {
		 * if((boardBean.isTransponder() || boardBean.isLine()) &&
		 * getInterfaceType().getPortType().equals(PortType.Line)) return true; }
		 */
		return false;
	}

	public String getKey(NodeInterface nodeInterface) {
		NodeBoard b = UcmdbServiceProvider.getInstance().getNodeBoardService().loadById(nodeInterface.getNodeBoardId());
		
		NodeSlot t = UcmdbServiceProvider.getInstance().getNodeSlotService().loadById(b.getSlotId());
		NodeShelf sh = UcmdbServiceProvider.getInstance().getNodeShelfService().loadById(t.getShelf());
		NodeCabinet c = UcmdbServiceProvider.getInstance().getNodeCabinetService().loadById(sh.getCabinet());
	
		StringBuffer key = new StringBuffer("");
		key.append(c.getCabinetIndex()).append("/");
		key.append(sh.getShelfIndex()).append("/");
		key.append(t.getSlotIndex()).append("/");
		key.append(b.getBoardIndexOnSlot()).append("/");
		key.append(nodeInterface.getInterfaceIndex());
		return key.toString();	
	}
	@Transactional
	public void ShutDownAction(NodeInterface nodeInterface, InvNode currentNode) {
		if (nodeInterface.getAdminStatus().toInt() == AdminStatus.SHUTDOWN.toInt()) {
			nodeInterface.setAdminStatus(AdminStatus.NOSHUTDOWN);
			nodeInterface.setNodeState(InterfaceState.UP);
		} else {
			nodeInterface.setAdminStatus(AdminStatus.SHUTDOWN);
			nodeInterface.setNodeState(InterfaceState.DOWN);
		}
		save(nodeInterface);
	}
	
	@Transactional
	public void removeNodeInterface(InvNode node, NodeInterface interfaceNode, String versionId, boolean removeFromBoard, Map<String, Set<NodeInterfaceInfo>> infos) throws UcmdbException {
		historyDeletedItemService.considerItem(interfaceNode);
		warehouseHistoryTrackerService.considerItem(interfaceNode);

		if (infos == null && node != null) infos = getNodePortsInfo(versionId, node.getId());
		UcmdbServiceProvider.getInstance().getSubInterfaceService().removeSubInterfaces(node.getId(), interfaceNode, versionId, node.getNodeType());
		
		UcmdbServiceProvider.getInstance().getServiceInstanceInterfaceService().deleteByNodeInterfaceId(interfaceNode.getId());
		
		List<OspConnection> connections = UcmdbServiceProvider.getInstance().getOspConnectionService().getOspConnectionByElementId(versionId, node.getId());
		if(connections != null && !connections.isEmpty())
		{
			for (OspConnection connection : connections)
				UcmdbServiceProvider.getInstance().getOspConnectionService().deleteOspConnection(connection.getId(),  false,versionId);
		}
		
		if(interfaceNode.getIpData() != null ||interfaceNode.getIpDataV6() != null || interfaceNode.getLinkLocalAddress() != null)
		{
			UcmdbServiceProvider.getInstance().getIpAddressingService().deleteIpNode(interfaceNode.getId(), versionId);
		}
		
		if(interfaceNode.getId() != null)
		{
			try
			{
				UcmdbServiceProvider.getInstance().getInterfaceProtocolService().deleteIpInterfaceProtocolByInterfaceId(node, interfaceNode.getId(), versionId);
			}
			catch(UcmdbException e)
			{
				getLogger().error(e.getMessage());
			}
			
			
			deleteRelatedObjectsToNodeInterface(node, infos,interfaceNode);
//			AdditionalInfoManager.getInstance().deleteElementAdditionalInfo(interfaceNode, versionId);
			
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(interfaceNode);
	    	
			
    		try {
    			UcmdbServiceProvider.getInstance().getLogicalCircuitService().deleteLogicalCircuitForInterface(versionId, interfaceNode.getId());
    		}catch(Exception e) {
    			e.printStackTrace();
    		}
    		
    		delete(interfaceNode);
//    		VersionUpdateManager.getInstance().deleteNodeInterfaceBean(versionId, interfaceNode.getId());
		}

	}

	public void checkNodeInterfaceStatus(InvNode node, String versionId) throws UcmdbException {
		List<NodeInterface> interfaces = new ArrayList<>(findByTelecomNodeIdAndVersionId(node.getId(), versionId));
		for (NodeInterface nodeInterface : interfaces)
		{
			if(nodeInterface.getNodeInterfaceStatus() != null)
			{
				NodeInterfaceStatus nodeInterfaceStatus = nodeInterfaceStatusService.loadById(nodeInterface.getNodeInterfaceStatus());
				if(nodeInterfaceStatus != null)
				{
					if(nodeInterfaceStatus.getAllowConnection() == null || !nodeInterfaceStatus.getAllowConnection())
					{
						if(nodeInterface.hasConnection())
						{
							throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.physicalConfiguration.nodeInterfaceStatus.hasNoConnectionAbility"));
						}
					}
					if(nodeInterfaceStatus.getAllowTraffic() == null || !nodeInterfaceStatus.getAllowTraffic())
					{
						if(versionService.isHoldingCircuitTraffic(versionId, nodeInterface.getId()))
						{
							throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.physicalConfiguration.nodeInterfaceStatus.hasNoTrafficAbility",
							        nodeInterfaceStatus.getName(), node.getName()));
						}
					}
				}
				else
					throw new UcmdbException(I18nManager.getTextParam("exception.physicalConfiguration.nodeInterfaceStatus.notFound"));
			}
		}

	}

	public NodeInterfaceBean getNodeInterfaceByName(String versionId, InvNode telecomNode, String interfaceName)
			throws UcmdbException {
		if (telecomNode == null) {
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.node.notNulll"));
			e.setCat(Category.MUST_BE_NOT_NULL);
			throw e;
		}

		if (interfaceName == null || interfaceName.isEmpty()) {
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.nodeInterface.name.notNull"));
			e.setCat(Category.MUST_BE_NOT_NULL);
			throw e;
		}
		ProcessingBoardMappingSet boardMappingSet=versionService.getProcessingBoardMappingSet(telecomNode.getTypeModel());

		// search for interface in nodeInterfaceList and subInterfaces
		Collection<NodeInterfaceBean> interfaces = getAllInterfacesMap(telecomNode.getId(), telecomNode.getNodeType(),
				versionId).values();
		for (NodeInterfaceBean nInterface : interfaces) {
			String nInterfaceName = nInterface.getNodeInterfaceName();
			String nInterfaceCaption = getPortCaption(nInterface.getNode(), nInterface.getNodeInterface(),boardMappingSet);
			
			if (nInterface.toString().equals(interfaceName) 
					|| nInterfaceCaption.equals(interfaceName)
					|| (nInterfaceName != null && nInterfaceName.equals(interfaceName)))
				return nInterface;
		}

		if (UcmdbServiceProvider.getInstance().getNodeBoardService().findBoardsByNodeId(telecomNode.getId(),
				versionId) != null) {
			for (NodeBoard board : UcmdbServiceProvider.getInstance().getNodeBoardService()
					.findBoardsByNodeId(telecomNode.getId(), versionId)) {
				if (buildNodeInterfaces(telecomNode, board) != null)
					for (NodeInterfaceBean nodeInterface : buildNodeInterfaces(telecomNode, board)) {
						String nInterfaceName = nodeInterface.getNodeInterfaceName();
						if (nodeInterface.toString().equals(interfaceName)
								|| (nInterfaceName != null && nInterfaceName.equals(interfaceName)))
							return nodeInterface;
					}
			}
		}

		return null;
	}
	
	public NodeInterfaceBean getNodeInterfaceByName(String versionId, InvNode telecomNode, String interfaceName,ProcessingBoardMappingSet boardMappingSet)
			throws UcmdbException {
		if (telecomNode == null) {
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.node.notNulll"));
			e.setCat(Category.MUST_BE_NOT_NULL);
			throw e;
		}

		if (interfaceName == null || interfaceName.isEmpty()) {
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.nodeInterface.name.notNull"));
			e.setCat(Category.MUST_BE_NOT_NULL);
			throw e;
		}
		if(boardMappingSet == null)
		 boardMappingSet=versionService.getProcessingBoardMappingSet(telecomNode.getTypeModel());

		// search for interface in nodeInterfaceList and subInterfaces
		Collection<NodeInterfaceBean> interfaces = getAllInterfacesMap(telecomNode.getId(), telecomNode.getNodeType(),
				versionId).values();
		for (NodeInterfaceBean nInterface : interfaces) {
			String nInterfaceName = nInterface.getNodeInterfaceName();
			String nInterfaceCaption = getPortCaption(nInterface.getNode(), nInterface.getNodeInterface(),boardMappingSet);
			
			if (nInterface.toString().equals(interfaceName) 
					|| nInterfaceCaption.equals(interfaceName)
					|| (nInterfaceName != null && nInterfaceName.equals(interfaceName)))
				return nInterface;
		}

		if (UcmdbServiceProvider.getInstance().getNodeBoardService().findBoardsByNodeId(telecomNode.getId(),
				versionId) != null) {
			for (NodeBoard board : UcmdbServiceProvider.getInstance().getNodeBoardService()
					.findBoardsByNodeId(telecomNode.getId(), versionId)) {
				if (buildNodeInterfaces(telecomNode, board) != null)
					for (NodeInterfaceBean nodeInterface : buildNodeInterfaces(telecomNode, board)) {
						String nInterfaceName = nodeInterface.getNodeInterfaceName();
						if (nodeInterface.toString().equals(interfaceName)
								|| (nInterfaceName != null && nInterfaceName.equals(interfaceName)))
							return nodeInterface;
					}
			}
		}

		return null;
	}
	
	@ToBeImplemented
	public NodeInterfaceBean getNodeInterface(InvNode node, String description) {
		return new NodeInterfaceBean(node.getId());
	}
	
	@ToBeImplemented
	public NodeInterfaceBean getNodeInterface(TelecomNodeBean<?> node, String description) {
		return new NodeInterfaceBean(node.getID_NPT());
	}
	
	@ToBeImplemented
	public List<BoardBean> getBoards(TelecomNodeBean<?> node) {
		return new ArrayList<BoardBean>();
	}

	public void checkLinesMapping(Map<NodeInterface, Set<NodeInterface>> interfaces, String versionId) throws UcmdbException{
//		VersionService versionService = NepServices.getVersionService();
//		String versionId = AppUserUtil.getNptSelVersion();
		for (NodeInterface interfaceBean : interfaces.keySet())
		{
			NodeInterfaceType type = interfaceBean.getInterfaceType();
			if(type != null && type.isOTU())
			{
//				NodeInterfaceTypeData data = versionService.getNodeInterfaceTypeData(versionId,type);
				NodeInterfaceTypeData data = nodeInterfaceTypeDataRepository.findById(type).orElse(null);
				if(data != null && data.getDescription() != null)
				{
					validateLineInterface(type, data.getMapDescription(), data.getCapacity(),
							getInterfacesOdu0CapacityImpl(nodeInterfaceTypeDataRepository.findAll()),
							interfaces.get(interfaceBean),
					        new HashMap<NodeInterfaceType, NodeInterfaceTypeData>(), interfaceBean);
				}
			}
		}	
	}
	
	private Map<NodeInterfaceType, Integer> getInterfacesOdu0CapacityImpl(Iterable<NodeInterfaceTypeData> nodeInterfaceTypeDatas){
		Map<NodeInterfaceType, Integer> oduCapacities = new HashMap<NodeInterfaceType, Integer>(); 		
		for (NodeInterfaceTypeData data : nodeInterfaceTypeDatas)
		{
			Map<NodeInterfaceType, Integer> description = data.getMapDescription();
			Integer oduCapacity = description.get(NodeInterfaceType.ODU0);
			if(oduCapacity != null)
			{
				for (NodeInterfaceType type : description.keySet())
				{
					if(description.get(type).equals(1))
						oduCapacities.put(type, oduCapacity);
				}
			}
		}
		return oduCapacities;
	}
	
	
	public void validateLineInterface(NodeInterfaceType type, Map<NodeInterfaceType, Integer> description, Float capacity, Map<NodeInterfaceType, Integer> odu0InterfacesCapacities,
	        Set<NodeInterface> interfaces, Map<NodeInterfaceType, NodeInterfaceTypeData> interfacesData, NodeInterface lineNodeInterface) throws UcmdbException {
		float interfacesCapacity = 0;
//		VersionService versionService = NepServices.getVersionService();
//		String versionId = AppUserUtil.getNptSelVersion();
		Map<String, Integer> usedPort = new HashMap<String, Integer>();
		Integer odu0Capacity = description.get(NodeInterfaceType.ODU0);
		for (NodeInterface interfaceBean : interfaces)
		{
//			BoardBean boardBean = lineNodeInterface.getBoardBean();
			if(isLine(interfaceBean))
			{
				
				NodeBoard nodeBoard = UcmdbServiceProvider.getInstance().getNodeBoardService().loadById(interfaceBean.getNodeBoardId());
				Float maximumCapacity = nodeBoard.getMaximumCapacity();
				if(capacity != null)
				{
					if(maximumCapacity != null && capacity > maximumCapacity)
					{
						throw new UcmdbException("Port on client interface " + interfaceBean.getDescription() + " exceed the line board max capacity!");
					}
				}
			}
			NodeInterfaceTypeData data = interfacesData.get(interfaceBean.getInterfaceType());
			if(data == null)
//				data = versionService.getNodeInterfaceTypeData(versionId,interfaceBean.getInterfaceType());
				nodeInterfaceTypeDataRepository.findById(interfaceBean.getInterfaceType());
			NodeInterfaceType oduType = null;
			if(interfaceBean.getInterfaceType().isODU())
				oduType = interfaceBean.getInterfaceType();
			else if(data != null)
				oduType = data.getOduType();
			if(oduType != null)
			{
				interfacesCapacity += oduType.getCapacity();
				if(!description.containsKey(oduType))
					throw new UcmdbException(interfaceBean.getInterfaceType() + " is mismatched with the connected line interface!");
				Integer load = 0;
				if(usedPort.get(oduType.toString()) != null)
					load = usedPort.get(oduType.toString());
				load += 1;
				usedPort.put(oduType.toString(), load);
				if(load > Integer.valueOf(description.get(oduType)))
					throw new UcmdbException("WDM Interface [" + interfaceBean.getIndex() + "] :" + type + "/" + oduType + " capacity is exceeded!");
				if(odu0Capacity != null)
				{
					if(oduType == NodeInterfaceType.ODU0)
						odu0Capacity--;
					else
					{
						Integer interfaceNbOdu = odu0InterfacesCapacities.get(oduType);
						if(interfaceNbOdu != null)
							odu0Capacity -= interfaceNbOdu.intValue();
					}
					if(odu0Capacity.intValue() < 0)
						throw new UcmdbException(type + " has ODU capacity is exceeded!");
				}
			}
			else
				interfacesCapacity += interfaceBean.getInterfaceType().getCapacity();
		}
		if(interfacesCapacity > capacity * 1000)
			throw new UcmdbException(type + " capacity is exceeded!");
	}
	
	public boolean isLine(NodeInterface nodeInterface) {
		NodeBoard nodeBoard = UcmdbServiceProvider.getInstance().getNodeBoardService().loadById(nodeInterface.getNodeBoardId());
		BoardType boardType = UcmdbServiceProvider.getInstance().getBoardTypeService().findByBoardTypeCode(nodeBoard.getBoardTypeCode());
		if(boardType.getLogicalRole() == BoardLogicalRole.Line)
			return true;
		return false;
	}
	
	public boolean checkFrequency(NodeInterfaceBean nodeInterface, InvNode telNode, Map<String, Set<NodeInterfaceInfo>>interfacesOldInfo) throws UcmdbException {
		
		Set<NodeInterfaceInfo> infos = interfacesOldInfo.get(nodeInterface.getKey());
		
		if(nodeInterface.getId() != null && nodeInterface.getBoardBean() != null && 
				UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().hasFrequencyPort(nodeInterface.getBoardBean().getBoardType()))
		{
			if(infos != null)
				for (NodeInterfaceInfo info : infos)
				{
					if(info.getType() == INFOTYPE.ProvisionedLamdda)
						throw new UcmdbException("Wrong frequency Value please check the Signal Flow!");
				}
		}
		
		return true;
		
	}
	
	public boolean isClientLineSignalFlow(NodeInterface nodeInterface1, NodeInterface nodeInterface2) {
		
		if(nodeInterface1.getInterfaceType() != null && nodeInterface2.getInterfaceType() != null)
			if((isLambdaClient(nodeInterface1) || nodeInterface1.getInterfaceType().isTranceiver()) && isLambdaLine(nodeInterface2))
				return true;
			else if((isLambdaClient(nodeInterface2) || nodeInterface1.getInterfaceType().isTranceiver()) && isLambdaLine(nodeInterface1))
				return true;
		return false;
	}

	public NodeInterface findByBoardIdAndIndex(String boardId, int indexOnBoard) {
		return getJPAQueryFactory().selectFrom(QNodeInterface.nodeInterface)
				.where(QNodeInterface.nodeInterface.nodeBoardId.eq(boardId)
						.and(QNodeInterface.nodeInterface.interfaceIndex.eq(indexOnBoard))
						)
				.fetchFirst();
	}
	public NodeInterface findByTelecomNodeIdAndVersionIdAndInterfaceName(String id_NPT, String versionId,String interfaceName) {
		return getJPAQueryFactory().select(QNodeInterface.nodeInterface).from(QNodeInterface.nodeInterface)
				.innerJoin(QNodeBoard.nodeBoard)
				.on(QNodeBoard.nodeBoard.id.eq(QNodeInterface.nodeInterface.nodeBoardId)).innerJoin(QNodeSlot.nodeSlot)
				.on(QNodeBoard.nodeBoard.slotId.eq(QNodeSlot.nodeSlot.id))
				.where(QNodeSlot.nodeSlot.nodeId.eq(id_NPT),QNodeInterface.nodeInterface.versionId.eq(versionId)
						,QNodeInterface.nodeInterface.interfaceName.eq(interfaceName))
				.fetch().stream().findFirst().orElse(null);
	}

@ToBeImplemented
	public String getPortCaption(InvNode node, NodeInterfaceBean interfaceBean) {
		// TODO Auto-generated method stub
		return null;
	}

		@Transactional
		public NodeInterface saveInterface(NodeInterface nodeInterface) {
			NodeInterface interfaceToSave = null;
			if(nodeInterface.getId() == null) {
				nodeInterface.setId(getIdStatic());
				interfaceToSave = nodeInterface;
			}else {
				NodeInterface existing = loadById(nodeInterface.getId());
				if(existing == null)
					throw new EntityNotFoundException();
				interfaceToSave = nodeInterface;
			}
			return save(interfaceToSave);
		}

	@Transactional
	public NodeInterface createNodeInterface(String nodeId, PossibleNodeType nodeType, int cabinetIndex, int shelfIndex,
			int slotIndex, int boardIndexOnSlotOnNodeBoard, int interfaceIndexOnNodeInterface,
			NodeInterfaceType interfaceType, String versionId) {
	
		InvNetworkElement networkElement = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
				.loadById(nodeId);
		NodeCabinet nodeCabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService()
				.findByCabinetIndexAndNodeId(nodeId, cabinetIndex);
		/*
		 * if (nodeCabinet == null) throw new
		 * ValidationException("Cabinet cannot be null!" +
		 * networkElement.getObjectId());
		 */
	
		NodeShelf nodeShelf = UcmdbServiceProvider.getInstance().getNodeShelfService()
				.findAnyMatching(
						QNodeShelf.nodeShelf.shelfIndex.eq(shelfIndex).and(QNodeShelf.nodeShelf.versionId.eq(versionId)))
				.stream().findFirst().orElse(null);
	
		NodeSlot nodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService()
				.findAnyMatching(QNodeSlot.nodeSlot.slotIndex.eq(slotIndex).and(QNodeSlot.nodeSlot.versionId.eq(versionId)))
				.stream().findFirst().orElse(null);
	
		NodeBoard nodeBoard = UcmdbServiceProvider
				.getInstance().getNodeBoardService().findAnyMatching(QNodeBoard.nodeBoard.boardIndexOnSlot
						.eq(boardIndexOnSlotOnNodeBoard).and(QNodeBoard.nodeBoard.version.eq(versionId)))
				.stream().findFirst().orElse(null);
	
		NodeInterface nodeInterface = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
				.findAnyMatching(QNodeInterface.nodeInterface.nodeId.eq(nodeId)
						.and(QNodeInterface.nodeInterface.versionId.eq(versionId))
						.and(QNodeInterface.nodeInterface.interfaceIndex.eq(interfaceIndexOnNodeInterface)))
				.stream().findFirst().orElse(null);
		Collection<NodeInterface> interfaces = findNodeInterfaceByNodeIdAndVersionId(nodeId, versionId);
		if (nodeInterface == null) {
			nodeInterface = new NodeInterface();
			nodeInterface.setId(getIdStatic());
			// nodeInterface.setCabinet(nodeCabinet.getId());
			// nodeInterface.setShelfIndex(shelfIndex);
			nodeInterface.setInterfaceIndex(interfaceIndexOnNodeInterface);
			nodeInterface.setInterfaceType(interfaceType);
			nodeInterface.setVersionId(versionId);
	
		}
		nodeInterface = save(nodeInterface);
		return nodeInterface;
	   }
	
	@ToBeImplemented
	public NodeInterfaceStatus getNodeInterfaceStatus(InvNodeInterface invNodeInterface) {
	    if (invNodeInterface == null || invNodeInterface.getId() == null) {
	        return null;
	    }

	    InvNodeInterface nodeInterface =  UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().loadById(invNodeInterface.getId());
	    if (nodeInterface == null || nodeInterface.getNodeInterfaceStatusId() == null) {
	        return null;
	    }

	    return getJPAQueryFactory()
	            .selectFrom(QNodeInterfaceStatus.nodeInterfaceStatus)
	            .where(QNodeInterfaceStatus.nodeInterfaceStatus.id.eq(nodeInterface.getNodeInterfaceStatusId()))
	            .fetchOne();
	}
	
	public List<NodeInterfaceBean> getNodeInterfacesList(InvNode clientNode) {
		List<NodeInterfaceBean> interfaceBeans = new ArrayList<NodeInterfaceBean>();
		for (NodeInterface nodeInterfaceBean : findNodeInterfaces(clientNode)) {

			NodeBoard bb = UcmdbServiceProvider.getInstance().getNodeBoardService()
					.loadById(nodeInterfaceBean.getNodeBoardId());
			if (bb != null) {
				NodeInterfaceBean newNodeInterfaceBean = new NodeInterfaceBean(new BoardBean(clientNode, bb),
						nodeInterfaceBean.getInterfaceIndex(), getInterfaceType(nodeInterfaceBean));
				newNodeInterfaceBean.setSfpDescription(nodeInterfaceBean.getSfpDescription());
				newNodeInterfaceBean.setIndexOnBoard(nodeInterfaceBean.getInterfaceIndex());
				interfaceBeans.add(newNodeInterfaceBean);
			}

		}
		return interfaceBeans;
	}
	
	@Transactional
	public NodeInterface saveNodeInterface(InvNodeInterface invNodeInterface, String versionId,
	        InvNetworkElement invNetworkElement, PossibleNodeType nodeType, NodeCabinet nodeCabinet,
	        NodeShelf nodeShelf, NodeSlot nodeSlot, NodeBoard nodeBoard) throws UcmdbException {

	    NodeInterface nodeInterfaceSave = null;

	    try {
	        NodeInterfaceBean nodeInterfaceBean = null;
	        NodeInterface nodeInterface = null;

	        if (invNodeInterface != null && invNodeInterface.getId() != null) {
	            nodeInterface = loadById(invNodeInterface.getId());
	            if (nodeInterface == null) {
	                throw new NoElementFoundException(
	                        UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "NodeInterface"));
	            }
	        } else {
	            nodeInterface = new NodeInterface(getIdStatic());
	        }

	        nodeInterfaceBean = new NodeInterfaceBean(invNetworkElement.getId(), nodeInterface);

	        if (invNodeInterface != null) {
	            nodeInterface.setVlanId(invNodeInterface.getVlanId());
	            nodeInterface.setCVlanId(invNodeInterface.getcVlanId());
	            nodeInterface.setDescription(invNodeInterface.getSfpDescription());

	            nodeInterface.setPhysicalAddress(invNodeInterface.getMac());
	            nodeInterface.setNodeState(invNodeInterface.getNodeState());
	            nodeInterface.setInterfaceType(invNodeInterface.getModelIdentifier());

	            nodeInterface.setSfpDescription(invNodeInterface.getSfpDescription());
	            nodeInterface.setInterfaceName(invNodeInterface.getInterfaceName());
	            nodeInterface.setAdminStatus(invNodeInterface.isShutdown() ? AdminStatus.SHUTDOWN : AdminStatus.NOSHUTDOWN);
	            nodeInterface.setStationName(invNodeInterface.getStationName());

	            nodeInterface.setPhysicalInterface(invNodeInterface.getPhysicalInterface());
	            nodeInterface.setSerial(invNodeInterface.getSerialNumber());
	            nodeInterface.setDumpsSerialNumber(invNodeInterface.getDumpsSerialNumber());
	            nodeInterface.setNodeInterfaceStatus(invNodeInterface.getNodeInterfaceStatusId());
	            nodeInterface.setVlanSetTrunk(invNodeInterface.getvLanSetTrunk());
	            nodeInterface.setNodeBoardId(nodeBoard.getId());
	        }

	        if (nodeBoard != null) {
	            nodeInterfaceBean.setBoardId(nodeBoard.getId());
	        } else {
	            throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.board.notFound", nodeBoard));
	        }

	        nodeInterfaceBean.setNodeId(invNetworkElement.getId());

	        
	        nodeInterfaceSave = save(nodeInterface);
	       
	        nodeBoard.getNodeInterfaces().remove(nodeInterfaceBean.getNodeInterface());
	        nodeBoard.getNodeInterfaces().add(nodeInterfaceBean.getNodeInterface());

	        try {
	            UcmdbServiceProvider.getInstance()
	                    .getVlanService()
	                    .saveVlanForNepObject(nodeInterfaceBean.getVlanId(), nodeInterfaceBean.getVlanId(),
	                            nodeInterfaceBean.getId(), versionId);
	        } catch (UcmdbException e) {
	            getLogger().error(e.getMessage());
	        }

	    } catch (Exception e) {
	        throw new UcmdbException("Failed to save NodeInterface",e);
	    }


	    return nodeInterfaceSave;
	}

	public List<InvNodeInterface> findByTrLinkId(String trLinkId) {
	    QInvNodeInterface qInterface = QInvNodeInterface.invNodeInterface;
	    return getJPAQueryFactory()
	            .selectFrom(qInterface)
	            .where(qInterface.trLinkId.eq(trLinkId))
	            .fetch();
	}

    private boolean isNotLambdaCapable(NodeInterface nodeInterface) {
        return nodeInterface == null
               || nodeInterface.getInterfaceType() == null
               || !nodeInterface.getInterfaceType().carryLambda();
    }

    public NodeInterface findLinkedInterfaceForTransponder(String nodeId,
        String transponderInterfaceId,
        Set<String> trLinkIds) {
        if (StringUtils.isAnyBlank(nodeId, transponderInterfaceId)) return null;

        trLinkIds = trLinkIds == null ? Collections.emptySet() : trLinkIds;

        QNodeInterface qInterface = QNodeInterface.nodeInterface;
        List<NodeInterfaceType> lambdaClsTypes = NodeInterfaceType.getLambdaAndClsPortTypes();

        BooleanBuilder signalFlowCondition = new BooleanBuilder()
            .and(qInterface.interfaceType.in(lambdaClsTypes))
            .and(buildSignalFlowExistsCondition(qInterface, nodeId, transponderInterfaceId));

        if (!trLinkIds.isEmpty()) {
            BooleanBuilder trLinkCondition = new BooleanBuilder()
                .and(qInterface.interfaceType.in(lambdaClsTypes))
                .and(buildTransmissionLinkExistsCondition(qInterface, transponderInterfaceId, trLinkIds));
            signalFlowCondition = new BooleanBuilder().and(signalFlowCondition.or(trLinkCondition));
        }

        return getJPAQueryFactory()
            .selectFrom(qInterface)
            .where(signalFlowCondition)
            .fetchFirst();
    }


    public List<LightInterfaceDTO> findAllLinkedInterfaces(String nodeId, String interfaceId, Set<String> trLinkIds) {
        if (StringUtils.isAnyBlank(nodeId, interfaceId)) {
            return Collections.emptyList();
        }

        trLinkIds = trLinkIds == null ? Collections.emptySet() : trLinkIds;

        QNodeInterface qInterface = QNodeInterface.nodeInterface;

        BooleanBuilder condition = new BooleanBuilder()
            .and(buildSignalFlowExistsCondition(qInterface, nodeId, interfaceId));

        if (!trLinkIds.isEmpty()) {
            BooleanBuilder trLinkCondition = new BooleanBuilder()
                .and(buildTransmissionLinkExistsCondition(qInterface, interfaceId, trLinkIds));
            condition = new BooleanBuilder().and(condition.or(trLinkCondition));
        }

        List<NodeInterface> linkedInterfaces = getJPAQueryFactory()
            .selectFrom(qInterface)
            .where(condition)
            .fetch();

        return linkedInterfaces.stream()
            .map(iface -> new LightInterfaceDTO(
                iface.getId(),
                iface.getInterfaceName(),
                iface.getNodeBoardId(),
                iface.getNodeId() != null ? iface.getNodeId() : nodeId,
                iface.getInterfaceType(),
                iface.getFrequency(),
                iface.getLambdaName(),
                iface.getInterfaceIndex(),
                iface.getTrLinkId()
            ))
            .collect(Collectors.toList());
    }


    public Float getFrequencyForInterface(NodeInterface nodeInterface, String boardTypeCode) {
        if (isNotLambdaCapable(nodeInterface)) return null;
        if (nodeInterface.getFrequency() != null) return nodeInterface.getFrequency();
        if (StringUtils.isAnyBlank(nodeInterface.getNodeBoardId()) || nodeInterface.getInterfaceIndex() == null) return null;

        BoardType boardType = UcmdbServiceProvider.getInstance()
            .getBoardTypeService().findByBoardTypeCode(boardTypeCode);
        if (boardType == null) return null;

        return getVirtualPortFrequency(nodeInterface.getNodeBoardId(), nodeInterface.getInterfaceIndex());
    }

    public String getLambdaForInterface(NodeInterface nodeInterface) {
        if (isNotLambdaCapable(nodeInterface)) return null;
        if (nodeInterface.getLambdaName() != null) return nodeInterface.getLambdaName();
        if (StringUtils.isAnyBlank(nodeInterface.getNodeBoardId()) || nodeInterface.getInterfaceIndex() == null) return null;

        Integer channelNumber = getChannelNumberForPort(nodeInterface.getNodeBoardId(), nodeInterface.getInterfaceIndex());
        return channelNumber != null ? "λ" + channelNumber : null;
    }


    public void detectFrequencyAndLambda(String nodeId,
        LightInterfaceDTO lineInterface,
        String boardTypeCode,
        Consumer<Float> frequencyCallback,
        Consumer<String> lambdaCallback) {
        if (lineInterface == null || StringUtils.isAnyBlank(nodeId, lineInterface.getId())) {
            frequencyCallback.accept(null);
            lambdaCallback.accept(null);
            return;
        }

        NodeInterface linkedInterface = findLinkedInterfaceForTransponder(nodeId, lineInterface.getId(), lineInterface.getTrlinkIds());
        frequencyCallback.accept(linkedInterface != null ? getFrequencyForInterface(linkedInterface, boardTypeCode) : null);
        lambdaCallback.accept(linkedInterface != null ? getLambdaForInterface(linkedInterface) : null);
    }


    public List<LightInterfaceDTO> filterLineInterfacesForLambdaRoute(String versionId,
        String nodeId,
        LightBoardDTO board,
        Float targetFrequency,
        String excludeRouteId) {
        if (StringUtils.isAnyBlank(versionId, nodeId) || board == null) return Collections.emptyList();

        List<LightInterfaceDTO> interfaces = fetchLineInterfacesWithoutFrequency(nodeId, board, excludeRouteId);

        if (targetFrequency == null) return interfaces;

        return filterByFrequency(nodeId, board.getBoardTypeCode(), targetFrequency, interfaces);
    }

    private List<LightInterfaceDTO> filterByFrequency(String nodeId,
        String boardTypeCode,
        Float targetFrequency,
        List<LightInterfaceDTO> interfaces) {

        // Batch fetch linked interfaces to avoid N+1 queries
        Map<String, NodeInterface> linkedInterfaces = interfaces.stream()
            .collect(Collectors.toMap(
                LightInterfaceDTO::getId,
                iface -> findLinkedInterfaceForTransponder(nodeId, iface.getId(), iface.getTrlinkIds())
            ));

        return interfaces.stream()
            .filter(iface -> {
                NodeInterface linked = linkedInterfaces.get(iface.getId());
                Float freq = linked != null ? getFrequencyForInterface(linked, boardTypeCode) : null;
                return freq != null && Math.abs(freq - targetFrequency) < 0.01;
            })
            .collect(Collectors.toList());
    }


    private List<LightInterfaceDTO> fetchLineInterfacesWithoutFrequency(String nodeId, LightBoardDTO board, String excludeRouteId) {
        List<LightInterfaceDTO> physical = fetchPhysicalLineInterfaces(nodeId, board, excludeRouteId);
        List<LightInterfaceDTO> virtuals = fetchVirtualLineInterfaces(nodeId, board);
        return mergePhysicalAndVirtualInterfaces(physical, virtuals);
    }

    private List<LightInterfaceDTO> fetchPhysicalLineInterfaces(String nodeId, LightBoardDTO board, String excludeRouteId) {
        QNodeInterface qInterface = QNodeInterface.nodeInterface;
        QLambdaService qLambdaService = QLambdaService.lambdaService;
        QLambdaRoute qLambdaRoute = QLambdaRoute.lambdaRoute;

        StringExpression interfaceKey = buildInterfaceKey(
            qInterface.interfaceIndex,
            board.getCabinetIndex(),
            board.getShelfIndex(),
            board.getIndexOnCartRidge(),
            board.getSlotIndex(),
            board.getBoardIndexOnSlot()
        );

        BooleanBuilder whereClause = new BooleanBuilder()
            .and(qInterface.nodeBoardId.eq(board.getId()))
            .and(lineInterfaceCondition(qInterface))
            .and(interfaceNotUsed(qLambdaService, qLambdaRoute, nodeId, interfaceKey, excludeRouteId));

        return getJPAQueryFactory()
            .select(Projections.constructor(LightInterfaceDTO.class,
                qInterface.id,
                qInterface.interfaceName,
                qInterface.nodeBoardId,
                qInterface.nodeId,
                qInterface.interfaceType,
                qInterface.frequency,
                qInterface.lambdaName,
                qInterface.interfaceIndex,
                qInterface.trLinkId
            ))
            .from(qInterface)
            .where(whereClause)
            .orderBy(qInterface.interfaceName.asc())
            .fetch();
    }

    private List<LightInterfaceDTO> fetchVirtualLineInterfaces(String nodeId, LightBoardDTO board) {
        if (board == null || StringUtils.isAnyBlank(board.getId(), nodeId, board.getBoardTypeCode())) {
            return Collections.emptyList();
        }

        String boardId = board.getId();
        String boardTypeCode = board.getBoardTypeCode();
        QBoardTypePort qBoardTypePort = QBoardTypePort.boardTypePort;
        QNodeInterface qInterface = QNodeInterface.nodeInterface;

        StringExpression virtualId = Expressions.stringTemplate("CONCAT({0}, '-virtual-', CAST({1} AS string))",
            Expressions.constant(boardId), qBoardTypePort.portIndex);

        StringExpression interfaceKey = buildVirtualInterfaceKeyExpression(
            board.getCabinetIndex(),
            board.getShelfIndex(),
            board.getIndexOnCartRidge(),
            board.getSlotIndex(),
            board.getBoardIndexOnSlot(),
            qBoardTypePort.portIndex
        );

        StringExpression interfaceName = qBoardTypePort.portCaption.coalesce(
            Expressions.stringTemplate("CONCAT(CAST({0} AS string), ' ', {1})", qBoardTypePort.portType, interfaceKey)
        );

        StringExpression nullString = Expressions.stringTemplate("CAST(NULL AS string)");

        return boardTypePortService.getJPAQueryFactory()
            .select(Projections.constructor(LightInterfaceDTO.class,
                virtualId, interfaceName,
                Expressions.constant(boardId), Expressions.constant(nodeId),
                qBoardTypePort.portType,
                qBoardTypePort.portFrequency.castToNum(Float.class),
                nullString,
                qBoardTypePort.portIndex,
                nullString
            ))
            .from(qBoardTypePort)
            .where(qBoardTypePort.boardTypeId.eq(boardTypeCode)
                .and(qBoardTypePort.portType.in(NodeInterfaceType.getLinePortTypes()))
                .and(qBoardTypePort.hasFunctionnality.isTrue())
                .and(JPAExpressions.selectFrom(qInterface)
                    .where(qInterface.nodeBoardId.eq(boardId)
                        .and(qInterface.interfaceIndex.eq(qBoardTypePort.portIndex))
                        .and(qInterface.interfaceType.in(NodeInterfaceType.getLinePortTypes())))
                    .notExists()
                )
            )
            .fetch();
    }

    private List<LightInterfaceDTO> mergePhysicalAndVirtualInterfaces(List<LightInterfaceDTO> physical, List<LightInterfaceDTO> virtuals) {
        Set<Integer> physicalIndexes = physical.stream()
            .map(LightInterfaceDTO::getInterfaceIndex)
            .filter(Objects::nonNull)
            .collect(Collectors.toSet());

        List<LightInterfaceDTO> filteredVirtual = virtuals.stream()
            .filter(v -> v.getInterfaceIndex() == null || !physicalIndexes.contains(v.getInterfaceIndex()))
            .collect(Collectors.toList());

        return Stream.concat(physical.stream(), filteredVirtual.stream())
            .sorted(Comparator.comparing(LightInterfaceDTO::getInterfaceName, Comparator.nullsLast(Comparator.naturalOrder())))
            .collect(Collectors.toList());
    }


    private BooleanExpression buildSignalFlowExistsCondition(QNodeInterface qInterface, String nodeId, String transponderInterfaceId) {
        return JPAExpressions.selectOne()
            .from(QSignalFlow.signalFlow)
            .where(QSignalFlow.signalFlow.nodeId.eq(nodeId)
                .and(
                    (QSignalFlow.signalFlow.interface1Id.eq(transponderInterfaceId).and(qInterface.id.eq(QSignalFlow.signalFlow.interface2Id)))
                        .or(QSignalFlow.signalFlow.interface2Id.eq(transponderInterfaceId).and(qInterface.id.eq(QSignalFlow.signalFlow.interface1Id)))
                ))
            .exists();
    }

    private BooleanExpression buildTransmissionLinkExistsCondition(QNodeInterface qInterface, String transponderInterfaceId, Set<String> trLinkIds) {
        return JPAExpressions.selectOne()
            .from(QTransmissionLink.transmissionLink)
            .where(QTransmissionLink.transmissionLink.id.in(trLinkIds)
                .and(
                    (QTransmissionLink.transmissionLink.nodeInterface1Id.eq(transponderInterfaceId).and(qInterface.id.eq(QTransmissionLink.transmissionLink.nodeInterface2Id)))
                        .or(QTransmissionLink.transmissionLink.nodeInterface2Id.eq(transponderInterfaceId).and(qInterface.id.eq(QTransmissionLink.transmissionLink.nodeInterface1Id)))
                ))
            .exists();
    }

    private BooleanExpression lineInterfaceCondition(QNodeInterface qInterface) {
        return qInterface.interfaceType.in(NodeInterfaceType.getLinePortTypes())
            .and(qInterface.nodeState.isNull().or(qInterface.nodeState.notIn(InterfaceState.downStates())));
    }

    private Predicate interfaceNotUsed(QLambdaService qLambdaService, QLambdaRoute qLambdaRoute, String nodeId, StringExpression interfaceKey, String excludeRouteId) {
        BooleanBuilder builder = new BooleanBuilder();

        builder.and(JPAExpressions.selectFrom(qLambdaService)
            .where(
                qLambdaService.startNodeId.eq(nodeId).and(qLambdaService.startInterLine.eq(interfaceKey))
                    .or(qLambdaService.endNodeId.eq(nodeId).and(qLambdaService.endInterLine.eq(interfaceKey)))
            ).notExists());

        BooleanBuilder routePredicate = new BooleanBuilder()
            .and(qLambdaRoute.startNodeId.eq(nodeId).and(qLambdaRoute.startLineInterface.eq(interfaceKey))
                .or(qLambdaRoute.endNodeId.eq(nodeId).and(qLambdaRoute.endLineInterface.eq(interfaceKey))));

        if (!StringUtils.isBlank(excludeRouteId)) {
            routePredicate.and(qLambdaRoute.id.ne(excludeRouteId));
        }

        builder.and(JPAExpressions.selectFrom(qLambdaRoute).where(routePredicate).notExists());

        return builder;
    }


    private StringExpression buildInterfaceKey(NumberPath<Integer> interfaceIndex, int cabinetIndex, int shelfIndex, Integer indexOnCartRidge,
        int slotIndex, int boardIndexOnSlot) {
        if (indexOnCartRidge != null) {
            return Expressions.stringTemplate("CONCAT({0}, '/', {1}, '/', {2}, '/', {3}, '/', {4}, '/', {5})",
                cabinetIndex, shelfIndex, indexOnCartRidge, slotIndex, boardIndexOnSlot, interfaceIndex);
        }
        return Expressions.stringTemplate("CONCAT({0}, '/', {1}, '/', {2}, '/', {3}, '/', {4})",
            cabinetIndex, shelfIndex, slotIndex, boardIndexOnSlot, interfaceIndex);
    }

    private StringExpression buildVirtualInterfaceKeyExpression(int cabinetIndex, int shelfIndex, Integer indexOnCartRidge,
        int slotIndex, int boardIndexOnSlot, NumberPath<Integer> portIndex) {
        if (indexOnCartRidge != null) {
            return Expressions.stringTemplate("CONCAT({0}, '/', {1}, '/', {2}, '/', {3}, '/', {4}, '/', CAST({5} AS string))",
                cabinetIndex, shelfIndex, indexOnCartRidge, slotIndex, boardIndexOnSlot, portIndex);
        }
        return Expressions.stringTemplate("CONCAT({0}, '/', {1}, '/', {2}, '/', {3}, '/', CAST({4} AS string))",
            cabinetIndex, shelfIndex, slotIndex, boardIndexOnSlot, portIndex);
    }


    private Float getVirtualPortFrequency(String nodeBoardId, Integer interfaceIndex) {
        QNodeBoard qBoard = QNodeBoard.nodeBoard;
        QBoardTypePort qBoardTypePort = QBoardTypePort.boardTypePort;

        String portFrequencyStr = getJPAQueryFactory().select(qBoardTypePort.portFrequency)
            .from(qBoard)
            .join(qBoardTypePort).on(qBoardTypePort.boardTypeId.eq(qBoard.boardTypeCode))
            .where(qBoard.id.eq(nodeBoardId).and(qBoardTypePort.portIndex.eq(interfaceIndex)))
            .fetchFirst();

        return (portFrequencyStr == null || portFrequencyStr.isEmpty()) ? null : Float.parseFloat(portFrequencyStr);
    }

    private Integer getChannelNumberForPort(String nodeBoardId, Integer interfaceIndex) {
        QNodeBoard qBoard = QNodeBoard.nodeBoard;
        QBoardTypePort qBoardTypePort = QBoardTypePort.boardTypePort;

        return getJPAQueryFactory().select(qBoardTypePort.channelNumber)
            .from(qBoard)
            .join(qBoardTypePort).on(qBoardTypePort.boardTypeId.eq(qBoard.boardTypeCode))
            .where(qBoard.id.eq(nodeBoardId).and(qBoardTypePort.portIndex.eq(interfaceIndex)))
            .fetchFirst();
    }
}



