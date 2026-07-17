package com.nettom.ace.ucmdb.ui.views.container.mme;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMme;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvMmePage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvMmePage.class)
public class InvMmeDetailsView extends AbstractTabComponent<InvMme> {

	private static final long serialVersionUID = 1L;

	public InvMmeDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvMmeService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, InvMmeEditContainer.class, UcmdbActionConst.MME_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationMmeContainer.class,
				UcmdbActionConst.MME_CUSTOMIZABLE_CONFIGURATION);
		createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkMmeContainer.class,
				UcmdbActionConst.CONNECTION_ON_MME);
		createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewMmeContainer.class,
				UcmdbActionConst.INVENTORY_ON_MME);
		createTab(IP_DATA, isEditElement, IpConfigurationMmeContainer.class, UcmdbActionConst.IP_CONFIGURATION_ON_MME);
		createTab(VLAN, isEditElement, VlanMmeContainer.class, UcmdbActionConst.VLAN_ON_MME);
		createTab(NETWORKING_TAB, isEditElement, NetworkingMmeContainer.class, UcmdbActionConst.MME_NETWORKING);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, InvMmeManageDocumentContainer.class,
				UcmdbActionConst.MME_MANAGE_DOCUMENTS);
		createTab(ASSET_HISTORY, isEditElement, AssetTrackingAreaMmeContainer.class,
				UcmdbActionConst.ASSET_TRACKING_AREA_MME_REPORT);
		createTab(NE_FAILURE_IMPACT_ANALYSIS, isEditElement, MmeFailureImpactAnalysisContainer.class,
				UcmdbActionConst.NE_FAILURE_IMPACT_ANALYSIS_ON_MME);
		createTab(DEVICE_IP_MANAGEMENT, isEditElement, DeviceManagementMmeContainer.class);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
