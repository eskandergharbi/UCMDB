package com.nettom.ace.ucmdb.ui.views.container.splicemodules;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSpliceModules;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvSpliceModulesPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.sgw.AssetTrackingAreaSgwContainer;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvSpliceModulesPage.class)
public class InvSpliceModulesDetailsView extends AbstractTabComponent<InvSpliceModules> {

	private static final long serialVersionUID = 1L;

	public InvSpliceModulesDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvSpliceModulesService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, InvSpliceModulesEditContainer.class, UcmdbActionConst.SPLICE_MODULE_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationSpliceModuleContainer.class,
				UcmdbActionConst.SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION);
//		createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkMfsContainer.class, UcmdbActionConst.CONNECTION_ON_MFS);
//		createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewMfsContainer.class, UcmdbActionConst.INVENTORY_ON_MFS);
//		createTab(IP_DATA, isEditElement, IpConfigurationMfsContainer.class, UcmdbActionConst.IP_CONFIGURATION_ON_MFS);
//		createTab(VLAN, isEditElement, VlanMfsContainer.class, UcmdbActionConst.VLAN_ON_MFS);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, InvSpliceModuleManageDocumentContainer.class,
				UcmdbActionConst.SPLICE_MODULE_MANAGE_DOCUMENTS);
		createTab(ASSET_HISTORY, isEditElement, AssetTrackingAreaSgwContainer.class,
				UcmdbActionConst.ASSET_TRACKING_AREA_SGW_REPORT);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
