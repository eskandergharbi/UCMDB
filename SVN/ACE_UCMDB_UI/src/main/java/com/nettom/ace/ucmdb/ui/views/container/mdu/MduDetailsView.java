package com.nettom.ace.ucmdb.ui.views.container.mdu;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMdu;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvMduPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvMduPage.class)
public class MduDetailsView extends AbstractTabComponent<InvMdu> {

	private static final long serialVersionUID = 1L;

	public MduDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvMduService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, InvMduEditContainer.class, UcmdbActionConst.MDU_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationMduContainer.class,
				UcmdbActionConst.MDU_CUSTOMIZABLE_CONFIGURATION);
		createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkMduContainer.class,
				UcmdbActionConst.CONNECTION_ON_MDU);
		createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewMduContainer.class,
				UcmdbActionConst.INVENTORY_ON_MDU);
		createTab(IP_DATA, isEditElement, IpConfigurationMduContainer.class, UcmdbActionConst.IP_CONFIGURATION_ON_MDU);
		createTab(VLAN, isEditElement, VlanMduContainer.class, UcmdbActionConst.VLAN_ON_MDU);
		createTab(NE_ASSOCIATION, isEditElement, NeAssociationMduContainer.class, UcmdbActionConst.MDU_NE_ASSOCIATION);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, InvMduManageDocumentContainer.class,
				UcmdbActionConst.MDU_MANAGE_DOCUMENTS);
		createTab(LOGICAL_CONFIGURATION, isEditElement, MduOpenNEConfigurationPage.class,
				UcmdbActionConst.LOGICAL_CONFIGURATION_ON_MDU);
		createTab(ASSET_HISTORY, isEditElement, AssetTrackingAreaMduContainer.class,
				UcmdbActionConst.ASSET_TRACKING_AREA_MDU_REPORT);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
	
	public void selectTabByName(String name) {
	    tabs.getChildren()
	        .filter(component -> component instanceof com.vaadin.flow.component.tabs.Tab)
	        .map(component -> (com.vaadin.flow.component.tabs.Tab) component)
	        .filter(tab -> name.equalsIgnoreCase(tab.getLabel()))
	        .findFirst()
	        .ifPresent(tab -> tabs.setSelectedTab(tab));
	}
}
