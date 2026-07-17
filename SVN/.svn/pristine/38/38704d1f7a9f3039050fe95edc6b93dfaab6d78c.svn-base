package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.ValidationException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModelCabinetType;
import com.nettom.ace.ucmdb.domain.model.catalog.QShelfType;
import com.nettom.ace.ucmdb.domain.model.catalog.ShelfType;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.model.network.OpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.ElementAdditionalInfoFixed;
import com.nettom.ace.ucmdb.domain.model.network.telecomNodePhyInfo.TelecomNodePhyInfoDTO;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCartRidgeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeSlot;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeSlot;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.ShelfBean;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.repository.version.NodeShelfRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.ShelfTypeService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.domain.service.view.InvNetworkElementService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
@Transactional(readOnly = true)
public class NodeShelfService extends UcmdbGenericEntityService<NodeShelf, String, NodeShelfRepository> {

	public final static String UPDATE_SERIAL_NUMBER = "SerialNumber";
	public final static String UPDATE_RFID = "RFID";
	public final static String UPDATE_TAG = "TAG";
	public final static String UPDATE_PART_NUMBER = "PartNumber";
	public final static String UPDATE_ISSUE_NUMBER = "IssueNumber";
	public final static String UPDATE_DESCRIPTION = "Description";
	public final static String UPDATE_MANUFACTURER_NAME = "ManufacturerName";
	public final static String UPDATE_MANUFACTURER_DATE = "ManufacturerDate";

	@Autowired
	private InvNetworkElementService invNetworkElementService;
	@Autowired
	private NodeSlotService nodeSlotService;
	@Autowired
	private ShelfTypeService physicalConfigurationShelfTypeService;
	@Autowired
	private ShelfTypeService shelfTypeService;
	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;

	@Transactional
	public NodeShelf createNodeShelf(String nodeId, PossibleNodeType nodeType, int cabinetIndex, int shelfIndex,
			String shelfType, int startRU, String versionId) {
		InvNetworkElement networkElement = invNetworkElementService.loadById(nodeId);
		NodeCabinet nodeCabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService()
				.findByCabinetIndexAndNodeId(nodeId, cabinetIndex);
		if (nodeCabinet == null)
			throw new ValidationException("Cabinet cannot be null!" + networkElement.getObjectId());

		NodeShelf nodeShelf = UcmdbServiceProvider
				.getInstance().getNodeShelfService().findAnyMatching(QNodeShelf.nodeShelf.cabinet
						.eq(nodeCabinet.getId()).and(QNodeShelf.nodeShelf.versionId.eq(versionId)))
				.stream().findFirst().orElse(null);

		// findByCabinetAndShelfIndex(nodeCabinet.getId(), shelfIndex)
		if (nodeShelf == null) {

			ShelfType type = null;
			if(shelfType != null) {
				type = UcmdbServiceProvider.getInstance().getShelfTypeService()
				.findAnyMatching(QShelfType.shelfType.shelfTypeCode.eq(shelfType)).stream().findFirst().get();
			}
			if (type == null)
				throw new ValidationException("Shelf Type cannot be null for Node:" + networkElement.getObjectId());
			nodeShelf = new NodeShelf();
			nodeShelf.setId(getIdStatic());
			nodeShelf.setCabinet(nodeCabinet.getId());
			nodeShelf.setShelfIndex(shelfIndex);
			nodeShelf.setShelfType(type.getShelfTypeId());
			nodeShelf.setVersionId(versionId);
			nodeShelf.setStartRu(startRU);

		}
		nodeShelf = save(nodeShelf);
		return nodeShelf;
	}

	public NodeShelf findByCabinetAndShelfIndex(String cabinet, int shelfIndex) {
		return getRepository().findByCabinetAndShelfIndex(cabinet, shelfIndex);
	}

	public NodeShelf findShelfByNodeAndCabinet(String nodeId, String nodeType, int cabinetIndex, int shelfIndex,
			String versionId) {
		QNodeCabinet nc = new QNodeCabinet("nc");
		QNodeShelf ns = new QNodeShelf("ns");

		return getJPAQueryFactory().select(ns).from(nc).innerJoin(ns).on(ns.cabinet.eq(nc.id))
				.where(nc.versionId.eq(versionId).and(nc.nodeType.eq(nodeType)).and(nc.nodeId.eq(nodeId))
						.and(nc.cabinetIndex.eq(cabinetIndex)).and(ns.versionId.eq(versionId))
						.and(ns.shelfIndex.eq(shelfIndex)))
				.limit(1).fetchOne();
	}

	public void deleteShelfs(InvNode clientNode, TelecomNodePhyInfoDTO newPhyInfoImpl, String versionId, List<NodeShelf> oldShelfs, InvNetworkElement serverNode) throws UcmdbException {
		Map<String, ShelfBean> newShelfs = newPhyInfoImpl.getShelves();
//		InvNode serverNode = versionService.findByVersionIdAndNodeId(versionId, clientNode.getId());
		
		for (NodeShelf oldShelfBean : oldShelfs)
		{
//			ShelfBean oldShelfBean = oldShelfs.get(shelfId);
			if(newShelfs.get(getkey(oldShelfBean)) == null)
			{
				deleteNodeShelf(oldShelfBean, serverNode.toInvNode());
			}
		}

	}

	public void deleteCartRidges(InvNode clientNode, TelecomNodePhyInfoDTO newPhyInfoImpl, String versionId, List<NodeShelf> oldCartRidges, InvNetworkElement node) throws UcmdbException {
//		Map<String, CartRidgeBean> oldCartRidges = getCartRidgeMap(telNode);
		Map<String, NodeShelf> newCartRidges = newPhyInfoImpl.getCartRidgeMap();
//		InvNode node = versionService.findByVersionIdAndNodeId(clientNode.getId(), versionId);
		
		for (NodeShelf cartRidge : oldCartRidges)
		{
//			NodeShelf oldCartRidgeBean = newCartRidges.get(getKey(cartRidge));
			if(newCartRidges.get(getkey(cartRidge)) == null)
			{
//				NodeShelf shelf = NepServices.getVersionService().getNodeShelf(versionId,oldCartRidgeBean.getID_NPT());
//				if(shelf == null)
//					continue;
				deleteCartRidge(cartRidge, node.toInvNode());
//				for (CartRidgeShelfBean cartRidgeShelfBean : oldCartRidgeBean.getCartRidgeShelfBeanMap().values())
//				{
//					NodeCartRidgeShelf nodeCartRidgeShelf = NepServices.getVersionService().getNodeCartRidgeShelf(versionId,cartRidgeShelfBean.getID_NPT());
//					if(nodeCartRidgeShelf != null)
//						deleteCartRidgeShelf(cartRidgeShelfBean, versionId);
//				}
			}

		}
	}

	public static NodeShelf copyShelfData(NodeShelf serverShelf, NodeShelf clientShelf) {
		if (clientShelf.getModel() != null)
			serverShelf.setModel(clientShelf.getModel());

		if (clientShelf.getPartNumber() != null)
			serverShelf.setPartNumber(clientShelf.getPartNumber());

		if (clientShelf.getSerialNumber() != null)
			serverShelf.setSerialNumber(clientShelf.getSerialNumber());

		if (clientShelf.getDescription() != null)
			serverShelf.setDescription(clientShelf.getDescription());

		if (clientShelf.getManufacturingDate() != null)
			serverShelf.setManufacturingDate(clientShelf.getManufacturingDate());

		if (clientShelf.getIssueNumber() != null)
			serverShelf.setIssueNumber(clientShelf.getIssueNumber());

		if (clientShelf.getPowerConsumption() != null)
			serverShelf.setPowerConsumption(clientShelf.getPowerConsumption());

		if (clientShelf.getAdditionalInformation() != null)
			serverShelf.setAdditionalInformation(clientShelf.getAdditionalInformation());

		if (clientShelf.getDimensionsAndWeight() != null)
			serverShelf.setDimensionsAndWeight(clientShelf.getDimensionsAndWeight());
		return serverShelf;
	}

	public NodeShelf createNodeShelfToCartRidge(String id, String string, Integer cabinetIndex, Integer shelfIndex,
			String cartRidgeType, int startRU, String versionId) {
		return null;
	}

	public Collection<NodeShelf> findByCabinet(NodeCabinet cabinetBean) {
		return getRepository().findByCabinet(cabinetBean.getId());
	}

	public void deleteShelfToSaveAsset(NodeShelf nodeShelf) {
		historyDeletedItemService.considerItem(nodeShelf);
		warehouseHistoryTrackerService.considerItem(nodeShelf);
	}

	public void considerDeleteNodeShelf(NodeShelf nodeShelf) {
		decomissionedItemService.considerDeleteNode(nodeShelf, nodeShelf.getVersionId());

	}

	public NodeShelf findByVersionIdAndId(String versionId, String id) {
		return getRepository().findByVersionIdAndId(versionId, id);
	}

	public List<NodeShelf> findByNodeIdAndNodeTypeAndVersionId(String nodeId, PossibleNodeType nodeType,
			String versionId) {
		return getJPAQueryFactory().select(QNodeShelf.nodeShelf).from(QNodeShelf.nodeShelf)
				.innerJoin(QNodeCabinet.nodeCabinet).on(QNodeShelf.nodeShelf.cabinet.eq(QNodeCabinet.nodeCabinet.id))
				.where(QNodeCabinet.nodeCabinet.nodeId.eq(nodeId).and(QNodeCabinet.nodeCabinet.versionId.eq(versionId)))
				.fetch();

	}

	public NodeShelf saveNodeShelf(InvNetworkElement node, NodeShelf clientShelf, NodeCabinet clientCabinet,
			EquipmentModelCabinetType eqMCt, ArrayList<Integer> RUsReserved_) throws UcmdbException {
		int number_RUs;
		int mustNotReserved = eqMCt.getSpace();
		int mustNotReservedAbove = eqMCt.getSpaceAbove();
		ShelfType shelfType = shelfTypeService
				.findAnyMatching(QShelfType.shelfType.shelfTypeId.eq(clientShelf.getShelfType())).stream().findFirst()
				.orElseGet(null);

		number_RUs = shelfType.getSizeInRu();
		int startRu = clientShelf.getStartRu();
		startRu = RUsReserved_.contains(startRu) ? RUsReserved_.size() : startRu;
		if (!checkFreeRUs(startRu, number_RUs, eqMCt, RUsReserved_)) {
			if (startRu != -1 && clientShelf.getStartRu() != -2) {
				throw new UcmdbException(shelfType.getShelfTypeCode() + " : You can't set shelf in RU : " + startRu
						+ " \n shelf size: " + number_RUs + " ,space above : " + mustNotReservedAbove
						+ " ,space down : " + mustNotReserved);
			}

		}
		String shelfTypeCode = NodeShelf.SUB_RACK;
		int startRU = 1;
		NodeShelf serverShelf = clientShelf.getId() == null ? null : loadById(clientShelf.getId());

		if (serverShelf == null) {
			shelfTypeCode = clientShelf.getShelfType() == null ? NodeShelf.SUB_RACK : shelfType.getShelfTypeCode();
			startRU = clientShelf.getStartRu();
			serverShelf = createNodeShelf(node.getId(), node.getNodeType(), clientCabinet.getCabinetIndex(),
					clientShelf.getShelfIndex(), shelfTypeCode, startRU, node.getVersionId());
		}
		serverShelf = copyShelfData(serverShelf, clientShelf);
		/*
		 * if(serverShelf.getSerialNumber()==null){
		 * ErrorHandler.getInstance().addImportWarn("Element " +
		 * shelfBean.getQualifiedName()+ " serial number is empty", NeTypes.ASSET,
		 * Category.MISSING_SERIAL_NUMBER); String neName =
		 * shelfBean.getNode()!=null?shelfBean.getNode().getNptName():null;
		 * ErrorHandler.getInstance().addMissingSerialNumberError(ElementType.Shelf,
		 * shelfBean.getQualifiedName(),neName); }
		 */
		// Reset serial number value if already exists
		if (serverShelf.getSerialNumber() != null && !serverShelf.getSerialNumber().isEmpty() && node != null
				&& !elementAdditionalInfoService.isAssetIdAvailable(serverShelf.getId(), clientShelf.getQualifiedName(),
						ElementAdditionalInfoFixed.SERIAL_NUMBER_ATTRIBUTE_NAME, serverShelf.getSerialNumber(),
						ElementType.Shelf, new StringBuffer(), node.getObjectId(), node.getNodeName(),
						node.getVersionId())) {
			serverShelf.setSerialNumber(null);
		}
		Collection<ElementAdditionalInfo> additionalInfos = new ArrayList<>(
				elementAdditionalInfoService.getElementAdditionalInfo(node.getVersionId(), serverShelf.getId()));
		elementAdditionalInfoService.updateAdditionalValue(additionalInfos,
				ElementAdditionalInfoFixed.SERIAL_NUMBER_ATTRIBUTE_NAME, serverShelf.getSerialNumber(),
				serverShelf.getId(), ElementType.Shelf, node.getVersionId());
		return save(serverShelf);

	}

	public boolean checkFreeRUs(int startIndex, int numberOfRUs, EquipmentModelCabinetType eqMCt,
			ArrayList<Integer> RUsReserved_) {
		int mustNotReserved = eqMCt.getSpace();
		int mustNotReservedAbove = eqMCt.getSpaceAbove();

		int adjustedStartIndex = eqMCt.getStartRuIndex();
		if (startIndex < mustNotReservedAbove + adjustedStartIndex) {
			return false;
		}

		// Check reserved units above the starting index
		for (int i = 1; i <= mustNotReservedAbove; i++) {
			if (RUsReserved_.contains(startIndex - i)) {
				return false;
			}
		}

		int maxRU = eqMCt.getNumberRU() + eqMCt.getStartRuIndex();
		if (startIndex + numberOfRUs + mustNotReserved - 1 >= maxRU) {
			return false;
		}

		// Check the range for reserved units including the "must not reserve" buffer
		for (int i = startIndex; i < startIndex + numberOfRUs + mustNotReserved; i++) {
			if (RUsReserved_.contains(i)) {
				return false;
			}
		}

		return true;

	}

	public void moveNodeShelf(NodeShelf clientShelf, int shelfIndex, EquipmentModelCabinetType eqMCt,
			ArrayList<Integer> RUsReserved_) throws UcmdbException {
		int number_RUs;
		int mustNotReserved = eqMCt.getSpace();
		int mustNotReservedAbove = eqMCt.getSpaceAbove();
		ShelfType shelfType = shelfTypeService
				.findAnyMatching(QShelfType.shelfType.shelfTypeId.eq(clientShelf.getShelfType())).stream().findFirst()
				.orElseGet(null);

		number_RUs = shelfType.getSizeInRu();
		int startRu = clientShelf.getStartRu();
		startRu = RUsReserved_.contains(startRu) ? RUsReserved_.size() : startRu;
		if (!checkFreeRUs(startRu, number_RUs, eqMCt, RUsReserved_)) {
			if (startRu != -1 && clientShelf.getStartRu() != -2) {
				throw new UcmdbException(shelfType.getShelfTypeCode() + " : You can't set shelf in RU : " + startRu
						+ " \n shelf size: " + number_RUs + " ,space above : " + mustNotReservedAbove
						+ " ,space down : " + mustNotReserved);
			}

		}
		clientShelf.setShelfIndex(shelfIndex);
		clientShelf.setStartRu(startRu);
		save(clientShelf);

	}

	public void deleteNodeShelf(NodeShelf clientShelf, InvNode node) throws UcmdbException {
//		deleteShelfToSaveAsset(clientShelf);
		considerDeleteNodeShelf(clientShelf);
		List<NodeSlot> nodeSlots = UcmdbServiceProvider.getInstance().getNodeSlotService()
				.findAnyMatching(QNodeSlot.nodeSlot.versionId.eq(clientShelf.getVersionId())
						.and(QNodeSlot.nodeSlot.shelf.eq(clientShelf.getId()))
						.and(QNodeSlot.nodeSlot.nodeId.eq(node.getId())));
		for (NodeSlot nodeSlot : nodeSlots) {

			// check if the slot contains only one board, cause if
			// it contains more than one board it should not be
			// deleted!!!!
			//TODO
//			nodeSlotService.checkSlotConnectivity(node, nodeSlot);

			List<NodeBoard> nodeBoards = UcmdbServiceProvider.getInstance().getNodeBoardService()
					.findAnyMatching(QNodeBoard.nodeBoard.slotId.eq(nodeSlot.getId()));
			for (NodeBoard nodeBoard : nodeBoards) {
				nodeSlotService.removeSlotConnection(node, nodeBoard);
			}

		}

		delete(clientShelf);
		elementAdditionalInfoService.deleteElementAdditionalInfo(clientShelf);

	}

	public NodeShelf findByNodeIdAndCabinetIndexAndShelfIndex(String nodeId, int cabinetIndex, int shelfIndex) {
		return null;
	}

	public void updateShelf(String neId, String neType, String shelfKey, String attribute, String value,
			String versionId) throws UcmdbException {
		// get node
		InvNetworkElement ne = invNetworkElementService.loadById(neId);
		if (ne == null) {
			throw new UcmdbException("Network Element with ID " + neId + " not found.");
		}
		String array[] = shelfKey.split("_");
		if (array.length == 2) {
			String cabinetIndexStr = array[0];
			String shelfIndexStr = array[1];
			if (cabinetIndexStr != null && shelfIndexStr != null) {
				int cabinetIndex = Integer.parseInt(cabinetIndexStr);
				int shelfIndex = Integer.parseInt(shelfIndexStr);
				NodeShelf nodeShelf = findShelfByNodeAndCabinet(neId, neType, cabinetIndex, shelfIndex, versionId);
				if (nodeShelf == null)
					throw new UcmdbException("Node Shelf not found for Node ID: " + neId + ", Cabinet Index: "
							+ cabinetIndex + ", Shelf Index: " + shelfIndex);

				// update the shelf
				updateShelfAttribute(nodeShelf, attribute, value, versionId, neId, ne);
			} else
				throw new UcmdbException(
						"Invalid shelf key format: " + shelfKey + ". Expected format is 'cabinetIndex_shelfIndex'.");
		} else
			throw new UcmdbException(
					"Invalid shelf key format: " + shelfKey + ". Expected format is 'cabinetIndex_shelfIndex'.");
	}

	private void updateShelfAttribute(NodeShelf shelf, String attribute, String value, String versionId, String neId,
			InvNetworkElement ne) throws UcmdbException {
		if (attribute.equalsIgnoreCase(UPDATE_SERIAL_NUMBER) || attribute.equalsIgnoreCase(UPDATE_RFID)
				|| attribute.equalsIgnoreCase(UPDATE_TAG)) {
			updateShelfAddInfo(shelf, attribute, value, versionId, neId);
		} else {
			if (attribute.equalsIgnoreCase(UPDATE_PART_NUMBER))
				shelf.setPartNumber(value);
			if (attribute.equalsIgnoreCase(UPDATE_ISSUE_NUMBER))
				shelf.setIssueNumber(Integer.parseInt(value));
			// if(attribute.equalsIgnoreCase(UPDATE_DESCRIPTION))
			// shelf.set
			if (attribute.equalsIgnoreCase(UPDATE_MANUFACTURER_NAME))
				shelf.setManufacturerName(value);
			if (attribute.equalsIgnoreCase(UPDATE_MANUFACTURER_DATE)) {
//				DateFormat format = new SimpleDateFormat("dd-MM-yyyy", Locale.ENGLISH);
//				Date date = format.parse(value);
//				shelf.setManufacturingDate(date);
			}
//			connectionService.updateShelf(node, shelf);
		}
	}

	private void updateShelfAddInfo(NodeShelf shelf, String attribute, String value, String versionId, String neId) {

		ElementAdditionalInfo addInfo = new ElementAdditionalInfo();

		addInfo.setElementId(shelf.getElementId());
		addInfo.setElementType(ElementType.Shelf);
		addInfo.setAttribute(attribute);
		addInfo.setValue(value);
		addInfo.setVersionId(versionId);
		String cabinetId = shelf.getCabinet();
		NodeCabinet cabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService().loadById(cabinetId);
		int cabinetIndex = cabinet.getCabinetIndex();
		String objectId = resolveShelfObjectId(neId, cabinetIndex, shelf.getShelfIndex());
		// update the additional info
		UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().updateElementAdditionalInfo(addInfo);

	}

	private String resolveShelfObjectId(String neId, int cabinetIndex, int shelfIndex) {
		String cabinetIndexStr = "c" + cabinetIndex;
		String shelfIndexStr = "sh" + shelfIndex;
		String objectId = neId + "/" + cabinetIndexStr + "/" + shelfIndexStr;
		return objectId;
	}

	public NodeShelf findByVersionIdAndElementId(String versionId, String elementId) {
		return findAnyMatching(QNodeShelf.nodeShelf.versionId.eq(versionId).and(QNodeShelf.nodeShelf.id.eq(elementId)))
				.stream()
				.findFirst()
				.orElse(null);
	}
	
	private String getkey(NodeShelf nodeShelf) {
		NodeCabinet cabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService().loadById(nodeShelf.getCabinet());
		return cabinet.getCabinetIndex() + "_" + nodeShelf.getShelfIndex();
	}
	
	private void deleteCartRidge(NodeShelf cartRidgeBean, InvNode node) throws UcmdbException {
//		deleteService.deleteShelfToSaveAsset(cartRidgeBean.getShelfView());
		
		List<NodeCartRidgeShelf> cartRidgeShelves = UcmdbServiceProvider.getInstance().getNodeCartRidgeShelfService().findAllByCartRidge(cartRidgeBean.getId());
		
		for (NodeCartRidgeShelf cartRidgeShelfBean : cartRidgeShelves )
		{
//			NodeCartRidgeShelf nodeCartRidgeShelf = NepServices.getVersionService().getNodeCartRidgeShelf(versionId,cartRidgeShelfBean.getID_NPT());
//			if(nodeCartRidgeShelf != null)
//			{	
			UcmdbServiceProvider.getInstance().getNodeCartRidgeShelfService().deleteCartRidgeShelf(cartRidgeShelfBean, node);
//			}
		}
	
		deleteNodeShelf(cartRidgeBean, node);
//		deleteService.considerDeleteNodeShelf(versionId, telNode.getID_NPT(), cartRidgeBean.getNptView());
//		getDeletePersister().addNodeShelf(cartRidgeBean.getShelfView());
//		getAddPersister().removeNodeShelf(cartRidgeBean.getID_NPT());
//		AdditionalInfoManager.getInstance().deleteElementAdditionalInfo(cartRidgeBean.getNptView(), versionId);
//		VersionUpdateManager.getInstance().deleteNodeShelf(versionId, cartRidgeBean.getID_NPT());
	}
	@ToBeImplemented(by="nouha",comment ="need in FnFDHParser")
	public int getShefldStartRu(InvNode existingFDH) {
		return 0;
	}

}
