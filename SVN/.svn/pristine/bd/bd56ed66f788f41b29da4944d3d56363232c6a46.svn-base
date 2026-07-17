package com.nettom.ace.ucmdb.portconfiguration;
import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModel;
import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModelCabinetType;
import com.nettom.ace.ucmdb.domain.model.catalog.QEquipmentModelCabinetType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.ui.gojs.ArchetypeGroupData;
import com.nettom.ace.ucmdb.ui.gojs.GoJsDiagramConfiguration;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class GraphicalConfigurationPanel extends VerticalLayout {

	private static final long serialVersionUID = 1L;

	private GoJsDiagramConfiguration goJsDiagramConfiguration;
	private ArchetypeGroupData archetypeGroupData;
	private PhysicalConfigurationGojs physicalConfigurationGojs;
	private Dialog dialog;
	
	
	private InvNode invNode;
	protected boolean logical = false;

	public NodePhysicalConfigurationPanelEx configurationPanel;
	EquipmentModelCabinetType equipmentModel;
	// private Set<EquipmentModelJoinModel> equipmentModelCabinetTypes;
	// private Set<CabinetTypeView> cabinets = new HashSet<CabinetTypeView>();

	public GraphicalConfigurationPanel(InvNode invNode, EquipmentModelCabinetType equipmentModel) {
		this.invNode = invNode;

		this.equipmentModel = equipmentModel;

		getConfigurationPanel(invNode, false, false);

	}

	public void getConfigurationPanel(InvNode telecomNodeBean, boolean readOnly, boolean logical) {
		buildContent();
	}

	public void buildContent() {
		setNodePhysicalConfigurationPanelEx();
	}

	private void setNodePhysicalConfigurationPanelEx() {
		EquipmentModelCabinetType physicalConfigurationEquipmentModel = UcmdbServices.getInstance().getPhysicalConfigurationEquipmentModelService().findAnyMatching(
				QEquipmentModelCabinetType.equipmentModelCabinetType.equipmentModelId.eq(equipmentModel.getEquipmentModelId())
				
				
				).stream().findFirst().orElseGet(null);
		
		configurationPanel = new NodePhysicalConfigurationPanelEx(this, invNode, logical, physicalConfigurationEquipmentModel);
	}

	public GoJsDiagramConfiguration getGoJsDiagramConfiguration() {
		return goJsDiagramConfiguration;
	}

	public void setGoJsDiagramConfiguration(GoJsDiagramConfiguration goJsDiagramConfiguration) {
		this.goJsDiagramConfiguration = goJsDiagramConfiguration;
	}

	public ArchetypeGroupData getArchetypeGroupData() {
		return archetypeGroupData;
	}

	public void setArchetypeGroupData(ArchetypeGroupData archetypeGroupData) {
		this.archetypeGroupData = archetypeGroupData;
	}

	public PhysicalConfigurationGojs getPhysicalConfigurationGojs() {
		return physicalConfigurationGojs;
	}

	public void setPhysicalConfigurationGojs(PhysicalConfigurationGojs physicalConfigurationGojs) {
		this.physicalConfigurationGojs = physicalConfigurationGojs;
	}

}
