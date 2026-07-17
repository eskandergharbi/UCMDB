package com.nettom.ace.ucmdb.ui.views.container.hss;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHss;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvHssPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvHssPage.class)
public class InvHssDetailsView extends AbstractTabComponent<InvHss> {

	private static final long serialVersionUID = 1L;

	public InvHssDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvHssService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, InvHssEditContainer.class, UcmdbActionConst.HSS_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationHssContainer.class,
				UcmdbActionConst.HSS_CUSTOMIZABLE_CONFIGURATION);
		createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkHssContainer.class,
				UcmdbActionConst.CONNECTION_ON_HSS);
		createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewHssContainer.class,
				UcmdbActionConst.INVENTORY_ON_HSS);
		createTab(IP_DATA, isEditElement, IpConfigurationHssContainer.class, UcmdbActionConst.IP_CONFIGURATION_ON_HSS);
		createTab(VLAN, isEditElement, VlanHssContainer.class, UcmdbActionConst.VLAN_ON_HSS);
		createTab(NETWORKING_TAB, isEditElement, NetworkingHssContainer.class, UcmdbActionConst.HSS_NETWORKING);
		createTab(DIMENSIONING_TAB, isEditElement, DimensioningHssContainer.class, UcmdbActionConst.HSS_DIMENSIONING);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, InvHssManageDocumentContainer.class,
				UcmdbActionConst.HSS_MANAGE_DOCUMENTS);
		createTab(ASSET_HISTORY, isEditElement, AssetTrackingAreaHssContainer.class,
				UcmdbActionConst.ASSET_TRACKING_AREA_HSS_REPORT);
		createTab(DEVICE_IP_MANAGEMENT, isEditElement, DeviceManagementHssContainer.class);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
