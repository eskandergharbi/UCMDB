package com.nettom.ace.ucmdb.ui.views.container.ethernetswitch;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvEthernetSwitch;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvEthernetSwitchPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvEthernetSwitchPage.class)
public class EthernetSwitchDetailsView extends AbstractTabComponent<InvEthernetSwitch> {

	private static final long serialVersionUID = 1L;
	private static final String ETHERNET_SWITCH_ASSET_HISTORY = getTranslation("ucmdb.view.ethernet.switch.asset.history");

	public EthernetSwitchDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvEthernetSwitchService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, InvEthernetSwitchEditContainer.class, UcmdbActionConst.ETHERNET_SWITCH_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationEthernetSwitchContainer.class,
				UcmdbActionConst.ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION);
		createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkEthernetSwitchContainer.class,
				UcmdbActionConst.CONNECTION_ON_ETHERNET_SWITCH);
		createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewEthernetSwitchContainer.class,
				UcmdbActionConst.INVENTORY_ON_ETHERNET_SWITCH);
		createTab(IP_DATA, isEditElement, IpConfigurationEthernetSwitchContainer.class,
				UcmdbActionConst.IP_CONFIGURATION_ON_ETHERNET_SWITCH);
		createTab(VLAN, isEditElement, VlanEthernetSwitchContainer.class, UcmdbActionConst.VLAN_ON_ETHERNET_SWITCH);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, EthernetSwitchManageDocumentContainer.class,
				UcmdbActionConst.ETHERNET_SWITCH_MANAGE_DOCUMENTS);
		createTab(USED_VLAN, isEditElement, InvUsedVlanEthernetSwitchContainer.class,
				UcmdbActionConst.ETHERNET_SWITCH_USED_VALN);
		createTab(RESERVED_VLAN, isEditElement, InvReservedVlanEthernetSwitchContainer.class,
				UcmdbActionConst.ETHERNET_SWITCH_RESERVED_VALN);
		createTab(ETHERNET_SWITCH_ASSET_HISTORY, isEditElement, EthernetSwitchAssetHistoryContainer.class,
				UcmdbActionConst.ETHERNET_SWITCH_ASSET_HISTORY);
		createTab(SET_IP_SETTINGS, isEditElement, DeviceManagementEthernetSwitchContainer.class);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
