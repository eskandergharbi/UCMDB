package com.nettom.ace.ucmdb.portconfiguration;

import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModel;
import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModelCabinetType;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.BoardBean;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeCabinet;

public class NodePhysicalConfigurationPanelEx {
	private GraphicalConfigurationPanel mainPanel;
	DefaultEquipmentModelModel equipmentModelModel;
	private InvNode invNode;
	private Map<String, PhysicalConfigurationPanel> cabinetPnls = new HashMap<String, PhysicalConfigurationPanel>();
	private String choosedCabinet;
	private NodePhysicalConfigurationPanelEx nodePhysicalConfigurationPanelEx;
	public PhysicalConfigurationPanel physicalConfigurationPanel;

	public NodePhysicalConfigurationPanelEx(GraphicalConfigurationPanel mainPanel, InvNode invNode, boolean logical,
			EquipmentModelCabinetType equipmentModel) {

		this.mainPanel = mainPanel;
		this.invNode = invNode;
		equipmentModelModel = new DefaultEquipmentModelModel(equipmentModel, invNode);
		setChoosedCabinet(equipmentModelModel.getEquipmentModel().getCabinetStartingIndex() + "");
		addCabinets();
	}

	public NodePhysicalConfigurationPanelEx getINodePhysicalConfigurationPanel() {
		return this;
	}
	
	public InvNodeCabinet addNodeCabinet(EquipmentModelCabinetType cabinetType, String cabinetIndex) {
		InvNodeCabinet retVal = null;
		try {
			retVal = equipmentModelModel.addNodeCabinet(cabinetType, cabinetIndex);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return retVal;
	}

	public DefaultEquipmentModelModel getEquipmentModelModel() {
		return equipmentModelModel;
	}

	public void setEquipmentModelModel(DefaultEquipmentModelModel equipmentModelModel) {
		this.equipmentModelModel = equipmentModelModel;
	}

	
	public InvNode getInvNode() {
		return invNode;
	}

	
	public void setInvNode(InvNode invNode) {
		this.invNode = invNode;
	}

	public Map<String, PhysicalConfigurationPanel> getCabinetPnls() {
		return cabinetPnls;
	}

	public void setCabinetPnls(Map<String, PhysicalConfigurationPanel> cabinetPnls) {
		this.cabinetPnls = cabinetPnls;
	}

	public void setMainPanel(GraphicalConfigurationPanel mainPanel) {
		this.mainPanel = mainPanel;
	}

	private void addCabinets() {
		physicalConfigurationPanel = new PhysicalConfigurationPanel(equipmentModelModel, invNode, this);
	}

	public void saveAsTemplate(String name, Boolean isDefault) {
		// TODO Auto-generated method stub

	}

	public Map<String, BoardBean> getBoardsMap() {
		// TODO Auto-generated method stub
		return null;
	}

	
	public Map<String, InvNodeCabinet> getCabinetsMap() {
		return equipmentModelModel.getCabinetsMap();
	}

	public boolean isModificationsMade() {
		// TODO Auto-generated method stub
		return false;
	}





	public GraphicalConfigurationPanel getMainPanel() {
		// TODO Auto-generated method stub
		return null;
	}

	public void addCabinetType(EquipmentModelCabinetType choice, String choosedCabinet) {
		addNodeCabinet(choice, choosedCabinet);

	}
	
	

	public void removeCurrentCabinet() {
		// TODO Auto-generated method stub

	}

	public void clearCabinetBoardBtn() {
		// TODO Auto-generated method stub

	}

	public void redraw() {
		// TODO Auto-generated method stub

	}

	public void zoom_out() {
		// TODO Auto-generated method stub

	}

	public void zoom_in() {
		// TODO Auto-generated method stub

	}

	public void zoom_in_adjust() {
		// TODO Auto-generated method stub

	}
	
	
	public String getChoosedCabinet() {
		return choosedCabinet ;

	}

	public void setChoosedCabinet(String choosedCabinet) {
		this.choosedCabinet = choosedCabinet;

	}

	public void addError(String parameter, String error) {
		// TODO Auto-generated method stub

	}

	public void addWarning(String parameter, String error) {
		// TODO Auto-generated method stub

	}

	public void setModificationsMade(boolean b) {
		// TODO Auto-generated method stub

	}

	public boolean isLogical() {
		// TODO Auto-generated method stub
		return false;
	}

	public List<String> getPortList() {
		// TODO Auto-generated method stub
		return null;
	}

	public void refreshPanelComponents_() {
		// TODO Auto-generated method stub

	}

	public void init() {
		// TODO Auto-generated method stub

	}

	public void showHideRearSlot() {
		// TODO Auto-generated method stub

	}

	
	public List<EquipmentModelCabinetType> getEquipmentCabinetTypes() {
		return equipmentModelModel.getEquipmentCabinetTypes();
	}

	public EquipmentModelCabinetType getEquipmentModel() {
		return equipmentModelModel.getEquipmentModel();
	}

}
