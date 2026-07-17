package com.nettom.ace.ucmdb.ui.views.container.mfs;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMfs;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvMfsPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvMfsPage.class)
public class InvMfsDetailsView extends AbstractTabComponent<InvMfs> {

	private static final long serialVersionUID = 1L;

	public InvMfsDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvMfsService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, InvMfsEditContainer.class, UcmdbActionConst.MFS_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationMfsContainer.class,
				UcmdbActionConst.MFS_CUSTOMIZABLE_CONFIGURATION);
		createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkMfsContainer.class,
				UcmdbActionConst.CONNECTION_ON_MFS);
		createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewMfsContainer.class,
				UcmdbActionConst.INVENTORY_ON_MFS);
		createTab(IP_DATA, isEditElement, IpConfigurationMfsContainer.class, UcmdbActionConst.IP_CONFIGURATION_ON_MFS);
		createTab(VLAN, isEditElement, VlanMfsContainer.class, UcmdbActionConst.VLAN_ON_MFS);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, InvMfsManageDocumentContainer.class,
				UcmdbActionConst.MFS_MANAGE_DOCUMENTS);
		createTab(ASSET_HISTORY, isEditElement, AssetTrackingAreaMfsContainer.class,
				UcmdbActionConst.ASSET_TRACKING_AREA_MFS_REPORT);
		createTab(DEVICE_IP_MANAGEMENT, isEditElement, DeviceManagementMfsContainer.class);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
