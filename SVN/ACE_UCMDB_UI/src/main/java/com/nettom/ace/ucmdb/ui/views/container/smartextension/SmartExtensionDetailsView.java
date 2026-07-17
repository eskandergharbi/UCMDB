package com.nettom.ace.ucmdb.ui.views.container.smartextension;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSmartExtension;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvSmartExtensionPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvSmartExtensionPage.class)
public class SmartExtensionDetailsView extends AbstractTabComponent<InvSmartExtension> {

	private static final long serialVersionUID = 1L;

	public SmartExtensionDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvSmartExtensionService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, InvSmartExtensionEditContainer.class, UcmdbActionConst.SMART_EXTENSION_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationSmartExtensionContainer.class,
				UcmdbActionConst.SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION);
		createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkSmartExtensionContainer.class,
				UcmdbActionConst.CONNECTION_ON_SMART_EXTENSION);
		createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewSmartExtensionContainer.class,
				UcmdbActionConst.INVENTORY_ON_SMART_EXTENSION);
		createTab(IP_DATA, isEditElement, IpConfigurationSmartExtensionContainer.class,
				UcmdbActionConst.IP_CONFIGURATION_ON_SMART_EXTENSION);
		createTab(VLAN, isEditElement, VlanSmartExtensionContainer.class, UcmdbActionConst.VLAN_ON_SMART_EXTENSION);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, InvSmartExtensionManageDocumentContainer.class,
				UcmdbActionConst.MANAGE_DOCUMENTS_ON_SMART_EXTENSION);
		createTab(SET_IP_SETTINGS, isEditElement, DeviceManagementSmartExtensionContainer.class);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}