package com.nettom.ace.ucmdb.ui.views.container.rancontroller;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvSRanController;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvSRanControllerPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvSRanControllerPage.class)
public class RanControllerDetailsView extends AbstractTabComponent<InvSRanController> {

	private static final long serialVersionUID = 3936599773699165203L;

	public RanControllerDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvSRanControllerService());
	}

	@Override
	protected void createTabs() {
		tabs = new Tabs();

		createTab(ELEMENT, RanControllerEditContainer.class, UcmdbActionConst.SRAN_CONTROLLER_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationRanControllerContainer.class,
				UcmdbActionConst.SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION);
		createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkRanControllerContainer.class,
				UcmdbActionConst.CONNECTION_ON_SRAN_CONTROLLER);
		createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationRanControllerContainer.class,
				UcmdbActionConst.INVENTORY_ON_SRAN_CONTROLLER);
		createTab(IP_DATA, isEditElement, IpConfigurationRanControllerContainer.class,
				UcmdbActionConst.IP_CONFIGURATION_ON_SRAN_CONTROLLER);
		createTab(VLAN, isEditElement, VlanRanControllerContainer.class, UcmdbActionConst.VLAN_ON_SRAN_CONTROLLER);
		createTab(NETWORKING_TAB, isEditElement, NetworkingSRanContainer.class,
				UcmdbActionConst.SRAN_CONTROLLER_NETWORKING);
		createTab(DIMENSIONING_TAB, isEditElement, DimensioningSRanContainer.class,
				UcmdbActionConst.SRAN_CONTROLLER_DIMENSIONING);
		createTab(RAN_INTERFACES, isEditElement, RanInterfaceRanControllerContainer.class,
				UcmdbActionConst.SRAN_CONTROLLER_INTERFACES);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, RanControllerManageDocumentContainer.class,
				UcmdbActionConst.SRAN_CONTROLLER_MANAGE_DOCUMENTS);
		createTab(ASSIGNED_CIRCUIT, isEditElement, ShowAssignedCircuitRanControllerContainer.class,
				UcmdbActionConst.SHOW_ASSIGNED_CIRCUITS_SRAN_CONTROLLER_REPORT);
		createTab(NE_FAILURE_IMPACT_ANALYSIS, isEditElement, SRanControllerFailureImpactAnalysisContainer.class,
				UcmdbActionConst.NE_FAILURE_IMPACT_ANALYSIS_ON_SRAN_CONTROLLER);
		createTab(DEVICE_IP_MANAGEMENT, isEditElement, DeviceManagementRanControllerContainer.class);
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
