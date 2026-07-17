package com.nettom.ace.ucmdb.ui.views.container.atmswitches;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAtmSwitch;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvAtmSwitchPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvAtmSwitchPage.class)
public class InvAtmSwitchDetailsView extends AbstractTabComponent<InvAtmSwitch> {

	private static final long serialVersionUID = 1L;

	public InvAtmSwitchDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvAtmSwitchService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, InvAtmSwitchEditContainer.class, UcmdbActionConst.ATM_SWITCH_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationAtmSwitchContainer.class,
				UcmdbActionConst.ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION);
		createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkAtmSwitchContainer.class,
				UcmdbActionConst.CONNECTION_ON_ATM_SWITCH);
		createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewAtmSwitchContainer.class,
				UcmdbActionConst.INVENTORY_ON_ATM_SWITCH);
		createTab(IP_DATA, isEditElement, IpConfigurationAtmSwitchContainer.class,
				UcmdbActionConst.IP_CONFIGURATION_ON_ATM_SWITCH);
		createTab(VLAN, isEditElement, VlanAtmSwitchContainer.class, UcmdbActionConst.VLAN_ON_ATM_SWITCH);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, AtmSwitchManageDocumentContainer.class,
				UcmdbActionConst.MANAGE_DOCUMENTS_ON_ATM_SWITCH);
		createTab(SET_IP_SETTINGS, isEditElement, DeviceManagementAtmSwitchContainer.class);
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}