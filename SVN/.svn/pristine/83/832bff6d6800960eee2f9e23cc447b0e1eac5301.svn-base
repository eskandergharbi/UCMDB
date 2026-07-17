package com.nettom.ace.ucmdb.ui.views.container.hlr;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHlr;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvHlrPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvHlrPage.class)
public class HlrDetailsView extends AbstractTabComponent<InvHlr> {

	private static final long serialVersionUID = 1L;

	public HlrDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvHlrService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, InvHlrEditContainer.class, UcmdbActionConst.HLR_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationHlrContainer.class,
				UcmdbActionConst.HLR_CUSTOMIZABLE_CONFIGURATION);
		createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkHlrContainer.class,
				UcmdbActionConst.CONNECTION_ON_HLR);
		createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewHlrContainer.class,
				UcmdbActionConst.INVENTORY_ON_HLR);
		createTab(IP_DATA, isEditElement, IpConfigurationHlrContainer.class, UcmdbActionConst.IP_CONFIGURATION_ON_HLR);
		createTab(VLAN, isEditElement, VlanHlrContainer.class, UcmdbActionConst.VLAN_ON_HLR);
		createTab(NETWORKING_TAB, isEditElement, NetworkingHlrContainer.class, UcmdbActionConst.HLR_NETWORKING);
		createTab(DIMENSIONING_TAB, isEditElement, DimensioningHlrContainer.class, UcmdbActionConst.HLR_DIMENSIONING);
		createTab(RAN_INTERFACES, isEditElement, RanInterfaceHlrContainer.class, UcmdbActionConst.HLR_INTERFACES);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, HlrManageDocumentContainer.class,
				UcmdbActionConst.HLR_MANAGE_DOCUMENTS);
		createTab(ASSET_HISTORY, isEditElement, AssetTrackingAreaHlrContainer.class,
				UcmdbActionConst.ASSET_TRACKING_AREA_HLR_REPORT);
		createTab(DEVICE_IP_MANAGEMENT, isEditElement, DeviceManagementHlrContainer.class);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}