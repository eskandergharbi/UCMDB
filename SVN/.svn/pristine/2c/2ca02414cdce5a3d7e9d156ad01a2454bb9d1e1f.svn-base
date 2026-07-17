package com.nettom.ace.ucmdb.ui.physicalConfiguration;

import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModelCabinetType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.portconfiguration.GraphicalConfigurationPanel;
import com.nettom.ace.ucmdb.portconfiguration.PhysicalConfigurationGojs;
import com.nettom.ace.ucmdb.ui.gojs.ArchetypeGroupData;
import com.nettom.ace.ucmdb.ui.gojs.GoJsDiagramConfiguration;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class PhysicalConfigurationData extends VerticalLayout{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private boolean hasEquipmentModel=false;
	private InvNode currentNode;
	private GoJsDiagramConfiguration goJsDiagramConfiguration;
	private ArchetypeGroupData archetypeGroupData;
	public PhysicalConfigurationGojs physicalConfigurationGojs;
	protected boolean logical = false;
	private EquipmentModelCabinetType equipmentModel=null;
	private GraphicalConfigurationPanel graphicalConfigurationPanel;
	  public PhysicalConfigurationData(InvNode invNode) {
	        super();
	        this.currentNode = invNode;
	        initComponent();
	    }
	private void initComponent() {
		if (currentNode != null && currentNode.getTypeName() != null) {
			String model = currentNode.getTypeModel(); // type not null
			if (model != null) {
				equipmentModel = UcmdbServices.getInstance().getEquipmentModelCabinetTypeService().findByDisplayName(model);
			}
			
		}

		if (equipmentModel == null) {
			hasEquipmentModel=false;
	
		}else {
			hasEquipmentModel=true;
			graphicalConfigurationPanel = new GraphicalConfigurationPanel(currentNode, equipmentModel);
		}

		

	}

	
	public boolean getHasEquipmentModel() {
		return hasEquipmentModel;
	}
	public void toPercentage() {
	 physicalConfigurationGojs = graphicalConfigurationPanel.configurationPanel.physicalConfigurationPanel.toPercentage();
		
	}

	
	
	
	

}
