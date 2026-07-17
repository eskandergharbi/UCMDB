package com.nettom.ace.ucmdb.ui.views.container.mask;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMasks;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvMasksPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvMasksPage.class)
public class InvMasksDetailsView extends AbstractTabComponent<InvMasks> {

	private static final long serialVersionUID = 1L;

	private static final String MASK_ASSET_HISTORY = getTranslation("ucmdb.view.mask.asset.history");
	public InvMasksDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvMasksService());

	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, InvMasksEditContainer.class, UcmdbActionConst.MASK_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationMasksContainer.class,
				UcmdbActionConst.MASK_CUSTOMIZABLE_CONFIGURATION);
//		createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkMfsContainer.class, UcmdbActionConst.CONNECTION_ON_MFS);
//		createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewMfsContainer.class, UcmdbActionConst.INVENTORY_ON_MFS);
//		createTab(IP_DATA, isEditElement, IpConfigurationMfsContainer.class, UcmdbActionConst.IP_CONFIGURATION_ON_MFS);
//		createTab(VLAN, isEditElement, VlanMfsContainer.class, UcmdbActionConst.VLAN_ON_MFS);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, InvMasksManageDocumentContainer.class,
				UcmdbActionConst.MASK_MANAGE_DOCUMENTS);
		createTab(MASK_ASSET_HISTORY, isEditElement, MaskAssetHistoryContainer.class,
				UcmdbActionConst.MASK_ASSET_HISTORY);
		
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
