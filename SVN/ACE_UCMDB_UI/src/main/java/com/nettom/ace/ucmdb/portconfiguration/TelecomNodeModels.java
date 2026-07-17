package com.nettom.ace.ucmdb.portconfiguration;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import com.nettom.ace.ucmdb.domain.model.catalog.BoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardTypePort;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardTypeSlot;
import com.nettom.ace.ucmdb.domain.model.catalog.MotherBoardTypeBoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.MotherBoardTypeSlot;
import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModelCabinetType;
import com.nettom.ace.ucmdb.domain.model.catalog.ShelfType;
import com.nettom.ace.ucmdb.domain.model.catalog.ProtectionBoardTypes;
import com.nettom.ace.ucmdb.domain.model.catalog.ShelfTypeSlot;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeCabinet;
import com.nettom.ace.ucmdb.domain.repository.catalog.EquipmentModelCabinetTypeRepository;
import com.nettom.ace.ucmdb.domain.service.PhysicalConfigurationService;
import com.nettom.ace.ucmdb.domain.service.view.InvNodeCabinetService;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;

public class TelecomNodeModels {

	private List<EquipmentModelCabinetType> equipmentModels = new ArrayList<EquipmentModelCabinetType>();
	private List<EquipmentModelCabinetType> cabinetTypes = new ArrayList<EquipmentModelCabinetType>();
	private Map<String, List<EquipmentModelCabinetType>> cabinetTypeMap = new HashMap<String, List<EquipmentModelCabinetType>>();
	private List<ShelfType> shelfTypes = new ArrayList<ShelfType>();
	private List<List<ShelfType>> ShelfTypeLists = new ArrayList<List<ShelfType>>();
	private List<BoardType> boardTypes = new ArrayList<BoardType>();
	private List<List<BoardType>> boardTypeLists = new ArrayList<List<BoardType>>();
	private List<BoardTypeSlot> boardTypeSlots = new ArrayList<BoardTypeSlot>();
	private List<List<BoardTypeSlot>> boardTypeSlotsLists = new ArrayList<List<BoardTypeSlot>>();
	private List<ShelfTypeSlot> shelfTypeSlots = new ArrayList<ShelfTypeSlot>();
	private List<List<ShelfTypeSlot>> shelfTypeSlotsLists = new ArrayList<List<ShelfTypeSlot>>();
	private List<ProtectionBoardTypes> protectionBoardTypes = new ArrayList<ProtectionBoardTypes>();
	private List<List<ProtectionBoardTypes>> protectionBoardTypesLists = new ArrayList<List<ProtectionBoardTypes>>();

	private List<BoardTypePort> boardTypePorts = new ArrayList<BoardTypePort>();
	private List<List<BoardTypePort>> boardTypePortsLists = new ArrayList<List<BoardTypePort>>();
	private List<MotherBoardTypeBoardType> motherBoardTypeBoardTypes = new ArrayList<MotherBoardTypeBoardType>();
	private List<List<MotherBoardTypeBoardType>> motherBoardTypeBoardTypesLists = new ArrayList<List<MotherBoardTypeBoardType>>();
	private List<MotherBoardTypeSlot> motherBoardTypeSlots = new ArrayList<MotherBoardTypeSlot>();
	private List<List<MotherBoardTypeSlot>> motherBoardTypeSlotsLists = new ArrayList<List<MotherBoardTypeSlot>>();
	private PhysicalConfigurationService physicalConfigurationService;
	private InvNodeCabinetService invNodeCabinetService;
	private List<List<InvNodeCabinet>> nodeCabinetList = new ArrayList<List<InvNodeCabinet>>();
	private Map<String , InvNodeCabinet> nodeCabinets;
	//private Map<String , List<InvNodeCabinet>> nodeCabinetsMap;
	private InvNode invNode;
	

	public TelecomNodeModels(InvNode invNode) {
		this.invNode = invNode;
		invNodeCabinetService = UcmdbServices.getInstance().getInvNodeCabinetService();

//		for (EquipmentModelDetails equipmentModeCabinetTypeIds : equipmentModels) {
//			String cabinetTypeId = equipmentModeCabinetTypeIds.getCabinetTypeId();
//			cabinetTypes = equipmentModelDetailsService.findByIdCabinetTypeId(cabinetTypeId);
//			if (cabinetTypes != null || !cabinetTypes.isEmpty())
//				cabinetTypeLists.add(cabinetTypes);
//
//		}
//
//		for (List<CabinetTypeModel> cabinets : cabinetTypeLists) {
//			for (CabinetTypeModel spaces : cabinets) {
//				shelfTypes = equipmentModelDetailsService
//						.findByIdCabinetTypeShelfTypeId(spaces.getId().getCabinetTypeId());
//				if (shelfTypes != null || !shelfTypes.isEmpty()) {
//					ShelfTypeLists.add(shelfTypes);
//				}
//
//				break;
//			}
//
//		}
//
//		for (List<ShelfType> shelfList : ShelfTypeLists) {
//			for (ShelfType shelftypes : shelfList) {
//				boardTypes = equipmentModelDetailsService.findByIdShelfTypeId(shelftypes.getId().getShelfTypeId());
//				boardTypeSlots = equipmentModelDetailsService
//						.findBoardTypeSlotsByShelfTypeId(shelftypes.getId().getShelfTypeId());
//				shelfTypeSlots = equipmentModelDetailsService.findShelfTypeSlots(shelftypes.getId().getShelfTypeId());
//				protectionBoardTypes = equipmentModelDetailsService
//						.findProtectionBoardTypes(shelftypes.getId().getShelfTypeId());
//				if (boardTypes != null || !boardTypes.isEmpty() || boardTypes.contains(null)) {
//					boardTypeLists.add(boardTypes);
//				}
//				if (boardTypeSlots != null || !boardTypeSlots.isEmpty() || boardTypeSlots.contains(null)) {
//					boardTypeSlotsLists.add(boardTypeSlots);
//				}
//
//				if (shelfTypeSlots != null || !shelfTypeSlots.isEmpty() || shelfTypeSlots.contains(null)) {
//					shelfTypeSlotsLists.add(shelfTypeSlots);
//				}
//				if (protectionBoardTypes != null || !protectionBoardTypes.isEmpty()
//						|| protectionBoardTypes.contains(null)) {
//					protectionBoardTypesLists.add(protectionBoardTypes);
//				}
//
//			}
//
//		}
//		String boardTypeId;
//
//		for (List<BoardType> boardTypeLists : boardTypeLists) {
//			for (BoardType boardtype : boardTypeLists) {
//				boardTypeId = boardtype.getId().getBoardTypeId();
//				boardTypePorts = equipmentModelDetailsService.findPortsByBoardTypeId(boardTypeId);
//
//				if (boardTypePorts != null || !boardTypePorts.isEmpty() || boardTypePorts.contains(null)) {
//					boardTypePortsLists.add(boardTypePorts);
//				}
//
//				motherBoardTypeBoardTypes = equipmentModelDetailsService.findMotherBoardByBoardTypeId(boardTypeId);
//				if (motherBoardTypeBoardTypes != null || !motherBoardTypeBoardTypes.isEmpty()
//						|| motherBoardTypeBoardTypes.size() == 0 || motherBoardTypeBoardTypes.contains(null)) {
//					motherBoardTypeBoardTypesLists.add(motherBoardTypeBoardTypes);
//				}
//
//				motherBoardTypeSlots = equipmentModelDetailsService.findMotherBoardSlotsByBoardTypeId(boardTypeId);
//
//				if (motherBoardTypeSlots != null || !motherBoardTypeSlots.isEmpty() || motherBoardTypeSlots.size() == 0
//						|| motherBoardTypeSlots.contains(null)) {
//
//					motherBoardTypeSlotsLists.add(motherBoardTypeSlots);
//
//				}
//
//			}
//		}
	}

	
	public List<EquipmentModelCabinetType> getEquipmentModels(String modelId) {
		if(physicalConfigurationService==null)
			
		physicalConfigurationService=UcmdbServices.getInstance().getPhysicalConfigurationService();
		equipmentModels = physicalConfigurationService.findByEquipmentModelId(modelId);
		return equipmentModels;
	}

	public List<EquipmentModelCabinetType> getEquipments() {
		return equipmentModels;
	}

	public Map<String, List<EquipmentModelCabinetType>> getCabinetsMap(List<EquipmentModelCabinetType> equipmentModels) {
		String version = UcmdbConstantUtils.getSelectedVersionId();
		nodeCabinetList = new ArrayList<List<InvNodeCabinet>>();
	//	nodeCabinetsMap = new HashMap<String, List<InvNodeCabinet>>();
		String nodeObjectId = invNode.getObjectId();
		//nodeCabinetList.add((List<InvNodeCabinet>) getNodeCabinets(version, nodeObjectId));
		for (EquipmentModelCabinetType equipmentModeCabinetTypeIds : equipmentModels) {
			String cabinetTypeId = equipmentModeCabinetTypeIds.getCabinetTypeId();
			
			
			//nodeCabinetsMap.put(cabinetTypeId , getNodeCabinets(version, nodeObjectId));
			cabinetTypes = physicalConfigurationService.findByCabinetTypeId(cabinetTypeId);
			if (cabinetTypes != null && !cabinetTypes.isEmpty() && cabinetTypes.stream().allMatch(Objects::nonNull)) {
				cabinetTypeMap.put(cabinetTypeId, cabinetTypes);
				
			} else {
				cabinetTypeMap.put(cabinetTypeId, new ArrayList<EquipmentModelCabinetType>());
			}

		}

		return cabinetTypeMap;
	}
	
	
	public List<List<EquipmentModelCabinetType>> getCabinetList(List<EquipmentModelCabinetType> equipmentModels) {
		List<List<EquipmentModelCabinetType>> cabinets = new ArrayList<List<EquipmentModelCabinetType>>();
		for (EquipmentModelCabinetType equipmentModeCabinetTypeIds : equipmentModels) {
			String cabinetTypeId = equipmentModeCabinetTypeIds.getCabinetTypeId();
			
			cabinetTypes = physicalConfigurationService.findByCabinetTypeId(cabinetTypeId);
			if (cabinetTypes != null && !cabinetTypes.isEmpty() && cabinetTypes.stream().allMatch(Objects::nonNull)) {
				cabinets.add(cabinetTypes);
			} else {
				cabinets.add(new ArrayList<EquipmentModelCabinetType>());
			}

		}

		return cabinets;
	}

	
	
	
	public Map<Integer,  InvNodeCabinet> getNodeCabinets(String version, String objectId) {
		return invNodeCabinetService.findByCabinetTypeId(version, objectId);
	}

	public List<List<InvNodeCabinet>> getNodes() {
		return nodeCabinetList;
	}

	public List<EquipmentModelCabinetType> getEquipmentModels() {
		return equipmentModels;
	}

	public void setEquipmentModels(List<EquipmentModelCabinetType> equipmentModels) {
		this.equipmentModels = equipmentModels;
	}

	public List<EquipmentModelCabinetType> getCabinetTypes() {
		return cabinetTypes;
	}

	public void setCabinetTypes(List<EquipmentModelCabinetType> cabinetTypes) {
		this.cabinetTypes = cabinetTypes;
	}

	public Map<String, List<EquipmentModelCabinetType>> getCabinetTypeMap() {
		return cabinetTypeMap;
	}

	public void setCabinetTypeMap(Map<String, List<EquipmentModelCabinetType>> cabinetTypeMap) {
		this.cabinetTypeMap = cabinetTypeMap;
	}

	public List<ShelfType> getShelfTypes() {
		return shelfTypes;
	}

	public void setShelfTypes(List<ShelfType> shelfTypes) {
		this.shelfTypes = shelfTypes;
	}

	public List<List<ShelfType>> getShelfTypeLists() {
		return ShelfTypeLists;
	}

	public void setShelfTypeLists(List<List<ShelfType>> shelfTypeLists) {
		ShelfTypeLists = shelfTypeLists;
	}

	public List<BoardType> getBoardTypes() {
		return boardTypes;
	}

	public void setBoardTypes(List<BoardType> boardTypes) {
		this.boardTypes = boardTypes;
	}

	public List<List<BoardType>> getBoardTypeLists() {
		return boardTypeLists;
	}

	public void setBoardTypeLists(List<List<BoardType>> boardTypeLists) {
		this.boardTypeLists = boardTypeLists;
	}

	public List<BoardTypeSlot> getBoardTypeSlots() {
		return boardTypeSlots;
	}

	public void setBoardTypeSlots(List<BoardTypeSlot> boardTypeSlots) {
		this.boardTypeSlots = boardTypeSlots;
	}

	public List<List<BoardTypeSlot>> getBoardTypeSlotsLists() {
		return boardTypeSlotsLists;
	}

	public void setBoardTypeSlotsLists(List<List<BoardTypeSlot>> boardTypeSlotsLists) {
		this.boardTypeSlotsLists = boardTypeSlotsLists;
	}

	public List<ShelfTypeSlot> getShelfTypeSlots() {
		return shelfTypeSlots;
	}

	public void setShelfTypeSlots(List<ShelfTypeSlot> shelfTypeSlots) {
		this.shelfTypeSlots = shelfTypeSlots;
	}

	public List<List<ShelfTypeSlot>> getShelfTypeSlotsLists() {
		return shelfTypeSlotsLists;
	}

	public void setShelfTypeSlotsLists(List<List<ShelfTypeSlot>> shelfTypeSlotsLists) {
		this.shelfTypeSlotsLists = shelfTypeSlotsLists;
	}

	public List<ProtectionBoardTypes> getProtectionBoardTypes() {
		return protectionBoardTypes;
	}

	public void setProtectionBoardTypes(List<ProtectionBoardTypes> protectionBoardTypes) {
		this.protectionBoardTypes = protectionBoardTypes;
	}

	public List<List<ProtectionBoardTypes>> getProtectionBoardTypesLists() {
		return protectionBoardTypesLists;
	}

	public void setProtectionBoardTypesLists(List<List<ProtectionBoardTypes>> protectionBoardTypesLists) {
		this.protectionBoardTypesLists = protectionBoardTypesLists;
	}

	public List<BoardTypePort> getBoardTypePorts() {
		return boardTypePorts;
	}

	public void setBoardTypePorts(List<BoardTypePort> boardTypePorts) {
		this.boardTypePorts = boardTypePorts;
	}

	public List<List<BoardTypePort>> getBoardTypePortsLists() {
		return boardTypePortsLists;
	}

	public void setBoardTypePortsLists(List<List<BoardTypePort>> boardTypePortsLists) {
		this.boardTypePortsLists = boardTypePortsLists;
	}

	public List<MotherBoardTypeBoardType> getMotherBoardTypeBoardTypes() {
		return motherBoardTypeBoardTypes;
	}

	public void setMotherBoardTypeBoardTypes(List<MotherBoardTypeBoardType> motherBoardTypeBoardTypes) {
		this.motherBoardTypeBoardTypes = motherBoardTypeBoardTypes;
	}

	public List<List<MotherBoardTypeBoardType>> getMotherBoardTypeBoardTypesLists() {
		return motherBoardTypeBoardTypesLists;
	}

	public void setMotherBoardTypeBoardTypesLists(List<List<MotherBoardTypeBoardType>> motherBoardTypeBoardTypesLists) {
		this.motherBoardTypeBoardTypesLists = motherBoardTypeBoardTypesLists;
	}

	public List<MotherBoardTypeSlot> getMotherBoardTypeSlots() {
		return motherBoardTypeSlots;
	}

	public void setMotherBoardTypeSlots(List<MotherBoardTypeSlot> motherBoardTypeSlots) {
		this.motherBoardTypeSlots = motherBoardTypeSlots;
	}

	public List<List<MotherBoardTypeSlot>> getMotherBoardTypeSlotsLists() {
		return motherBoardTypeSlotsLists;
	}

	public void setMotherBoardTypeSlotsLists(List<List<MotherBoardTypeSlot>> motherBoardTypeSlotsLists) {
		this.motherBoardTypeSlotsLists = motherBoardTypeSlotsLists;
	}


	public InvNodeCabinetService getInvNodeCabinetService() {
		return invNodeCabinetService;
	}

	public void setInvNodeCabinetService(InvNodeCabinetService invNodeCabinetService) {
		this.invNodeCabinetService = invNodeCabinetService;
	}

	public List<List<InvNodeCabinet>> getNodeCabinetList() {
		return nodeCabinetList;
	}

	public void setNodeCabinetList(List<List<InvNodeCabinet>> nodeCabinetList) {
		this.nodeCabinetList = nodeCabinetList;
	}

	public Map<String, InvNodeCabinet> getNodeCabinets() {
		return nodeCabinets;
	}

	public void setNodeCabinets(Map<String, InvNodeCabinet> nodeCabinets) {
		this.nodeCabinets = nodeCabinets;
	}

//	public Map<String, List<InvNodeCabinet>> getNodeCabinetsMap() {
//		return nodeCabinetsMap;
//	}
//
//	public void setNodeCabinetsMap(Map<String, List<InvNodeCabinet>> nodeCabinetsMap) {
//		this.nodeCabinetsMap = nodeCabinetsMap;
//	}
	
	
	
	

}


