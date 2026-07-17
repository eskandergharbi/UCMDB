package com.nettom.ace.ucmdb.ui.views.container.pgw;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvPgw;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvPgwPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvPgwPage.class)
public class PgwDetailsView extends AbstractTabComponent<InvPgw> {

	private static final long serialVersionUID = 1L;

	public PgwDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvPgwService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, InvPgwEditContainer.class, UcmdbActionConst.PGW_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationPgwContainer.class,
				UcmdbActionConst.PGW_CUSTOMIZABLE_CONFIGURATION);
		createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkPgwContainer.class,
				UcmdbActionConst.CONNECTION_ON_PGW);
		createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewPgwContainer.class,
				UcmdbActionConst.INVENTORY_ON_PGW);
		createTab(IP_DATA, isEditElement, IpConfigurationPgwContainer.class, UcmdbActionConst.IP_CONFIGURATION_ON_PGW);
		createTab(VLAN, isEditElement, VlanPgwContainer.class, UcmdbActionConst.VLAN_ON_PGW);
		createTab(NETWORKING_TAB, isEditElement, NetworkingPgwContainer.class, UcmdbActionConst.PGW_NETWORKING);
		createTab(DIMENSIONING_TAB, isEditElement, DimensioningPgwContainer.class, UcmdbActionConst.PGW_DIMENSIONING);
		createTab(RAN_INTERFACES, isEditElement, RanInterfacePgwContainer.class, UcmdbActionConst.PGW_INTERFACES);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, InvPgwManageDocumentContainer.class,
				UcmdbActionConst.PGW_MANAGE_DOCUMENTS);
		createTab(ASSET_HISTORY, isEditElement, AssetTrackingAreaPgwContainer.class,
				UcmdbActionConst.ASSET_TRACKING_AREA_PGW_REPORT);
		createTab(DEVICE_IP_MANAGEMENT, isEditElement, DeviceManagementPgwContainer.class);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
