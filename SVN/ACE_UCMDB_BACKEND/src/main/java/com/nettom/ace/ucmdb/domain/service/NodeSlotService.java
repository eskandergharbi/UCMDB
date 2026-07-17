package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCartRidgeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelfCommon;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeSlot;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ProcessingBoardMappingSet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeSlot;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceInfo;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.repository.version.NodeSlotRepository;
import com.nettom.ace.ucmdb.domain.service.view.InvNetworkElementService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class NodeSlotService extends FollowedEntityService<NodeSlot, String, NodeSlotRepository> {

	@Autowired
	private InvNetworkElementService invNetworkElementService;
	@Autowired
	private NodeBoardService nodeBoardService;

	@Transactional
	public NodeSlot createNodeslot(int slot, String nodeId, PossibleNodeType nodeType, String cabinetType,
			int cabinetIndex, int shelfIndex, String shelfType, int startRU, Integer indexOnCartRidge,
			String versionId) {
		NodeSlot nodeSlot = new NodeSlot(getIdStatic());
		//nodeSlot.setNodeBoards(new ArrayList<NodeBoard>());
		nodeSlot.setNodeId(nodeId);
		nodeSlot.setNodeType(nodeType.toString());
		nodeSlot.setVersionId(versionId);
		nodeSlot.setSlotIndex(slot);
		boolean createShelf = true;
		boolean createCabinet = true;
		boolean creatNodeCartRidgeShelf = (indexOnCartRidge != null);
		NodeCabinet nodeCabinet = null;
		NodeShelfCommon nodeShelf = null;
		InvNetworkElement networkElement = invNetworkElementService.loadById(nodeId);
		Set<NodeSlot> nodeSlots = findByNodeId(nodeId);
		for (NodeSlot slotNode : nodeSlots) {
			NodeShelfCommon currentShelf = UcmdbServiceProvider.getInstance().getNodeShelfService().loadById(slotNode.getShelf());
			int currentShelfIndex = 0;
			int currentCabinetIndex = 0;

			if (currentShelf != null) {
				currentShelfIndex = currentShelf.getShelfIndex();
				if (currentShelf instanceof NodeShelf) {
					if (((NodeShelf) currentShelf).getCabinet() != null)
						currentCabinetIndex = UcmdbServiceProvider.getInstance().getNodeCabinetService().loadById(((NodeShelf) currentShelf).getCabinet())
								.getCabinetIndex();

					if (currentCabinetIndex == cabinetIndex && createCabinet) {
						createCabinet = false;
						nodeCabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService().loadById(((NodeShelf) currentShelf).getCabinet());
					}
					if (currentCabinetIndex == cabinetIndex && currentShelfIndex == shelfIndex && createShelf) {
						createShelf = false;
						nodeShelf = currentShelf;
					}
				} else {
					if (((NodeCartRidgeShelf) currentShelf).getCabinet() != null)
						currentCabinetIndex = UcmdbServiceProvider.getInstance().getNodeCabinetService()
								.findByCartRidge(((NodeCartRidgeShelf) currentShelf).getCartRidge()).getCabinetIndex();
					if (currentCabinetIndex == cabinetIndex && createCabinet) {
						createCabinet = false;
						nodeCabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService()
								.findByCartRidge(((NodeCartRidgeShelf) currentShelf).getCartRidge());
					}
					if (currentCabinetIndex == cabinetIndex && currentShelfIndex == shelfIndex && createShelf) {
						createShelf = false;
						nodeShelf = currentShelf;
					}
				}
			}
		}
		if (createCabinet) {
			nodeCabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService().createNodeCabinet(nodeId, nodeType, cabinetIndex, cabinetType, versionId);// new
																													// NodeCabinet();
		}
		if (createShelf) {
			if (!creatNodeCartRidgeShelf)
				nodeShelf = UcmdbServiceProvider.getInstance().getNodeShelfService().createNodeShelf(nodeId, nodeType, cabinetIndex, shelfIndex, shelfType,
						startRU, versionId); // new NodeShelf();
			else
				nodeShelf = UcmdbServiceProvider.getInstance().getNodeCartRidgeShelfService().createNodeCartRidgeShelfToCartRidge(nodeId, nodeType,
						cabinetIndex, shelfIndex, indexOnCartRidge, shelfType, startRU, versionId);
		}
		nodeSlot.setShelf(nodeShelf.getId());
		nodeSlot = save(nodeSlot);
		return nodeSlot;
	}

	private Set<NodeSlot> findByNodeId(String nodeId) {
		return getRepository().findByNodeId(nodeId);
	}

	
	/**
	 * @param versionId
	 *            remove the connection for the slot to deleted
	 * @throws NptException
	 */
	public void removeSlotConnection(InvNode node,NodeBoard nodeBoard) throws UcmdbException {
			NodeSlot nodeSlot = loadById(nodeBoard.getSlotId());
			if(nodeSlot != null)
			{
				nodeBoardService.removeBoard(node, nodeBoard, nodeSlot);
			}
		

			List<NodeBoard> nodeBoards = UcmdbServiceProvider.getInstance().getNodeBoardService().findAnyMatching(
					QNodeBoard.nodeBoard.slotId.eq(nodeSlot.getId()));
		 
			if(nodeBoards == null || nodeBoards.isEmpty())
				removeSlot(node,nodeSlot);
		 
	}

	public void removeSlot(InvNode node,NodeSlot slot) throws UcmdbException {
		removeSlot(node, slot, null);
	}

	public void removeSlot(InvNode node,NodeSlot slot, Map<String, Set<NodeInterfaceInfo>> infos) throws UcmdbException {
		List<NodeBoard> nodeBoards = UcmdbServiceProvider.getInstance().getNodeBoardService().findBySlotId(slot.getId());
		if (nodeBoards != null) {
		//	slot.setNodeBoards(UcmdbServiceProvider.getInstance().getNodeBoardService().findBySlotId(slot.getId()));
			//List<NodeBoard> slotBoards = new ArrayList<>(slot.getNodeBoards());
			for (NodeBoard nodeBoard : nodeBoards) {
				nodeBoardService.removeBoard(node, nodeBoard, slot, infos);
			}
		}
		delete(slot);
	}

	public void checkSlotConnectivity(InvNode node, NodeSlot nodeSlot, Map<String, Set<NodeInterfaceInfo>> infos) throws UcmdbException{
		List<NodeBoard> nodeBoards = UcmdbServiceProvider.getInstance().getNodeBoardService().findAnyMatching(
				QNodeBoard.nodeBoard.slotId.eq(nodeSlot.getId()));
		for(NodeBoard nodeBoard : nodeBoards){
				nodeBoardService.checkBoardConnectivity(node, nodeBoard, nodeSlot, infos);
			}
		
		
	}
	
	public Collection<NodeSlot> getNodeSlotsForNode(String versionId, String nodeId) {
		Collection<NodeSlot> slots = new ArrayList<NodeSlot>();
		Collection<NodeSlot> allSlot = findByNodeId(nodeId);
		for (NodeSlot nodeSlot : allSlot)
		{
			if(nodeSlot.getNodeId().equals(nodeId))
				slots.add(nodeSlot);
		}
		return slots;
	}
	

	public Integer getRealSlot(String typeModel, NodeInterface nodeInterface,ProcessingBoardMappingSet boardMappingSet) {
		if(typeModel == null)
			return getSlotIndex(nodeInterface);
		return getRealSlot(typeModel, getSlotIndex(nodeInterface), nodeInterface,boardMappingSet);
	}

	private Integer getRealSlot(String typeModel, Integer slotIndex, NodeInterface nodeInterface,ProcessingBoardMappingSet boardMappingSet) {
		if (typeModel != null )
		{
			if (boardMappingSet == null)
 			boardMappingSet=versionService.getProcessingBoardMappingSet(typeModel) ;
			return boardMappingSet.getRealSlot(slotIndex, typeModel);
		}
		return slotIndex;
	}

	private Integer getSlotIndex(NodeInterface nodeInterface) {
 		return getRepository().getSlotIndex(nodeInterface.getNodeBoardId());
	}

	public Collection<NodeSlot> findByNodeIdAndNodeTypeAndVersionId(String nodeId, PossibleNodeType nodeType,
			String versionId) {
		return getJPAQueryFactory().select(QNodeSlot.nodeSlot).from(QNodeSlot.nodeSlot)
				.where(QNodeSlot.nodeSlot.nodeId.eq(nodeId).and(QNodeSlot.nodeSlot.versionId.eq(versionId))).fetch();
	}

	public NodeSlot findByNodeIdAndKey(String id, int cabinet, int shelf, int slot) {
		return getJPAQueryFactory().selectFrom(QNodeSlot.nodeSlot)
				.innerJoin(QNodeShelf.nodeShelf).on(QNodeSlot.nodeSlot.shelf.eq(QNodeShelf.nodeShelf.id))
				.innerJoin(QNodeCabinet.nodeCabinet).on(QNodeShelf.nodeShelf.cabinet.eq(QNodeCabinet.nodeCabinet.id))
				.where(QNodeCabinet.nodeCabinet.nodeId.eq(id)
						.and(QNodeCabinet.nodeCabinet.cabinetIndex.eq(cabinet))
						.and(QNodeShelf.nodeShelf.shelfIndex.eq(shelf))
						.and(QNodeSlot.nodeSlot.slotIndex.eq(slot))
				).fetchFirst();
	}
	
	
}
