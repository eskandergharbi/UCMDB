	package com.nettom.ace.ucmdb.domain.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.ValidationException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.QShelfType;
import com.nettom.ace.ucmdb.domain.model.catalog.ShelfType;
import com.nettom.ace.ucmdb.domain.model.network.telecomNodePhyInfo.TelecomNodePhyInfoDTO;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCartRidgeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeSlot;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeCartRidgeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeSlot;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.repository.version.NodeCartRidgeShelfRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.ShelfTypeService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.domain.service.view.InvNetworkElementService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class NodeCartRidgeShelfService
		extends UcmdbGenericEntityService<NodeCartRidgeShelf, String, NodeCartRidgeShelfRepository> {
	@Autowired
	private InvNetworkElementService invNetworkElementService;
	@Autowired
	private NodeShelfService nodeShelfService;
	@Autowired
	private ShelfTypeService physicalConfigurationShelfTypeService;

	@Autowired
	private ShelfTypeService shelfTypeService;

	@Autowired
	private NodeCabinetService cabinetService;

	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private NodeSlotService nodeSlotService;
	public NodeCartRidgeShelf createNodeCartRidgeShelfToCartRidge(String nodeId, PossibleNodeType nodeType,
			int cabinetIndex, int shelfIndex, Integer indexOnCartRidge, String shelfType, int startRU,
			String versionId) {
		InvNetworkElement networkElement = invNetworkElementService.loadById(nodeId);
		NodeCabinet nodeCabinet = cabinetService.findByCabinetIndexAndNodeId(nodeId, cabinetIndex);
		if (nodeCabinet == null)
			throw new ValidationException("Cabinet cannot be null!"+ networkElement.getObjectId());

		NodeShelf cartRidge = nodeShelfService.findByNodeIdAndCabinetIndexAndShelfIndex(nodeId, cabinetIndex,
				shelfIndex);
		if (cartRidge == null)
			throw new ValidationException("CartRidge cannot be null!");
		NodeCartRidgeShelf nodeCartRidgeShelf = findByCartRidgeAndIndexOnCartRidge(cartRidge.getId(), indexOnCartRidge);
		if (nodeCartRidgeShelf == null) {
			ShelfType shelfTypeObj =  physicalConfigurationShelfTypeService
					.findAnyMatching(QShelfType.shelfType.shelfTypeCode.eq(shelfType))
					.stream()
					.findFirst().get();
			if (shelfTypeObj == null) {
				throw new ValidationException("Shelf Type cannot be null for Node: " + networkElement.getObjectId());
			}
			nodeCartRidgeShelf = new NodeCartRidgeShelf();
			nodeCartRidgeShelf.setId(getIdStatic());
			nodeCartRidgeShelf.setCartRidge(cartRidge.getId());
			nodeCartRidgeShelf.setShelfIndex(shelfIndex);
			nodeCartRidgeShelf.setShelfType(shelfTypeObj.getShelfTypeCode());
			nodeCartRidgeShelf.setVersionId(versionId);
			nodeCartRidgeShelf.setStartRu(startRU);
			nodeCartRidgeShelf.setIndexOnCartRidge(indexOnCartRidge);
		}
		nodeCartRidgeShelf = save(nodeCartRidgeShelf);
		return nodeCartRidgeShelf;
	}

	private NodeCartRidgeShelf findByCartRidgeAndIndexOnCartRidge(String cartRidge, Integer indexOnCartRidge) {
		return getRepository().findByCartRidgeAndIndexOnCartRidge(cartRidge, indexOnCartRidge);
	}

	public void deleteCartRidgeShelfs(InvNode clientNode, TelecomNodePhyInfoDTO newPhyInfoImpl, String versionId, InvNetworkElement serverNode) throws UcmdbException {
		List<NodeCartRidgeShelf> oldCartRidgeShelfs = findByNodeId(clientNode.getId());
		Map<String, NodeCartRidgeShelf> newCartRidgeShelfs = newPhyInfoImpl.getNodeCartRidgeShelfs();
//		InvNode serverNode = versionService.findByVersionIdAndNodeId(versionId, clientNode.getId());
		
		for (NodeCartRidgeShelf oldCartRidgeShelf : oldCartRidgeShelfs)
		{
//			CartRidgeShelfBean oldCartRidgeShelfBean = oldCartRidgeShelfs.get(cartRidgeShelfId);
			if(newCartRidgeShelfs.get(getKey(oldCartRidgeShelf)) == null)
			{
//				NodeCartRidgeShelf cartRidgeShelf = NepServices.getVersionService().getNodeCartRidgeShelf(versionId,oldCartRidgeShelfBean.getID_NPT());
//				if(cartRidgeShelf == null)
//					continue;
				deleteCartRidgeShelf(oldCartRidgeShelf, serverNode.toInvNode());
			}
		}
		
	}

	public NodeCartRidgeShelf copyCartRidgeShelfData(NodeCartRidgeShelf serverCartRidgeShelf, NodeCartRidgeShelf clientCartRidgeShelf) {
		if(clientCartRidgeShelf.getModel() != null)
			serverCartRidgeShelf.setModel(clientCartRidgeShelf.getModel());
		
		if(clientCartRidgeShelf.getPartNumber() != null)
			serverCartRidgeShelf.setPartNumber(clientCartRidgeShelf.getPartNumber());
		
		if(clientCartRidgeShelf.getSerialNumber() != null)
			serverCartRidgeShelf.setSerialNumber(clientCartRidgeShelf.getSerialNumber());
		
		if(clientCartRidgeShelf.getDescription() != null)
			serverCartRidgeShelf.setDescription(clientCartRidgeShelf.getDescription());
		
		if(clientCartRidgeShelf.getManufacturingDate() != null)
			serverCartRidgeShelf.setManufacturingDate(clientCartRidgeShelf.getManufacturingDate());
		
		if(clientCartRidgeShelf.getIssueNumber() != null)
			serverCartRidgeShelf.setIssueNumber(clientCartRidgeShelf.getIssueNumber());
		
		if(clientCartRidgeShelf.getPowerConsumption() != null)
			serverCartRidgeShelf.setPowerConsumption(clientCartRidgeShelf.getPowerConsumption());
		
		if(clientCartRidgeShelf.getAdditionalInformation() != null)
			serverCartRidgeShelf.setAdditionalInformation(clientCartRidgeShelf.getAdditionalInformation());
		
		if(clientCartRidgeShelf.getDimensionsAndWeight() != null)
			serverCartRidgeShelf.setDimensionsAndWeight(clientCartRidgeShelf.getDimensionsAndWeight());
		return serverCartRidgeShelf;
	}

	public NodeShelf findByCartRidge(String cartRidge) {
 		return getRepository().findByCartRidge(cartRidge);
	}
	
	public NodeCartRidgeShelf findByVersionIdAndId(String versionId,String id) {
		return getRepository().findByVersionIdAndId(versionId,id); 
	}

	public void deleteCartRidgeShelf(NodeCartRidgeShelf nodeCartRidgeShelf,InvNode node) throws UcmdbException{
		    	deleteShelfToSaveAsset(nodeCartRidgeShelf);
		    	considerDeleteNodeShelf(nodeCartRidgeShelf);
		    	List<NodeSlot> nodeSlots = UcmdbServiceProvider.getInstance().getNodeSlotService().findAnyMatching(
						QNodeSlot.nodeSlot.versionId.eq(nodeCartRidgeShelf.getVersionId())
						.and(QNodeSlot.nodeSlot.shelf.eq(nodeCartRidgeShelf.getId()))
								.and(QNodeSlot.nodeSlot.nodeId.eq(node.getId()))
						);
		    	for(NodeSlot nodeSlot : nodeSlots){
					

					// check if the slot contains only one board, cause if
					// it contains more than one board it should not be
					// deleted!!!!
		    		//TODO
//					nodeSlotService.checkSlotConnectivity(node, nodeSlot);

					List<NodeBoard> nodeBoards = UcmdbServiceProvider.getInstance().getNodeBoardService().findAnyMatching(
							QNodeBoard.nodeBoard.slotId.eq(nodeSlot.getId()));
					 for(NodeBoard nodeBoard : nodeBoards){
						nodeSlotService.removeSlotConnection(node,nodeBoard);
					}
				}
		    	delete(nodeCartRidgeShelf);
		    	elementAdditionalInfoService.deleteElementAdditionalInfo(nodeCartRidgeShelf);
		    	
		    	}
	public NodeCartRidgeShelf saveNodeCartRidgeShelf(InvNetworkElement node,NodeCartRidgeShelf clientCartRidgeShelf,NodeCabinet clientCabinet) {
		
		String cartRidgeTypeCode = NodeShelf.SUB_RACK;
		int startRU ;
		NodeCartRidgeShelf serverCartRidgeShelf = clientCartRidgeShelf.getId() == null ? null : loadById(clientCartRidgeShelf.getId());
		
			ShelfType shelfType = shelfTypeService.findAnyMatching(QShelfType.shelfType.shelfTypeId.eq(clientCartRidgeShelf.getShelfType())).stream().findFirst().orElseGet(null);
		

		if(serverCartRidgeShelf == null)
		{
			cartRidgeTypeCode = clientCartRidgeShelf.getShelfType() == null ? NodeShelf.SUB_RACK : shelfType.getShelfTypeCode();
			startRU = clientCartRidgeShelf.getStartRu();
			serverCartRidgeShelf = createNodeCartRidgeShelfToCartRidge(node.getId(), node.getNodeType(), clientCabinet.getCabinetIndex(), clientCartRidgeShelf.getShelfIndex(),clientCartRidgeShelf.getIndexOnCartRidge(), cartRidgeTypeCode,
			        startRU, node.getVersionId());
		}
		serverCartRidgeShelf = copyCartRidgeShelfData(serverCartRidgeShelf, clientCartRidgeShelf);
		//Reset serial number value if already exists
		 	return save(serverCartRidgeShelf);
		
		}
	public void deleteShelfToSaveAsset(NodeCartRidgeShelf nodeShelf) {
		historyDeletedItemService.considerItem(nodeShelf);
		warehouseHistoryTrackerService.considerItem(nodeShelf);
	}

	public void considerDeleteNodeShelf(NodeCartRidgeShelf nodeShelf) {
		decomissionedItemService.considerDeleteNode(nodeShelf, nodeShelf.getVersionId());
	}
	
	public List<NodeCartRidgeShelf> findByNodeId(String nodeId) {
		return getJPAQueryFactory().selectFrom(QNodeCartRidgeShelf.nodeCartRidgeShelf)
				.innerJoin(QNodeShelf.nodeShelf).on(QNodeShelf.nodeShelf.id.eq(QNodeCartRidgeShelf.nodeCartRidgeShelf.cartRidge))
				.innerJoin(QNodeCabinet.nodeCabinet).on(QNodeCabinet.nodeCabinet.id.eq(QNodeShelf.nodeShelf.cabinet))
				.where(QNodeCabinet.nodeCabinet.nodeId.eq(nodeId)).fetch();
	}
	
	
	public String getKey(NodeCartRidgeShelf nodeCartRidgeShelf) {
		NodeShelf shelf = UcmdbServiceProvider.getInstance().getNodeShelfService().loadById(nodeCartRidgeShelf.getCartRidge());
		NodeCabinet cabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService().loadById(shelf.getCabinet());
		
		return cabinet.getCabinetIndex() + "_" + shelf.getShelfIndex() + "_" + nodeCartRidgeShelf.getIndexOnCartRidge();
	}

	public List<NodeCartRidgeShelf> findAllByCartRidge(String parentId) {
		return getJPAQueryFactory().selectFrom(QNodeCartRidgeShelf.nodeCartRidgeShelf)
				.where(QNodeCartRidgeShelf.nodeCartRidgeShelf.cartRidge.eq(parentId)).fetch();
	}

	public List<NodeCartRidgeShelf> findAllByCabinetId(String id) {
		return getJPAQueryFactory().selectFrom(QNodeCartRidgeShelf.nodeCartRidgeShelf)
				.innerJoin(QNodeShelf.nodeShelf).on(QNodeShelf.nodeShelf.id.eq(QNodeCartRidgeShelf.nodeCartRidgeShelf.cartRidge))
				.innerJoin(QNodeCabinet.nodeCabinet).on(QNodeCabinet.nodeCabinet.id.eq(QNodeShelf.nodeShelf.cabinet))
				.where(QNodeCabinet.nodeCabinet.id.eq(id)).fetch();
	};
	
}
