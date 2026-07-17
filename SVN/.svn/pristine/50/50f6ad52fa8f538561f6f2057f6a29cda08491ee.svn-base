package com.nettom.ace.ucmdb.ui.views.container.ipclocks;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIpclk;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvIpclkPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvIpclkPage.class)
public class InvIpclkDetailsView extends AbstractTabComponent<InvIpclk> {

	private static final long serialVersionUID = 1L;

	public InvIpclkDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvIpclkService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();
		
		createTab(ELEMENT, InvIpclkEditContainer.class, UcmdbActionConst.IPCLK_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationIpclkContainer.class, UcmdbActionConst.IPCLK_CUSTOMIZABLE_CONFIGURATION);
		createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkIpclkContainer.class, UcmdbActionConst.CONNECTION_ON_IPCLK);
		createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewIpclkContainer.class, UcmdbActionConst.INVENTORY_ON_IPCLK);
		createTab(IP_DATA, isEditElement, IpConfigurationIpclkContainer.class, UcmdbActionConst.IP_CONFIGURATION_ON_IPCLK);
		createTab(VLAN, isEditElement, VlanIpclkContainer.class, UcmdbActionConst.VLAN_ON_IPCLK);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, InvIpclkManageDocumentContainer.class, UcmdbActionConst.IPCLK_MANAGE_DOCUMENTS);
		createTab(DEVICE_IP_MANAGEMENT, isEditElement, DeviceManagementIpclkContainer.class);
		
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
