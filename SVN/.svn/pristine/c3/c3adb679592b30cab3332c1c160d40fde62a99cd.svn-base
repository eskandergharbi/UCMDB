package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.HashSet;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.BscType;
import com.nettom.ace.ucmdb.domain.model.catalog.RncType;
import com.nettom.ace.ucmdb.domain.model.catalog.SRanControllerType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvSRanController;
import com.nettom.ace.ucmdb.ui.form.BscGlobalForm;
import com.nettom.ace.ucmdb.ui.form.RncGlobalForm;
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

public class SRanControllerEditComponent extends NetworkElementEditComponent<InvSRanController, SRanControllerType> {

	protected static final String CONNECTED_RNC = getTranslation("ucmdb.form.srancontroller.connectedRnc");
	protected static final String PCU_CARDS = getTranslation("ucmdb.form.srancontroller.pcuCards");
	private static final long serialVersionUID = 1L;
	protected static final String SERVING_MGW = getTranslation("ucmdb.form.srancontroller.servingMgw");
	protected static final String SERVING_MSCS_MSSS = getTranslation("ucmdb.form.srancontroller.servingMscsMsss");
	protected static final String SERVING_SGSN = getTranslation("ucmdb.form.srancontroller.servingsgsn");

	protected static final String TRAU_BOARDS = getTranslation("ucmdb.form.srancontroller.trauBoards");
	private static final String TECHNOLOGY3G = "3G";
	private static final String TECHNOLOGY2G = "2G";
	private BscType bscType;
	private RncType rncType;
	private InvBsc role2G;
	private InvRnc role3G;
	private Set<String> selectedTechnologies = new HashSet<>();
	private Set<String> suportedTechnologies = new HashSet<>();
	protected CheckboxGroup<String> checkboxTechnology;
	private BscGlobalForm bscGlobalForm;
	private RncGlobalForm rncGlobalForm;
	private Tab tab2G;
	private Tab tab3G;

	public SRanControllerEditComponent(String elementId, GisContext mapBuilder, QueryParameters queryParameters) {
		super(UcmdbServices.getInstance().getInvSRanControllerService(), elementId, PossibleNodeType.SRanController,
				mapBuilder, InvSRanController.class, queryParameters.getParameters());
		if (this.editedElement.getId() != null) {
			role2G = UcmdbServices.getInstance().getInvBscService().findByRoleContainer(this.editedElement.getId(),
					getSelectedVersionId());

			role3G = UcmdbServices.getInstance().getInvRncService().findByRoleContainer(this.editedElement.getId(),
					getSelectedVersionId());
			 
		}
		bscType = UcmdbServices.getInstance().getBscTypeService()
				.findByRoleTypeContainer(this.editedElement.getTypeId());
		rncType = UcmdbServices.getInstance().getRncTypeService()
				.findByRoleTypeContainer(this.editedElement.getTypeId());

		initializeDefaultTechnologies();
		add(buildGlobalTabContent());
	}

	private Component add2GGlobalFields() {
		bscGlobalForm = new BscGlobalForm(editedElement.getObjectId(), PossibleNodeType.SRanController);
		return bscGlobalForm.getLayout();
	}

	private Component add3GGlobalFields() {
		rncGlobalForm = new RncGlobalForm(editedElement.getObjectId(), PossibleNodeType.SRanController);
		return rncGlobalForm.getLayout();
	}

	public Component buildGlobalTabContent() {
		VerticalLayout globalLayout = new VerticalLayout();
		VerticalLayout contentLayout = new VerticalLayout();
		Tabs globalTabs = new Tabs();
		globalTabs.setOrientation(Orientation.HORIZONTAL);
		FormLayout globalFormLayout = new FormLayout();

		checkboxTechnology.addValueChangeListener(event -> {
			setSelectedTechnologies(event.getValue());
		});

		tab2G = new Tab("2G Configuration");
		if (bscType != null)
			globalTabs.add(tab2G);
		tab3G = new Tab("3G Configuration");
		if (rncType != null)
			globalTabs.add(tab3G);

		if (role3G == null || !checkboxTechnology.getValue().contains("3G")) {
			tab3G.setEnabled(false);
		}
		if (role2G == null || !checkboxTechnology.getValue().contains("2G")) {
			tab2G.setEnabled(false);
		}

		globalTabs.addSelectedChangeListener(event -> {
			Tab selectedTab = globalTabs.getSelectedTab();
			contentLayout.removeAll();
			globalFormLayout.removeAll();

			if (selectedTab != null) {
				switch (selectedTab.getLabel()) {
				case "2G Configuration":
					contentLayout.add(add2GGlobalFields());
					break;
				case "3G Configuration":
					contentLayout.add(add3GGlobalFields());
					break;
				}
				contentLayout.add(globalFormLayout);
			}
		});

		globalLayout.add(globalTabs, contentLayout);
		if (checkboxTechnology.getValue().contains("2G")) {
			contentLayout.add(add2GGlobalFields());
		} else if (checkboxTechnology.getValue().contains("3G")) {
			contentLayout.add(add3GGlobalFields());
		}
		return globalLayout;
	}

	@Override
	protected VerticalLayout getElementPropertiesLayout() {
		VerticalLayout layout = super.getElementPropertiesLayout();
		checkboxTechnology = new CheckboxGroup<String>();
		checkboxTechnology.setLabel(UcmdbConstant.CAPABILITIES);
		checkboxTechnology.setItems(TECHNOLOGY2G, TECHNOLOGY3G);
		checkboxTechnology.addValueChangeListener(listener -> {
 
			selectedTechnologies.addAll(listener.getValue());
			if (!checkboxTechnology.getValue().contains("3G")) {

				if (tab3G != null)
					tab3G.setEnabled(false);

			} else {
				if (tab3G != null)
					tab3G.setEnabled(true);
				if (role3G == null)

				{
					role3G = new InvRnc();
					
				}
				role3G.setType(rncType);
				role3G.setInvSite(this.editedElement.getInvSite());
			}
			if (!checkboxTechnology.getValue().contains("2G")) {
				if (tab2G != null)
					tab2G.setEnabled(false);
			} else {
				if (tab2G != null)
					tab2G.setEnabled(true);
				if (role2G == null)

				{
					role2G = new InvBsc();
					
				}
				role2G.setType(bscType);
				role2G.setInvSite(this.editedElement.getInvSite());
			}

		});
		addFieldToPropertiesLayout(checkboxTechnology);
		return layout;
	}

	@Override
	protected DataProvider<SRanControllerType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchSRanControllerTypes();
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.SRAN_Controllor;
	}

	public Set<String> getSelectedTechnologies() {
		return selectedTechnologies;
	}

	private void initializeDefaultTechnologies() {

		if (role2G != null) {
			selectedTechnologies.add("2G");
		}
		if (role3G != null) {
			selectedTechnologies.add("3G");
		}
		checkboxTechnology.setValue(selectedTechnologies);

		if (rncType != null) {
			suportedTechnologies.add("3G");
		}

		if (bscType != null) {
			suportedTechnologies.add("2G");
		}

		checkboxTechnology.setItemEnabledProvider(item -> suportedTechnologies.contains(item));
	}

	@Override
	protected void saveAction() throws UcmdbException {
		if (bscGlobalForm != null) {
			role2G.setName(bscGlobalForm.getEditedElement().getName());
			role2G.setObjectId(bscGlobalForm.getEditedElement().getObjectId());
			this.editedElement.setRole2GController(role2G);
		}
		if (rncGlobalForm != null) {
			role3G.setName(rncGlobalForm.getEditedElement().getName());
			role3G.setObjectId(rncGlobalForm.getEditedElement().getObjectId());
			this.editedElement.setRole3GController(role3G);
		}
		UcmdbServices.getInstance().getsRanControllerService().saveSRanController(this.getInvNode(),
				getSelectedVersionId(), false);
		if (!isEditView) {
			this.forcePageLeaving = true;
//			UcmdbUIUtils.navigate("inv/rancontroller/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_RANCONTROLLER);
		}

	}

	public void setSelectedTechnologies(Set<String> selectedTechnologies) {
		this.selectedTechnologies = selectedTechnologies;
	}

	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getsRanControllerLayerService().getLayerId();
	}
}
