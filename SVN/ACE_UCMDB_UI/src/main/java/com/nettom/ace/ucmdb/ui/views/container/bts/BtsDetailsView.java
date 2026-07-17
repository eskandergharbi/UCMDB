package com.nettom.ace.ucmdb.ui.views.container.bts;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.BtsPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(BtsPage.class)
public class BtsDetailsView extends AbstractTabComponent<InvBts> {

	private static final long serialVersionUID = 1L;

	public BtsDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvBtsService());
 	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, BtsEditContainer.class, UcmdbActionConst.BTS_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationBtsContainer.class,
				UcmdbActionConst.BTS_CUSTOMIZABLE_CONFIGURATION);
		createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkBtsContainer.class,
				UcmdbActionConst.CONNECTION_ON_BTS);
		createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewBtsContainer.class,
				UcmdbActionConst.INVENTORY_ON_BTS);
		createTab(IP_DATA, isEditElement, IpConfigurationBtsContainer.class, UcmdbActionConst.IP_CONFIGURATION_ON_BTS);
		createTab(VLAN, isEditElement, VlanBtsContainer.class, UcmdbActionConst.VLAN_ON_BTS);
		createTab(NETWORKING_TAB, isEditElement, NetworkingBtsContainer.class, UcmdbActionConst.BTS_NETWORKING);
		createTab(DIMENSIONING_TAB, isEditElement, DimensioningBtsContainer.class, UcmdbActionConst.BTS_DIMENSIONING);
		createTab(RAN_INTERFACES, isEditElement, RanInterfaceBtsContainer.class, UcmdbActionConst.BTS_INTERFACES);
		createTab(TWOG_CELL_NUMBER, isEditElement, GsmCellBtsContainer.class, UcmdbActionConst.BTS_2G_CELL);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, BtsManageDocumentContainer.class,
				UcmdbActionConst.BTS_MANAGE_DOCUMENTS);
		createTab(ASSET_HISTORY, isEditElement, BtsHistoryContainer.class,
				UcmdbActionConst.ASSET_TRACKING_AREA_BTS_REPORT);
		createTab(ASSIGNED_CIRCUIT, isEditElement, ShowAssignedCircuitBtsContainer.class,
				UcmdbActionConst.SHOW_ASSIGNEE_CIRCUITS_BTS_REPORT);
		createTab(DEVICE_IP_MANAGEMENT, isEditElement, DeviceManagementBtsContainer.class);

		tabs.setWidthFull();
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
