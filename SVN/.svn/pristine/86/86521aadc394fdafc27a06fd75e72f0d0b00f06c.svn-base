package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.ValidationException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.CabinetType;
import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModelCabinetType;
import com.nettom.ace.ucmdb.domain.model.catalog.QCabinetType;
import com.nettom.ace.ucmdb.domain.model.catalog.QEquipmentModelCabinetType;
import com.nettom.ace.ucmdb.domain.model.catalog.QShelfType;
import com.nettom.ace.ucmdb.domain.model.catalog.ShelfType;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.ElementAdditionalInfoFixed;
import com.nettom.ace.ucmdb.domain.model.network.telecomNodePhyInfo.TelecomNodePhyInfoDTO;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCartRidgeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeCartRidgeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeShelf;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.repository.version.NodeCabinetRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.CabinetTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.EquipmentModelCabinetTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.ShelfTypeService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.domain.service.view.InvNetworkElementService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
//@Transactional(readOnly = true)
public class NodeCabinetService extends UcmdbGenericEntityService<NodeCabinet, String, NodeCabinetRepository> {

	@Autowired
	private CabinetTypeService cabinetTypeService;
	@Autowired
	private InvNetworkElementService invNetworkElementService;
	@Autowired
	private EquipmentModelCabinetTypeService equipmentModelCabinetTypeService;
	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;
	@Autowired
	private ShelfTypeService shelfTypeService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;

	public NodeCabinet findByCartRidge(String cartRidge) {
		return getRepository().findByCartRidge(cartRidge);
	}

	@Transactional
	public NodeCabinet createNodeCabinet(String nodeId, PossibleNodeType nodeType, int cabinetIndex, String cabinetTypeCode,
			String versionId) {
		InvNetworkElement nodeBean = invNetworkElementService.loadById(nodeId);

		CabinetType cabinetTypeObj = UcmdbServiceProvider.getInstance().getCabinetTypeService()
				.findAnyMatching(QCabinetType.cabinetType.cabinetTypeCode.eq(cabinetTypeCode))
				.stream()
				.findFirst()
				.orElse(null);
		
		if (cabinetTypeObj == null) {
			throw new ValidationException("Cabinet Type cannot be null for Node: " + nodeBean.getObjectId());
		}
		NodeCabinet nodeCabinet = findByCabinetIndexAndNodeId(nodeId,cabinetIndex);
		if(nodeCabinet==null)
		 nodeCabinet = new NodeCabinet(getIdStatic());
		nodeCabinet.setNodeId(nodeId);
		nodeCabinet.setNodeType(nodeType.toString());
		nodeCabinet.setCabinetIndex(cabinetIndex);
		nodeCabinet.setCabinetType(cabinetTypeObj.getId());
		nodeCabinet.setVersionId(versionId);
		try {
			nodeCabinet = save(nodeCabinet);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return nodeCabinet;
	}

	public NodeCabinet findByCabinetIndexAndNodeId(String nodeId, int cabinetIndex) {
		return getRepository().findByCabinetIndexAndNodeId(cabinetIndex, nodeId);
	}

	

	public NodeCabinet copyCabinetData(NodeCabinet serverCabinet, NodeCabinet clientCabinet) {
		if (clientCabinet.getModel() != null)
			serverCabinet.setModel(clientCabinet.getModel());

		if (clientCabinet.getPartNumber() != null)
			serverCabinet.setPartNumber(clientCabinet.getPartNumber());

		if (clientCabinet.getSerialNumber() != null)
			serverCabinet.setSerialNumber(clientCabinet.getSerialNumber());

		if (clientCabinet.getDescription() != null)
			serverCabinet.setDescription(clientCabinet.getDescription());

		if (clientCabinet.getManufacturingDate() != null)
			serverCabinet.setManufacturingDate(clientCabinet.getManufacturingDate());

		if (clientCabinet.getIssueNumber() != null)
			serverCabinet.setIssueNumber(clientCabinet.getIssueNumber());

		if (clientCabinet.getPowerConsumption() != null)
			serverCabinet.setPowerConsumption(clientCabinet.getPowerConsumption());

		if (clientCabinet.getAdditionalInformation() != null)
			serverCabinet.setAdditionalInformation(clientCabinet.getAdditionalInformation());

		if (clientCabinet.getDimensionsAndWeight() != null)
			serverCabinet.setDimensionsAndWeight(clientCabinet.getDimensionsAndWeight());
		return serverCabinet;
	}

	public Collection<NodeCabinet> findByNodeId(String nodeId, String versionId) {
		return findAnyMatching(QNodeCabinet.nodeCabinet.nodeId.eq(nodeId));
	}

	public void deleteCabinetToSaveAsset(NodeCabinet nodeCabinet) {
		// TODO Auto-generated method stub
		
	}
	
	public NodeCabinet findByVersionIdAndId(String versionId, String id) {
		return getRepository().findByVersionIdAndId(versionId,id);
	}
	

	public void addCabinetType(CabinetType choice, int cabinetIndex,InvNode invNode)
	{
		NodeCabinet cabinet = new NodeCabinet();
		cabinet.setCabinetIndex(cabinetIndex);
		cabinet.setCabinetType(choice.getId());
		cabinet.setNodeId(invNode.getId());
		cabinet.setNodeType(invNode.getNodeType().toString());
		save(cabinet);		
		
	}
	/**
	 * save when select an item on dialog cabinetType after click on add cabinet
	 * after this function we need to frontend part
	 * addCabinet(cabinet);
	 * 	repaint()
	 * updateBoardsPanel()
	 * getNodePhysicalInfoToolbar().resetCabinetButtons()
	 * initialize a cabinetCase
	 * redraw
	 * addAllDefault()
	 */
	public NodeCabinet saveNodeCabinet(InvNetworkElement invNode, int cabinetIndex,EquipmentModelCabinetType choice,NodeCabinet clientNodeCabinet) throws UcmdbException {
		int maxCabinet = choice.getNbCabinet();
		
		if(countAnyMatching(QNodeCabinet.nodeCabinet.versionId.eq(invNode.getVersionId()).and(QNodeCabinet.nodeCabinet.nodeId.eq(invNode.getId())))> maxCabinet)
		{
		   	throw new UcmdbException(UcmdbI18nManager.getText("message.maxcabinet.number.reached"));
		}
		
		NodeCabinet serverNodeCabinet = clientNodeCabinet.getId() == null ? null :loadById(clientNodeCabinet.getId());
		if(serverNodeCabinet==null) {
		if( choice.getCabinetTypeCode() == null ) {
			choice = equipmentModelCabinetTypeService.findAnyMatching(QCabinetType.cabinetType.cabinetTypeCode.eq(NodeCabinet.RACK))
					.stream().findFirst().orElseGet(null);
		}
		
		if(choice.getCabinetTypeCode() == null )
		{
			throw new UcmdbException("Cabinet Type cannot be null for Node: " + invNode.getObjectId());
		}
		serverNodeCabinet=createNodeCabinet(invNode.getId(), invNode.getNodeType(), cabinetIndex, choice.getCabinetTypeId(), invNode.getVersionId());
		}

		serverNodeCabinet = copyCabinetData(serverNodeCabinet, clientNodeCabinet);
		// Reset serial number value if already exists
		if (serverNodeCabinet.getSerialNumber() != null && !serverNodeCabinet.getSerialNumber().isEmpty()
				&& invNode != null
				&& !elementAdditionalInfoService.isAssetIdAvailable(serverNodeCabinet.getId(),
						serverNodeCabinet.getQualifiedName(),
						ElementAdditionalInfoFixed.SERIAL_NUMBER_ATTRIBUTE_NAME,
						serverNodeCabinet.getSerialNumber(), ElementType.Cabinet, new StringBuffer(),
						invNode.getObjectId(), serverNodeCabinet.getName(), invNode.getVersionId())) {
			serverNodeCabinet.setSerialNumber(null);
		}
		Collection<ElementAdditionalInfo> additionalInfos = new ArrayList<>(
				elementAdditionalInfoService.getElementAdditionalInfo(invNode.getVersionId(), serverNodeCabinet.getId()));
		elementAdditionalInfoService.updateAdditionalValue(additionalInfos,
				ElementAdditionalInfoFixed.SERIAL_NUMBER_ATTRIBUTE_NAME, serverNodeCabinet.getSerialNumber(),
				serverNodeCabinet.getId(), ElementType.Cabinet, invNode.getVersionId());
		return save(serverNodeCabinet);	
	}
	/**
	 * Remove when click on remove cabinet on the UI
	 * After this function we need in the UI PART
	 * remove(caseCabinet);
	 * 	redraw()
	 * repaint()
	 * getNodePhysicalInfoToolbar().resetCabinetButtons();
	 * updateBoardsPanel();
	 */
	
    public void deleteNodeCabinet(NodeCabinet clientNodeCabinet,InvNode node,EquipmentModelCabinetType eqModel) throws UcmdbException{
			
    	historyDeletedItemService.considerItem(clientNodeCabinet);
		warehouseHistoryTrackerService.considerItem(clientNodeCabinet);
		if(clientNodeCabinet.getId()!=null) {
			
			if(eqModel.getNbCabinet() == 1 && shelfTypeService.findAnyMatching(QShelfType.shelfType.cabinetTypeId.eq(clientNodeCabinet.getCabinetType())).stream()
				    .filter(Objects::nonNull)
				    .map(ShelfType::getCabinetTypeShelfTypeId)
				    .filter(Objects::nonNull)
				    .distinct()
				    .count() == 1 && 
					equipmentModelCabinetTypeService.countAnyMatching(QEquipmentModelCabinetType.equipmentModelCabinetType
							.cabinetTypeId.eq(clientNodeCabinet.getCabinetType())
							.and(QEquipmentModelCabinetType.equipmentModelCabinetType.equipmentModelId.eq(eqModel.getId())))== 1) {
			return;
			}
			clearPhysicalConfiguration_();
		List<NodeShelf> nodeShelfs =  UcmdbServiceProvider.getInstance().getNodeShelfService().findAnyMatching(QNodeShelf.nodeShelf.cabinet.eq(clientNodeCabinet.getId())
				.and(QNodeShelf.nodeShelf.versionId.eq(node.getVersionId())
				)
				);
	
		for(NodeShelf nodeShelf: nodeShelfs){
		
		/*	
		
		
		List<NodeSlot> nodeSlots = UcmdbServiceProvider.getInstance().getNodeSlotService().findAnyMatching(
				QNodeSlot.nodeSlot.versionId.eq(nodeShelf.getVersionId())
				.and(QNodeSlot.nodeSlot.shelf.eq(nodeShelf.getId()))
						.and(QNodeSlot.nodeSlot.nodeId.eq(node.getId()))
				);
		nodeSlots.forEach(nodeSlot->{
			
			
			
			List<NodeBoard> nodeBoards = UcmdbServiceProvider.getInstance().getNodeBoardService().findAnyMatching(
					QNodeBoard.nodeBoard.slotId.eq(nodeSlot.getId()));
			nodeBoards.forEach(nodeBoard->{
				UcmdbServiceProvider.getInstance().getNodeBoardService().removeBoard(node.getId(),nodeBoard,nodeSlot);
			});
			
		});*/
		 UcmdbServiceProvider.getInstance().getNodeShelfService().deleteNodeShelf(nodeShelf,node);

		} 
		List<NodeCartRidgeShelf> nodeCartRidgeShelfs = UcmdbServiceProvider.getInstance().getNodeCartRidgeShelfService()
				/*.findAnyMatching(QNodeCartRidgeShelf.nodeCartRidgeShelf.id.eq(nodeShelf.getId())
						.and(QNodeCartRidgeShelf.nodeCartRidgeShelf.versionId.eq(node.getVersionId())
						.and(QNodeCartRidgeShelf.nodeCartRidgeShelf.shelfType.eq(nodeShelf.getShelfType()))));*/
				.findAnyMatching(QNodeShelf.nodeShelf.cabinet.eq(clientNodeCabinet.getId())
						.and(QNodeShelf.nodeShelf.versionId.eq(node.getVersionId())
						)
						);
		for(NodeCartRidgeShelf nodeCartRidgeShelf : nodeCartRidgeShelfs){

			/*List<NodeSlot> nodeSlots = UcmdbServiceProvider.getInstance().getNodeSlotService().findAnyMatching(
					QNodeSlot.nodeSlot.versionId.eq(nodeCartRidgeShelf.getVersionId())
					.and(QNodeSlot.nodeSlot.shelf.eq(nodeCartRidgeShelf.getId()))
							.and(QNodeSlot.nodeSlot.nodeId.eq(node.getId()))
					);
			nodeSlots.forEach(nodeSlot->{
				
				
				
				List<NodeBoard> nodeBoards = UcmdbServiceProvider.getInstance().getNodeBoardService().findAnyMatching(
						QNodeBoard.nodeBoard.slotId.eq(nodeSlot.getId()));
				nodeBoards.forEach(nodeBoard->{
					UcmdbServiceProvider.getInstance().getNodeBoardService().removeBoard(node.getId(),nodeBoard,nodeSlot);
				});
				
			});*/
			UcmdbServiceProvider.getInstance().getNodeCartRidgeShelfService().deleteCartRidgeShelf(nodeCartRidgeShelf,node);
							
		}
		delete(clientNodeCabinet);
		elementAdditionalInfoService.deleteElementAdditionalInfo(clientNodeCabinet);
				
	}}
	public void clearPhysicalConfiguration_() {
		// TODO Auto-generated method stub
		
	}

	public void deleteCabinets(InvNode clientNode, TelecomNodePhyInfoDTO newPhyInfoImpl, String versionId, InvNetworkElement serverNode ) throws UcmdbException {
		List<NodeCabinet> oldCabinets = new ArrayList<>(findByNodeId(clientNode.getId(), versionId));
		Map<String, NodeCabinet> newCabinets = newPhyInfoImpl.getCabinets();
		
		for (NodeCabinet oldCabinet : oldCabinets)
		{
			if(newCabinets.get(oldCabinet.getCabinetIndex() + "") == null)
			{
				historyDeletedItemService.considerItem(oldCabinet);
				warehouseHistoryTrackerService.considerItem(oldCabinet);
				List<NodeShelf> nodeShelfs =  UcmdbServiceProvider.getInstance().getNodeShelfService().findAnyMatching(QNodeShelf.nodeShelf.cabinet.eq(oldCabinet.getId())
						.and(QNodeShelf.nodeShelf.versionId.eq(versionId)
						)
						);
			
				List<NodeCartRidgeShelf> nodeCartRidgeShelfs = UcmdbServiceProvider.getInstance().getNodeCartRidgeShelfService()
						.findAllByCabinetId(oldCabinet.getId());
				
				for(NodeCartRidgeShelf nodeCartRidgeShelf : nodeCartRidgeShelfs) {
					UcmdbServiceProvider.getInstance().getNodeCartRidgeShelfService().deleteCartRidgeShelf(nodeCartRidgeShelf, serverNode.toInvNode());
				}
				
				
				for(NodeShelf nodeShelf: nodeShelfs){
					UcmdbServiceProvider.getInstance().getNodeShelfService().deleteNodeShelf(nodeShelf,serverNode.toInvNode());
				} 
				
				
				delete(oldCabinet);
			}
//			NodeCabinet oldCabinet = oldCabinets.get(cabinetId);
//			if(newCabinets.get(cabinetId) == null)
//			{
//				NodeCabinet cabinet = NepServices.getVersionService().getNodeCabinet(versionId,oldCabinet.getID_NPT());
//				if(cabinet == null)
//					continue;
//				deleteCabinetToSaveAsset(oldCabinet);
//				if(oldCabinet.getShelfBeanMap() != null && oldCabinet.getShelfBeanMap().size() > 0)
//				{
//					ArrayList<ShelfBean> shelfs = new ArrayList<ShelfBean>(oldCabinet.getShelfBeanMap().values());  
//					for (ShelfBean shelfBean : shelfs)
//					{
//						NodeShelf nodeShelf = NepServices.getVersionService().getNodeShelf(versionId,shelfBean.getID_NPT());
//						if(nodeShelf != null)
//						{
//							deleteShelf(shelfBean, versionId);
//						}
//					}
//				List<NodeShelf> nodeShelves = new ArrayList<>(UcmdbServiceProvider.getInstance().getNodeShelfService().findByCabinet(oldCabinet));
//				for (NodeShelf n : nodeShelves) UcmdbServiceProvider.getInstance().getNodeShelfService().deleteNodeShelf(n, serverNode);
//				
				
//					for (CartRidgeBean cartRidgeBean : oldCabinet.getCartRidgeBeanMap().values())
//					{
//						NodeShelf nodeShelf = NepServices.getVersionService().getNodeShelf(versionId,cartRidgeBean.getID_NPT());
//						if(nodeShelf != null)
//						{
//							deleteCartRidge(cartRidgeBean, versionId);
//						}
////						for (CartRidgeShelfBean cartRidgeShelfBean : cartRidgeBean.getCartRidgeShelfBeanMap().values())
////						{
////							NodeCartRidgeShelf nodeCartRidgeShelf = NepServices.getVersionService().getNodeCartRidgeShelf(versionId,cartRidgeShelfBean.getID_NPT());
////							if(nodeCartRidgeShelf != null)
////							{
////								deleteCartRidgeShelf(cartRidgeShelfBean, versionId);
////							}
////						}
////					}
//				}
//				getDeletePersister().addNodeCabinet(cabinet);
//				getAddPersister().removeNodeCabinet(cabinet.getId());
//				VersionUpdateManager.getInstance().deleteNodeCabinet(versionId, cabinet.getId());
//				AdditionalInfoManager.getInstance().deleteElementAdditionalInfo(cabinet, versionId);
//				getPhyInfoService().removeCabinet(telNode,oldCabinet);
//			}
		}		
	}

	public NodeCabinet findByVersionIdAndElementId(String versionId, String elementId) {
		return findAnyMatching(QNodeCabinet.nodeCabinet.versionId.eq(versionId).and(QNodeCabinet.nodeCabinet.id.eq(elementId)))
				.stream()
				.findFirst()
				.orElse(null);
	}

	
}
