package com.nettom.ace.ucmdb.portconfiguration;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModelCabinetType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeCabinet;
import com.nettom.ace.ucmdb.domain.service.PhysicalConfigurationService;
import com.nettom.ace.ucmdb.domain.service.view.InvNodeCabinetService;
import com.nettom.ace.ucmdb.ui.gojs.Node;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;

public class PercentageLayout {
	// private List<Node> nodes;
//	private int parentWidth, parentHeight;
	private List<RuButton> ruButtons;
	private Float parentWidth;
	private Float parentHeight;
	private Integer parentX;
	private Integer parentY;
	private Map<Integer, List<Node>> nodes;
//	private List<EquipmentModelDetails> nodeCabinets;
	private List<Node> nodeList;
	private List<Node> currentNodeList;
	private boolean foundNextList;
	// private List<CabinetTypeModel> cabinetTypes;
	private Map<Integer, InvNodeCabinet> nodeCabinets;
	private InvNodeCabinetService invNodeCabinetService;
	private PhysicalConfigurationService physicalConfigurationService;
	private InvNode invNode;
	private Integer cabinetIndex;

	public PercentageLayout(Map<Integer, List<Node>> nodes2, List<EquipmentModelCabinetType> nodeCabinets,
			List<Node> nodeList2, InvNode invNode, Integer cabinetIndex) {
		this.cabinetIndex = cabinetIndex;
//		this.parentWidth = parentWidth;
//		this.parentHeight = parentHeight;
		this.nodes = nodes2;
		this.invNode = invNode;
		// this.nodeCabinets = nodeCabinets;
		this.nodeList = nodeList2;
		foundNextList = false;
		physicalConfigurationService = UcmdbServices.getInstance().getPhysicalConfigurationService();
		invNodeCabinetService = UcmdbServices.getInstance().getInvNodeCabinetService();
	}

	private Integer getDefInt(Integer x, int def) {
		return (x != null) ? x : def;
	}

	public List<Node> setSizes(boolean checkVertical) {
		Node parent = null;
		List<Node> list = new ArrayList<Node>();

		String cabinetId = "";
		// Iterate through each entry in the nodes map

		if (nodes == null || nodes.isEmpty()) {
			return new ArrayList<Node>();
		}

		for (Map.Entry<Integer, List<Node>> node : nodes.entrySet()) {
			nodeList = node.getValue();
		}
		if (nodeList == null || nodeList.isEmpty()) {
			return new ArrayList<Node>();
		}

		for (Node node : nodeList) {
			if (node == null || node.getWidth()==null || node.getHeight()==null )
				continue;
			else
				list.add(node);

		}

		for (Node node : list) {
			if (node.getText().equals("cabinet")) {
				if (cabinetId.equals("")) {
					cabinetId = node.getKey();
					parent = node;
if(node.getWidth()!=null)
					parentWidth = node.getWidth().floatValue();
if(node.getHeight()!=null)
					parentHeight = node.getHeight().floatValue();
if(node.getX()!=null)		parentX = node.getX().intValue();
if(node.getY()!=null)	parentY = node.getY().intValue();
				}

				break;
			}
		}

		boolean changePosition = (checkVertical && (parent.getWidth() < parent.getHeight()));

		for (Node node : list) {

			Float x, y, width = 100f, height = 100f;

			currentNodeList = list;
			List<RuButton> ruButtons = new ArrayList<>(); // Initialize ruButtons list

			// If the node text is "cabinet", use the parent width and height for sizing

			if (parent == node) {
				x = parent.getX().floatValue();
				y = parent.getY().floatValue();
				width = parentWidth;
				height = parentHeight;

				if (list.size() == 1) {
					int fromRu = node.getFromRu();
					int toRu = node.getToRu();

					for (int i = fromRu - 1; i < toRu; i++) {
						RuButton ruButton = new RuButton();
						int numRus = toRu - fromRu + 1;

						ruButton.setColor("#e1e1e1"); // Set color for RuButton
						ruButton.setText(String.valueOf(i)); // Set the text for RuButton

						ruButton.setHeight(20); // Set a fixed height for the RuButton
						ruButton.setMarginTop(0);
						ruButton.setMarginRight(0);
						ruButton.setMarginButtom((height - (numRus * ruButton.getHeight())) / numRus);
						ruButton.setMarginLeft(0);

						ruButtons.add(ruButton); // Add the RuButton to the list
					}

				}
			} else {

				// Use default values for non-"cabinet" nodes
				x = (float) ((getDefInt(node.getX(), 5) * parentWidth) / 100);
				y = (float) ((getDefInt(node.getY(), 5) * parentHeight) / 100);

				width = (float) ((getDefInt(node.getWidth().intValue(), 20) * parentWidth) / 100);
				height = (float) ((getDefInt(node.getHeight().intValue(), 20) * parentHeight) / 100);

				int fromRu = node.getFromRu();
				int toRu = node.getToRu();

				if (y + height > parentHeight) {
					height = parentHeight - y;
				}
				if (x + width > parentWidth) {
					width = parentWidth - x;
				}

				// Generate RuButtons for non-"cabinet" nodes
				for (int i = fromRu; i <= toRu; i++) {
					RuButton ruButton = new RuButton();
					int numRus = toRu - fromRu + 1;

					ruButton.setColor("#e1e1e1"); // Set color for RuButton
					ruButton.setText(String.valueOf(i)); // Set the text for RuButton

					ruButton.setHeight(20); // Set a fixed height for the RuButton
					ruButton.setMarginTop(0);
					ruButton.setMarginRight(0);
					ruButton.setMarginButtom((height - (numRus * ruButton.getHeight())) / numRus);
					ruButton.setMarginLeft(0);

					ruButtons.add(ruButton); // Add the RuButton to the list
				}
			}

			// Update node's properties after calculations
			node.setX((float) x);
			node.setY((float) y);
			node.setWidth(width);
			node.setHeight(height);
			node.setRuButtons(ruButtons); // Set the list of RuButtons in the node

		}

		return list;

	}

	public Float getCabinetWidth() {
		return this.parentWidth;
	}

	public Float getCabinetHeight() {
		return this.parentHeight;
	}

	public boolean isFoundNextList() {
		return foundNextList;
	}

	public void setFoundNextList(boolean foundNextList) {
		this.foundNextList = foundNextList;
	}

	public List<Node> getCurrentList() {
		return currentNodeList;
	}

	public List<RuButton> getRuButtons() {
		return ruButtons;
	}

	public void setRuButtons(List<RuButton> ruButtons) {
		this.ruButtons = ruButtons;
	}

	public Float getParentWidth() {
		return parentWidth;
	}

	public void setParentWidth(Float parentWidth) {
		this.parentWidth = parentWidth;
	}

	public Float getParentHeight() {
		return parentHeight;
	}

	public void setParentHeight(Float parentHeight) {
		this.parentHeight = parentHeight;
	}

	public Integer getParentX() {
		return parentX;
	}

	public void setParentX(Integer parentX) {
		this.parentX = parentX;
	}

	public Integer getParentY() {
		return parentY;
	}

	public void setParentY(Integer parentY) {
		this.parentY = parentY;
	}

	public Map<Integer, List<Node>> getNodes() {
		return nodes;
	}

	public void setNodes(Map<Integer, List<Node>> nodes) {
		this.nodes = nodes;
	}

//	public List<EquipmentModelDetails> getNodeCabinets() {
//		return nodeCabinets;
//	}
//
//	public void setNodeCabinets(List<EquipmentModelDetails> nodeCabinets) {
//		this.nodeCabinets = nodeCabinets;
//	}

	public List<Node> getNodeList() {
		return nodeList;
	}

	public void setNodeList(List<Node> nodeList) {
		this.nodeList = nodeList;
	}

	public List<Node> getCurrentNodeList() {
		return currentNodeList;
	}

	public void setCurrentNodeList(List<Node> currentNodeList) {
		this.currentNodeList = currentNodeList;
	}

//	public List<CabinetTypeModel> getCabinetTypes() {
//		return cabinetTypes;
//	}
//
//	public void setCabinetTypes(List<CabinetTypeModel> cabinetTypes) {
//		this.cabinetTypes = cabinetTypes;
//	}

	
	public int getCabinetIndex() {
		return cabinetIndex;
	}

	public void setCabinetIndex(int cabinetIndex) {
		this.cabinetIndex = cabinetIndex;
	}

}
