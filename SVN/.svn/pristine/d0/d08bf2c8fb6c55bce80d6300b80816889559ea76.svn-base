package com.nettom.ace.ucmdb.portconfiguration;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.model.catalog.CabinetTypeSpace;
import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModelCabinetType;
import com.nettom.ace.ucmdb.domain.model.catalog.QEquipmentModelCabinetType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeCabinet;
import com.nettom.ace.ucmdb.domain.service.PhysicalConfigurationService;
import com.nettom.ace.ucmdb.domain.service.view.InvNodeCabinetService;
import com.nettom.ace.ucmdb.portconfiguration.ui.PhysicalConfigurationToolBar;
import com.nettom.ace.ucmdb.portconfiguration.ui.TemplatePanel;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.gojs.ArchetypeGroupData;
import com.nettom.ace.ucmdb.ui.gojs.GoJsDiagramConfiguration;
import com.nettom.ace.ucmdb.ui.gojs.Node;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.page.Page;

@CssImport("./styles/style.css")
public class PhysicalConfigurationPanel extends VerticalLayout {

	private static final long serialVersionUID = 1L;
	private ArchetypeGroupData archetypeGroupData;
	private GoJsDiagramConfiguration goJsDiagramConfiguration;
	private int currentNodeIndex = 0;
	private PhysicalConfigurationGojs physicalConfigurationGojs;
	private List<Node> nodeList; // List to hold nodes
	DefaultEquipmentModelModel equipmentModelModel;
	private PercentageLayout layout;
	private Map<Integer, List<Node>> nodes;
	private List<Node> originalNodes;
	private BaseNodeConfiguration baseNodeConfiguration;
	private NodeShape nodeShape;
	private NodeLine nodeLine;
	private NodeButtons nodeButtons;
	private ButtonsMargin buttonsMargin;
	private ButtonText buttonText;
	private InvNode invNode;
	private TelecomNodeModels telecomNodeModels;
	private boolean nodesValidation;
	private Map<String, List<Node>> spaces;
	private int cabinetIndex;
	private PhysicalConfigurationToolBar physicalConfigurationToolBar;
	private Integer numberOfCabinets;
	private Div diagramToolBarLayout;
	private HorizontalLayout container;
	private TemplatePanel cabinetPanel;
	private PhysicalConfigurationService physicalConfigurationService;
	private List<EquipmentModelCabinetType> equipmentModels;
	private List<EquipmentModelCabinetType> cabinetTypes;
	private List<InvNodeCabinet> cabinetNodes;
	private InvNodeCabinetService invNodeCabinetService;
	private NodePhysicalConfigurationPanelEx parent;
	private EquipmentModelCabinetType selectedCabinet;
	private Button addcabinet;
	private Button deleteCabinet;
	private List<InvNodeCabinet> existingNodeCabinets;
	private List<List<InvNodeCabinet>> cabinetNodeList;
	private List<List<EquipmentModelCabinetType>> cabinets;
	private Integer index = 1;
	private Integer choosedCabinet;
	private String versionId = UcmdbConstantUtils.getSelectedVersionId();
	private Map<Integer, InvNodeCabinet> nodeCabinets;
	private int cabinetSwapIndex;
	private Map<Integer , List<Node>> nodeCabinetSpaces;
	private List<Node> swapingNodes;
	private Map<Integer, List<Node>> addedCabinet = new HashMap<Integer, List<Node>>();
	private Span cabinetInfo;

	public PhysicalConfigurationPanel() {
		createToolBar();
		createLayout();

		Dialog message = new Dialog();
		message.add(new Span("Undefined model or default board type for this equipment"));
		

	}

	public PhysicalConfigurationPanel(DefaultEquipmentModelModel equipmentModelModel, InvNode invNode,
			NodePhysicalConfigurationPanelEx parent) {
		this.parent = parent;
		this.equipmentModelModel = equipmentModelModel;

		nodeCabinetSpaces = equipmentModelModel.getInvNodeCabinets();

		this.invNode = invNode;
		physicalConfigurationService = UcmdbServices.getInstance().getPhysicalConfigurationService();
		invNodeCabinetService = UcmdbServices.getInstance().getInvNodeCabinetService();
		nodeCabinets = invNodeCabinetService.findByCabinetTypeId(versionId, invNode.getObjectId());

		numberOfCabinets = equipmentModelModel.getEquipmentModel().getNbCabinet();


		if (invNode != null && invNode.getTypeName() != null) {
			String model = invNode.getTypeModel(); // type not null
			if (model != null) {
				equipmentModels = physicalConfigurationService.findByEquipmentModelName(model);
			}

		}

		physicalConfigurationToolBar = new PhysicalConfigurationToolBar(equipmentModels);
		physicalConfigurationToolBar.setNumberOfCabinets(numberOfCabinets);

		addcabinet = physicalConfigurationToolBar.getAddCabinetButton();
		deleteCabinet = physicalConfigurationToolBar.getRemoveCabinetButton();

		if (nodeCabinets == null) {
			// pyhicalConfigurationToolBar.getCenterLayout().remove(cabinetInfo);
			nodes = fillNodeList(null);
		} else {
			if (numberOfCabinets > 1) {

				for (Map.Entry<Integer, InvNodeCabinet> cabinet : nodeCabinets.entrySet()) {
					cabinetSwapIndex = cabinet.getKey();

					if (cabinetSwapIndex > 1) {
						// pyhicalConfigurationToolBar.getCenterLayout().remove(cabinetInfo);
						nodes = fillNodeList(null);
					} else if (cabinetSwapIndex == 1) {
						// pyhicalConfigurationToolBar.getCenterLayout().remove(cabinetInfo);
						nodes = fillNodeList(cabinetSwapIndex);
					}

					break;
				}
			} else {
				for (Map.Entry<Integer, InvNodeCabinet> cabinet : nodeCabinets.entrySet()) {
					cabinetSwapIndex = cabinet.getKey();
					// pyhicalConfigurationToolBar.getCenterLayout().remove(cabinetInfo);
					nodes = fillNodeList(cabinetSwapIndex);
					break;
				}
			}

		}

		// nodeList = getNode(nodes); // Get all nodes in the beginning
		createToolBar();
		createLayout();

		
			
	

		Page page = UI.getCurrent().getPage();
		page.addBrowserWindowResizeListener(event -> {
			toPercentage(true, nodes);
		});

		physicalConfigurationToolBar.getForPreviousCabinetIcon().setEnabled(true);
		
	}

	public void createLayout() {

		archetypeGroupData = new ArchetypeGroupData(true, "group", false);
		goJsDiagramConfiguration = new GoJsDiagramConfiguration(archetypeGroupData, true, true, true, false);
		physicalConfigurationGojs = new PhysicalConfigurationGojs(goJsDiagramConfiguration);
		
		diagramToolBarLayout.add(physicalConfigurationToolBar, physicalConfigurationGojs);
		container.add(diagramToolBarLayout);
		container.setWidth("700px"); // or "100%"
		container.setHeight("500px"); // adjust as needed to avoid scrolling
		container.getStyle().set("overflow", "hidden"); // prevent scrollbars

		
	}

	private void createToolBar() {
		container = new HorizontalLayout();

		diagramToolBarLayout = new Div();
		container.setId("physical-configuration-container");
		diagramToolBarLayout.setId("diagram-tool-bar-physical-configuration");
		if(physicalConfigurationToolBar==null)
			physicalConfigurationToolBar=new PhysicalConfigurationToolBar(Collections.emptyList());
			physicalConfigurationToolBar.setId("physical-configuration-tool-bar");

		cabinetIndex = 1;

		physicalConfigurationToolBar.getForNextCabinetIcon().addClickListener(e -> {
			nextCabinet();

		});

		physicalConfigurationToolBar.getForPreviousCabinetIcon().addClickListener(e -> {
			previousCabinet();
		});

		if (equipmentModelModel!=null && equipmentModelModel.getEquipmentModel() != null
				&& equipmentModelModel.getEquipmentCabinetTypes().size() == 1) {
			String cabinetTypeId = new ArrayList<EquipmentModelCabinetType>(equipmentModelModel.getEquipmentCabinetTypes())
					.get(0).getCabinetTypeId();
			List<EquipmentModelCabinetType> cabinets = physicalConfigurationService.findByCabinetTypeId(cabinetTypeId);
			EquipmentModelCabinetType cabinet = cabinets.get(0);

			// to-do
		}
		if(addcabinet==null)
		addcabinet = physicalConfigurationToolBar.getAddCabinetButton();
		addcabinet.addClickListener(e -> {
			addCabinet();

		});
		if(deleteCabinet==null)
			deleteCabinet = physicalConfigurationToolBar.getRemoveCabinetButton();
		deleteCabinet.addClickListener(e -> {
			removeCabinet();
		});

		physicalConfigurationToolBar.getPreviousCabinet().addClickListener(e -> {
			// physicalConfigurationGojs.addNodesData(getNode(nodes));

		});

		// resetCabinetButtons();

		// dialog.add(pyhicalConfigurationToolBar);
	}

	public void createPercentageInstance(Map<Integer, List<Node>> nodes, List<EquipmentModelCabinetType> equipmentModels,
			List<Node> nodeList) {
		layout = new PercentageLayout(nodes, equipmentModels, nodeList, invNode, cabinetIndex);
	}

	public void toPercentage(boolean isResize, Map<Integer, List<Node>> nodes) {
//		UI ui = UI.getCurrent();
//		// Execute the JavaScript to get the diagram dimensions
//		ui.getPage().executeJs("return document.querySelector('physical-configuration-go').updateDiagramDimensions();")
//				.then(jsonArray -> {
//					ui.getPage().executeJs(
//							"return document.querySelector('physical-configuration-go').updateDiagramDimensions();")
//							.then(jsonValue -> {
//								if (jsonValue instanceof JsonArray) {
//									JsonArray resultArray = (JsonArray) jsonValue;
//									if (resultArray.length() == 2) {
//		int diagramWidth = (int) resultArray.getNumber(0);
//		int diagramHeight = (int) resultArray.getNumber(1);

		// Create the PercentageLayout instance with these dimensions
		// layout = new PercentageLayout(diagramWidth, diagramHeight);

		cabinets = equipmentModelModel.getTelecomNode().getCabinetList(equipmentModels);
		cabinetNodeList = equipmentModelModel.getTelecomNode().getNodes();

		if (cabinetNodeList.isEmpty() && cabinetNodeList == null && cabinetNodeList.size() == 0
				&& cabinetNodeList.stream().allMatch(Objects::nonNull)) {
			deleteCabinet.setEnabled(false);
			addcabinet.setEnabled(true);
			return;
		}

		createPercentageInstance(nodes, equipmentModels, nodeList);
		if (nodesValidation) {
			List<Node> percentageNodes = layout.setSizes(false);
			Float cabinetWidth = null;
			Float cabinetHeight = null;
			if (!percentageNodes.isEmpty()) {
				cabinetWidth = layout.getCabinetWidth();
				cabinetHeight = layout.getCabinetHeight();
			}

			if (!isResize) {
				nodeShape = new NodeShape(false, false, false);
				nodeLine = new NodeLine("white", 1, "0 0", "-11 0", 1);
				buttonsMargin = new ButtonsMargin(0, 0, 20, 0);
				buttonText = new ButtonText(2, "black", "bold 10pt sans-serif");

				nodeButtons = new NodeButtons(20, 20, buttonsMargin, "pointer", buttonText);

				baseNodeConfiguration = new BaseNodeConfiguration(nodeShape, nodeLine, nodeButtons, 100, "transparent",
						"white", 3);
				physicalConfigurationGojs.addTemplateData(baseNodeConfiguration);
				physicalConfigurationGojs.addNodeTemplateMap("generic");
				physicalConfigurationGojs.addNodesData(percentageNodes);

			}
			// Continue with your existing logic
			physicalConfigurationGojs.setNodesDataProperties(percentageNodes);
			if (cabinetWidth != null && cabinetHeight != null) {
			//	physicalConfigurationGojs.setDiagramScale(cabinetWidth, cabinetHeight);
			}

		}

//									} else {
//										// Handle unexpected array length
//										System.err.println("Unexpected array length for diagram dimensions.");
//									}
//								} else {
//									// Handle the case where jsonValue is not a JsonArray
//									System.err.println("Failed to retrieve diagram dimensions.");
//								}

//							});
//
//	});

	}

	private Map<Integer, List<Node>> fillNodeList(Integer index) {

		Map<Object, Object> cabinets = new HashMap<Object, Object>();
		physicalConfigurationToolBar.setIndex(index);

		// Convert the raw map to Map<String, List<Node>> by filtering and casting
		
		Map<String, List<Node>> rawSpaces = equipmentModelModel.getSpaces(equipmentModelModel.getEquipmentCabinetTypes());
		Map<String, List<Node>> spaces = rawSpaces.entrySet().stream()
				.filter(entry -> entry.getKey() instanceof String && entry.getValue() instanceof List)
				.collect(Collectors.toMap(entry -> (String) entry.getKey(), entry -> (List<Node>) entry.getValue()));

		if (spaces == null) {
			spaces = new HashMap<String, List<Node>>();
			addcabinet.setEnabled(true);
			deleteCabinet.setEnabled(false);
			return null;
		}
		if (nodeCabinets == null) {

			nodeCabinets = new HashMap<Integer, InvNodeCabinet>();
			addcabinet.setEnabled(true);
			deleteCabinet.setEnabled(false);
		}

		String cabinetId = null;
		Float width = 100f;
		Float height = 100f;
		// List<Node> nodes =
		// spaces.values().stream().flatMap(List::stream).collect(Collectors.toList());

		nodesValidation = true;

		if (index != null && nodeCabinets.isEmpty()) {
			if (!nodeCabinets.containsKey(index)) {
				addcabinet.setEnabled(true);
				deleteCabinet.setEnabled(false);

				cabinetInfo = new Span("Cabinet " + index + ":      " + index + "/" + numberOfCabinets);
				physicalConfigurationToolBar.setCabinetCounter(cabinetInfo);
				if (cabinetInfo != null) {
					physicalConfigurationToolBar.getCenterLayout().remove(cabinetInfo);
				}
				physicalConfigurationToolBar.getCenterLayout().addComponentAtIndex(1, cabinetInfo);

				return new HashMap<Integer, List<Node>>();
			}
		}

		else {
			if (nodeCabinets.containsKey(index)) {
				addcabinet.setEnabled(false);
				deleteCabinet.setEnabled(true);
			} else {
				addcabinet.setEnabled(true);
				deleteCabinet.setEnabled(false);
				cabinetInfo = new Span("Cabinet " + index + ": " + "    " + index + "/" + numberOfCabinets);
				physicalConfigurationToolBar.setCabinetCounter(cabinetInfo);
				physicalConfigurationToolBar.getCenterLayout().addComponentAtIndex(1, cabinetInfo);
			}

			for (Map.Entry<String, List<Node>> cab : spaces.entrySet()) {
				if (spaces.size() == 1 && cab.getValue().stream().allMatch(Objects::isNull) && nodeCabinets.isEmpty()) {

					return createCabinetSpace(cab, 1);
				}

				for (Entry<Integer, InvNodeCabinet> nodeCabinet : nodeCabinets.entrySet()) {
					if (cab.getKey().equals(nodeCabinet.getValue().getCabinetTypeId())
							&& (cab.getValue() != null && cab.getValue().stream().allMatch(Objects::isNull))
							&& (index == nodeCabinet.getKey())) {

						return createCabinetSpace(cab, index);
					}

				}

			}

			for (Entry<Integer, InvNodeCabinet> nodeCabinet : nodeCabinets.entrySet()) {

				if (nodeCabinet.getValue().getCabinetIndex().equals(index)) {
					String cabId = nodeCabinet.getValue().getCabinetTypeId();
					width = nodeCabinet.getValue().getWidth().floatValue();
					height = nodeCabinet.getValue().getHeight().floatValue();

					physicalConfigurationToolBar.setCabinetTypeCode(nodeCabinet.getValue().getCabinetTypeCode());

					Node cabinet = new Node(cabId, "generic", width, height, "0 0", "cabinet", true, 0, 0, 0, 0);

					for (Entry<Integer , List<Node>> nodesMap : nodeCabinetSpaces.entrySet()) {

						Integer i = (Integer) nodesMap.getKey();
						if (i.equals(index) || i == index) {

							List<Node> nds = (List<Node>) nodesMap.getValue();
							nds.add(cabinet);
							cabinets.put(nodesMap.getKey(), nds);

							break;
						}

					}

					if (cabinetInfo != null) {
						physicalConfigurationToolBar.getCenterLayout().remove(cabinetInfo);
					}
					cabinetInfo = new Span("Cabinet " + index + ": " + physicalConfigurationToolBar.getCabinetTypeCode()
							+ "   " + index + "/" + numberOfCabinets);
					physicalConfigurationToolBar.setCabinetCounter(cabinetInfo);
					physicalConfigurationToolBar.getCenterLayout().addComponentAtIndex(1, cabinetInfo);
					break;

				}

			}
		}

		Map<Integer, List<Node>> nodes = cabinets.entrySet().stream()
				.filter(entry -> entry.getKey() instanceof Integer && entry.getValue() instanceof List)
				.collect(Collectors.toMap(entry -> (Integer) entry.getKey(), entry -> (List<Node>) entry.getValue()));

		return nodes;

	}

	public Map<Integer, List<Node>> createCabinetSpace(Map.Entry<String, List<Node>> cab, Integer index) {
		String cabinetId = cab.getKey();
		cabinetTypes = physicalConfigurationService.findByCabinetTypeId(cabinetId);

		Map<Integer, List<Node>> newSpaces = new HashMap<Integer, List<Node>>();
		// spaces = new HashedMap<String, List<Node>>();
		CabinetTypeSpace cabinetTypeSpace = new CabinetTypeSpace();
	//	CabinetTypeModelId cabinetTypeModelId = new CabinetTypeModelId();
		//cabinetTypeModelId.setCabinetTypeId(cabinetId);
		//cabinetTypeModelId.setCabinetTypeSpaceId(UcmdbGenericEntityService.getIdStatic());
		//cabinetTypeSpace.setId(cabinetTypeModelId);
		Node nodeSpace = new Node();
		EquipmentModelCabinetType physicalConfigurationEquipmentModel = UcmdbServices.getInstance().getPhysicalConfigurationEquipmentModelService().findAnyMatching(
				QEquipmentModelCabinetType.equipmentModelCabinetType.cabinetTypeId.eq(cabinetId)).stream().findFirst().get();
		int startIndex = physicalConfigurationEquipmentModel.getStartRuIndex();
		cabinetTypeSpace.setFromRu(startIndex);

		for (EquipmentModelCabinetType cabinetType : cabinetTypes) {

			cabinetTypeSpace.setToRu(startIndex + cabinetType.getNumberRU() - 1);
			physicalConfigurationToolBar.setCabinetTypeCode(cabinetType.getCabinetTypeCode());
			nodeSpace.setWidth(cabinetType.getWidth().floatValue());
			nodeSpace.setHeight(cabinetType.getHeight().floatValue());
			break;

		}

		cabinetTypeSpace.setXPercentage(0f);
		cabinetTypeSpace.setYPercentage(0f);
		cabinetTypeSpace.setWidthPercentage(100f);
		cabinetTypeSpace.setHeightPercentage(100f);

		nodeSpace.setToRu(cabinetTypeSpace.getToRu());

		//nodeSpace.setKey(cabinetTypeModelId.getCabinetTypeId());
		nodeSpace.setCategory("generic");
		nodeSpace.setFromRu(startIndex);
		nodeSpace.setLocation(cabinetTypeSpace.getXPercentage() + " "
				+ cabinetTypeSpace.getYPercentage());
		nodeSpace.setX(0f);
		nodeSpace.setY(0f);

		nodeSpace.setVisible(true);
		nodeSpace.setText("cabinet");
		List<Node> nodes = new ArrayList<Node>();
		nodes.add(nodeSpace);

		cab.setValue(nodes);
		newSpaces.put(index, cab.getValue());

		if (cabinetInfo != null) {
			physicalConfigurationToolBar.getCenterLayout().remove(cabinetInfo);
		}
		if (cabinetInfo != null) {
			physicalConfigurationToolBar.getCenterLayout().remove(cabinetInfo);
		}

		cabinetInfo = new Span("Cabinet " + index + ": " + physicalConfigurationToolBar.getCabinetTypeCode() + "    " + 1
				+ "/" + numberOfCabinets);
		physicalConfigurationToolBar.setCabinetCounter(cabinetInfo);
		physicalConfigurationToolBar.getCenterLayout().addComponentAtIndex(index, cabinetInfo);
		return newSpaces;
	}

	public void nextCabinet() {
		int index = cabinetSwapIndex;
		Map<Integer, List<Node>> spaces;

		if (numberOfCabinets > cabinetSwapIndex) {
			cabinetSwapIndex++;
		}
		if (cabinetSwapIndex == numberOfCabinets) {
			physicalConfigurationToolBar.getForNextCabinetIcon().setEnabled(false);
			physicalConfigurationToolBar.getForPreviousCabinetIcon().setEnabled(true);
		}

		if (cabinetSwapIndex < numberOfCabinets && cabinetSwapIndex >= 1) {
			physicalConfigurationToolBar.getForNextCabinetIcon().setEnabled(true);
			physicalConfigurationToolBar.getForPreviousCabinetIcon().setEnabled(true);
		}
		nodeCabinetSpaces = equipmentModelModel.getInvNodeCabinets();
		if (addedCabinet != null && !addedCabinet.isEmpty()
				&& addedCabinet.values().stream().allMatch(Objects::nonNull)) {

			for (Map.Entry<Integer, List<Node>> addedCabs : addedCabinet.entrySet()) {
				if (addedCabs.getValue() != null || !addedCabs.getValue().isEmpty()
						|| addedCabs.getValue().stream().allMatch(Objects::nonNull)) {
					if (!nodeCabinetSpaces.containsKey(addedCabs.getKey())) {
						List<Node> nodesToRemove = new ArrayList<>();
						for (Node node : addedCabs.getValue()) {
							if (node.getText().equals("cabinet")) {
								nodesToRemove.add(node);
							}
						}

						swapingNodes.removeAll(nodesToRemove);

						nodeCabinetSpaces.put(addedCabs.getKey(), addedCabs.getValue());
						if (cabinetSwapIndex == addedCabs.getKey()) {

							physicalConfigurationToolBar.getCenterLayout().remove(cabinetInfo);

							spaces = fillNodeList(cabinetSwapIndex);
							physicalConfigurationGojs.removeAll();

							physicalConfigurationGojs.addNodesData(spaces.entrySet().iterator().next().getValue());
							physicalConfigurationGojs
									.setNodesDataProperties(spaces.entrySet().iterator().next().getValue());

							for (Map.Entry<Integer, List<Node>> entry : spaces.entrySet()) {
								// if (entry.getValue() != null &&
								// entry.getValue().stream().allMatch(Objects::isNull)) {
								if (entry.getKey().equals(cabinetSwapIndex)) {

									for (Node node : entry.getValue()) {
										if (node != null) {
											if (node.getText().equals("cabinet")) {
												physicalConfigurationGojs.setDiagramScale(node.getWidth().intValue(),
														node.getHeight().intValue());
												break;
											}
										}

									}

								}
								// }
								;

							}

							return;
						}

					}
				}

			}

		}

		physicalConfigurationToolBar.getCenterLayout().remove(cabinetInfo);
		spaces = fillNodeList(cabinetSwapIndex);

		physicalConfigurationGojs.removeAll();

//		if(spaces.isEmpty() && spaces == null) {
//			physicalConfigurationGojs.addNodesData(new ArrayList<Node>());
//			return;
//		}

		layout.setNodes(spaces);

		List<Node> percentageNodes = layout.setSizes(false);

		physicalConfigurationGojs.addNodesData(percentageNodes);
		physicalConfigurationGojs.setNodesDataProperties(percentageNodes);

		for (Map.Entry<Integer, List<Node>> entry : spaces.entrySet()) {
			// if (entry.getValue() != null &&
			// entry.getValue().stream().allMatch(Objects::isNull)) {
			if (entry.getKey().equals(cabinetSwapIndex)) {

				for (Node node : entry.getValue()) {
					if (node != null) {
						if (node.getText().equals("cabinet")) {
							physicalConfigurationGojs.setDiagramScale(node.getWidth().intValue(),
									node.getHeight().intValue());
							break;
						}
					}

				}

			}
			// }
			;

		}

	}

	public void previousCabinet() {
		int index = cabinetSwapIndex;
		Map<Integer, List<Node>> spaces;
		if (1 < cabinetSwapIndex) {
			cabinetSwapIndex--;
		}
		if (cabinetSwapIndex < numberOfCabinets) {
			physicalConfigurationToolBar.getForNextCabinetIcon().setEnabled(true);
			physicalConfigurationToolBar.getForPreviousCabinetIcon().setEnabled(true);
		}

		if (cabinetSwapIndex == 1) {
			physicalConfigurationToolBar.getForNextCabinetIcon().setEnabled(true);
			physicalConfigurationToolBar.getForPreviousCabinetIcon().setEnabled(false);
		}

		nodeCabinetSpaces = equipmentModelModel.getInvNodeCabinets();
		if (addedCabinet != null && !addedCabinet.isEmpty()
				&& addedCabinet.values().stream().allMatch(Objects::nonNull)) {

			for (Map.Entry<Integer, List<Node>> addedCabs : addedCabinet.entrySet()) {
				if (addedCabs.getValue() != null || !addedCabs.getValue().isEmpty()
						|| addedCabs.getValue().stream().allMatch(Objects::nonNull)) {
					if (!nodeCabinetSpaces.containsKey(addedCabs.getKey())) {
						List<Node> nodesToRemove = new ArrayList<>();
						for (Node node : addedCabs.getValue()) {
							if (node.getText().equals("cabinet")) {
								nodesToRemove.add(node);
							}
						}

						swapingNodes.removeAll(nodesToRemove);
						nodeCabinetSpaces.put(addedCabs.getKey(), addedCabs.getValue());
						if (cabinetSwapIndex == addedCabs.getKey()) {
							physicalConfigurationToolBar.getCenterLayout().remove(cabinetInfo);
							spaces = fillNodeList(cabinetSwapIndex);
							physicalConfigurationGojs.removeAll();

							physicalConfigurationGojs.addNodesData(spaces.entrySet().iterator().next().getValue());
							physicalConfigurationGojs
									.setNodesDataProperties(spaces.entrySet().iterator().next().getValue());

							for (Map.Entry<Integer, List<Node>> entry : spaces.entrySet()) {
								// if (entry.getValue() != null &&
								// entry.getValue().stream().allMatch(Objects::isNull)) {
								if (entry.getKey().equals(cabinetSwapIndex)) {

									for (Node node : entry.getValue()) {
										if (node != null) {
											if (node.getText().equals("cabinet")) {
												physicalConfigurationGojs.setDiagramScale(node.getWidth().intValue(),
														node.getHeight().intValue());
												break;
											}
										}

									}

								}
								// }
								;

							}

							return;
						}
					}
				}

			}

		}
		physicalConfigurationToolBar.getCenterLayout().remove(cabinetInfo);
		spaces = fillNodeList(cabinetSwapIndex);

		physicalConfigurationGojs.removeAll();

		layout.setNodes(spaces);

		List<Node> percentageNodes = layout.setSizes(false);

		physicalConfigurationGojs.addNodesData(percentageNodes);
		physicalConfigurationGojs.setNodesDataProperties(percentageNodes);

		for (Map.Entry<Integer, List<Node>> entry : spaces.entrySet()) {

			for (Node node : entry.getValue()) {
				if (node != null) {
					if (node.getText().equals("cabinet")) {
						physicalConfigurationGojs.setDiagramScale(node.getWidth().intValue(),
								node.getHeight().intValue());
						break;
					}
				}
			}

		}

//		if(next.isEmpty() && next == null) {
//			physicalConfigurationGojs.addNodesData(new ArrayList<Node>());
//			return;
//		}

	}

	public void resetCabinetButtons(EquipmentModelCabinetType cabinet, Integer choosedCabinet) {
		// choosedCabinet = parent.getChoosedCabinet();
		if (choosedCabinet == null) {
			Integer startInd = (parent.getEquipmentModel() == null) ? 1
					: parent.getEquipmentModel().getCabinetStartingIndex();
			choosedCabinet = (startInd == null) ? 1 : startInd;
		}

		String cabinetTypeId = cabinet.getCabinetTypeId();

		Map<Integer, InvNodeCabinet> cabinetNodesMap = new HashMap<Integer, InvNodeCabinet>();

//		for (InvNodeCabinet nodeCabinet : nodeCabinets) {
//			cabinetNodesMap.put(index, nodeCabinet);
//
//			index++;
//
//		}
		index = 1;
		InvNodeCabinet cabinetBean = cabinetNodesMap.get(choosedCabinet);
		addcabinet.setEnabled(cabinetBean == null);
		deleteCabinet.setEnabled(cabinetBean != null);

		// to do
	}

	public void addCabinet() {
		final InvNode invNode = parent.getInvNode();
		final String choosedCabinet = parent.getChoosedCabinet();
		Integer numberOfCabinets = equipmentModelModel.getEquipmentModel().getNbCabinet();
		Set<String> uniqueCabinets = new HashSet<>();
		index = 1;
		if (cabinetPanel == null) {
			if (equipmentModels.size() > 1) {
				Map<Integer, EquipmentModelCabinetType> options = new HashMap<Integer, EquipmentModelCabinetType>();
				for (EquipmentModelCabinetType e_ : equipmentModels) {
					cabinetTypes = physicalConfigurationService.findByCabinetTypeId(e_.getCabinetTypeId());
					for (EquipmentModelCabinetType cabinetType : cabinetTypes) {
						if (uniqueCabinets.add(cabinetType.getCabinetTypeCode()) && index <= numberOfCabinets) {
							options.put(index, cabinetType);
							index++;
						}
					}
				}

				if (options.size() > 1) {
					Dialog addCabinetDialog = new Dialog();
					addCabinetDialog.setWidth("25%");
					addCabinetDialog.setCloseOnOutsideClick(false); // Prevent closing when clicking outside the dialog
					addCabinetDialog.setCloseOnEsc(false);

					cabinetPanel = new TemplatePanel(options);
					addCabinetDialog.add(cabinetPanel);
					addCabinetDialog.open();

					cabinetPanel.getCancelCabinetButton().addClickListener(e -> {
						cabinetPanel = null;
						addCabinetDialog.close();

					});

					cabinetPanel.getCabinetsGrid().addSelectionListener(e -> {
						e.getFirstSelectedItem().ifPresent(selectedItem -> {
							for (Map.Entry<Integer, EquipmentModelCabinetType> cabinetType : options.entrySet()) {

								if (cabinetType.getValue().getCabinetTypeCode().equals(selectedItem)) {
									this.choosedCabinet = cabinetType.getKey();
									selectedCabinet = cabinetType.getValue();
									break;
								}

							}
						});
					});

					cabinetPanel.getAddCabinetButton().addClickListener(e -> {

						index = 1;

						addCbinet(selectedCabinet, String.valueOf(cabinetSwapIndex));

						// parent.addCabinetType(selectedCabinet, this.choosedCabinet);

						cabinetPanel = null;
						// resetCabinetButtons(selectedCabinet, this.choosedCabinet);
						addCabinetDialog.close();

					});

				} else {

				}
			}

		}

	}

	public InvNodeCabinet addCbinet(EquipmentModelCabinetType cabinet, String cabinetIndex) {
		int maxCabinet = numberOfCabinets == null ? 2 : numberOfCabinets;
		if (maxCabinet > nodeCabinets.size()) {

		} else {

		}
		InvNodeCabinet nodeCabinet = new InvNodeCabinet(invNode, cabinetIndex, cabinet);
		nodeCabinets.put(Integer.parseInt(cabinetIndex), nodeCabinet);

		List<EquipmentModelCabinetType> cabinetTypes = physicalConfigurationService
				.findByCabinetTypeId(cabinet.getCabinetTypeId());

		Node nd = new Node();

		swapingNodes = new ArrayList<Node>();
	/*	for (PhysicalConfigurationEquipmentModel cb : cabinetTypes) {
			CabinetTypeSpace cabinetTypeSpace
			if (cabinet.getCabinetTypeId().equals(cb.getCabinetTypeId())
					&& !(cabinet.getCabinetTypeSpaceXPercentage() == null)) {
				String spaceId = null;
				Float x = null;
				Float y = null;
				Integer width = null;
				Integer height = null;
				Integer fromRu = null;
				Integer toRu = null;
				String caption = null;
				Integer numberRu = null;
				Integer startRuIndex = null;

				if (cb.getId() == null) {
					//cb.setId(new CabinetTypeModelId());
					if (cb.getCabinetTypeSpaceId() == null) {
						spaceId = null;
					}

				} else {
					spaceId = cb.getCabinetTypeSpaceId();
				}

				if (cb.getCabinetTypeSpaceXPercentage() == null) {
					x = null;
				} else {
					x = cb.getCabinetTypeSpaceXPercentage();
				}

				if (cb.getCabinetTypeSpaceYPercentage() == null) {
					y = null;
				} else {
					y = cb.getCabinetTypeSpaceYPercentage();
				}

				if (cb.getCabinetTypeSpaceWidthPercentage() == null) {
					width = null;
				} else {
					width = cb.getCabinetTypeSpaceWidthPercentage();
				}

				if (cb.getCabinetTypeSpaceHeightPercentage() == null) {
					height = null;
				} else {
					height = cb.getCabinetTypeSpaceHeightPercentage();
				}

				if (cb.getCabinetTypeSpaceFromRu() == null) {
					fromRu = null;
				} else {
					fromRu = cb.getCabinetTypeSpaceFromRu();
				}

				if (cb.getCabinetTypeSpaceToRu() == null) {
					toRu = null;
				} else {
					toRu = cb.getCabinetTypeSpaceToRu();
				}

				caption = cb.getCaption();
				numberRu = cb.getNumberRU();
				startRuIndex = cb.getStartRuIndex();

				// Create and return the new Node
				swapingNodes.add(new Node(spaceId, "generic", width, height, x + " " + y, caption, true, fromRu, toRu,
						startRuIndex, numberRu));

			}

		}*/

		if (swapingNodes != null && !swapingNodes.isEmpty() && swapingNodes.stream().allMatch(Objects::nonNull)) {
			nodeCabinetSpaces.put(Integer.parseInt(cabinetIndex), swapingNodes);
			addedCabinet.put(Integer.parseInt(cabinetIndex), swapingNodes);

		}
		physicalConfigurationToolBar.getCenterLayout().remove(cabinetInfo);
		Map<Integer, List<Node>> spaces = fillNodeList(Integer.parseInt(cabinetIndex));
		physicalConfigurationGojs.removeAll();

		layout.setNodes(spaces);

		List<Node> percentageNodes = layout.setSizes(false);

		physicalConfigurationGojs.addNodesData(percentageNodes);
		physicalConfigurationGojs.setNodesDataProperties(percentageNodes);

		for (Map.Entry<Integer, List<Node>> entry : spaces.entrySet()) {

			for (Node node : entry.getValue()) {
				if (node != null) {
					if (node.getText().equals("cabinet")) {
						physicalConfigurationGojs.setDiagramScale(node.getWidth().intValue(),
								node.getHeight().intValue());
						break;
					}
				}
			}

		}

		return nodeCabinet;

	}

	public void removeCabinet() {
		int removableCabinetIndex = cabinetSwapIndex;
		nodeCabinets.remove(removableCabinetIndex);
		physicalConfigurationToolBar.getCenterLayout().remove(cabinetInfo);
		fillNodeList(removableCabinetIndex);

		physicalConfigurationGojs.removeAll();

	}

	public PhysicalConfigurationGojs toPercentage() {
	toPercentage(false, nodes);
		return physicalConfigurationGojs;
	}

}
