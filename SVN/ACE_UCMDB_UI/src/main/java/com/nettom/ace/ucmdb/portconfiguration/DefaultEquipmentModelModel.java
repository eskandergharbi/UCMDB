package com.nettom.ace.ucmdb.portconfiguration;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.catalog.CabinetTypeSpace;
import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModelCabinetType;
import com.nettom.ace.ucmdb.domain.model.catalog.QCabinetTypeSpace;
import com.nettom.ace.ucmdb.domain.model.catalog.QEquipmentModelCabinetType;
import com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance.INodeBoard;
import com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance.IPercentageObject;
import com.nettom.ace.ucmdb.domain.model.network.telecomNodePhyInfo.TelecomNodePhyInfo;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeCabinet;
import com.nettom.ace.ucmdb.domain.service.PhysicalConfigurationService;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.gojs.Node;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;

public class DefaultEquipmentModelModel {
	// InvNode telecomNode;
	TelecomNodePhyInfo telecomNodePhyInfo;
	// IEquipmentModel equipmentModel;

	private List<String> listIpAddressToRemove;
	private List<String> ipInterfaceProtocolToRemove = new ArrayList<String>();
	// private VersionServiceGateway versionService;
	private String versionId = UcmdbConstantUtils.getSelectedVersionId();
	// protected NetworkServiceGateway networkService;
	protected Map<INodeBoard, IPercentageObject[][]> mergeSlots = new HashMap<INodeBoard, IPercentageObject[][]>(); // maybe
																													// IShelfTypeSlot
																													// or
																													// MotherBoardTypeSlot
	protected Map<NptObject<?>, List<IPercentageObject>> slotOccupied = new HashMap<NptObject<?>, List<IPercentageObject>>();

	Map<InvNodeCabinet, List<Integer>> cabRus = new HashMap<InvNodeCabinet, List<Integer>>();
	private boolean logical;
	private boolean modificationsMade;
	private List<String[]> errors = new ArrayList<String[]>();
	private List<String[]> warnings = new ArrayList<String[]>();
	private Map<String, InvNodeCabinet> existingNodeCabinetsMap;

	private List<EquipmentModelCabinetType> equipmentModels = new ArrayList<EquipmentModelCabinetType>();

	private EquipmentModelCabinetType equipmentModel;
	private PhysicalConfigurationService physicalConfigurationService;
	TelecomNodeModels telecomNode;
	private InvNode invNode;

	private Set<Node> spaces = new HashSet<Node>();
	private Map<Node, Integer> availableUnits = new HashMap<Node, Integer>();
	Integer numberOfCabinet;

	public DefaultEquipmentModelModel(EquipmentModelCabinetType equipmentModel, InvNode invNode) {
		this.equipmentModel = equipmentModel;
		this.invNode = invNode;
		if (equipmentModel.getNbCabinet() == null) {
			equipmentModel.setNbCabinet(1);
		}
		telecomNode = new TelecomNodeModels(invNode);

		physicalConfigurationService = UcmdbServices.getInstance().getPhysicalConfigurationService();
		equipmentModels = telecomNode.getEquipmentModels(equipmentModel.getEquipmentModelId());

		checkEquipment();

	}

	public List<EquipmentModelCabinetType> getCabinetTypes() {
		return telecomNode.getCabinetTypes();
	}

	public Map<Integer, InvNodeCabinet> getNodeCabinets(String version, String objectId) {
		return telecomNode.getNodeCabinets(version, objectId);
	}

	public List<List<InvNodeCabinet>> getNodeCabinets() {
		return telecomNode.getNodes();
	}

	public Map<String, List<EquipmentModelCabinetType>> getCabinets() {
		Map<String, List<EquipmentModelCabinetType>> cabinets = telecomNode.getCabinetsMap(equipmentModels);
		return cabinets;
	}

	public Map<String, List<Node>> getSpaces(List<EquipmentModelCabinetType> cabinetTypes) {
		Map<String, List<Node>> spacesByCabinetId = new HashMap<>();
		for(EquipmentModelCabinetType cabinetType : cabinetTypes) {
			spacesByCabinetId.put(cabinetType.getCabinetTypeId(), Collections.emptyList());
			List<CabinetTypeSpace> cabinetTypeSpaces=  UcmdbServices.getInstance().getCabinetTypeSpaceService()
					.findAnyMatching(QCabinetTypeSpace.cabinetTypeSpace.cabinetTypeId.eq(cabinetType.getCabinetTypeId()));
			
			for(CabinetTypeSpace space : cabinetTypeSpaces) {
				spacesByCabinetId.get(cabinetType.getCabinetTypeId()).add(new Node(space.getId(), "generic", space.getWidthPercentage(), space.getHeightPercentage(),
						space.getXPercentage() + " " + space.getYPercentage() , cabinetType.getCaption(), true, space.getFromRu(), space.getToRu(),
						cabinetType.getStartRuIndex(), cabinetType.getNumberRU()));
			}
		}
	return spacesByCabinetId;

	}
	public Map<Integer , List<Node>> getInvNodeCabinets() {

		Map<Integer, List<Node>> mapOfexistingNodeCabinets = new HashMap<Integer, List<Node>>();
		Map<Integer, InvNodeCabinet> nodeCabinet = telecomNode.getNodeCabinets(versionId, invNode.getObjectId());

		if (nodeCabinet == null) {
			return new HashMap<Integer, List<Node> >();
		}

//		Map<String, List<EquipmentModelCabinetType>> cabinetTypeMap = getCabinets();

		for ( InvNodeCabinet invNodeCabinet : nodeCabinet.values()) {
			/*for (Entry<String, List<EquipmentModelCabinetType>> cabinets : cabinetTypeMap.entrySet()) {
				if (invNodeCabinets.getValue().getCabinetTypeId().equals(cabinets.getKey())) {
					mapOfexistingNodeCabinets.put(invNodeCabinets.getKey(), cabinets.getValue());
				}
			}*/
			
			List<CabinetTypeSpace> cabinetTypeSpaces = UcmdbServices.getInstance()
					.getCabinetTypeSpaceService().findAnyMatching(QCabinetTypeSpace.cabinetTypeSpace.cabinetTypeId.eq(invNodeCabinet.getCabinetTypeId()));
			EquipmentModelCabinetType cabinetType = UcmdbServices.getInstance().getEquipmentModelCabinetTypeService()
					.findAnyMatching(QEquipmentModelCabinetType.equipmentModelCabinetType.cabinetTypeId
							.eq(invNodeCabinet.getCabinetTypeId())).stream().findFirst().orElse(null);

			mapOfexistingNodeCabinets.put(invNodeCabinet.getCabinetIndex(),new ArrayList<>());
			for(CabinetTypeSpace space : cabinetTypeSpaces) {
			 
			 mapOfexistingNodeCabinets.get(invNodeCabinet.getCabinetIndex()).add(new Node(space.getId(), "generic", space.getWidthPercentage(), space.getHeightPercentage(),
						space.getXPercentage() + " " + space.getYPercentage() , cabinetType.getCaption(), true, space.getFromRu(), space.getToRu(),
						cabinetType.getStartRuIndex(), cabinetType.getNumberRU()));
			}
		}
		return mapOfexistingNodeCabinets;

		
	}

	public Node getParent(List<EquipmentModelCabinetType> cabinetTypes) {
		 Map<String, List<Node>> spaces = getSpaces(cabinetTypes);
		for (Map.Entry<String, List<Node>> entry : spaces.entrySet()) {
			List<Node> nodeList = (List<Node>) entry.getValue();
			for (Node node : nodeList) {
				if ("cabinet".equals(node.getText())) { // Check if the node's text equals "cabinet"
					return node; // Return the first node with text "cabinet"
				}
			}
		}
		return null; // Return null if no matching node is found
	}

	public int getNumberRu() {
		Map<String, List<EquipmentModelCabinetType>> cabinets = getCabinets();
		for (Map.Entry<String, List<EquipmentModelCabinetType>> entry : cabinets.entrySet()) {
			List<EquipmentModelCabinetType> cabinetList = entry.getValue();
			for (EquipmentModelCabinetType cabinet : cabinetList) {
				if (cabinet.getStartRuIndex() != null) {
					return cabinet.getStartRuIndex(); // Return the first non-null CabinetTypeStartRuIndex
				}
			}
		}
		return 0; // Return default value if none found
	}

	public Integer getStartRuIndex() {
		Map<String, List<EquipmentModelCabinetType>> cabinets = getCabinets();
		for (Map.Entry<String, List<EquipmentModelCabinetType>> entry : cabinets.entrySet()) {
			List<EquipmentModelCabinetType> cabinetList = entry.getValue();
			for (EquipmentModelCabinetType cabinet : cabinetList) {
				if (cabinet.getStartRuIndex() != null) {
					return cabinet.getStartRuIndex(); // Return the first non-null CabinetNumberRU
				}
			}
		}
		return null; // Return null if no matching CabinetNumberRU is found
	}

	public int getSpace() {
		Map<String, List<EquipmentModelCabinetType>> cabinets = getCabinets();
		for (Map.Entry<String, List<EquipmentModelCabinetType>> entry : cabinets.entrySet()) {
			List<EquipmentModelCabinetType> cabinetList = entry.getValue();
			for (EquipmentModelCabinetType cabinet : cabinetList) {
				if (cabinet.getSpace() != null) {
					return cabinet.getSpace(); // Return the first non-null space
				}
			}
		}
		return 0; // Return default value if none found
	}

	public int getSpaceAbove() {
		Map<String, List<EquipmentModelCabinetType>> cabinets = getCabinets();
		for (Map.Entry<String, List<EquipmentModelCabinetType>> entry : cabinets.entrySet()) {
			List<EquipmentModelCabinetType> cabinetList = entry.getValue();
			for (EquipmentModelCabinetType cabinet : cabinetList) {
				if (cabinet.getSpaceAbove() != null) {
					return cabinet.getSpaceAbove(); // Return the first non-null CabinetTypeSpaceAbove
				}
			}
		}
		return 0; // Return default value if none found
	}

	public Integer getCabinetHeight() {
		Map<String, List<EquipmentModelCabinetType>> cabinets = getCabinets();
		for (Map.Entry<String, List<EquipmentModelCabinetType>> entry : cabinets.entrySet()) {
			List<EquipmentModelCabinetType> cabinetList = entry.getValue();
			for (EquipmentModelCabinetType cabinet : cabinetList) {
				if (cabinet.getHeight() != null) {
					return cabinet.getHeight(); // Return the first non-null CabinetTypeHeight
				}
			}
		}
		return null; // Return null if no matching CabinetTypeHeight is found
	}

	public Integer getCabinetWidth() {
		Map<String, List<EquipmentModelCabinetType>> cabinets = getCabinets();
		for (Map.Entry<String, List<EquipmentModelCabinetType>> entry : cabinets.entrySet()) {
			List<EquipmentModelCabinetType> cabinetList = entry.getValue();
			for (EquipmentModelCabinetType cabinet : cabinetList) {
				if (cabinet.getWidth() != null) {
					return cabinet.getWidth(); // Return the first non-null CabinetTypeWidth
				}
			}
		}
		return null; // Return null if no matching CabinetTypeWidth is found
	}

	public String getCabinetTypeId() {
		String cabinetTypeId = null;
		Map<String, List<EquipmentModelCabinetType>> cabinets = getCabinets();
		for (Map.Entry<String, List<EquipmentModelCabinetType>> entry : cabinets.entrySet()) {
			cabinetTypeId = entry.getKey();
		}
		return cabinetTypeId;
	}

	public List<Map<Node, Integer>> getAvailableUnit(Node node) {
		List<Map<Node, Integer>> RUsAvailable = new ArrayList<Map<Node, Integer>>();
		int mustNotReserved = getSpace();
		int mustNotReservedAbove = getSpace();
		int startIndex = getStartRuIndex();

		return null;
	}

	public InvNodeCabinet addNodeCabinet(EquipmentModelCabinetType cabinetType, String cabinetIndex) throws Exception {

		int maxCabinet = equipmentModel == null ? 2
				: equipmentModel.getNbCabinet() == null ? 2 : equipmentModel.getNbCabinet();
//		existingNodeCabinetsMap = telecomNode.getNodeCabinetsMap(cabinetType.getId().getCabinetTypeId(), UcmdbConstantUtils.getSelectedVersionId());
//		
//
//		
//		if(existingNodeCabinetsMap.size() < maxCabinet) {
//			
//		}else {
//			Exception exception = new Exception("maxcabinet number reached");
//			throw exception;
//		}
//		InvNodeCabinet cabinet = new InvNodeCabinet(invNode, cabinetIndex , cabinetType);
//		
//		Map<String, InvNodeCabinet> updatedNodecabinetMap = new HashMap<String, InvNodeCabinet>();
//		
//		for(Map.Entry<String, InvNodeCabinet> entry : existingNodeCabinetsMap.entrySet()) {
//		
//			updatedNodecabinetMap.put(cabinet.getKey(), entry.getValue());
//		}
//		
//		updatedNodecabinetMap.put(cabinet.getKey(), cabinet);
//		
//		existingNodeCabinetsMap = updatedNodecabinetMap;
//		
//		setModificationsMade(true);
		return null;
	}

	public Map<String, InvNodeCabinet> getCabinetsMap() {
		return telecomNode.getNodeCabinets();
	}

	public void setModificationsMade(boolean modificationsMade) {
		this.modificationsMade = modificationsMade;
	}

	private void checkEquipment() {
		errors.clear();

		checkBoardsSize();

	}

	private void checkBoardsSize() {

	}

	public TelecomNodeModels getTelecomNodeModels() {
		return telecomNode;
	}

	public void TelecomNodeModels(TelecomNodeModels telecomNode) {
		this.telecomNode = telecomNode;
	}

	public EquipmentModelCabinetType getEquipmentModel() {
		return equipmentModel;
	}

	public void setEquipmentModel(EquipmentModelCabinetType equipmentModel) {
		this.equipmentModel = equipmentModel;
	}

	public InvNode getInvNode() {
		return invNode;
	}

	public void setInvNode(InvNode invNode) {
		this.invNode = invNode;
	}

	public List<EquipmentModelCabinetType> getEquipmentCabinetTypes() {
		return equipmentModels;
	}

	public Map<String, InvNodeCabinet> getExistingNodeCabinetsMap() {
		return existingNodeCabinetsMap;
	}

	public void setExistingNodeCabinetsMap(Map<String, InvNodeCabinet> existingNodeCabinetsMap) {
		this.existingNodeCabinetsMap = existingNodeCabinetsMap;
	}

	public TelecomNodeModels getTelecomNode() {
		return telecomNode;
	}

	public void setTelecomNode(TelecomNodeModels telecomNode) {
		this.telecomNode = telecomNode;
	}

}
