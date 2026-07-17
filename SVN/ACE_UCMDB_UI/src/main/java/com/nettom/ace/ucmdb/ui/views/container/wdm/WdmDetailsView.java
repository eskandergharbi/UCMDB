package com.nettom.ace.ucmdb.ui.views.container.wdm;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvWdm;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvWdmPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvWdmPage.class)
public class WdmDetailsView extends AbstractTabComponent<InvWdm> {

	private static final long serialVersionUID = 1L;
	private static final String WDM_ASSET_HISTORY = getTranslation("ucmdb.view.wdm.asset.history");

	public WdmDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvWdmService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, InvWdmEditContainer.class, UcmdbActionConst.WDM_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationWdmContainer.class,
				UcmdbActionConst.WDM_CUSTOMIZABLE_CONFIGURATION);
		createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkWdmContainer.class,
				UcmdbActionConst.CONNECTION_ON_WDM);
		createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewWdmContainer.class,
				UcmdbActionConst.INVENTORY_ON_WDM);
		createTab(IP_DATA, isEditElement, IpConfigurationWdmContainer.class, UcmdbActionConst.IP_CONFIGURATION_ON_WDM);
		createTab(VLAN, isEditElement, VlanWdmContainer.class, UcmdbActionConst.VLAN_ON_WDM);
		createTab(NE_ASSOCIATION, isEditElement, NeAssociationWdmContainer.class, UcmdbActionConst.WDM_NE_ASSOCIATION);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, InvWdmManageDocumentContainer.class,
				UcmdbActionConst.WDM_MANAGE_DOCUMENTS);
		createTab(ASSET_HISTORY, isEditElement, AssetTrackingAreaWdmContainer.class,
				UcmdbActionConst.ASSET_TRACKING_AREA_WDM_REPORT);
		createTab(LAMBDA_ROUTES, isEditElement, LambdaRouteWdmContainer.class,
				UcmdbActionConst.LAMBDA_ROUTES_ON_WDM);
		createTab(ADD_LAMBDA_SERVICE, isEditElement, AddLambdaServiceWdmContainer.class,
				UcmdbActionConst.ADD_LAMBDA_SERVICE_ON_WDM);
		createTab(WDM_ASSET_HISTORY, isEditElement, WdmAssetHistoryContainer.class,
				UcmdbActionConst.WDM_ASSET_HISTORY);
		createTab(SET_IP_SETTINGS, isEditElement, DeviceManagementWdmContainer.class);
		

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
