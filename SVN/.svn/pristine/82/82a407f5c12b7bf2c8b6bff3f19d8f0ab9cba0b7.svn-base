package com.nettom.ace.ucmdb.ui.views.container.dxx;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvDxx;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvDxxPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvDxxPage.class)
public class DxxDetailsView extends AbstractTabComponent<InvDxx> {

	private static final long serialVersionUID = 1L;

	public DxxDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvDxxService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, InvDxxEditContainer.class, UcmdbActionConst.DXX_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationDxxContainer.class,
				UcmdbActionConst.DXX_CUSTOMIZABLE_CONFIGURATION);
		createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkDxxContainer.class,
				UcmdbActionConst.CONNECTION_ON_DXX);
		createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewDxxContainer.class,
				UcmdbActionConst.INVENTORY_ON_DXX);
		createTab(IP_DATA, isEditElement, IpConfigurationDxxContainer.class, UcmdbActionConst.IP_CONFIGURATION_ON_DXX);
		createTab(VLAN, isEditElement, VlanDxxContainer.class, UcmdbActionConst.VLAN_ON_DXX);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, InvDxxManageDocumentContainer.class,
				UcmdbActionConst.MANAGE_DOCUMENTS_ON_DXX);
		createTab(SET_IP_SETTINGS, isEditElement, DeviceManagementDxxContainer.class);
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
