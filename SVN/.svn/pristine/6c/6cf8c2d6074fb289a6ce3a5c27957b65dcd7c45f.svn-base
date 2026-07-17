package com.nettom.ace.ucmdb.ui.views.container.trau;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrau;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvTrauPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvTrauPage.class)
public class InvTrauDetailsView extends AbstractTabComponent<InvTrau> {

	private static final long serialVersionUID = 1L;

	public InvTrauDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvTrauService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, InvTrauEditContainer.class, UcmdbActionConst.TRAU_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationTrauContainer.class,
				UcmdbActionConst.TRAU_CUSTOMIZABLE_CONFIGURATION);
		// createTab(CONNECTED_TRANSMISSION, InvTrLinkTrauContainer.class,
		// UcmdbActionConst.CONNECTION_ON_TRAU);
		// createTab(PHYSICAL_CONFIGURATION,
		// PhysicalConfigurationViewTrauContainer.class,
		// UcmdbActionConst.INVENTORY_ON_TRAU);
		// createTab(IP_DATA, IpConfigurationTrauContainer.class,
		// UcmdbActionConst.IP_CONFIGURATION_ON_TRAU);
		// createTab(VLAN, VlanTrauContainer.class, UcmdbActionConst.VLAN_ON_TRAU);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, InvTrauManageDocumentContainer.class,
				UcmdbActionConst.TRAU_MANAGE_DOCUMENTS);
		createTab(DEVICE_IP_MANAGEMENT, isEditElement, DeviceManagementTrauContainer.class);
		
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
