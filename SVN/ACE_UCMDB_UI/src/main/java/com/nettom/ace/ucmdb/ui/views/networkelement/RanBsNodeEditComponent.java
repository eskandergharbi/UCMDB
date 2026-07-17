package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.HashSet;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.BtsType;
import com.nettom.ace.ucmdb.domain.model.catalog.ENodeBType;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeBType;
import com.nettom.ace.ucmdb.domain.model.catalog.RanBsNodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRanBsNode;
import com.nettom.ace.ucmdb.ui.form.FourGGlobalForm;
import com.nettom.ace.ucmdb.ui.form.ThreeGGlobalForm;
import com.nettom.ace.ucmdb.ui.form.TwoGGlobalForm;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.checkbox.CheckboxGroup;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.tabs.Tabs.Orientation;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.router.QueryParameters;

public class RanBsNodeEditComponent extends NetworkElementEditComponent<InvRanBsNode, RanBsNodeType> {

	private static final long serialVersionUID = -1452151922353944236L;

	private InvBts role2G;
	private InvNodeB role3G;
	private InvENodeB role4G;
	private NodeBType nodeBType;
	private BtsType btsType;
	private ENodeBType eNodeBType;
	private Set<String> selectedTechnologies = new HashSet<>();
	private Set<String> supportedTechnologies = new HashSet<>();
	protected CheckboxGroup<String> checkboxTechnology;
	private TwoGGlobalForm btsGlobalForm;
	private ThreeGGlobalForm nodeBGlobalForm;
    private FourGGlobalForm enodeBGlobalForm ;
    
	public RanBsNodeEditComponent(String elementId, GisContext mapBuilder, QueryParameters queryParameters) {
		super(UcmdbServices.getInstance().getInvRanBsNodeService(), elementId, PossibleNodeType.RanBs, mapBuilder,
				InvRanBsNode.class, queryParameters.getParameters());

		initializeDefaultTechnologies();
		add(buildGlobalTabContent());

	}

	@Override
	protected void saveAction() throws UcmdbException, UcmdbWarning {
		if(this.btsGlobalForm!=null)
		this.editedElement.setRole2G(this.btsGlobalForm.getEditedElement());
		if(this.nodeBGlobalForm!=null)
		this.editedElement.setRole3G(this.nodeBGlobalForm.getEditedElement());
		if(this.enodeBGlobalForm!=null)
		this.editedElement.setRole4G(this.enodeBGlobalForm.getEditedElement());

		UcmdbServices.getInstance().getRanBsNodeService().saveRanBs((InvRanBsNode) this.getInvNode(),
				getSelectedVersionId(), false);
		if (!isEditView) {
			this.forcePageLeaving = true;
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_RANBS);
		}
	}

	@Override
	protected DataProvider<RanBsNodeType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchRanBsNodeTypes();
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.RanBs;
	}

	private Component add2GGlobalFields() {
		if(btsGlobalForm==null)
		btsGlobalForm = new TwoGGlobalForm(editedElement.getObjectId(), PossibleNodeType.RanBs);
		return btsGlobalForm.getLayout();
	}

	private Component add3GGlobalFields() {
		if(nodeBGlobalForm==null)
		nodeBGlobalForm = new ThreeGGlobalForm(editedElement.getObjectId(), PossibleNodeType.RanBs);
		return nodeBGlobalForm.getLayout();
	}

	private Component add4GGlobalFields() {
		if(enodeBGlobalForm==null)
		 enodeBGlobalForm = new FourGGlobalForm(editedElement.getObjectId(), PossibleNodeType.RanBs);
		return enodeBGlobalForm.getLayout();
	}

	@Override
	protected VerticalLayout getElementPropertiesLayout() {
		checkboxTechnology = new CheckboxGroup<String>();
		checkboxTechnology.setLabel(UcmdbConstant.CAPABILITIES);
		VerticalLayout layout = super.getElementPropertiesLayout();
		checkboxTechnology.setItems("2G", "3G", "4G");
		addFieldToPropertiesLayout(checkboxTechnology);
		 
		return layout;
	}

	public Set<String> getSelectedTechnologies() {
		return selectedTechnologies;
	}

	public void setSelectedTechnologies(Set<String> selectedTechnologies) {
		this.selectedTechnologies = selectedTechnologies;
	}

	private void initializeDefaultTechnologies() {

		if (role2G != null) {
			selectedTechnologies.add("2G");
		}
		if (role3G != null) {
			selectedTechnologies.add("3G");
		}
		if (role4G != null) {
			selectedTechnologies.add("4G");
		}
		checkboxTechnology.setValue(selectedTechnologies);

		refreshCheckboxTechnology();
		modelField.addValueChangeListener(el-> {
			initSupportedTypes();
			refreshCheckboxTechnology();
		});

	}

	private void refreshCheckboxTechnology() {
		if (nodeBType != null) {
			supportedTechnologies.add("3G");
		}

		if (btsType != null) {
			supportedTechnologies.add("2G");
		}

		if (eNodeBType != null) {
			supportedTechnologies.add("4G");
		}
		checkboxTechnology.setItemEnabledProvider(item -> supportedTechnologies.contains(item));
		
	}

	protected Component buildGlobalTabContent() {
		VerticalLayout globalTabLayout = new VerticalLayout();
		VerticalLayout contentLayout = new VerticalLayout();
		Tabs techTabs = new Tabs();
		techTabs.setOrientation(Orientation.HORIZONTAL);
		Tab tab2G = new Tab("2G Configuration");
		if (btsType != null)
			techTabs.add(tab2G);
		if (role2G == null || !checkboxTechnology.getValue().contains("2G")) {
			tab2G.setEnabled(false);
			}else
			{
				contentLayout.removeAll();
				contentLayout.add(add2GGlobalFields());
			}
		

		Tab tab3G = new Tab("3G Configuration");
		if (nodeBType != null)
			techTabs.add(tab3G);
		
		if (role3G == null || !checkboxTechnology.getValue().contains("3G")) {
			tab3G.setEnabled(false);
		}else {
			contentLayout.removeAll();
			contentLayout.add(add3GGlobalFields());
		}

		Tab tab4G = new Tab("4G Configuration");
		if (eNodeBType != null)
			techTabs.add(tab4G);
		
		if (role4G == null || !checkboxTechnology.getValue().contains("4G")) {
			tab4G.setEnabled(false);
		}else {
			contentLayout.removeAll();
			contentLayout.add(add4GGlobalFields());
		}
		FormLayout globalFormLayout = new FormLayout();

		checkboxTechnology.addValueChangeListener(event -> {
			setSelectedTechnologies(event.getValue());
			if (btsType == null || !checkboxTechnology.getValue().contains("2G")) {
				tab2G.setEnabled(false);
			} else {
				tab2G.setEnabled(true);
				contentLayout.removeAll();
				contentLayout.add(add2GGlobalFields());
			}
			if (nodeBType == null || !checkboxTechnology.getValue().contains("3G")) {
				tab3G.setEnabled(false);
			} else {
				contentLayout.removeAll();
				contentLayout.add(add3GGlobalFields());
				tab3G.setEnabled(true);
			}
			if (eNodeBType == null || !checkboxTechnology.getValue().contains("4G")) {
				tab4G.setEnabled(false);
			} else {
				contentLayout.removeAll();
				contentLayout.add(add4GGlobalFields());
				tab4G.setEnabled(true);
			}

		});

		techTabs.addSelectedChangeListener(event -> {
			Tab selectedTab = techTabs.getSelectedTab();
			Tab previousTab=event.getPreviousTab();
			contentLayout.removeAll();
 
			if (selectedTab != null) {
				switch (selectedTab.getLabel()) {
				case "2G Configuration":
					contentLayout.add(add2GGlobalFields());
					break;
				case "3G Configuration":
					contentLayout.add(add3GGlobalFields());
					break;
				case "4G Configuration":
					contentLayout.add(add4GGlobalFields());
					break;
				}
				contentLayout.add(globalFormLayout);
			}
		});

		globalTabLayout.add(techTabs, contentLayout);

		return globalTabLayout;
	}

	public Set<String> getSelectedCompatibilities() {
		return checkboxTechnology.getSelectedItems();
	}

	public InvBts getRole2G() {
		return role2G;
	}

	public InvNodeB getRole3G() {
		return role3G;
	}

	public InvENodeB getRole4G() {
		return role4G;
	}

	public BtsType getBtsType() {
		return btsType;
	}

	public NodeBType getNodeBType() {
		return nodeBType;
	}

	public ENodeBType geteNodeBType() {
		return eNodeBType;
	}
	
	@Override
	protected InvRanBsNode loadElement(String elementObjectId) {
 		InvRanBsNode ranBsNode= super.loadElement(elementObjectId);
 		
 		role2G = UcmdbServices.getInstance().getInvBtsService().findByRoleContainer(this.editedElement.getId(),
				getSelectedVersionId());
		role3G = UcmdbServices.getInstance().getInvNodeBService().findByRoleContainer(this.editedElement.getId(),
				getSelectedVersionId());
		role4G = UcmdbServices.getInstance().getInvENodeBService().findByRoleContainer(this.editedElement.getId(),
				getSelectedVersionId());
		initSupportedTypes();
 		
 		return ranBsNode ;
	}
	
	private void initSupportedTypes() {
		nodeBType = UcmdbServices.getInstance().getNodeBTypeService()
				.findByRoleTypeContainer(this.editedElement.getTypeId());
		btsType = UcmdbServices.getInstance().getBtsTypeService()
				.findByRoleTypeContainer(this.editedElement.getTypeId());
		eNodeBType = UcmdbServices.getInstance().geteNodeBTypeService()
				.findByRoleTypeContainer(this.editedElement.getTypeId());
		
	}

	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getRanBsLayerService().getLayerId();
	}
}
