package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Vector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.history.model.HistoryReference;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.dto.BoardTypeDTO;
import com.nettom.ace.ucmdb.domain.dto.CabinetDTO;
import com.nettom.ace.ucmdb.domain.dto.CabinetTypeDTO;
import com.nettom.ace.ucmdb.domain.dto.CabinetTypeSpaceDTO;
import com.nettom.ace.ucmdb.domain.dto.NodeBoardDTO;
import com.nettom.ace.ucmdb.domain.dto.NodeCabinetDTO;
import com.nettom.ace.ucmdb.domain.dto.NodeInterfaceDTO;
import com.nettom.ace.ucmdb.domain.dto.NodeShelfDTO;
import com.nettom.ace.ucmdb.domain.dto.NodeSlotDTO;
import com.nettom.ace.ucmdb.domain.dto.PhysicalConfigurationDTO;
import com.nettom.ace.ucmdb.domain.dto.ShelfDTO;
import com.nettom.ace.ucmdb.domain.dto.ShelfTypeDTO;
import com.nettom.ace.ucmdb.domain.dto.SlotDTO;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.ValidationException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.AdmType;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardTypePort;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardTypeSlot;
import com.nettom.ace.ucmdb.domain.model.catalog.CabinetType;
import com.nettom.ace.ucmdb.domain.model.catalog.CabinetTypeSpace;
import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModel;
import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModelCabinetType;
import com.nettom.ace.ucmdb.domain.model.catalog.IduType;
import com.nettom.ace.ucmdb.domain.model.catalog.MotherBoardTypeBoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.MotherBoardTypeSlot;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.ProtectionBoardTypes;
import com.nettom.ace.ucmdb.domain.model.catalog.QBoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.QCabinetTypeSpace;
import com.nettom.ace.ucmdb.domain.model.catalog.QEquipmentModelCabinetType;
import com.nettom.ace.ucmdb.domain.model.catalog.QShelfType;
import com.nettom.ace.ucmdb.domain.model.catalog.RouterType;
import com.nettom.ace.ucmdb.domain.model.catalog.ShelfType;
import com.nettom.ace.ucmdb.domain.model.catalog.ShelfTypeSlot;
import com.nettom.ace.ucmdb.domain.model.catalog.template.InvBoardTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.template.InvCabinetTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.template.InvCartRidgeShelfTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.template.InvCartRidgeTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.template.InvInterfaceTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.template.InvPhysConfTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.template.InvShelfTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.template.QInvBoardTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.template.QInvCabinetTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.template.QInvCartRidgeShelfTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.template.QInvCartRidgeTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.template.QInvInterfaceTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.template.QInvShelfTemplate;
import com.nettom.ace.ucmdb.domain.model.configuration.IBeanConfiguration.NEPBundles;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMap;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.ElementAdditionalInfoFixed;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Role2GController;
import com.nettom.ace.ucmdb.domain.model.network.telecomNodePhyInfo.TelecomNodePhyInfo;
import com.nettom.ace.ucmdb.domain.model.network.telecomNodePhyInfo.TelecomNodePhyInfoDTO;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Role3GController;
import com.nettom.ace.ucmdb.domain.model.network.threeg.SRanController;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.InterfaceAssociation;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCartRidgeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeSlot;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeSlot;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SignalFlow;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VirtualInterface;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.BoardBean;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.CartRidgeBean;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.CartRidgeShelfBean;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceInfo;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.ShelfBean;
import com.nettom.ace.ucmdb.domain.model.utils.DateUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIdu;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvAdm;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvAtmSwitch;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvCoreElement;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvDxx;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvEthernetSwitch;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvGgsn;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvHlr;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvHss;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvIdu;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvIpclk;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvMdu;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvMgw;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvMme;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvMsc;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvMss;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvMultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvOnt;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvOpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvPgw;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvSgsn;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvSgw;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvWdm;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvBts;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvENodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvNodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvRanBsNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvRnc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvSRanController;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.QInvRouter;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.repository.catalog.BoardTypePortRepository;
import com.nettom.ace.ucmdb.domain.repository.catalog.BoardTypeRepository;
import com.nettom.ace.ucmdb.domain.repository.catalog.EquipmentModelCabinetTypeRepository;
import com.nettom.ace.ucmdb.domain.repository.catalog.MotherBoardTypeBoardTypeRepository;
import com.nettom.ace.ucmdb.domain.repository.catalog.MotherBoardTypeSlotRepository;
import com.nettom.ace.ucmdb.domain.repository.catalog.ProtectionBoardTypesRepository;
import com.nettom.ace.ucmdb.domain.repository.catalog.ShelfTypeRepository;
import com.nettom.ace.ucmdb.domain.repository.catalog.ShelfTypeSlotRepository;
import com.nettom.ace.ucmdb.domain.repository.network.InterfaceAssociationRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.AdmTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.BoardTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.CabinetTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.CabinetTypeSpaceService;
import com.nettom.ace.ucmdb.domain.service.catalog.EquipmentModelCabinetTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.EquipmentModelService;
import com.nettom.ace.ucmdb.domain.service.catalog.IduTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.InvCartRidgeShelfTemplateService;
import com.nettom.ace.ucmdb.domain.service.catalog.InvCartRidgeTemplateService;
import com.nettom.ace.ucmdb.domain.service.catalog.RouterTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.ShelfTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.ShelfTypeSlotService;
import com.nettom.ace.ucmdb.domain.service.catalog.template.InvBoardTemplateService;
import com.nettom.ace.ucmdb.domain.service.catalog.template.InvCabinetTemplateService;
import com.nettom.ace.ucmdb.domain.service.catalog.template.InvInterfaceTemplateService;
import com.nettom.ace.ucmdb.domain.service.catalog.template.InvPhysConfTemplateService;
import com.nettom.ace.ucmdb.domain.service.catalog.template.InvShelfTemplateService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.domain.service.view.InvNetworkElementService;
import com.nettom.ace.ucmdb.domain.service.view.InvNodeInterfaceService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Projections;
@Service
public class PhysicalConfigurationService implements HasLogger {

	private static final String KEY_ERROR_SAVING_PHYSICAL_CONFIGURATION = "ucmdb.error.saving.physical.configuration";
	@Autowired
	private NodeCabinetService nodeCabinetService;
	@Autowired
	private NodeShelfService nodeShelfService;
	@Autowired
	private NodeBoardService nodeBoardService;
	@Autowired
	private NodeInterfaceService nodeInterfaceService;
	@Autowired
	private TransmissionLinkService transmissionLinkService;
	@Autowired
	private InvNetworkElementService invNetworkElementService;
	@Autowired
	private InvCabinetTemplateService invCabinetTemplateService;
	@Autowired
	private InvShelfTemplateService invShelfTemplateService;
	@Autowired
	private InvBoardTemplateService invBoardTemplateService;
	@Autowired
	private InvInterfaceTemplateService invInterfaceTemplateService;
	@Autowired
	private BoardTypeService boardTypeService;
	@Autowired
	private InvCartRidgeShelfTemplateService cartRidgeShelfTemplateService;
	@Autowired
	private InvCartRidgeTemplateService cartRidgeTemplateService;
	@Autowired
	private IduTypeService iduTypeService;
	@Autowired
	private AdmTypeService admTypeService;
	@Autowired
	private RouterTypeService routerTypeService;
	@Autowired
	private EquipmentModelService invEquipmentModelService;
	@Autowired
	private NodeSlotService nodeSlotService;
	@Autowired
	private SignalFlowService signalFlowService;
	@Autowired
	private NodeCartRidgeShelfService nodeCartRidgeShelfService;
	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;
	@Autowired
	private ShelfTypeService physicalConfigurationShelfTypeService;
	@Autowired
	private CabinetTypeService cabinetTypeService;
	@Autowired
	private VersionService versionService;
	@Autowired
	private IPDataService ipDataService;
	@Autowired
	private IPDataV6Service ipDataV6Service;
	@Autowired
	private VirtualInterfaceService virtualInterfaceService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private IpAddressingService ipAddressingService;
	@Autowired
	private EquipmentModelCabinetTypeRepository physicalConfigurationEquipmentModelRepository;
	@Autowired
	private ShelfTypeRepository physicalConfigurationShelfTypeRepository;
	@Autowired
	private BoardTypeRepository boardTypeRepository;
//	@Autowired
//	private BoardTypeSlotRepository boardTypeSlotRepository;
	@Autowired
	private ShelfTypeSlotRepository shelfTypeSlotRepository;
	@Autowired
	private ProtectionBoardTypesRepository protectionBoardTypesRepository;
	@Autowired
	private BoardTypePortRepository boardTypePortRepository;
	@Autowired
	private MotherBoardTypeBoardTypeRepository motherBoardTypeBoardTypeRepository;
	@Autowired
	private MotherBoardTypeSlotRepository motherBoardTypeSlotRepository;

	@Autowired
	private EquipmentModelCabinetTypeService  PhysicalConfigurationEquipmentModelService;
	
	@Autowired
	private EquipmentModelCabinetTypeService equipmentModelCabinetTypeService;
	@Autowired
	private ShelfTypeService shelfTypeService;
	@Autowired
	private ShelfTypeSlotService shelfTypeSlotService;
	@Autowired
	private CabinetTypeSpaceService cabinetTypeSpaceService;
	@Autowired
	private EquipmentModelService equipmentModelService;
	@Autowired
	private InvCartRidgeShelfTemplateService invCartRidgeShelfTemplateService;
	@Autowired
	private InvCartRidgeTemplateService invCartRidgeTemplateService;
	@Autowired
	private InvPhysConfTemplateService invPhysConfTemplateService;
	@Autowired
	private InterfaceAssociationRepository interfaceAssociationRepository;
	@Autowired
	private LambdaRouteService lammbdaRouteService;
	@Autowired
	private InvNodeInterfaceService invNodeInterfaceService;
	@Autowired
	private IdGeneratorService idGeneratorService;
	@Transactional
	public void checkNodeConnectivity(TelecomNodeBean<?> node, String versionId) {
		Collection<NodeInterface> nodeInterfaces = nodeInterfaceService
				.findByTelecomNodeIdAndVersionId(node.getID_NPT(), versionId);
		if (!nodeInterfaces.isEmpty()) {
			nodeInterfaces.stream().forEach(n -> {
				if (n.hasConnection()) {
					try {
						transmissionLinkService.deleteTrLink(n.getTrLinkId(), true, versionId);
					} catch (Exception ex) {
						getLogger().error("Error while deleting Tr link", ex);
					}
				}
			});
		}
	}

	public void removePhysicalConfiguration(InvNode node, NodeType currentType, NodeType newType)
			throws UcmdbException {
		boolean typeModified = false;
		try {
			if (newType != null) {
			if (currentType == null)
				typeModified = true;
			else if (!currentType.getName().toUpperCase().equals(newType.getName().toUpperCase()))
				typeModified = true;
			} else {
				if (currentType != null)
					typeModified = true;
			}
			if (typeModified) {
				removePhysicalConfiguration(node);
			}
		}catch (Exception e) {
			getLogger().error("Error while removing physical configuration", e);
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam(KEY_ERROR_SAVING_PHYSICAL_CONFIGURATION,currentType,newType), e);
		}
		
	}

	public void removePhysicalConfiguration(InvNode node) throws UcmdbException {
		
		if(node == null || node.getId() == null) return ;
		Map<String, NodeSlot> slotMap = new HashMap<String, NodeSlot>();
		for (NodeBoard board : nodeBoardService.findByNodeId(node.getId(), node.getVersionId()).values()) {
			String slotid = board.getSlotId();
			if (slotid != null) {
				NodeSlot nodeSlot = nodeSlotService.loadById(slotid);
				if (nodeSlot != null) {
					slotMap.put(slotid, nodeSlot);
				}
			}

		}
		
		Map<String, Set<NodeInterfaceInfo>> infos = nodeInterfaceService.getNodePortsInfo(node.getVersionId(), node.getId());
//		for (NodeSlot nodeSlot : slotMap.values()) {
//			nodeSlotService.checkSlotConnectivity(node, nodeSlot, infos);
//		}

		for (NodeSlot nodeSlot : slotMap.values()) {
			nodeSlotService.removeSlot(node,nodeSlot, infos);

		}
		
//		if (node instanceof InvWdm) {
//
////			signalFlowService.deleteByNode((InvWdm) node);
//			Map<String, SignalFlow> signalFlows  = signalFlowService.findAllByNodeIdAndVersionId(node.getId(), node.getVersionId());
//			for (SignalFlow sg: signalFlows.values()) {
//				signalFlowService.delete(sg);
//			}
//		}
		
		
		Map<String, NodeCabinet> cabinetMap = new HashMap<String, NodeCabinet>();
		Map<String, NodeShelf> shelfMap = new HashMap<String, NodeShelf>();
		
		for (NodeCabinet cabinetBean : nodeCabinetService.findByNodeId(node.getId(), node.getVersionId())) {
			for (NodeShelf shelfBean : nodeShelfService.findByCabinet(cabinetBean)) {
				shelfMap.put(shelfBean.getId(), shelfBean);
			}
			cabinetMap.put(cabinetBean.getNptView().getId(), cabinetBean.getNptView());
		}

		for (NodeShelf nodeShelf : shelfMap.values()) {
//			nodeShelfService.deleteShelfToSaveAsset(nodeShelf);
//			nodeShelfService.considerDeleteNodeShelf(nodeShelf);
			nodeShelfService.delete(nodeShelf);
		}
		shelfMap.clear();
		
		for (NodeCabinet nodeCabinet : cabinetMap.values()) {
//			nodeCabinetService.deleteCabinetToSaveAsset(nodeCabinet);
			nodeCabinetService.delete(nodeCabinet);
		}
		cabinetMap.clear();
	}

	@Transactional
	public void useTemplateAndSave(InvNode clientNode, String versionId, String model) throws UcmdbException{
		try {
			useTemplateAndSave(clientNode, versionId, model, null);
		}catch (Exception e) {
			getLogger().error("Error while applying physical configuration template and save", e);
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam(KEY_ERROR_SAVING_PHYSICAL_CONFIGURATION,clientNode.getNodeType(),clientNode.getName()), e);
		}
	}
	
	@Transactional
	public void useTemplateAndSave(InvNode clientNode, String versionId, String model, String defaultBoardType) throws UcmdbException{
		try {
			InvNetworkElement networkElement = invNetworkElementService.loadById(clientNode.getId());
			
			if (model!= null) {
				EquipmentModel eqmodel = UcmdbServiceProvider.getInstance().getEquipmentModelService().findByDisplayName(model);
				InvPhysConfTemplate physTemplate = invPhysConfTemplateService
						.findDefaultTemplateByEquipmentModel(model, eqmodel.getId());
				
				if (physTemplate != null) {
					TelecomNodePhyInfoDTO phyInfoImpl = loadConfigurationFromTemplate(clientNode, physTemplate);
					saveCfg(phyInfoImpl, clientNode, versionId);
				}
				
			} else if (defaultBoardType != null) {
				BoardType boardType = boardTypeService.findByBoardTypeId(defaultBoardType);
				nodeBoardService.createDefaultBoard(boardType, networkElement);
			
		}
		} catch (Exception e) {
			getLogger().error("Error while applying physical configuration template", e);
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam(KEY_ERROR_SAVING_PHYSICAL_CONFIGURATION,clientNode.getNodeType(),clientNode.getName()), e);
		}
		}

	public void saveCfg(TelecomNodePhyInfoDTO phyInfoImpl, InvNode clientNode, String versionId) throws UcmdbException {
		InvNetworkElement networkElement = invNetworkElementService.loadById(clientNode.getId());
				

		checkType(clientNode, networkElement, versionId);
		saveConfiguration(clientNode, phyInfoImpl, versionId);
		interfaceAssociationRepository.deleteAll(getInterfaceAssociation(clientNode.getId()));
		updateType(clientNode, networkElement, versionId);
	
	}
	

	public void updateType(InvNode clientNode, InvNetworkElement telNode, String versionId) {
		if (clientNode == null || telNode == null || clientNode.getTypeName() == null)
			return;
		if (!hasSameType(clientNode, telNode)) {
			if (PossibleNodeType.IDU.equals(clientNode.getNodeType())) {
				IduType aIduTypeBean = iduTypeService.findByName(clientNode.getTypeName());
				;
				if (aIduTypeBean == null)
					return;
				UcmdbServiceProvider.getInstance().getIduService().updateIduType(clientNode.getId(), aIduTypeBean.getId());
			} else if (PossibleNodeType.ADM.equals(clientNode.getNodeType())) {

				AdmType aAdmTypeBean = admTypeService.findByName(clientNode.getTypeName());
				if (aAdmTypeBean == null)
					return;
				UcmdbServiceProvider.getInstance().getAdmService().updateAdmType(clientNode.getId(), aAdmTypeBean.getId());

			} else if (PossibleNodeType.Router.equals(clientNode.getNodeType())) {

				RouterType aRouterTypeBean = routerTypeService.findByName(clientNode.getTypeName());
				if (aRouterTypeBean == null)
					return;
				UcmdbServiceProvider.getInstance().getRouterService().updateRouterType(clientNode.getId(), aRouterTypeBean.getId());

			}
		}

	}
	
	List<InterfaceAssociation> getInterfaceAssociation(String nodeId){
		return interfaceAssociationRepository.findByNodeId(nodeId);
	}
	@ToBeImplemented(comment="Implementation is missing")
	public boolean saveInterfaceAssociation(InvNode clientNode, List<InterfaceAssociation> interfaceAssociations, String versionId) {	
			boolean hasChanges = false;
			if(interfaceAssociations != null)
			{
////				VersionService versionService = NepServices.getVersionService();
////				TelecomNodeBean<?> serverNode = versionService.getTelecomNode(versionId,clientNode.getId());
//				InvNode serverNode = versionService.findByVersionIdAndNodeId(versionId, clientNode.getId());
//				List<InterfaceAssociation> servLst = getInterfaceAssociation(serverNode.getId());
//				
//				List<InterfaceAssociation> toRemove = new ArrayList<InterfaceAssociation>();
//				List<InterfaceAssociation> toSave = new ArrayList<InterfaceAssociation>();
//				//added InterfaceAssociation
//				for(InterfaceAssociation interfaceAssociation : interfaceAssociations){
//					if(interfaceAssociation.getId() == null){
////						hasChanges = true;
//						interfaceAssociation.setId(idGeneratorService.generateId());
//						toSave.add(interfaceAssociation);
////						getPhyInfoService().addAssociation(serverNode,interfaceAssociation);
////						getAddPersister().addInterfaceAssociation(interfaceAssociation);
//					}
//					else {
//						int indexOf = servLst.indexOf(interfaceAssociation);
//						if(indexOf >= 0){
//							InterfaceAssociation interfaceAssociationServer = servLst.get(indexOf);
//		    				if(!interfaceAssociationServer.getMainInterfaceKey().equals(interfaceAssociation.getMainInterfaceKey()) || 
//		    						!interfaceAssociationServer.getAssociatedInterfaceKey().equals(interfaceAssociation.getAssociatedInterfaceKey())){
////		    					hasChanges = true;
//		    					toRemove.add(interfaceAssociationServer);
//		    					toSave.add(interfaceAssociation);
////		    					getPhyInfoService().removeInterfaceAssociation(serverNode,interfaceAssociationServer);
////		    					getPhyInfoService().addAssociation(serverNode,interfaceAssociation);
////		    					getAddPersister().addInterfaceAssociation(interfaceAssociation);
//		    				}
//						}
//					}
//				}
				
				List<InterfaceAssociation> servLst = getInterfaceAssociation(clientNode.getId());
				List<InterfaceAssociation> toRemove = new ArrayList<InterfaceAssociation>();
				for(InterfaceAssociation interfaceAssociation : servLst){
					if(!interfaceAssociations.contains(interfaceAssociation)){
						toRemove.add(interfaceAssociation);	
						hasChanges = true;
					}
				}
				
//				interfaceAssociationRepository.saveAll(toSave);
				interfaceAssociationRepository.deleteAll(toRemove);
//				for(InterfaceAssociation interfaceAssociation : toRemove){
//					hasChanges = true;
//					getPhyInfoService().removeInterfaceAssociation(serverNode,interfaceAssociation);
//					getDeletePersister().addInterfaceAssociation(interfaceAssociation);
//				}
			}
			
			return hasChanges;
	}

	public void saveConfiguration(InvNode clientNode, TelecomNodePhyInfoDTO newPhyInfoImpl, String versionId) throws UcmdbException {
		
		prepareClientNode(clientNode);
		InvNetworkElement telNode = invNetworkElementService.loadById(clientNode.getId());
		if (telNode == null) {
			throw new ValidationException("The node " + clientNode.getName() + " doesn't exist !");
		}
		
		nodeInterfaceService.checkNodeInterfaceStatus(clientNode, versionId);
		saveCabinetsAndShelfs(clientNode, newPhyInfoImpl, versionId);
		saveSlotsAndBoards(clientNode, newPhyInfoImpl);
		savePorts(clientNode, newPhyInfoImpl, new ArrayList<NodeInterface>(), versionId, null);
		
	}


	private void savePorts(InvNode telNode, TelecomNodePhyInfoDTO newPhyInfoImpl,
			List<NodeInterface> interfacesToDelete, String versionId, Boolean isAutoImporter) throws UcmdbException {
		removePortsToDelete(telNode, interfacesToDelete, versionId);
		
		List<NodeInterfaceBean> interfacesBean = new ArrayList<>(newPhyInfoImpl.getNodeInterfacesList());

		for (NodeInterfaceBean b : interfacesBean) {
			b.setNode(telNode);
		
			BoardBean bb = b.getBoardBean();
			BoardBean nodeBoard = newPhyInfoImpl.getBoardsMap().get(bb.getKey());

			if (nodeBoard == null)
				continue;

			NodeInterface serverInstance = nodeInterfaceService.findByBoardIdAndIndex(nodeBoard.getId_Npt(), b.getIndexOnBoard());
					
			saveNodeInterface(nodeBoard.getNptView(), serverInstance, b, versionId, telNode);


		}
		// Save Virtual Interfaces

		VirtualInterface oldManagementInterface1 = virtualInterfaceService.getManagementInterface1(telNode.getId());
		 
		if (oldManagementInterface1 != null){

			// delete virtual interface
			if (newPhyInfoImpl.getManagementInterface1() == null) {
				if (oldManagementInterface1.getIpData() != null || oldManagementInterface1.getIpDataV6() != null
						|| oldManagementInterface1.getLinkLocalAddress() != null) {
					ipAddressingService.deleteIpNode(oldManagementInterface1.getId(), versionId);
				}

				virtualInterfaceService.delete(oldManagementInterface1);

			}
		}
	}

	private void saveNodeInterface(NodeBoard nodeBoard, NodeInterface nodeInterface, NodeInterfaceBean b,
			String versionId, InvNode telNode) {

		if (nodeInterface == null) {
			nodeInterface = new NodeInterface(b.getId());
			nodeInterface.setInterfaceType(b.getInterfaceType());
		}
		nodeInterface.setInterfaceIndex(b.getIndexOnBoard());
		nodeInterface.setNodeBoardId(nodeBoard.getId());
		nodeInterface.setTrlinks(b.getTrlinkIds());
		nodeInterface.setDumpsScript(b.getDumpsScript());
		nodeInterface.setCommandLine(b.getCommandLine());
		nodeInterface.setStationName(b.getStationName());
		nodeInterface.setLogicalInterface(b.getLogicalInterface());
		nodeInterface.setPhysicalInterface(b.getPhysicalInterface());
		nodeInterface.setCposChannelType(b.getCPOSChannelType());
		if (b.hasConnection()) {
			for (String id : b.getTrlinkIds()) {
				TransmissionLink linkBean = versionService.getTrLink(versionId, id);
				if (linkBean == null) {
					nodeInterface.removeTrlink(id);
					b.removeTrlink(id);
				}
			}
		}
		nodeInterface.setPossibleLevel(b.getPossibleLevel());

		nodeInterface.setRealPortName(b.getRealPortName());
		nodeInterface.setLogicalPortName(b.getLogicalPortName());

		Set<String> timeSlotsForSubinterfaces = new HashSet<String>();
		Collection<SubInterface> oldSubInteraces = null;
		if (nodeInterface != null) {
			oldSubInteraces = nodeInterface.getSubInterfaces();
		}
		List<RouteMap> routeMaps = versionService.getRouteMapByNodeId(versionId, telNode.getId());
		// save subinterface
		Collection<SubInterface> subInterfaceToSave = new HashSet<SubInterface>();
		
		nodeInterfaceService.save(nodeInterface);
	}
	
	private boolean addInterfaceToBeginning(String interfaceId, IPData newIp, List<String> listInterfaceId, String versionId) {
		boolean addToBeginning = false;
		IPData oldInterfaceIp = null;
		
		if (interfaceId != null ) {
			Vector<IPData> ipdatas =  UcmdbServiceProvider.getInstance().getIpDataService().findByNodeIdAndVersionId(interfaceId, versionId);
			if (ipdatas != null && !ipdatas.isEmpty()) oldInterfaceIp = ipdatas.get(0);
		}
		
		if(newIp == null || newIp.getIpAddress() == null || newIp.getIpAddress().isEmpty())
		{
			if(oldInterfaceIp != null)
				addToBeginning = true;
		}
		else
		{
			String ipAdd = newIp.getIpAddress();
			
			// if the old IPData for the interface changed then add the node interface at the beginning
			if(oldInterfaceIp != null && !newIp.getIpAddress().equals(oldInterfaceIp.getIpAddress()))
			{
				addToBeginning = true;
			}
			
			// if the new IPData is already used by another interface in the list then add the node interface at the end
			IPData oldIp = UcmdbServiceProvider.getInstance().getIpDataService().findByVersionIdAndIpAddress(versionId,ipAdd);
			if(oldIp != null)
			{
				String nodeId = (oldIp.getNodeId() != null ? oldIp.getNodeId() : null);
				if(nodeId != null && !interfaceId.equals(nodeId))
				{
					if(listInterfaceId.contains(nodeId))
						addToBeginning = false;
					else
						addToBeginning = true;
				}
			}
		}
		
		return addToBeginning;
	}
	@ToBeImplemented(comment="Implementation is missing")
	private List<NodeInterfaceBean> sortNodeInterfacesByChangedIpData(List<NodeInterfaceBean> interfacesBean,
			String versionId, VersionService versionService2) {
//		List<NodeInterfaceBean> listInterfaces = new ArrayList<NodeInterfaceBean>();// list that contain all sorted interfaces
//		List<NodeInterfaceBean> listLastInterfaces = new ArrayList<NodeInterfaceBean>();// list of interfaces to add at the end of the listInterfaces
//		
//		List<String> listInterfaceId = new ArrayList<String>();
//		for (NodeInterfaceBean nodeInterface : interfacesBean)
//		{
//			if(nodeInterface.getId() != null)
//			{
//				listInterfaceId.add(nodeInterface.getId());
//				
//				Collection<SubInterface> subInterfaces = nodeInterface.getSubInterfaces();
//				for (SubInterface s : subInterfaces)
//				{
//					if(s.getId() != null)
//					{
//						listInterfaceId.add(s.getId());
//					}
//				}
//			}
//		}
		
//		for (NodeInterfaceBean nodeInterface : interfacesBean)
//		{
//			String nodeId = nodeInterface.getId();
//			boolean addToBeggining = false;
//			if(nodeId != null && )
//			{
//				IPData newIp = UcmdbServiceProvider.getInstance().getIpDataService().loadById(nodeInterface.getIpData());
//				addToBeggining = addInterfaceToBeginning(nodeId, newIp, listInterfaceId, versionId);
//				if(addToBeggining == false)
//				{
//					Collection<SubInterface> newSubInterfaces = nodeInterface.getSubInterfaces();
//					// check saved subInterfaces
//					NodeInterfaceBean serverInterface = versionService.getNodeInterfaceBean(versionId,nodeId);
//					if(serverInterface != null && serverInterface.getSubInterfaces() != null && serverInterface.getSubInterfaces().size() > 0)
//					{
//						Collection<SubInterface> savedSubInterfaces = serverInterface.getSubInterfaces();
//						if(newSubInterfaces == null || newSubInterfaces.size() == 0)
//							addToBeggining = true;
//						else if(savedSubInterfaces.size() > newSubInterfaces.size())
//						{
//							addToBeggining = true;
//						}
//						else
//						{
//							for (SubInterface s : savedSubInterfaces)
//							{
//								if(!newSubInterfaces.contains(s))
//								{
//									addToBeggining = true;
//									break;
//								}
//							}
//						}
//					}
//					
//					if(addToBeggining == false)
//					{
//						if(newSubInterfaces != null && newSubInterfaces.size() > 0)
//							for (SubInterface subInterface : newSubInterfaces)
//							{
//								String subIntId = subInterface.getId();
//								if(subIntId != null && !subIntId.isEmpty())
//								{
//									IPData subInterfaceIp = UcmdbServiceProvider.getInstance().getIpDataService().loadById(subInterface.getIpdata());
//									boolean subInterfaceIsChanged = addInterfaceToBeginning(subIntId, subInterfaceIp, listInterfaceId, versionId);
//									if(subInterfaceIsChanged)
//									{
//										addToBeggining = true;
//										break;
//									}
//								}
//							}
//					}
//				}
//			}
//			
//			if(addToBeggining)
//				listInterfaces.add(nodeInterface);
//			else
//			{
//				listLastInterfaces.add(nodeInterface);
//			}
//		}
//		
//		if(listLastInterfaces.size() > 0)
//			listInterfaces.addAll(listLastInterfaces);
//		
		return null;
	}
	@ToBeImplemented(comment="Implementation is missing")
	private void savePortAdditionalInfo(NodeInterface nodeInterface,
			Collection<ElementAdditionalInfo> updatedAdditionalInfo, String versionId) {
		// TODO Auto-generated method stub

	}
	@ToBeImplemented(comment="Implementation is missing")
	private void removePortsToDelete(InvNode node, List<NodeInterface> interfacesToDelete, String versionId) throws UcmdbException {
//		VersionService versionService = NepServices.getVersionService();
		for (NodeInterface interf : interfacesToDelete)
		{
			if(interf.getId() == null)
				continue;

//			NodeInterfaceBean nodeInterfaceBean = versionService.getNodeInterfaceBean(versionId,interf.getId());
//			if(nodeInterfaceBean == null)
//				continue;
			
//			removeNodeInterface(telNode.getID_NPT(), nodeInterfaceBean, versionId, true);
//			TODO add infos if method needed
			nodeInterfaceService.removeNodeInterface(node, interf, versionId, true, null);
		}

	}

	private void saveSlotsAndBoards(InvNode clientNode, TelecomNodePhyInfoDTO newPhyInfoImpl) throws UcmdbException{
		
		Map<String, BoardBean> boardsMap = newPhyInfoImpl.getBoardsMap();
		Map<String, NodeSlot> slotsForNode = new HashMap<String, NodeSlot>();


		for (BoardBean b : boardsMap.values()) {

			NodeBoard nodeBoard = nodeBoardService.findBoardByNodeAndCabinetAndSlot(clientNode.getVersionId(),
					clientNode.getId(), clientNode.getNodeType().toString(), b.getCabinet(), b.getShelf(), b.getSlot(), b.getIndexOnSlot());

			if (nodeBoard == null) nodeBoard = new NodeBoard(b.getId_Npt());
			


			NodeSlot nodeSlot = null;
			String slotKey = b.getCabinet() + "_" + b.getShelf() + "_" + b.getSlot();

			
			nodeSlot = slotsForNode.getOrDefault(slotKey, nodeSlotService.findByNodeIdAndKey(clientNode.getId(), b.getCabinet(), b.getShelf(), b.getSlot()));
			
			if (nodeSlot == null) {
	
				NodeCabinet cabinetBean = newPhyInfoImpl.getCabinets().get(b.getCabinet() + "");
				String cabinetType = NodeCabinet.RACK;
				String shelfType = NodeShelf.SUB_RACK;
				String shelfId = null;
				int startRU = 1;
				if (cabinetBean != null) {
					cabinetType = cabinetBean.getCabinetType() == null ? NodeCabinet.RACK
							: cabinetTypeService.loadById(cabinetBean.getCabinetType()).getCabinetTypeCode();
					if (b.getIndexOnCartRidge() == null) {

						ShelfBean shelfBean = newPhyInfoImpl.getShelves().get(b.getCabinet() + "_" + b.getShelf());
						shelfId = shelfBean.getID_NPT();
						if (shelfBean != null) {
							shelfType = shelfBean.getShelfType() == null ? NodeShelf.SUB_RACK
									:physicalConfigurationShelfTypeService.
									findAnyMatching(QShelfType.shelfType.shelfTypeId.eq(shelfBean.getShelfType()))
									.stream()
									.findFirst().get().getShelfTypeCode();
							startRU = shelfBean.getStartRu();
						}
					} 

				}


				
				nodeSlot = new NodeSlot(idGeneratorService.generateId());
				nodeSlot.setNodeId(clientNode.getId());
				nodeSlot.setNodeType(clientNode.getNodeType().toString());
				nodeSlot.setVersionId(clientNode.getVersionId());
				nodeSlot.setSlotIndex(b.getSlot());
				nodeSlot.setShelf(shelfId);
				nodeSlotService.save(nodeSlot);
			}
		

			
				slotsForNode.put(slotKey, nodeSlot);
				BoardType boardDictionnary = boardTypeService.
						findAnyMatching(QBoardType.boardType.boardTypeCode.eq(b.getBoardType())).stream().findFirst().get();
						

				nodeBoard.setBoardIndexOnSlot(b.getIndexOnSlot());
				nodeBoard.setBoardTypeCode(boardDictionnary.getBoardTypeCode());
				nodeBoard.setRelatedNodeBoard(b.getRelatedBoardType());
				nodeBoard.setSlotId(nodeSlot.getId());
				nodeBoard.setTransmissionDirection(b.getDirection());
				nodeBoard.setTerminalId(b.getTerminalId());
				nodeBoard.setFarEndId(b.getFarEndId());
				nodeBoard.setProtection(false);
				nodeBoard.setSupportPmp(b.isSupportPmp());
				nodeBoard.setXpicSupport(b.isXpicSupport());
				nodeBoard.setXpicBoard(false);
				nodeBoard.setMaximumCapacity(b.getMaximumCapacity());
				nodeBoard.setIsOdukProtection(b.getIsOdukProtection() != null ? b.getIsOdukProtection() : false);
				nodeBoard.setIsTransponderProtection(
						b.getIsTransponderProtection() != null ? b.getIsTransponderProtection() : false);
//				if (!newBoard && nodeBoardService.hasMultipleTrlinks(b.getNode(), b) && !nodeBoard.isSupportPmp())
//					nodeBoard.setSupportPmp(true);

				String caption = nodeBoardService.getBoardCaption(b,  clientNode.getVersionId(), clientNode);
				nodeBoard.setCaption(caption);
				nodeBoard.setDescription(b.getDescription());
				nodeBoard.setManufacturerName(b.getManufacturerName());
				
				if (b.getManufacturingDate()!=null && DateUtils.isValidDate(b.getManufacturingDate()))
					nodeBoard.setManufacturingDate(b.getManufacturingDate());
				nodeBoard.setModel(b.getModel());
				nodeBoard.setPartNumber(b.getPartNumber());
				nodeBoard.setBoardSerialNumber(b.getBoardSerialNumber());

				nodeBoard.setDescription(b.getDescription());
				nodeBoard.setIssueNumber(b.getIssueNumber());

				nodeBoard.setUsedTechnology(b.getBoardView().getUsedTechnology());
				nodeBoard.setInterfaceType(b.getBoardView().getInterfaceType());
				nodeBoard.setRanInterfaceTransmissionTechnology(
						b.getBoardView().getRanInterfaceTransmissionTechnology());
				if (b.getPowerConsumption() != null)
					nodeBoard.setPowerConsumption(b.getPowerConsumption());
				else
					nodeBoard.setPowerConsumption(boardDictionnary.getPower());

				nodeBoard.setAdditionalInformation(b.getAdditionalInformation());
				nodeBoard.setDimensionsAndWeight(b.getDimensionsAndWeight());
				nodeBoard.setAmplifierGain(b.getAmplifierGain());

				nodeBoard.setMinRxSensitivity(b.getMinRxSensitivity());
				nodeBoard.setMaxRxSensitivity(b.getMaxRxSensitivity());
				nodeBoard.setReceiverSensitivity(b.getReceiverSensitivity());
				nodeBoard.setOutputPower(b.getOutputPower());
				nodeBoard.setNoseFigure(b.getNoseFigure());
				nodeBoard.setBandwidth(b.getBandwidth());
				nodeBoard.setOsnrTolerance(b.getOsnrTolerance());
				nodeBoard.setZeroDispersionSlope(b.getZeroDispersionSlope());
				nodeBoard.setChromaticDispersionSlope(b.getChromaticDispersionSlope());
				nodeBoard.setAttenuation(b.getAttenuation());
				nodeBoard.setOutputPower(b.getOutputPower());
				nodeBoard.setNetStatus(b.getBoardView().getNetStatus());
				nodeBoard.setDumpsSerialNumber(b.getDumpsSerialNumber());
				nodeBoard.setVersion(clientNode.getVersionId());
				// add board to slot
//				nodeBoard.setNodeInterfaces(new ArrayList<NodeInterface>());

				Collection<ElementAdditionalInfo> additionalInfos = new ArrayList<>(
						elementAdditionalInfoService.findByElementId(b.getID_NPT()));

				elementAdditionalInfoService.updateAdditionalValue(additionalInfos,
						ElementAdditionalInfoFixed.SERIAL_NUMBER_ATTRIBUTE_NAME, nodeBoard.getBoardSerialNumber(),
						b.getID_NPT(), ElementType.Board,  clientNode.getVersionId());
				// Reset serial number value if already exists
				if (nodeBoard.getBoardSerialNumber() != null
						&& !elementAdditionalInfoService.isAssetIdAvailable(nodeBoard.getId(), b.getQualifiedName(),
								ElementAdditionalInfoFixed.SERIAL_NUMBER_ATTRIBUTE_NAME,
								nodeBoard.getBoardSerialNumber(), ElementType.Board, new StringBuffer(),
								clientNode.getObjectId(), clientNode.getName(), clientNode.getVersionId())) {
					nodeBoard.setBoardSerialNumber(null);
				}
//			}

			NodeBoard newBoard = nodeBoardService.save(nodeBoard);
			b.setId_Npt(newBoard.getId());
		}
	}

	private void saveCabinetsAndShelfs(InvNode clientNode, TelecomNodePhyInfoDTO newPhyInfoImpl, String versionId) {
		Map<String, NodeCabinet> cabinets = newPhyInfoImpl.getCabinets();

		if (cabinets == null) return;
		for (NodeCabinet clientCabinet : cabinets.values()) {

			NodeCabinet serverCabinet = null;
			
			if (serverCabinet == null) {
				CabinetType type = UcmdbServiceProvider.getInstance().getCabinetTypeService().loadById(clientCabinet.getCabinetType());
				serverCabinet = nodeCabinetService.createNodeCabinet(clientNode.getId(), clientNode.getNodeType(),
						clientCabinet.getCabinetIndex(), type.getCabinetTypeCode(), versionId);
			}
			serverCabinet = nodeCabinetService.copyCabinetData(serverCabinet, clientCabinet);
			//serverCabinet.setNode(clientNode);
			if (serverCabinet.getSerialNumber() == null) {
//						ErrorHandlerService.getInstance().addImportWarn(
//								"Element " + clientCabinet.getQualifiedName() + " serial number is empty",
//								NeTypes.ASSET, Category.MISSING_SERIAL_NUMBER);
			}
			// Reset serial number value if already exists
			if (serverCabinet.getSerialNumber() != null && !serverCabinet.getSerialNumber().isEmpty()
					&& clientNode != null
					&& !elementAdditionalInfoService.isAssetIdAvailable(serverCabinet.getId(),
							serverCabinet.getQualifiedName(),
							ElementAdditionalInfoFixed.SERIAL_NUMBER_ATTRIBUTE_NAME,
							serverCabinet.getSerialNumber(), ElementType.Cabinet, new StringBuffer(),
							clientNode.getObjectId(), clientNode.getName(), versionId)) {
				serverCabinet.setSerialNumber(null);
			}
			Collection<ElementAdditionalInfo> additionalInfos = new ArrayList<>(
					elementAdditionalInfoService.getElementAdditionalInfo(versionId, serverCabinet.getId()));
			elementAdditionalInfoService.updateAdditionalValue(additionalInfos,
					ElementAdditionalInfoFixed.SERIAL_NUMBER_ATTRIBUTE_NAME, serverCabinet.getSerialNumber(),
					serverCabinet.getId(), ElementType.Cabinet, versionId);
			serverCabinet.setNodeId(clientNode.getId());
			serverCabinet.setNodeType(clientNode.getNodeType().toString());
			nodeCabinetService.save(serverCabinet);
			if (newPhyInfoImpl.getShlefsByCabinet(clientCabinet.getId()).size() == 0)
				continue;
			for (ShelfBean clientShelf : newPhyInfoImpl.getShlefsByCabinet(clientCabinet.getId())) {

				String shelfType = NodeShelf.SUB_RACK;
				int startRU = 1;

				NodeShelf serverShelf = null;
				if (serverShelf == null) {
					shelfType = clientShelf.getShelfType() == null ? NodeShelf.SUB_RACK
							: physicalConfigurationShelfTypeService.
							findAnyMatching(QShelfType.shelfType.shelfTypeId.eq(clientShelf.getShelfType()))
							.stream()
							.findFirst().get().getShelfTypeCode();
					startRU = clientShelf.getStartRu();
					serverShelf = nodeShelfService.createNodeShelf(clientNode.getId(), clientNode.getNodeType(),
							clientCabinet.getCabinetIndex(), clientShelf.getShelfIndex(), shelfType, startRU,
							versionId);
					clientShelf.getShelfView().setId(serverShelf.getId());
				}
				serverShelf = NodeShelfService.copyShelfData(serverShelf, clientShelf.getNptView());

				if (serverShelf.getSerialNumber() == null) {
//						ErrorHandler.getInstance().addImportWarn("Element " + shelfBean.getQualifiedName()+ " serial number is empty", NeTypes.ASSET, Category.MISSING_SERIAL_NUMBER);
//						String neName = shelfBean.getNode()!=null?shelfBean.getNode().getNptName():null;
//						ErrorHandler.getInstance().addMissingSerialNumberError(ElementType.Shelf,shelfBean.getQualifiedName(),neName);
				}
				// Reset serial number value if already exists
				if (serverShelf.getSerialNumber() != null && !serverShelf.getSerialNumber().isEmpty()
						&& clientNode != null
						&& !elementAdditionalInfoService.isAssetIdAvailable(serverShelf.getId(),
								clientShelf.getQualifiedName(),
								ElementAdditionalInfoFixed.SERIAL_NUMBER_ATTRIBUTE_NAME,
								serverShelf.getSerialNumber(), ElementType.Shelf, new StringBuffer(),
								clientNode.getObjectId(), clientNode.getName(), versionId)) {
					serverShelf.setSerialNumber(null);
				}
				additionalInfos = new ArrayList<>(
						elementAdditionalInfoService.getElementAdditionalInfo(versionId, serverShelf.getId()));
				elementAdditionalInfoService.updateAdditionalValue(additionalInfos,
						ElementAdditionalInfoFixed.SERIAL_NUMBER_ATTRIBUTE_NAME, serverShelf.getSerialNumber(),
						serverShelf.getId(), ElementType.Shelf, versionId);
				nodeShelfService.save(serverShelf);
			} // end shelf loop

				
		} // end cabinets loop
	}

	private boolean checkSignalFlow(Map<String, SignalFlow> newFlows, InvNode clientNode, TelecomNodePhyInfoDTO newPhyInfoImpl, Map<String, Set<NodeInterfaceInfo>>interfacesOldInfo) throws UcmdbException{
		for (String key : newFlows.keySet())
		{
			SignalFlow flow = newFlows.get(key);
//			NodeInterface nodeInterface1 = nodeInterfaceService.loadById(flow.getInterface1Id());//getNodeInterface(flow.getInterface1Id(), clientNode);
//			NodeInterface nodeInterface2 = nodeInterfaceService.loadById(flow.getInterface2Id());// getNodeInterface(flow.getInterface2Id(), clientNode);
			NodeInterfaceBean nodeInterface1 = newPhyInfoImpl.getNodeInterfacesList().stream().filter(n -> n.getID_NPT().equals(flow.getInterface1Id())).findFirst().orElse(null); 
			NodeInterfaceBean nodeInterface2 = newPhyInfoImpl.getNodeInterfacesList().stream().filter(n -> n.getID_NPT().equals(flow.getInterface2Id())).findFirst().orElse(null); 
			
			if(nodeInterface1 != null && nodeInterface2 != null)
			{
				
				InvNodeInterface invNodeInterface1 = invNodeInterfaceService.loadById(nodeInterface1.getNodeInterface().getId());
				InvNodeInterface invNodeInterface2 = invNodeInterfaceService.loadById(nodeInterface2.getNodeInterface().getId());
				
				BoardBean board1 = nodeInterface1.getBoardBean();
				BoardBean board2 = nodeInterface2.getBoardBean();
				
				NodeInterfaceType interface1Type = nodeInterface1.getInterfaceType();
				NodeInterfaceType interface2Type = nodeInterface2.getInterfaceType();
				
				if(board1 != null && board2 != null && interface1Type != null && interface2Type != null)
				{
					if((nodeInterfaceService.isLambdaLine(nodeInterface1.getNodeInterface()) && (interface2Type.carryLambda()) 
							&& nodeBoardService.isLambda(board2.getBoardView())) || (nodeInterfaceService.isLambdaLine(nodeInterface2.getNodeInterface()) && (interface1Type.carryLambda()) 
									&& nodeBoardService.isLambda(board1.getBoardView())))
					{
						Float frequency1 = lammbdaRouteService.getFrequencyForInterface(invNodeInterface1, clientNode.getVersionId());
						Float frequency2 = lammbdaRouteService.getFrequencyForInterface(invNodeInterface2, clientNode.getVersionId());
						
						Float oldFrequency1 = null;
						
						if(frequency1 != null)
						{
							InvNodeInterface oldInterface1 = invNodeInterfaceService.loadById(flow.getInterface1Id());
							
							oldFrequency1 = lammbdaRouteService.getFrequencyForInterface(oldInterface1, clientNode.getVersionId());
							if(!frequency1.equals(oldFrequency1))
								nodeInterfaceService.checkFrequency(nodeInterface1, clientNode, interfacesOldInfo);
						}
						
						Float oldFrequency2 = null;
						
						if(frequency2 != null)
						{
							InvNodeInterface oldInterface2 =  invNodeInterfaceService.loadById(flow.getInterface2Id());
							
							oldFrequency2 = lammbdaRouteService.getFrequencyForInterface(oldInterface2, clientNode.getVersionId());
							if(!frequency2.equals(oldFrequency2))
								nodeInterfaceService.checkFrequency(nodeInterface2, clientNode, interfacesOldInfo);
							
						}
						if(frequency1 != null && frequency2 != null)
						{
							if(!frequency1.equals(frequency2))
								throw new UcmdbException(nodeInterface1.toString() + " And " + nodeInterface2.toString() + " Must have the same frequency !");
						}
					}
				}
			}
		}
		
		return false;
	}

	private void checkLineCapacity(Map<String, SignalFlow> newFlows,
			Map<String, SignalFlow> oldFlows, String versionId) {

		Map<NodeInterface, Set<NodeInterface>> clientInterfaces = new HashMap<NodeInterface, Set<NodeInterface>>();
		for (String key : newFlows.keySet())
		{
			if(!oldFlows.containsKey(key))
			{
				SignalFlow flow = newFlows.get(key);
				NodeInterface nodeInterface1 = nodeInterfaceService.loadById(flow.getInterface1Id());
				NodeInterface nodeInterface2 = nodeInterfaceService.loadById(flow.getInterface2Id());
				if(nodeInterface1 != null && nodeInterface2 != null)
				{
					NodeInterface clientNode = null;
					NodeInterface lineNode = null;
					if(nodeInterfaceService.isLambdaLine(nodeInterface1) && nodeInterfaceService.isLambdaClient(nodeInterface2))
					{
						lineNode = nodeInterface1;
						clientNode = nodeInterface2;
					}
					else if(nodeInterfaceService.isLambdaLine(nodeInterface2) && nodeInterfaceService.isLambdaClient(nodeInterface1))
					{
						lineNode = nodeInterface2;
						clientNode = nodeInterface1;
					}
					if(lineNode != null)
					{
						Set<NodeInterface> clientSet = clientInterfaces.get(lineNode);
						if(clientSet == null)
							clientSet = new HashSet<NodeInterface>();
						clientSet.add(clientNode);
						clientInterfaces.put(lineNode, clientSet);
					}
				}
			}
		}
		try {
			nodeInterfaceService.checkLinesMapping(clientInterfaces, versionId);
		} catch (UcmdbException e) {
			getLogger().error(e.getMessage());
		}
	}

	private Set<NodeBoard> checkBoards(InvNode clientNode, TelecomNodePhyInfoDTO phyInfoImpl,
			Map<String, Set<NodeInterfaceInfo>> interfacesOldInfo, String versionId) {
		Map<String, NodeBoard> oldBoard = nodeBoardService.findByNodeId(clientNode.getId(), versionId);
		Map<String, BoardBean> newBoard = phyInfoImpl.getBoardsMap();
		Set<NodeBoard> boards = new HashSet<NodeBoard>();
		for (NodeBoard board : oldBoard.values()) {
			if (newBoard.get(nodeBoardService.getBoardKey(board)) == null) {
//				if (!oldBoard.containsKey(boardId))
//					continue;
//				NodeBoard board = oldBoard.get(boardId);
				NodeSlot slot = nodeSlotService.loadById(board.getSlotId());
				if (slot != null) {
					checkBoardConnectivity(interfacesOldInfo, clientNode, board, slot, versionId);
					boards.add(board);
				}
			}
		}
		return boards;
	}

	private void checkBoardConnectivity(Map<String, Set<NodeInterfaceInfo>> interfacesOldInfo, InvNode clientNode,
			NodeBoard board, NodeSlot slot, String versionId) {
		StringBuffer errorMessage = new StringBuffer();

// 		for (NodeInterfaceBean interfaceNode : getPhyInfoService().buildNodeInterfaces(board.getNode(),board))
//		{
//			errorMessage.append(checkInterfacesInfo(interfaceNode));
//		}
//		
//		if(errorMessage.length() > 0 && !isSyncVersion)
//			throw new NptException(errorMessage.toString());
	}

	/**
	 * @param interfaceBean
	 * @return the reason to not delete interfaceBean
	 */
	private String checkInterfacesInfo(NodeInterface interfaceBean) {

		StringBuffer message = new StringBuffer();

//		Set<NodeInterfaceInfo> infos = interfacesOldInfo.get(interfaceBean.getKey());
//		
//		if(infos != null && mappingInterfaces.get(interfaceBean.getKey()) == null)
//		{
//			for (NodeInterfaceInfo info : infos)
//			{
//				if(!info.canBeWithoutBoard() && info.getType() != INFOTYPE.LogicalCircuit)
//				{
//					if(info.getType() == INFOTYPE.SignalFlow)
//					{
//						boolean found = false;
//						SignalFlow flow = (SignalFlow) info.getInfo();
//						
//						if(clientNode != null)
//							
//							for (SignalFlow signalFlow : ((Wdm) clientNode).getSignalFlows().values())
//							{
//								if(signalFlow.getId().equals(flow.getId()))
//								{
//									found = true;
//									break;
//								}
//							}
//						if(!found)
//							continue;
//					}
//					
//					if(info.getType() != INFOTYPE.IPData && info.getType() != INFOTYPE.IPDataV6 && info.getType() != INFOTYPE.LinkLocal)
//					{
//						message.append(info.toString() + "\n");
//					}
//					
//				}
//			}
//		}
		if (message.length() > 0)
			return "Cannot delete the interface: \n" + message.toString();
		return "";
	}

	private void prepareClientNode(InvNode clientNode) {
		fillAutoXPICConnectiveSlot(clientNode);

	}

	private void fillAutoXPICConnectiveSlot(InvNode clientNode) {

		if (clientNode instanceof InvIdu && ((InvIdu) clientNode).getXpicAbility() && clientNode.getType() != null) {
			EquipmentModel eq = invEquipmentModelService.getEquipmentModelByDisplayName(clientNode.getTypeModel());

			if (eq == null)
				return;

			if (eq.getAutoXpicInConectiveSlot()) {
				List<BoardBean> boards = new ArrayList<BoardBean>();
				Collections.sort(boards, new Comparator<BoardBean>() {
					@Override
					public int compare(BoardBean o1, BoardBean o2) {
						if (o1.getShelf() > o2.getShelf()) {
							return 1;
						} else if (o1.getShelf() < o2.getShelf()) {
							return -1;
						} else
							return (o1.getSlot() > o2.getSlot()) ? 1 : -1;
					}
				});
				for (int i = 0; i < boards.size() - 1; i++) {
					BoardBean board = boards.get(i);
					// if(board.getSlot() % 2 == 1)
					{
						BoardBean board2 = boards.get(i + 1);
						if (board.getSlot() == (board2.getSlot() - 1)) // connective board
						{
							if (board.isXpicSupport() && board.getXpicBoardInstance() == null && board2.isXpicSupport()
									&& board2.getXpicBoardInstance() == null
									&& howManyMainXpicBoard(board2, clientNode) == 0
									&& howManyMainXpicBoard(null, clientNode) == 0) {
								board.setXpicBoardInstance(board2);
							}
						}
					}
				}
			}
		}

	}
	@ToBeImplemented(comment="Implementation is missing")
	private int howManyMainXpicBoard(BoardBean board2, InvNode clientNode) {
		// TODO Auto-generated method stub
		return 0;
	}

	private void checkType(InvNode clientNode, InvNetworkElement telNode, String versionId) {
		if (clientNode == null || telNode == null || clientNode.getNodeType() == null)
			return;
		if (!hasSameType(clientNode, telNode)) {
			if (PossibleNodeType.IDU.equals(clientNode.getNodeType())) {
				IduType aIduTypeBean = ((IduType) iduTypeService.findByName(clientNode.getTypeName()));
				if (aIduTypeBean == null)
					throw new ValidationException("Node type not found");
			}
		}

	}

	private boolean hasSameType(InvNode clientNode, InvNetworkElement telNode) {
		if (clientNode != null && telNode != null) {
			if (clientNode.getTypeId() == null && telNode.getTypeId() == null)
				return true;
			if (clientNode.getTypeId() != null && telNode.getTypeId() != null)
				if (clientNode.getTypeId().equals(telNode.getTypeId()))
					return true;
		}
		return false;
	}

	public TelecomNodePhyInfoDTO loadConfigurationFromTemplate(InvNode networkElement,
			InvPhysConfTemplate physTemplate) {
		TelecomNodePhyInfoDTO telecomNodePhyInfo = new TelecomNodePhyInfoDTO();
		for (InvCabinetTemplate cabinetTemplate : invCabinetTemplateService.findByPhysConfTemp(physTemplate.getId())) {
			NodeCabinet cabinetBean = new NodeCabinet(networkElement, cabinetTemplate.getCabinetIndex(),
					cabinetTemplate.getCabinetType());
			cabinetBean.setId(idGeneratorService.generateId());
			telecomNodePhyInfo.addCabinet(cabinetBean);
			for (InvShelfTemplate shelfTemp : invShelfTemplateService.findByCabinetTemp(cabinetTemplate.getId())) {
				NodeShelf nodeShelf = new NodeShelf(cabinetBean, shelfTemp.getShelfIndex(), shelfTemp.getStartRu(),
						shelfTemp.getShelfType());
				nodeShelf.setId(idGeneratorService.generateId());
				nodeShelf.setCabinet(cabinetBean.getId());
				ShelfBean shelfBean = new ShelfBean(cabinetBean, shelfTemp.getShelfIndex(), shelfTemp.getStartRu(),
						shelfTemp.getShelfType());
				telecomNodePhyInfo.addShelf(cabinetBean.getCabinetIndex() + "_" + nodeShelf.getShelfIndex(), shelfBean);
				for (InvBoardTemplate boardTemp : invBoardTemplateService.findByShefTemp(shelfTemp.getId())) {
					BoardType boardType = boardTypeService.findByBoardTypeId(boardTemp.getBoardType());
					
					NodeBoard nodeBoard = new NodeBoard(networkElement, cabinetBean.getCabinetIndex(),
							nodeShelf.getShelfIndex(), boardTemp.getSlot(), boardTemp.getIndexOnSlot(), boardType, null,
							null);
					nodeBoard.setId(idGeneratorService.generateId());
					BoardBean boardBean = new BoardBean(networkElement.getId(), cabinetBean.getCabinetIndex(),
							nodeShelf.getShelfIndex(),  boardTemp.getSlot(), nodeBoard);
					telecomNodePhyInfo.addBoard(boardBean);
					for (InvInterfaceTemplate interfaceTemp : invInterfaceTemplateService
							.findByBoardTemp(boardTemp.getId())) {
						NodeInterface nodeInterface = new NodeInterface(interfaceTemp.getIndexOnBoard(),
								interfaceTemp.getNodeInterfaceType(), null);
						nodeInterface.setSfpDescription(interfaceTemp.getDescription());
						nodeInterface.setId(idGeneratorService.generateId());
						NodeInterfaceBean interfaceBean = new NodeInterfaceBean(boardBean, nodeInterface);
						telecomNodePhyInfo.addInterface(interfaceBean);
					}
				}

			}

		}
		return telecomNodePhyInfo;
	}
	
	@ToBeImplemented(comment="Impelementation is missing")
	public void removeNodeWithConfiguration(String versionId,InvNode node) throws UcmdbException {
	
		Collection<NodeSlot> slots = nodeSlotService.getNodeSlotsForNode(versionId, node.getId());
		Map<String, NodeCabinet> cabinets = new TreeMap<String, NodeCabinet>();
		Map<String, NodeShelf> shelfs = new TreeMap<String, NodeShelf>();
		Map<String, NodeCartRidgeShelf> cartRidgeShelfs = new TreeMap<String, NodeCartRidgeShelf>();
		Collection<NodeCabinet> nodeCabinets = nodeCabinetService.findByNodeId(node.getId(),versionId);
		if(node != null)
		{
			for (NodeCabinet cabinet : nodeCabinets)
			{
				NodeCabinet nodeCabinet = nodeCabinetService.findByVersionIdAndId(versionId,cabinet.getID_NPT());
				
				if(nodeCabinet != null)
				{
					cabinets.put(nodeCabinet.getId(), nodeCabinet);
					
					Collection<NodeShelf> nodeShelfs = nodeShelfService.findByCabinet(nodeCabinet);
					if(nodeShelfs != null)
					{
						for (NodeShelf shelf : nodeShelfs)
						{
							NodeShelf nodeShelf = nodeShelfService.findByVersionIdAndId(versionId,shelf.getId());
							if(nodeShelf != null)
							{
								shelfs.put(nodeShelf.getId(), nodeShelf);
							}
						}
					}
					if(cabinet.getCartRidgeBeanMap() != null)
					{
						for (CartRidgeBean cartRidgeBean : cabinet.getCartRidgeBeanMap().values())
						{
							NodeShelf nodeShelf = nodeShelfService.findByVersionIdAndId(versionId,cartRidgeBean.getID_NPT());
							if(nodeShelf != null)
							{
								shelfs.put(nodeShelf.getId(), nodeShelf);
							}
							if(cartRidgeBean.getCartRidgeShelfBeanMap() != null)
							{
								for (CartRidgeShelfBean cartRidgeShelfBean : cartRidgeBean.getCartRidgeShelfBeanMap().values())
								{
									NodeCartRidgeShelf nodeCartRidgeShelf = nodeCartRidgeShelfService.findByVersionIdAndId(versionId, cartRidgeShelfBean.getID_NPT());
									if(nodeCartRidgeShelf != null)
									{
										cartRidgeShelfs.put(nodeCartRidgeShelf.getId(), nodeCartRidgeShelf);
									}
								}
							}
						}
					}
				}
			}
		}
		for (NodeSlot slot : slots)
		{
			List<NodeBoard> nodeBoards = UcmdbServiceProvider.getInstance().getNodeBoardService().findBySlotId(slot.getId());
			
			if(nodeBoards != null)
			{
				//List<NodeBoard> boards = new ArrayList<>(slot.getNodeBoards());
				for (NodeBoard board : nodeBoards)
				{
					historyDeletedItemService.considerItem(board);
					warehouseHistoryTrackerService.considerItem(board);
					
					if(board.getNodeInterfaces() != null)
					{
						for (NodeInterface interfaceBoard : board.getNodeInterfaces())
						{
							NodeInterfaceBean nodeInterfaceBean = versionService.getNodeInterfaceBean(versionId, interfaceBoard.getId());
							//removeNodeInterface(node, nodeInterfaceBean, versionId, false);
						}
					}
					
					/*
					 * deleteService.considerDeleteNodeBoard(versionId, node.getID_NPT(), board);
					 * removeBoard(idNpt, board, slot, versionId);
					 * VersionUpdateManager.getInstance().deleteBoardBean(versionId, board.getId());
					 * 
					 * getAddPersister().removeNodeBoard(board.getId());
					 * getDeletePersister().addNodeBoard(board);
					 */
				}
			}
			
			/*
			 * NodeShelfCommon shelf = slot.getShelf(); if((shelf != null)) { if(shelf
			 * instanceof NodeShelf) shelfs.put(((NodeShelf) shelf).getId(), ((NodeShelf)
			 * shelf)); else cartRidgeShelfs.put(((NodeCartRidgeShelf) shelf).getId(),
			 * ((NodeCartRidgeShelf) shelf)); NodeCabinet cabinet = shelf.getCabinet();
			 * if(cabinet != null) { cabinets.put(cabinet.getId(), cabinet); } }
			 * 
			 * getAddPersister().removeNodeSlot(slot.getId());
			 * getDeletePersister().addNodeSlot(slot);
			 * VersionUpdateManager.getInstance().deleteNodeSlot(versionId, slot.getId(),
			 * node);
			 */
		}
		
		/*for (NodeCartRidgeShelf nodeCartRidgeShelf : cartRidgeShelfs.values())
		{
			getAddPersister().removeNodeCartRidgeShelf(nodeCartRidgeShelf.getId());
			getDeletePersister().addNodeCartRidgeShelf(nodeCartRidgeShelf);
			VersionUpdateManager.getInstance().deleteNodeCartRidgeShelf(versionId, nodeCartRidgeShelf.getId());
		}
		
		for (NodeShelf shelf : shelfs.values())
		{
			deleteService.deleteShelfToSaveAsset(shelf);
			deleteService.considerDeleteNodeShelf(versionId, node.getID_NPT(), shelf);
			getAddPersister().removeNodeShelf(shelf.getId());
			getDeletePersister().addNodeShelf(shelf);
			AdditionalInfoManager.getInstance().deleteElementAdditionalInfo(shelf, versionId);
			VersionUpdateManager.getInstance().deleteNodeShelf(versionId, shelf.getId());
		}
		
		for (NodeCabinet cabinet : cabinets.values())
		{
			deleteService.deleteCabinetToSaveAsset(cabinet);
			getAddPersister().removeNodeCabinet(cabinet.getId());
			getDeletePersister().addNodeCabinet(cabinet);
			AdditionalInfoManager.getInstance().deleteElementAdditionalInfo(cabinet, versionId);
			VersionUpdateManager.getInstance().deleteNodeCabinet(versionId, cabinet.getId());
		}
		
		List<InterfaceAssociation> list = getPhyInfoService().getInterfaceAssociation(node);
		if(list != null)
		{
			for(InterfaceAssociation interfaceAssociation : list){
				getAddPersister().removeInterfaceAssociation(interfaceAssociation.getId());
				getDeletePersister().addInterfaceAssociation(interfaceAssociation);
			}
		}
		
		if(node instanceof Wdm)
		{
			Collection<SignalFlow> flows = new HashSet<SignalFlow>();
			flows.addAll(((Wdm) node).getSignalFlows().values());
			for (SignalFlow flow : flows)
			{
				getAddPersister().removeSignalFlow(flow.getId());
				getDeletePersister().addSignalFlow(flow);
				VersionUpdateManager.getInstance().deleteSignalFlow(node.getVersionId(), flow);
			}
		}
		VirtualInterface virtualInterface = versionService.getManagementInterface1ByNodeId(versionId,idNpt);
		if(virtualInterface != null)
		{
			if(virtualInterface.getIpData() != null || virtualInterface.getIpDataV6() != null || virtualInterface.getLinkLocalAddress() != null)
			{
				ipAddressingService.deleteIpNode(virtualInterface.getId(), versionId);
			}
			
			try
			{
				ipAddressingService.deleteIpInterfaceProtocolByInterfaceId(node.getID_NPT(), virtualInterface.getId(), versionId);
			}
			catch(NptException e)
			{
				log.error(e.getMessage());
			}
			
			getAddPersister().removeNodeInterface(virtualInterface.getId());
			getDeletePersister().addNodeInterface(virtualInterface);
			
			deleteService.considerDeleteInterface(versionId, node.getID_NPT(), virtualInterface);
			
			try {
			deleteLogicalCircuitForInterface(versionId, versionService, virtualInterface.getId());
			}catch(Exception e) {
				e.printStackTrace();
			}
			
			VersionUpdateManager.getInstance().deleteVirtualInterfaceBean(versionId, virtualInterface.getId());
		}
		VirtualInterface managementInterface2 = versionService.getManagementInterface2ByNodeId(versionId,idNpt);
		if(managementInterface2 != null)
		{
			if(managementInterface2.getIpData() != null || managementInterface2.getIpDataV6() != null || managementInterface2.getLinkLocalAddress() != null)
			{
				ipAddressingService.deleteIpNode(managementInterface2.getId(), versionId);
			}
			
			try
			{
				ipAddressingService.deleteIpInterfaceProtocolByInterfaceId(node.getID_NPT(), managementInterface2.getId(), versionId);
			}
			catch(NptException e)
			{
				log.error(e.getMessage());
			}
			
			getAddPersister().removeNodeInterface(managementInterface2.getId());
			getDeletePersister().addNodeInterface(managementInterface2);
			
			deleteLogicalCircuitForInterface(versionId, versionService, managementInterface2.getId());
			
			VersionUpdateManager.getInstance().deleteVirtualInterfaceBean(versionId, managementInterface2.getId());
		}
		//TODO this line is useless 
		ipAddressingService.deleteIpNode(idNpt, versionId);*/
	}
	@ToBeImplemented(comment="Implementation is missing")
	//TODO
	//to Implement
	public  TelecomNodePhyInfo fillTelPhInfo(TelecomNodeBean<?> telNode, String versionId) {
		List<TelecomNodeBean> telNodes = new ArrayList<TelecomNodeBean>();
		telNodes.add(telNode);
		Map<String, TelecomNodePhyInfo> telecomPhyInfos = fillTelPhInfo(telNodes, versionId);
		String nodeId = "";
		if(telNode!=null)
			 nodeId=telNode.getID_NPT(); 
//		if( telNode instanceof Role2GController){
//			nodeId = ((Role2GController)telNode).getRoleContainerBean().getID_NPT();
//		}
//		else if (telNode instanceof Role3GController){
//			nodeId = ((Role3GController)telNode).getRoleContainerBean().getID_NPT();
//		}
		return telecomPhyInfos.get(nodeId);
	}
	
	public  Map<String, TelecomNodePhyInfo> fillTelPhInfo(List<TelecomNodeBean> telNodes, String versionId) {

		Map<String, TelecomNodeBean<?>> tels = initTelecomNodes(telNodes);
		
		Map<String, TelecomNodePhyInfo> telPhyInfos = Collections.emptyMap();
		if(tels.size() > 0){
			telPhyInfos = this.getTelecomNodePhyInfo(versionId, tels.keySet());
			for(String nodeId :  tels.keySet()){
				TelecomNodePhyInfo telNodePhyInfo = telPhyInfos.get(nodeId);
				TelecomNodeBean<?> telNode = tels.get(nodeId);
				if(telNodePhyInfo == null){
//					telNodePhyInfo = TelecomNodePhyInfoFactory.newInstance(telNode.getClass());
					getLogger().warn("The Telecom Node with nodeId "+nodeId+" not found on the server side !!!!!!");
					telPhyInfos.put(nodeId, telNodePhyInfo);
				}
//				telNode.setTelPhyInfo(telNodePhyInfo);
				
			}
		}
		return telPhyInfos;
	}
	@ToBeImplemented(comment="Implementation is missing")
	public Map<String, TelecomNodePhyInfo> getTelecomNodePhyInfo(String versionId, Iterable<String> nodeIDs) {
		
		Map<String, TelecomNodePhyInfo> retVal = new HashMap<String, TelecomNodePhyInfo>();
		for (String nodeId : nodeIDs)
		{
			TelecomNodeBean<?> node = versionService.getTelecomNode(versionId, nodeId, false);
//			if(node != null)
//				retVal.put(nodeId, getPhyInfoService().getTelPhyInfo(node));
//			else
//				getLogger().warn("The Telecom Node with nodeId " + nodeId + " not found on the server side !!!!!!");
		}
		
		return retVal;
	}
	private  Map<String, TelecomNodeBean<?>> initTelecomNodes(Iterable<TelecomNodeBean> telNodes){
		Map<String, TelecomNodeBean<?>> tels = new HashMap<>();
		for (TelecomNodeBean<?> telNode : telNodes){
			tels.putAll(initTelecomNode(telNode));
		}
		return tels;
	}
	private  Map<String, TelecomNodeBean<?>> initTelecomNode(TelecomNodeBean<?> telNode){
		Map<String, TelecomNodeBean<?>> tels = new HashMap<>();
//		if(telNode != null && telNode.getTelPhyInfo() == null)
//		{
//
//			tels.put(telNode.getID_NPT(), telNode);
//		}
//		
		if( telNode instanceof Role2GController )
		{
			String roleContainerId= ((Role2GController)telNode).getRoleContainer();
			SRanController sRanController = UcmdbServiceProvider.getInstance()
				    .getSRanControllerService()
				    .getRepository()
				    .findById(roleContainerId)
				    .orElse(null);
			
			tels.put(sRanController.getID_NPT(),sRanController);
		}
		
		if( telNode instanceof Role3GController)
		{
			String roleContainerId = ((Role3GController)telNode).getRoleContainer();
			
			SRanController sRanController = UcmdbServiceProvider.getInstance()
				    .getSRanControllerService()
				    .getRepository()
				    .findById(roleContainerId)
				    .orElse(null);
			
			tels.put(sRanController.getID_NPT(),sRanController);
		}
		return tels;
	}
	
	@ToBeImplemented(comment="Implementation is missing")
	public  NodeBoard getBoardByKey(InvNetworkElement element,String boardKey) {
		
		return null;
	}

	
	

	public List<EquipmentModelCabinetType> findByEquipmentModelName(String model) {
		return physicalConfigurationEquipmentModelRepository.findByDisplayName(model);
	}

	public List<EquipmentModelCabinetType> findByEquipmentModelId(String equipmentModelId) {
		List<EquipmentModelCabinetType> list = physicalConfigurationEquipmentModelRepository.findByEquipmentModelId(equipmentModelId);

		return list;
	}
	@ToBeImplemented(comment="Implementation is missing")
	public List<EquipmentModelCabinetType> findByCabinetTypeId(String cabinetTypeId) {
		
		QEquipmentModelCabinetType cabinetTypeModel = QEquipmentModelCabinetType.equipmentModelCabinetType;

		List<EquipmentModelCabinetType> list = Collections.EMPTY_LIST;
				
				/*PhysicalConfigurationEquipmentModelService.findAnyMatching(
			    Projections.constructor(
			    	PhysicalConfigurationEquipmentModel.class,
			        cabinetTypeModel.id,                             // Composite ID
			        cabinetTypeModel.cabinetTypeCode,               // String
			        cabinetTypeModel.caption,            // String
			        cabinetTypeModel.height,             // Float
			        cabinetTypeModel.width,              // Float
			        cabinetTypeModel.numberRU,               // Integer
			        cabinetTypeModel.spaceAbove,         // Integer
			        cabinetTypeModel.startRuIndex,       // Integer
			        cabinetTypeModel.realHeight,                    // Float
			        cabinetTypeModel.realWidth,                     // Float
			        cabinetTypeModel.cabinetVerticalOrientation,    // Integer
			        cabinetTypeModel.cabinetTypeSpaceXPercentage,   // Float
			        cabinetTypeModel.cabinetTypeSpaceYPercentage,   // Float
			        cabinetTypeModel.cabinetTypeSpaceWidthPercentage, // Float
			        cabinetTypeModel.cabinetTypeSpaceHeightPercentage, // Float
			        cabinetTypeModel.cabinetTypeSpaceFromRu,        // Integer
			        cabinetTypeModel.cabinetTypeSpaceToRu,          // Integer
			        cabinetTypeModel.space                          // Integer
			    ),
			    cabinetTypeModel.cabinetTypeId.eq(cabinetTypeId) // Condition
			);
*/

		//List<String> listOfString = querydslDao.newQuery().select(QCabinetTypeModel.cabinetTypeModel.id.cabinetTypeId).from(QCabinetTypeModel.cabinetTypeModel).where(QCabinetTypeModel.cabinetTypeModel.id.cabinetTypeId.eq(cabinetTypeId)).fetch();
		return list;
	}

	public List<ShelfType> findByCabinetTypeShelfTypeId(String id) {
		return physicalConfigurationShelfTypeRepository.findByCabinetTypeId(id);
	}

	public List<BoardType> findByShelfTypeId(String shelfTypeId) {
		return boardTypeRepository.findByShelfTypeId(shelfTypeId);
	}
	@ToBeImplemented(comment="Implementation is missing")
	public List<BoardTypeSlot> findBoardTypeSlotsByShelfTypeId(String shelfTypeId) {
		return null ; // boardTypeSlotRepository.findByShelfTypeId(shelfTypeId);
	}

	public List<ShelfTypeSlot> findShelfTypeSlots(String shelfTypeId) {
		return shelfTypeSlotRepository.findByShelfTypeId(shelfTypeId);
	}

	public List<ProtectionBoardTypes> findProtectionBoardTypes(String shelfTypeId) {
		return protectionBoardTypesRepository.findByShelfTypeId(shelfTypeId);
	}

	public List<BoardTypePort> findPortsByBoardTypeId(String boardTypeId) {
		return boardTypePortRepository.findByBoardTypeId(boardTypeId);
	}

	public List<MotherBoardTypeBoardType> findMotherBoardByBoardTypeId(String boardTypeId) {
		return motherBoardTypeBoardTypeRepository.findByBoardTypeId(boardTypeId);
	}

	public List<MotherBoardTypeSlot> findMotherBoardSlotsByBoardTypeId(String boardTypeId) {
		return motherBoardTypeSlotRepository.findByBoardTypeId(boardTypeId);
	}                                                                                                                                     
	public List<CabinetTypeDTO> findAcceptableCabinetTypeByEquipementModel(String equipemntModelDisplayName,
			String nodeType) {
		return  equipmentModelCabinetTypeService.findAnyMatching(
				Projections.constructor(CabinetTypeDTO.class,QEquipmentModelCabinetType.equipmentModelCabinetType.cabinetTypeId, 
						QEquipmentModelCabinetType.equipmentModelCabinetType.cabinetTypeCode,
						QEquipmentModelCabinetType.equipmentModelCabinetType.caption),

				QEquipmentModelCabinetType.equipmentModelCabinetType.displayName.eq(equipemntModelDisplayName),
				QEquipmentModelCabinetType.equipmentModelCabinetType.nodeType.eq(nodeType));
	}

	public List<ShelfTypeDTO> findAcceptableShelfTypeByCabinetType(String cabinetTypeId) {
		return shelfTypeService.findAnyMatching(
				Projections.constructor(ShelfTypeDTO.class,
						QShelfType.shelfType.shelfTypeId,
						QShelfType.shelfType.shelfTypeCode),
						QShelfType.shelfType.cabinetTypeId.eq(cabinetTypeId));

	}
	public List<BoardTypeDTO> findAcceptableBoardTypeByShelfType(String shelfTypeId) {
		return boardTypeService.findAnyMatching(Projections.constructor(BoardTypeDTO.class,QBoardType.boardType.boardTypeId,
				QBoardType.boardType.boardTypeCode,QBoardType.boardType.description),
				QBoardType.boardType.shelfTypeId.eq(shelfTypeId));

	}
	public void clearPhysicalConfiguration(PhysicalConfigurationDTO physicalConfigurationDTO,InvNode node,EquipmentModelCabinetType eqModel) throws UcmdbException {
		for(CabinetDTO cabinet : 	physicalConfigurationDTO.getCabinets()) {
			for(ShelfDTO shelfDTO : cabinet.getShelfs()) {
				NodeShelf nodeShelf = nodeShelfService.loadById(shelfDTO.getNodeShelfDTO().getId());
				
				for(SlotDTO slotDTO : shelfDTO.getSlots()) {
					for(NodeBoardDTO nodeBoardDTO : slotDTO.getBoards()) {
						NodeBoard nodeBoard = nodeBoardService.loadById(nodeBoardDTO.getId());
						nodeBoardService.removeNodeBoard(nodeBoard, nodeShelf, node);
					}
				NodeSlot nodeSlot = nodeSlotService.loadById(slotDTO.getNodeSlotDTO().getId());
				nodeSlotService.removeSlot(node, nodeSlot);
				}
				
				nodeShelfService.deleteNodeShelf(nodeShelf, node);
			}
		NodeCabinet nodeCabinet = nodeCabinetService.loadById(cabinet.getNodeCabinetDTO().getNodeCabinetId());
		nodeCabinetService.deleteNodeCabinet(nodeCabinet, node, eqModel);
		}
	}
	public PhysicalConfigurationDTO fetchPhysicalConfigurationByNode(InvNode node) {
		

		PhysicalConfigurationDTO physicalConfigurationDTO = new PhysicalConfigurationDTO();
		if(node==null)
			return physicalConfigurationDTO;
	List<NodeCabinet> nodeCabinets = nodeCabinetService
			.findAnyMatching(QNodeCabinet
					.nodeCabinet.versionId.eq(node.getVersionId())
					.and(QNodeCabinet
					.nodeCabinet.nodeId.eq(node.getId())));
	
	List<CabinetDTO> nodeCabinetDTOs = new ArrayList<>();
	
	nodeCabinets.forEach(nodeCabinet->{
		EquipmentModelCabinetType eMCType = equipmentModelCabinetTypeService
				.findAnyMatching(QEquipmentModelCabinetType.equipmentModelCabinetType.cabinetTypeId.eq(nodeCabinet.getCabinetType()))
				.stream().findFirst().orElse(new EquipmentModelCabinetType());
		NodeCabinetDTO nodeCabinetDTO = new NodeCabinetDTO(nodeCabinet.getId(), nodeCabinet.getModel(),nodeCabinet.getDescription(), nodeCabinet.getCabinetIndex(), 
				nodeCabinet.getCabinetType(),
				eMCType.getCabinetTypeCode(), eMCType.getCaption(),eMCType.getNorm(),eMCType.getHeight(),eMCType.getWidth(),eMCType.getRealHeight(),
				eMCType.getRealWidth(),eMCType.getDepth(),eMCType.getNumberRU(),eMCType.getSpace(),eMCType.getSpaceAbove(), eMCType.getStartRuIndex(),
				eMCType.getCabinetVerticalOrientation());
		List<CabinetTypeSpace> spaces = cabinetTypeSpaceService.findAnyMatching(
				QCabinetTypeSpace.cabinetTypeSpace.cabinetTypeId.eq(nodeCabinet.getCabinetType()));
		List<CabinetTypeSpaceDTO> spaceDTOs = new ArrayList<>();
		spaces.forEach(space ->{
			CabinetTypeSpaceDTO cabinetTypeSpaceDTO = new CabinetTypeSpaceDTO(space.getCabinetTypeId(), 
					space.getCabinetTypeId(),space.getXPercentage(),space.getYPercentage(),
					space.getWidthPercentage(),space.getHeightPercentage(),space.getFromRu(),space.getToRu(),space.getCaption());
			spaceDTOs.add(cabinetTypeSpaceDTO);
		});
		nodeCabinetDTO.setSpaces(spaceDTOs);
		CabinetDTO cabinetDTO = new CabinetDTO(nodeCabinetDTO);	
		List<NodeShelf> nodeShelfs = nodeShelfService.findAnyMatching(
				QNodeShelf.nodeShelf.cabinet.eq(nodeCabinet.getId()).and(QNodeShelf.nodeShelf.versionId.eq(nodeCabinet.getVersionId()))
				);
		List<ShelfDTO> shelfDTOs = new ArrayList<>();
		nodeShelfs.forEach(nodeShelf ->{
		ShelfType shelfType = shelfTypeService.findAnyMatching(QShelfType.shelfType.shelfTypeId.eq(nodeShelf.getShelfType()))
				.stream().findFirst().orElse(new ShelfType());
		NodeShelfDTO nodeShelfDTO = new NodeShelfDTO(nodeShelf.getId(), nodeShelf.getCabinet(), nodeShelf.getShelfIndex(), 
					nodeShelf.getShelfType(), nodeShelf.getVersionId(), nodeShelf.getModel(),
					nodeShelf.getDescription(), nodeShelf.getStartRu(), shelfType.getSizeInRu(),shelfType.getMaximumPerEquipment(), shelfType.getCaption(),
					shelfType.getNumberOfSlot(),shelfType.getShelfTypeCode(), shelfType.getSlotStartingIndex(), shelfType.isVertical());
			
			
					ShelfDTO shelfDTO = new ShelfDTO(nodeShelfDTO);
					List<SlotDTO> slots = new ArrayList<>();
					List<NodeSlot> nodeSlots = nodeSlotService.findAnyMatching(
							QNodeSlot.nodeSlot.versionId.eq(nodeShelf.getVersionId())
							.and(QNodeSlot.nodeSlot.shelf.eq(nodeShelf.getId()))
									.and(QNodeSlot.nodeSlot.nodeId.eq(node.getId()))
							);
					nodeSlots.forEach(nodeSlot->{
						
						ShelfTypeSlot shelfTypeSlot =new ShelfTypeSlot();
						if(nodeSlot.getShelfTypeSlot()!=null)
							shelfTypeSlot = shelfTypeSlotService.loadById(nodeSlot.getShelfTypeSlot());
					
						NodeSlotDTO nodeSlotDTO =new NodeSlotDTO(nodeSlot.getId(),nodeSlot.getSlotIndex(), 
								nodeSlot.getNodeId(), nodeSlot.getNodeType(),
								
								nodeSlot.getVersionId(), nodeSlot.getShelf(),
								nodeSlot.getShelfTypeSlot(), shelfTypeSlot.getRearShelf(),shelfTypeSlot.getSlot(),
								shelfTypeSlot.getIndexOnSlot(),shelfTypeSlot.getXPercentage(),shelfTypeSlot.getYPercentage(), 
								shelfTypeSlot.getWidthPercentage(),
								shelfTypeSlot.getHeightPercentage());
						SlotDTO slotDTO = new SlotDTO(nodeSlotDTO);
						List<NodeBoard> nodeBoards = nodeBoardService.findAnyMatching(
								QNodeBoard.nodeBoard.slotId.eq(nodeSlot.getId()));
						List<NodeBoardDTO> nodeBoardDTOs = new ArrayList<>();
						nodeBoards.forEach(nodeBoard->{
							NodeBoardDTO nodeBoardDTO = new NodeBoardDTO(nodeBoard.getId(), nodeBoard.getDescription(),
									nodeBoard.getBoardIndexOnSlot(), nodeBoard.getBoardTypeCode(),nodeBoard.getVersion(),
									nodeBoard.getRelatedNodeBoard(), nodeBoard.getSlotId(), nodeBoard.getBoardSerialNumber(),
									nodeBoard.isProtection(),nodeBoard.getProtectionBoardId(),nodeBoard.getMergedBoardId(),
									nodeBoard.getCaption(),nodeBoard.getTerminalId(),nodeBoard.getFarEndId(),
									nodeBoard.getModel(),nodeBoard.getPartNumber(),nodeBoard.isXpicSupport(),nodeBoard.isXpicBoard(), 
									nodeBoard.getXpicBoardId(),
									nodeBoard.getMaximumCapacity());
									nodeBoardDTOs.add(nodeBoardDTO);
						});
						slotDTO.setBoards(nodeBoardDTOs);
						slots.add(slotDTO);
					});
					 
					shelfDTO.setSlots(slots);
			shelfDTOs.add(shelfDTO);
			
		});
		cabinetDTO.setShelfs(shelfDTOs);
		nodeCabinetDTOs.add(cabinetDTO);
		
	});
	physicalConfigurationDTO.setCabinets(nodeCabinetDTOs);
		return physicalConfigurationDTO;
	}

		public void addCabinetType(CabinetType choice, int cabinetIndex,InvNode invNode)
		{
			nodeCabinetService.addCabinetType(choice, cabinetIndex, invNode);
		}
		
		public void saveNodeCabinet() {
			
		}
     private String canSave(InvNode node,boolean hasPower) {
		
		
		if(getCatalogType(node) != null && hasBoards(node)  && defaultBoardTypeIsNull(node) && !hasPower)
		{
			return UcmdbI18nManager.getText("message.graphicalPortDemandsForIduPanel.PowerBoard");
		}
		
		return "CanSave";
	}
    @ToBeImplemented(comment="Implementation is missing")
	private boolean defaultBoardTypeIsNull(InvNode node) {
	// TODO Auto-generated method stub
	return false;
}
	@ToBeImplemented(comment="Implementation is missing")
	private boolean hasBoards(InvNode node) {
	// TODO Auto-generated method stub
	return false;
}
	@ToBeImplemented(comment="Implementation is missing")
	private Object getCatalogType(InvNode node) {
	// TODO Auto-generated method stub
	return null;
}
    @ToBeImplemented(comment="Implementation is missing")
	public boolean saveChangements(InvNode node,boolean hasPower) throws UcmdbException{
		
		String s = canSave(node,hasPower);
		if(!s.equals("CanSave") && !s.equals(I18nManager.getText("message.graphicalPortDemandsForIduPanel.PowerBoard")))
		{
			throw new UcmdbException(s);
		}
		
		/*if(s.equals(I18nManager.getText("message.graphicalPortDemandsForIduPanel.PowerBoard")))
		{
			/*int option = JOptionPane.showConfirmDialog(null, I18nManager.getText("message.graphicalPortDemandsForIduPanel.PowerBoardSaving"), s, JOptionPane.YES_NO_OPTION);
			if(option != JOptionPane.YES_OPTION)
				return false;
		}
		
		if(configurationPanel.saveChanges(null))
		{
			TelecomNodeBean<?> telecomNodeBean = getTelNode();
			
			NptMediator.getInstance().objectEdited(telecomNodeBean);
			NptMainPanel.getInstance().getNptTreeViews().getNetworkTreePanel(TreeViewType.network).setExpandedState(getTelNode().getID_NPT());
			demandsFrame.dispose();
			if(owner != null)
				owner.dispose();
			return true;
		}
		
		return false;*/
		return false;
	}
	
	private Collection<?> getAllNodesWithSameType(InvNode node) {
		if(node.getType() != null)
		{
			
			if(UcmdbServiceProvider.getInstance().getInvAdmService().countAnyMatching(QInvAdm.invAdm.id.eq(node.getId()))>0)
				return  UcmdbServiceProvider.getInstance().getInvAdmService().findAnyMatching(QInvAdm.invAdm.admTypeId.eq(node.getTypeId())
						
						.and(QInvAdm.invAdm.versionId.eq(node.getVersionId())));
			else if(UcmdbServiceProvider.getInstance().getInvIduService().countAnyMatching(QInvIdu.invIdu.id.eq(node.getId()))>0)
				return  UcmdbServiceProvider.getInstance().getInvIduService().findAnyMatching(QInvIdu.invIdu.typeId.eq(node.getTypeId())
						
						.and(QInvIdu.invIdu.versionId.eq(node.getVersionId())));
			else if(UcmdbServiceProvider.getInstance().getInvRouterService().countAnyMatching(QInvRouter.invRouter.id.eq(node.getId()))>0)
				return  UcmdbServiceProvider.getInstance().getInvRouterService().findAnyMatching(QInvRouter.invRouter.typeId.eq(node.getTypeId())
						
						.and(QInvRouter.invRouter.versionId.eq(node.getVersionId())));
			else if(UcmdbServiceProvider.getInstance().getInvEthernetSwitchService().countAnyMatching(QInvEthernetSwitch.invEthernetSwitch.id.eq(node.getId()))>0)
				return  UcmdbServiceProvider.getInstance().getInvEthernetSwitchService().findAnyMatching(QInvEthernetSwitch.invEthernetSwitch.ethernetSwitchTypeId.eq(node.getTypeId())
						.and(QInvEthernetSwitch.invEthernetSwitch.versionId.eq(node.getVersionId())));		
			else if(UcmdbServiceProvider.getInstance().getInvAtmSwitchService().countAnyMatching(QInvAtmSwitch.invAtmSwitch.id.eq(node.getId()))>0)
			return  UcmdbServiceProvider.getInstance().getInvAtmSwitchService().findAnyMatching(QInvAtmSwitch.invAtmSwitch.typeId.eq(node.getTypeId())
									
				.and(QInvAtmSwitch.invAtmSwitch.versionId.eq(node.getVersionId())));
				else if(UcmdbServiceProvider.getInstance().getInvBtsService().countAnyMatching(QInvBts.invBts.id.eq(node.getId()))>0)
					return  UcmdbServiceProvider.getInstance().getInvBtsService().findAnyMatching(QInvBts.invBts.typeId.eq(node.getTypeId())
							
							.and(QInvBts.invBts.versionId.eq(node.getVersionId())));
			else if(UcmdbServiceProvider.getInstance().getInvBtsService().countAnyMatching(QInvBts.invBts.id.eq(node.getId()))>0)
				return  UcmdbServiceProvider.getInstance().getInvBtsService().findAnyMatching(QInvBts.invBts.typeId.eq(node.getTypeId())
						
						.and(QInvBts.invBts.versionId.eq(node.getVersionId())));
			else if(UcmdbServiceProvider.getInstance().getInvWdmService().countAnyMatching(QInvWdm.invWdm.id.eq(node.getId()))>0)
				return  UcmdbServiceProvider.getInstance().getInvWdmService().findAnyMatching(QInvWdm.invWdm.typeId.eq(node.getTypeId())
						
						.and(QInvWdm.invWdm.versionId.eq(node.getVersionId())));
				else if(UcmdbServiceProvider.getInstance().getInvNodeBService().countAnyMatching(QInvNodeB.invNodeB.id.eq(node.getId()))>0)
					return  UcmdbServiceProvider.getInstance().getInvNodeBService().findAnyMatching(QInvNodeB.invNodeB.typeId.eq(node.getTypeId())
							
							.and(QInvNodeB.invNodeB.versionId.eq(node.getVersionId())));
				else if(UcmdbServiceProvider.getInstance().getInvENodeBService().countAnyMatching(QInvENodeB.invENodeB.id.eq(node.getId()))>0)
					return  UcmdbServiceProvider.getInstance().getInvENodeBService().findAnyMatching(QInvENodeB.invENodeB.typeId.eq(node.getTypeId())
							
							.and(QInvENodeB.invENodeB.versionId.eq(node.getVersionId())));
				else if(UcmdbServiceProvider.getInstance().getInvRanBsNodeService().countAnyMatching(QInvRanBsNode.invRanBsNode.id.eq(node.getId()))>0)
					return  UcmdbServiceProvider.getInstance().getInvRanBsNodeService().findAnyMatching(QInvRanBsNode.invRanBsNode.typeId.eq(node.getTypeId())
							
							.and(QInvRanBsNode.invRanBsNode.versionId.eq(node.getVersionId())));
				else if(UcmdbServiceProvider.getInstance().getInvRanBsNodeService().countAnyMatching(QInvRanBsNode.invRanBsNode.id.eq(node.getId()))>0)
					return  UcmdbServiceProvider.getInstance().getInvRanBsNodeService().findAnyMatching(QInvRanBsNode.invRanBsNode.typeId.eq(node.getTypeId())
							
							.and(QInvRanBsNode.invRanBsNode.versionId.eq(node.getVersionId())));
				else if(UcmdbServiceProvider.getInstance().getInvRncService().countAnyMatching(QInvRnc.invRnc.id.eq(node.getId()))>0)
					return  UcmdbServiceProvider.getInstance().getInvRncService().findAnyMatching(QInvRnc.invRnc.typeId.eq(node.getTypeId())
							
							.and(QInvRnc.invRnc.versionId.eq(node.getVersionId())));
				else if(UcmdbServiceProvider.getInstance().getInvMultiTechnologyAccessService().countAnyMatching(QInvMultiTechnologyAccess.invMultiTechnologyAccess.id.eq(node.getId()))>0)
					return  UcmdbServiceProvider.getInstance().getInvMultiTechnologyAccessService().findAnyMatching(QInvMultiTechnologyAccess.invMultiTechnologyAccess.typeId.eq(node.getTypeId())
							
							.and(QInvMultiTechnologyAccess.invMultiTechnologyAccess.versionId.eq(node.getVersionId())));
				else if(UcmdbServiceProvider.getInstance().getInvMssService().countAnyMatching(QInvMss.invMss.id.eq(node.getId()))>0)
					return  UcmdbServiceProvider.getInstance().getInvMssService().findAnyMatching(QInvMss.invMss.typeId.eq(node.getTypeId())
							
							.and(QInvMss.invMss.versionId.eq(node.getVersionId())));
				else if(UcmdbServiceProvider.getInstance().getInvMgwService().countAnyMatching(QInvMgw.invMgw.id.eq(node.getId()))>0)
					return  UcmdbServiceProvider.getInstance().getInvMgwService().findAnyMatching(QInvMgw.invMgw.typeId.eq(node.getTypeId())
							
							.and(QInvMgw.invMgw.versionId.eq(node.getVersionId())));
				else if(UcmdbServiceProvider.getInstance().getInvMscService().countAnyMatching(QInvMsc.invMsc.id.eq(node.getId()))>0)
					return  UcmdbServiceProvider.getInstance().getInvMscService().findAnyMatching(QInvMsc.invMsc.typeId.eq(node.getTypeId())
							
							.and(QInvMsc.invMsc.versionId.eq(node.getVersionId())));
				else if(UcmdbServiceProvider.getInstance().getInvOntService().countAnyMatching(QInvOnt.invOnt.id.eq(node.getId()))>0)
					return  UcmdbServiceProvider.getInstance().getInvOntService().findAnyMatching(QInvOnt.invOnt.typeId.eq(node.getTypeId())
							
							.and(QInvOnt.invOnt.versionId.eq(node.getVersionId())));
				else if(UcmdbServiceProvider.getInstance().getInvOpticalSplitterService().countAnyMatching(QInvOpticalSplitter.invOpticalSplitter.id.eq(node.getId()))>0)
					return  UcmdbServiceProvider.getInstance().getInvOpticalSplitterService().findAnyMatching(QInvOpticalSplitter.invOpticalSplitter.typeId.eq(node.getTypeId())
							
							.and(QInvOpticalSplitter.invOpticalSplitter.versionId.eq(node.getVersionId())));
				else if(UcmdbServiceProvider.getInstance().getInvSgsnService().countAnyMatching(QInvSgsn.invSgsn.id.eq(node.getId()))>0)
					return  UcmdbServiceProvider.getInstance().getInvSgsnService().findAnyMatching(QInvSgsn.invSgsn.typeId.eq(node.getTypeId())
							
							.and(QInvSgsn.invSgsn.versionId.eq(node.getVersionId())));	
				else if(UcmdbServiceProvider.getInstance().getInvGgsnService().countAnyMatching(QInvGgsn.invGgsn.id.eq(node.getId()))>0)
					return  UcmdbServiceProvider.getInstance().getInvGgsnService().findAnyMatching(QInvGgsn.invGgsn.typeId.eq(node.getTypeId())
							
							.and(QInvGgsn.invGgsn.versionId.eq(node.getVersionId())));		
				else if(UcmdbServiceProvider.getInstance().getInvHssService().countAnyMatching(QInvHss.invHss.id.eq(node.getId()))>0)
					return  UcmdbServiceProvider.getInstance().getInvHssService().findAnyMatching(QInvHss.invHss.typeId.eq(node.getTypeId())
							
							.and(QInvHss.invHss.versionId.eq(node.getVersionId())));	
				else if(UcmdbServiceProvider.getInstance().getInvPgwService().countAnyMatching(QInvPgw.invPgw.id.eq(node.getId()))>0)
					return  UcmdbServiceProvider.getInstance().getInvPgwService().findAnyMatching(QInvPgw.invPgw.typeId.eq(node.getTypeId())
							
							.and(QInvPgw.invPgw.versionId.eq(node.getVersionId())));
				else if(UcmdbServiceProvider.getInstance().getInvSgwService().countAnyMatching(QInvSgw.invSgw.id.eq(node.getId()))>0)
					return  UcmdbServiceProvider.getInstance().getInvSgwService().findAnyMatching(QInvSgw.invSgw.typeId.eq(node.getTypeId())
							
							.and(QInvSgw.invSgw.versionId.eq(node.getVersionId())));
				else if(UcmdbServiceProvider.getInstance().getInvMmeService().countAnyMatching(QInvMme.invMme.id.eq(node.getId()))>0)
					return  UcmdbServiceProvider.getInstance().getInvMmeService().findAnyMatching(QInvMme.invMme.typeId.eq(node.getTypeId())
							
							.and(QInvMme.invMme.versionId.eq(node.getVersionId())));
				else if(UcmdbServiceProvider.getInstance().getInvHlrService().countAnyMatching(QInvHlr.invHlr.id.eq(node.getId()))>0)
					return  UcmdbServiceProvider.getInstance().getInvHlrService().findAnyMatching(QInvHlr.invHlr.typeId.eq(node.getTypeId())
							
							.and(QInvHlr.invHlr.versionId.eq(node.getVersionId())));
				else if(UcmdbServiceProvider.getInstance().getInvIpclkService().countAnyMatching(QInvIpclk.invIpclk.id.eq(node.getId()))>0)
					return  UcmdbServiceProvider.getInstance().getInvIpclkService().findAnyMatching(QInvIpclk.invIpclk.typeId.eq(node.getTypeId())
							
							.and(QInvIpclk.invIpclk.versionId.eq(node.getVersionId())));
				else if(UcmdbServiceProvider.getInstance().getInvSRanControllerService().countAnyMatching(QInvSRanController.invSRanController.id.eq(node.getId()))>0)
					return  UcmdbServiceProvider.getInstance().getInvSRanControllerService().findAnyMatching(QInvSRanController.invSRanController.typeId.eq(node.getTypeId())
							
							.and(QInvSRanController.invSRanController.versionId.eq(node.getVersionId())));
				else if(UcmdbServiceProvider.getInstance().getInvCoreElementService().countAnyMatching(QInvCoreElement.invCoreElement.id.eq(node.getId()))>0)
					return  UcmdbServiceProvider.getInstance().getInvCoreElementService().findAnyMatching(QInvCoreElement.invCoreElement.typeId.eq(node.getTypeId())
							
							.and(QInvCoreElement.invCoreElement.versionId.eq(node.getVersionId())));
				else if(UcmdbServiceProvider.getInstance().getInvDxxService().countAnyMatching(QInvDxx.invDxx.id.eq(node.getId()))>0)
					return  UcmdbServiceProvider.getInstance().getInvDxxService().findAnyMatching(QInvDxx.invDxx.typeId.eq(node.getTypeId())
							
							.and(QInvDxx.invDxx.versionId.eq(node.getVersionId())));
				else if(UcmdbServiceProvider.getInstance().getInvMduService().countAnyMatching(QInvMdu.invMdu.id.eq(node.getId()))>0)
					return  UcmdbServiceProvider.getInstance().getInvMduService().findAnyMatching(QInvMdu.invMdu.typeId.eq(node.getTypeId())
							
							.and(QInvMdu.invMdu.versionId.eq(node.getVersionId())));
			
		}
		return null;
	}
	public void copyBoardToAllType(InvNetworkElement telecomNode, List<InvNode> nodeToModified,NodeBoard nodeBoard) throws UcmdbException {
		if(nodeBoard==null) {
			throw new UcmdbException( UcmdbI18nManager.getText("message.physicalConfigurationPanel.SelectBoard"));
		}
		String type = "";//getNptConstantFromPossibleNodeType(telecomNodeBean.getNeType());
		String cabinettypeS = "";//getPhyInfoService().getCabinet(telecomNodeBean,boardBeanToAdd.getCabinet()).getCabinetType().getCabinetTypeCode();
		for (InvNode invNode : nodeToModified)
		{
			NodeBoard boardOnOtherNode = getBoardOnOtherNode();//todo
			if(boardOnOtherNode != null) {
				if(!boardOnOtherNode.getBoardTypeCode().equals(nodeBoard.getBoardTypeCode()))
					throw new UcmdbException("this node contain a board on this location");
				else
				{
					if(hasTrLink(invNode, boardOnOtherNode))
						throw new UcmdbException("this node contain a board on this location and has transmission link");
					else {							
						List<InterfaceAssociation> list = updateInterfaceProtectionList(telecomNode, invNode, nodeBoard);
//							saveInterfaceAssociation(invNode, list);
					}
				}
			}else if(getCabinet()==null) {
				throw new UcmdbException("please add the adequate Cabinet on index number");
			}else if(!getCabinetTypeCode().toLowerCase().equals(cabinettypeS.toLowerCase()))
			{
				throw new UcmdbException("the copied board doesnt match with cabinet type ");
					}else
					{
						nodeBoardService.createBoardForNode(telecomNode, nodeBoard);
						List<InterfaceAssociation> list = updateInterfaceProtectionList(telecomNode, invNode, nodeBoard);
//						saveInterfaceAssociation(invNode, list);
					}
		}
	}
	@ToBeImplemented
	private String getCabinetTypeCode() {
		// TODO Auto-generated method stub
		return null;
	}

	@ToBeImplemented
	private NodeCabinet getCabinet() {
		// TODO Auto-generated method stub
		return null;
	}

	@ToBeImplemented
	public List<InterfaceAssociation> updateInterfaceProtectionList(InvNetworkElement node, InvNode invNode,
			NodeBoard nodeBoard) {
		// TODO Auto-generated method stub
		return null;
	}

	@ToBeImplemented
	public NodeBoard getBoardOnOtherNode() {
		// TODO Auto-generated method stub
		return null;
	}
	@ToBeImplemented
	private boolean hasTrLink(InvNode nodeModified, NodeBoard bb){
	/*	List<NodeInterface> nodeInterfaces = nodeInterfaceService
				.findAnyMatching(QNodeInterface.nodeInterface.nodeBoardId.eq(bb.getId())
						.and(QNodeInterface.nodeInterface.versionId.eq(bb.getVersion())));
		for(NodeInterface nib : nodeInterfaces){
			if(nib.getBoardBean().equals(bb))
				if(nib.getTrlinkIds() != null && nib.getTrlinkIds().size() > 0)
					return true;
		}*/
		return false;
	}
	
	public void saveAsTemplate(InvNode  node, String equipmentModelId, String name,  Boolean isDefault,PhysicalConfigurationDTO physicalConfigurationDTO) throws UcmdbException {
		InvPhysConfTemplate physConfTemp = invPhysConfTemplateService.getPhysicalConfigurationTemplateByName(name);
		List<InvPhysConfTemplate> oldTemplates = new ArrayList<>();
		if(physConfTemp != null)
			throw new UcmdbException(UcmdbI18nManager.getText("message.physicalConfigurationPanel.uniqueTemplateName"));
		EquipmentModel equipmentModel = equipmentModelService.getEquipmentModelByDisplayName(equipmentModelId);
		if(equipmentModel == null)
			throw new UcmdbException(UcmdbI18nManager.getText("message.physicalConfigurationPanel.equipmentModel"));
		physConfTemp = new InvPhysConfTemplate();
		physConfTemp.setId(idGeneratorService.generateId());
		physConfTemp.setEquipmentModel(equipmentModel.getId());
		physConfTemp.setName(name);
		if(isDefault!=null)
			physConfTemp.setDefault(isDefault);
		if(isDefault!=null && isDefault.equals(true)){
			Collection<InvPhysConfTemplate> oldphysConfs = invPhysConfTemplateService.getPhysicalConfigurationTemplateByEquipmentModel(equipmentModelId);
			for (InvPhysConfTemplate physConfTemplate : oldphysConfs)
			{
				if(physConfTemplate.isDefault())
				{
					physConfTemplate.setDefault(false);
					oldTemplates.add(physConfTemplate);
				}
			}
		}
		
		for(CabinetDTO cabinetDTO : physicalConfigurationDTO.getCabinets()) {
			NodeCabinetDTO nodeCabinetDTO = cabinetDTO.getNodeCabinetDTO();
			InvCabinetTemplate cabinetTemp = new InvCabinetTemplate();
			cabinetTemp.setId(idGeneratorService.generateId());
			cabinetTemp.setCabinetIndex(nodeCabinetDTO.getCabinetIndex());
			cabinetTemp.setCabinetType(nodeCabinetDTO.getCabinetTypeId());
			cabinetTemp.setPhysConfTemp(physConfTemp.getId());
			invCabinetTemplateService.save(cabinetTemp);
			List<ShelfDTO> nodeShelfs=cabinetDTO.getShelfs().stream().filter(element->!element.getNodeShelfDTO().isCartRidge()).collect(Collectors.toList());
			List<ShelfDTO> nodeCartRidges=cabinetDTO.getShelfs().stream().filter(element->element.getNodeShelfDTO().isCartRidge()).collect(Collectors.toList());
			for(ShelfDTO shelfDTO : nodeShelfs ) {
				NodeShelfDTO nodeShelfDTO = shelfDTO.getNodeShelfDTO();
				InvShelfTemplate shelfTemp = new InvShelfTemplate();
				shelfTemp.setId(idGeneratorService.generateId());
				shelfTemp.setShelfIndex(nodeShelfDTO.getShelfIndex());
				shelfTemp.setShelfType(nodeShelfDTO.getShelfType());
				shelfTemp.setStartRu(nodeShelfDTO.getStartRu());
				shelfTemp.setCabinetTemp(cabinetTemp.getId());
				invShelfTemplateService.save(shelfTemp);
				for (SlotDTO slotDTO : shelfDTO.getSlots())
				{
					for (NodeBoardDTO boardDTO : slotDTO.getBoards())
					{
					InvBoardTemplate boardTemp = new InvBoardTemplate();
					boardTemp.setId(idGeneratorService.generateId());
					boardTemp.setSlot(slotDTO.getNodeSlotDTO().getSlot());
					boardTemp.setIndexOnSlot(boardDTO.getBoardIndexOnSlot());
					boardTemp.setBoardType(boardDTO.getBoardTypeCode());
					boardTemp.setShefTemp(shelfTemp.getId());
					invBoardTemplateService.save(boardTemp);
					List<NodeInterface> nodeInterfaces = nodeInterfaceService
							.findAnyMatching(QNodeInterface.nodeInterface.nodeBoardId.eq(boardDTO.getId())
									.and(QNodeInterface.nodeInterface.versionId.eq(boardDTO.getVersion()))

							);
					for (NodeInterface nodeInterface : nodeInterfaces)
					{
						/*if(nodeInterface.getCabinet() == boardBean.getCabinet() && nodeInterfaceBean.getShelf() == boardBean.getShelf() && nodeInterfaceBean.getSlot() == boardBean.getSlot()
						        && nodeInterfaceBean.getIndexOnSlot() == boardBean.getIndexOnSlot() && nodeInterfaceBean.getSfpDescription() != null)
						{*/
							InvInterfaceTemplate interfaceTemp = new InvInterfaceTemplate();
							interfaceTemp.setBoardTemp(boardTemp.getId());
							interfaceTemp.setIndexOnBoard(nodeInterface.getInterfaceIndex());
							interfaceTemp.setNodeInterfaceType(nodeInterface.getInterfaceType());
							interfaceTemp.setDescription(nodeInterface.getSfpDescription());
							invInterfaceTemplateService.save(interfaceTemp);
						//}
					}
				
				}}
			}
			for (ShelfDTO cartRidgeDTO : nodeCartRidges)
			{
				 NodeShelfDTO nodeCartRidgeDTO = cartRidgeDTO.getNodeShelfDTO();
				InvCartRidgeTemplate cartRidgeTemp = new InvCartRidgeTemplate();
				
				cartRidgeTemp.setShelfIndex(nodeCartRidgeDTO.getShelfIndex());
				cartRidgeTemp.setCartRidgeType(nodeCartRidgeDTO.getCartRidge());//to verfiy
				cartRidgeTemp.setStartRu(nodeCartRidgeDTO.getStartRu());
				cartRidgeTemp.setCabinetTemp(cabinetTemp.getId());
				invCartRidgeTemplateService.save(cartRidgeTemp);
				
			/*	for (CartRidgeShelfBean cartRidgeShelfBean : cartRidgeBean.getCartRidgeShelfBeanMap().values())
				{*/
					
					InvCartRidgeShelfTemplate cartRidgeShelfTemp = new InvCartRidgeShelfTemplate();
					cartRidgeShelfTemp.setId(idGeneratorService.generateId());
					cartRidgeShelfTemp.setShelfType(nodeCartRidgeDTO.getShelfType());
					cartRidgeShelfTemp.setIndexOnCartRidge(nodeCartRidgeDTO.getIndexOnCartRidge());
					cartRidgeShelfTemp.setCartRidgeTemp(cartRidgeTemp.getId());
					invCartRidgeShelfTemplateService.save(cartRidgeShelfTemp);
					
				//	Set<BoardTemplate> boardTemps = new HashSet<BoardTemplate>();
					for (SlotDTO slotDTO : cartRidgeDTO.getSlots())
					{
						for (NodeBoardDTO boardDTO : slotDTO.getBoards())
						{
						InvBoardTemplate boardTemp = new InvBoardTemplate();
						boardTemp.setId(idGeneratorService.generateId());
						boardTemp.setSlot(slotDTO.getNodeSlotDTO().getSlot());
						boardTemp.setIndexOnSlot(boardDTO.getBoardIndexOnSlot());
						boardTemp.setBoardType(boardDTO.getBoardTypeCode());
						boardTemp.setCartRidgeShelfTemplate(cartRidgeShelfTemp.getId());
						invBoardTemplateService.save(boardTemp);
						
						List<NodeInterface> nodeInterfaces = nodeInterfaceService
								.findAnyMatching(QNodeInterface.nodeInterface.nodeBoardId.eq(boardDTO.getId())
										.and(QNodeInterface.nodeInterface.versionId.eq(boardDTO.getVersion()))

								);
						for (NodeInterface nodeInterface : nodeInterfaces)
						{
							/*if(nodeInterfaceBean.getCabinet() == boardBean.getCabinet() && nodeInterfaceBean.getShelf() == boardBean.getShelf() && nodeInterfaceBean.getSlot() == boardBean.getSlot()
							        && nodeInterfaceBean.getIndexOnSlot() == boardBean.getIndexOnSlot() && nodeInterfaceBean.getSfpDescription() != null)
							{*/
								InvInterfaceTemplate interfaceTemp = new InvInterfaceTemplate();
								interfaceTemp.setId(idGeneratorService.generateId());
								interfaceTemp.setBoardTemp(boardTemp.getId());
								interfaceTemp.setIndexOnBoard(nodeInterface.getInterfaceIndex());
								interfaceTemp.setNodeInterfaceType(nodeInterface.getInterfaceType());
								interfaceTemp.setDescription(nodeInterface.getSfpDescription());
								invInterfaceTemplateService.save(interfaceTemp);
							//}
						}
					//	boardTemp.setInterfaces(interfaceTemps);
					//	getAddPersister().addBoardTemp(boardTemp);
					}}
					//cartRidgeShelfTemp.setBoard(boardTemps);
					//getAddPersister().addCartRidgeShelfTemp(cartRidgeShelfTemp);
				//}
			//	cartRidgeTemp.setCartRidgeShelfs(cartRidgeShelfTemps);
			///	getAddPersister().addCartRidgeTemp(cartRidgeTemp);
			}
			//cabinetTemp.setShelfs(shelfTemps);
			//cabinetTemp.setCartRidges(cartRidgeTemps);
		//	getAddPersister().addCabinetTemp(cabinetTemp);
			
			
		}
	
	//physConfTemp.setCabinets(cabinetTemps);
	//getAddPersister().addPhysConfTemp(physConfTemp);
//	getNetworkRegistry().getPhysConfTemplateRepository().load(physConfTemp);
	for (InvPhysConfTemplate physConfTemplate : oldTemplates)
	{
		invPhysConfTemplateService.save(physConfTemplate);
	//	getNetworkRegistry().getPhysConfTemplateRepository().load(physConfTemplate);
	}
	invPhysConfTemplateService.save(physConfTemp);
	}
	
	public PhysicalConfigurationDTO loadConfigurationFromTemplate(InvNetworkElement clientNode, InvPhysConfTemplate mode,EquipmentModelCabinetType choice,boolean hasNodeBoardsOrNodeInterfaces,ArrayList<Integer> RUsReserved_) throws UcmdbException {
		PhysicalConfigurationDTO physicalConfigurationDTO = new PhysicalConfigurationDTO();
		if(clientNode==null)
			return physicalConfigurationDTO;
		physicalConfigurationDTO.setNodeType(clientNode.getNodeType().toString());
		physicalConfigurationDTO.setNodeId(clientNode.getId());
		
		if(clientNode != null)
		{
			
			if(hasNodeBoardsOrNodeInterfaces)
				throw new UcmdbException(UcmdbI18nManager.getText("message.physicalConfigurationPanel.empty"));
		}
		/*getPhyInfoService().savePhyInfo(clientNode, TelecomNodePhyInfoFactory.newInstance(clientNode.getClass()));
		getPhyInfoService().getCabinets(clientNode).clear();
		getPhyInfoService().getBoards(clientNode).clear();
		getPhyInfoService().quickClearNodeInterfaces(clientNode);*/
		List<InvCabinetTemplate> invCabinetTemplates = invCabinetTemplateService 
				.findAnyMatching(QInvCabinetTemplate.invCabinetTemplate.physConfTemp.eq(mode.getId()));
		List<CabinetDTO> cabinetDTOs = new ArrayList<CabinetDTO>();
		
		for (InvCabinetTemplate cabinetTemp : invCabinetTemplates)
		{
			
			NodeCabinet nodeCabinet = new NodeCabinet();
			CabinetDTO cabinetDTO = new CabinetDTO();
			NodeCabinetDTO nodeCabinetDTO = new  NodeCabinetDTO();
			nodeCabinet.setCabinetIndex(cabinetTemp.getCabinetIndex());
			nodeCabinet.setCabinetType(cabinetTemp.getCabinetType());
			nodeCabinet = nodeCabinetService.saveNodeCabinet(clientNode, cabinetTemp.getCabinetIndex(), choice, nodeCabinet);
			 nodeCabinetDTO.setCabinetIndex(cabinetTemp.getCabinetIndex());
			 nodeCabinetDTO.setCabinetTypeId(cabinetTemp.getCabinetType());
			 
			 cabinetDTO.setNodeCabinetDTO(nodeCabinetDTO);
			 List<InvShelfTemplate> invShelfTemplates = invShelfTemplateService 
						.findAnyMatching(QInvShelfTemplate.invShelfTemplate.cabinetTemp.eq(cabinetTemp.getId()));
			 List<ShelfDTO> nodeShelfDTOs = new ArrayList<>();
			
			for (InvShelfTemplate shelfTemp : invShelfTemplates)
			{
				ShelfDTO shelfDTO = new ShelfDTO();
				NodeShelfDTO nodeShelfDTO = new NodeShelfDTO();
				NodeShelf nodeShelf = new NodeShelf();
				nodeShelf.setCabinet(nodeCabinet.getId());
				nodeShelf.setShelfIndex(shelfTemp.getShelfIndex());
				nodeShelf.setStartRu(shelfTemp.getStartRu());
				nodeShelf.setShelfType(shelfTemp.getShelfType());
				nodeShelf = nodeShelfService.saveNodeShelf(clientNode, nodeShelf, nodeCabinet, choice, RUsReserved_);
				nodeShelfDTO.setId(nodeShelf.getId());
				nodeShelfDTO.setCabinet(nodeCabinet.getId());
				nodeShelfDTO.setShelfIndex(shelfTemp.getShelfIndex());
				nodeShelfDTO.setStartRu(shelfTemp.getStartRu());
				nodeShelfDTO.setShelfType(shelfTemp.getShelfType());
				shelfDTO.setNodeShelfDTO(nodeShelfDTO);
				List<SlotDTO> slotDTOs= new ArrayList<SlotDTO>();
				
				List<InvBoardTemplate> boardTemps=invBoardTemplateService.findAnyMatching(QInvBoardTemplate.invBoardTemplate.shefTemp.eq(shelfTemp.getId()));
				
				
				HashSet<Integer> slotIndexs = new HashSet<Integer>();
				NodeSlot nodeSlot=new NodeSlot();
				SlotDTO slotDTO = new SlotDTO();
				for (InvBoardTemplate boardTemp : boardTemps)
				{
					
					if(!slotIndexs.contains(boardTemp.getSlot())) {
						nodeSlot = new NodeSlot();
					nodeSlot.setNodeId(clientNode.getId());
					nodeSlot.setNodeType(clientNode.getNodeType().toString());
					nodeSlot.setVersionId(clientNode.getVersionId());
					nodeSlot.setShelf(nodeShelf.getId());
					//to do nodeSlot.setShelfTypeSlot();
					
					nodeSlot.setId(idGeneratorService.generateId());
					nodeSlot = nodeSlotService.save(nodeSlot); // to voir
					nodeSlot.setSlotIndex(boardTemp.getSlot());
					slotDTO = new SlotDTO();
					NodeSlotDTO nodeSlotDTO =new NodeSlotDTO();
					nodeSlotDTO.setId(nodeSlot.getId());
					nodeSlotDTO.setNodeId(nodeSlot.getId());
					nodeSlotDTO.setNodeType(nodeSlot.getNodeType().toString());
					nodeSlotDTO.setVersionId(nodeSlot.getVersionId());
					nodeSlotDTO.setShelf(nodeSlot.getId());
					nodeSlotDTO.setSlotIndex(nodeSlot.getSlotIndex());
					slotIndexs.add(boardTemp.getSlot());
					slotDTO.setNodeSlotDTO(nodeSlotDTO);
					slotDTOs.add(slotDTO);
				}
						NodeBoard nodeBoard = new NodeBoard();
					nodeBoard.setBoardIndexOnSlot(boardTemp.getIndexOnSlot());
					BoardType boardType = boardTypeService.findAnyMatching(QBoardType.boardType.boardTypeId.eq(boardTemp.getBoardType())).stream().findFirst().orElseGet(null);
					nodeBoard.setBoardTypeCode(boardType.getBoardTypeCode());
					nodeBoard.setSlotId(nodeSlot.getId());
					nodeBoard = nodeBoardService.save(nodeBoard); //to voir
					NodeBoardDTO nodeBoardDTO = new NodeBoardDTO();
					nodeBoardDTO.setId(nodeBoard.getId());
					nodeBoardDTO.setBoardIndexOnSlot(boardTemp.getIndexOnSlot());
					nodeBoardDTO.setBoardTypeCode(boardType.getBoardTypeCode());
					
					List<InvInterfaceTemplate> interfaceTemplates = invInterfaceTemplateService
							.findAnyMatching(QInvInterfaceTemplate.invInterfaceTemplate.boardTemp.eq(boardTemp.getId()));
					List<NodeInterfaceDTO> nodeInterfaces = new ArrayList<>();
					for (InvInterfaceTemplate interfaceTemp : interfaceTemplates)
					{
						NodeInterface nodeInterface = new NodeInterface();
						nodeInterface.setId(idGeneratorService.generateId());
						nodeInterface.setInterfaceIndex(interfaceTemp.getIndexOnBoard());
						nodeInterface.setInterfaceType(interfaceTemp.getNodeInterfaceType());
						nodeInterface.setNodeBoardId(nodeBoard.getId());
						nodeInterface.setSfpDescription(interfaceTemp.getDescription());
						nodeInterfaceService.save(nodeInterface);
						NodeInterfaceDTO nodeInterfaceDTO = new NodeInterfaceDTO();
						nodeInterfaceDTO.setId(idGeneratorService.generateId());
						nodeInterfaceDTO.setInterfaceIndex(interfaceTemp.getIndexOnBoard());
						nodeInterfaceDTO.setInterfaceType(interfaceTemp.getNodeInterfaceType());
						nodeInterfaceDTO.setSfpDescription(interfaceTemp.getDescription());
						nodeInterfaces.add(nodeInterfaceDTO);
					}
					nodeBoardDTO.setNodeInterfaces(nodeInterfaces);
					//getPhyInfoService().addBoard(clientNode,boardBean);
					slotDTO.getBoards().add(nodeBoardDTO);
				}

				shelfDTO.setSlots(slotDTOs);
				//cabinetBean.getShelfBeanMap().put(shelfBean.getKey(), shelfBean);
				nodeShelfDTOs.add(shelfDTO);
			}
			
			List<InvCartRidgeTemplate> invCartRidgeTemplates = invCartRidgeTemplateService
					.findAnyMatching(QInvCartRidgeTemplate.invCartRidgeTemplate.cabinetTemp.eq(cabinetTemp.getId()));
			for (InvCartRidgeTemplate cartRidgeTemp : invCartRidgeTemplates)
			{
			//	CartRidgeBean cartRidgeBean = new CartRidgeBean(cabinetBean.getCabinetIndex(), cartRidgeTemp.getShelfIndex(), cartRidgeTemp.getStartRu(), cartRidgeTemp.getCartRidgeType());
			//	cartRidgeBean.setCartRidgeShelfBeanMap(new TreeMap<String, CartRidgeShelfBean>());
				List<InvCartRidgeShelfTemplate> invCartRidgeShelfTemplates =
						invCartRidgeShelfTemplateService.findAnyMatching(QInvCartRidgeShelfTemplate.invCartRidgeShelfTemplate
								.cartRidgeTemp.eq(cartRidgeTemp.getId()));
				for (InvCartRidgeShelfTemplate cartRidgeShelfTemp : invCartRidgeShelfTemplates)
				{
					ShelfDTO shelfDTO = new ShelfDTO();
					NodeShelfDTO nodeCartRidgeShelfDTO = new NodeShelfDTO();
					NodeCartRidgeShelf nodeCartRidgeShelf = new NodeCartRidgeShelf();
					//nodeShelf.setCabinet(nodeCabinet.getId());
					nodeCartRidgeShelf.setShelfIndex(cartRidgeTemp.getShelfIndex());
					nodeCartRidgeShelf.setStartRu(cartRidgeTemp.getStartRu());
					nodeCartRidgeShelf.setShelfType(cartRidgeShelfTemp.getShelfType());
					nodeCartRidgeShelf.setCartRidge(cartRidgeShelfTemp.getCartRidgeTemp());
					nodeCartRidgeShelf.setIndexOnCartRidge(cartRidgeShelfTemp.getIndexOnCartRidge());
					nodeCartRidgeShelf = nodeCartRidgeShelfService.saveNodeCartRidgeShelf(clientNode,nodeCartRidgeShelf,nodeCabinet);
					nodeCartRidgeShelfDTO.setId(nodeCartRidgeShelf.getId());
					nodeCartRidgeShelfDTO.setCabinet(nodeCabinet.getId());
					nodeCartRidgeShelfDTO.setShelfIndex(cartRidgeTemp.getShelfIndex());
					nodeCartRidgeShelfDTO.setStartRu(cartRidgeTemp.getStartRu());
					nodeCartRidgeShelfDTO.setShelfType(cartRidgeShelfTemp.getShelfType());
					nodeCartRidgeShelfDTO.setCartRidge(true);
					shelfDTO.setNodeShelfDTO(nodeCartRidgeShelfDTO);
					List<SlotDTO> slotDTOs= new ArrayList<SlotDTO>();
				/*	CartRidgeShelfBean cartRidgeShelfBean = new CartRidgeShelfBean(cabinetBean.getCabinetIndex(), cartRidgeTemp.getShelfIndex(), cartRidgeShelfTemp.getIndexOnCartRidge(),
					        cartRidgeShelfTemp.getShelfType());
					cartRidgeShelfBean.setBoardBeanList(new ArrayList<BoardBean>());*/
					List<InvBoardTemplate> boardTemps=invBoardTemplateService.findAnyMatching(QInvBoardTemplate.invBoardTemplate.shefTemp.eq(cartRidgeShelfTemp.getShelfType()));
					
					HashSet<Integer> slotIndexs = new HashSet<Integer>();
					NodeSlot nodeSlot=new NodeSlot();
					SlotDTO slotDTO = new SlotDTO();
					
					for (InvBoardTemplate boardTemp : boardTemps)
					{
						
						if(!slotIndexs.contains(boardTemp.getSlot())) {
							nodeSlot=new NodeSlot();
						nodeSlot.setNodeId(clientNode.getId());
						nodeSlot.setNodeType(clientNode.getNodeType().toString());
						nodeSlot.setVersionId(clientNode.getVersionId());
						nodeSlot.setShelf(nodeCartRidgeShelf.getId());
						//to do nodeSlot.setShelfTypeSlot();
						nodeSlot.setSlotIndex(boardTemp.getSlot());
						slotIndexs.add(boardTemp.getSlot());
						nodeSlot.setId(idGeneratorService.generateId());
						nodeSlot = nodeSlotService.save(nodeSlot); // to voir
						slotDTO = new SlotDTO();
						NodeSlotDTO nodeSlotDTO =new NodeSlotDTO();
						nodeSlotDTO.setId(nodeSlot.getId());
						nodeSlotDTO.setNodeId(nodeSlot.getId());
						nodeSlotDTO.setNodeType(nodeSlot.getNodeType().toString());
						nodeSlotDTO.setVersionId(nodeSlot.getVersionId());
						nodeSlotDTO.setShelf(nodeSlot.getId());
						nodeSlotDTO.setSlotIndex(nodeSlot.getSlotIndex());
						slotIndexs.add(boardTemp.getSlot());
						slotDTO.setNodeSlotDTO(nodeSlotDTO);
						slotDTOs.add(slotDTO);
					}
						NodeBoard nodeBoard = new NodeBoard();
						nodeBoard.setBoardIndexOnSlot(boardTemp.getIndexOnSlot());
						BoardType boardType = boardTypeService.findAnyMatching(QBoardType.boardType.boardTypeId.eq(boardTemp.getBoardType())).stream().findFirst().orElseGet(null);
						nodeBoard.setBoardTypeCode(boardType.getBoardTypeCode());
						nodeBoard.setSlotId(nodeSlot.getId());
						nodeBoard = nodeBoardService.save(nodeBoard); //to voir
						NodeBoardDTO nodeBoardDTO = new NodeBoardDTO();
						nodeBoardDTO.setId(nodeBoard.getId());
						nodeBoardDTO.setBoardIndexOnSlot(boardTemp.getIndexOnSlot());
						nodeBoardDTO.setBoardTypeCode(boardType.getBoardTypeCode());
					/*	BoardBean boardBean = new BoardBean(clientNode, cabinetBean.getCabinetIndex(), cartRidgeShelfBean.getShelfIndex(), cartRidgeShelfTemp.getIndexOnCartRidge(),boardTemp.getSlot(), boardTemp.getIndexOnSlot(),
								boardTemp.getBoardType(), null, null);
						cartRidgeShelfBean.getBoardBeanList().add(boardBean);*/
						List<InvInterfaceTemplate> interfaceTemplates = invInterfaceTemplateService
								.findAnyMatching(QInvInterfaceTemplate.invInterfaceTemplate.boardTemp.eq(boardTemp.getId()));
						List<NodeInterfaceDTO> nodeInterfaces = new ArrayList<>();
						for (InvInterfaceTemplate interfaceTemp : interfaceTemplates)
						{
							/*NodeInterfaceBean nodeInterfaceBean = new NodeInterfaceBean(boardBean, interfaceTemp.getIndexOnBoard(), interfaceTemp.getNodeInterfaceType());
							nodeInterfaceBean.setSfpDescription(interfaceTemp.getDescription());*/
							/*boardBean.buildNodeInterfaces().add(nodeInterfaceBean);
							getPhyInfoService().quickAddInterface(clientNode,nodeInterfaceBean);*/
							NodeInterface nodeInterface = new NodeInterface();
							nodeInterface.setId(idGeneratorService.generateId());
							nodeInterface.setInterfaceIndex(interfaceTemp.getIndexOnBoard());
							nodeInterface.setInterfaceType(interfaceTemp.getNodeInterfaceType());
							nodeInterface.setNodeBoardId(nodeBoard.getId());
							nodeInterface.setSfpDescription(interfaceTemp.getDescription());
							nodeInterfaceService.save(nodeInterface);
							NodeInterfaceDTO nodeInterfaceDTO = new NodeInterfaceDTO();
							nodeInterfaceDTO.setId(idGeneratorService.generateId());
							nodeInterfaceDTO.setInterfaceIndex(interfaceTemp.getIndexOnBoard());
							nodeInterfaceDTO.setInterfaceType(interfaceTemp.getNodeInterfaceType());
							nodeInterfaceDTO.setSfpDescription(interfaceTemp.getDescription());
							nodeInterfaces.add(nodeInterfaceDTO);
						}
						nodeBoardDTO.setNodeInterfaces(nodeInterfaces);
						//getPhyInfoService().addBoard(clientNode,boardBean);
						slotDTO.getBoards().add(nodeBoardDTO);
					}
					shelfDTO.setSlots(slotDTOs);
					//cartRidgeBean.getCartRidgeShelfBeanMap().put(cartRidgeShelfBean.getKey(), cartRidgeShelfBean);
					nodeShelfDTOs.add(shelfDTO);
				}
				//cabinetBean.getCartRidgeBeanMap().put(cartRidgeBean.getKey(), cartRidgeBean);
				
			}
			cabinetDTO.setShelfs(nodeShelfDTOs);
			cabinetDTOs.add(cabinetDTO);	
		//	getPhyInfoService().getCabinets(clientNode).put(cabinetBean.getKey(), cabinetBean);
		}
		
		//return getPhyInfoService().getTelPhyInfo(clientNode);
		return physicalConfigurationDTO;
	}
	
	public Collection<TelecomNodeBean<?>> getNodeOnSite(String versionId , boolean withDF , boolean withNodeComponents , String siteId, NEPBundles module ) {
		Set<String> siteIds = new HashSet<>();
		if(siteId != null && !siteId.isEmpty()) {
			siteIds.add(siteId);
		} 
		return getNodeOnSite(versionId, withDF, withNodeComponents, siteIds, module);
	}
	@ToBeImplemented(comment="Implementation is missing")
	public Collection<TelecomNodeBean<?>> getNodeOnSite(String versionId , boolean withDF , boolean withNodeComponents , Set<String> siteIds, NEPBundles module) {
		Collection<TelecomNodeBean> nodes = new ArrayList<>();
		return null;
	}
	
	public HistoryReference getTelecomNodeByUniqueId(String uniqueIdType, String uniqueId, String versionId) {
		HistoryReference result = null;
		if(uniqueIdType != null && !uniqueIdType.isEmpty())
		{
			if(uniqueIdType.equalsIgnoreCase(ElementAdditionalInfoFixed.SERIAL_NUMBER_ATTRIBUTE_NAME))
				result = UcmdbServiceProvider.getInstance().getHistoryReferenceService().findElementBySerialNumber(uniqueId, versionId);
			
			if(uniqueIdType.equalsIgnoreCase(ElementAdditionalInfoFixed.RFID_ATTRIBUTE_NAME))
				result = UcmdbServiceProvider.getInstance().getHistoryReferenceService().findElementByRfid(uniqueId, versionId);
			
			if(uniqueIdType.equalsIgnoreCase(ElementAdditionalInfoFixed.TAG_ATTRIBUTE_NAME))
				result =UcmdbServiceProvider.getInstance().getHistoryReferenceService().findElementByTag(uniqueId, versionId);
		}
		return result;
		
	}
}
