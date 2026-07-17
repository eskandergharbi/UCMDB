package com.nettom.ace.ucmdb.ui.views.container.ranbs;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRanBsNode;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvRanBsNodePage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvRanBsNodePage.class)
public class RanBsNodeDetailsView extends AbstractTabComponent<InvRanBsNode>{

	private static final long serialVersionUID = 6991273852330995569L;

	public RanBsNodeDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvRanBsNodeService());
	}

	@Override
	protected void createTabs() {
		tabs = new Tabs();
	
		createTab(ELEMENT, RanBsNodeEditContainer.class, UcmdbActionConst.RAN_BS_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION,isEditElement,InvAdditionalInformationRanBsContainer.class, UcmdbActionConst.RAN_BS_CUSTOMIZABLE_CONFIGURATION);
		createTab(VLAN, isEditElement, VlanRanBsNodeContainer.class, UcmdbActionConst.VLAN_ON_RAN_BS);
		createTab(IP_DATA, isEditElement, IpConfigurationRanBsNodeContainer.class, UcmdbActionConst.IP_CONFIGURATION_ON_RAN_BS);
		createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationRanBsNodeContainer.class, UcmdbActionConst.INVENTORY_ON_RAN_BS);
		createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkRanBsNodeContainer.class, UcmdbActionConst.CONNECTION_ON_RAN_BS);
		createTab(NETWORKING_TAB, isEditElement, NetworkingRanBsNodeContainer.class, UcmdbActionConst.RAN_BS_NETWORKING);
		createTab(DIMENSIONING_TAB, isEditElement, DimensioningRanBsNodeContainer.class, UcmdbActionConst.RAN_BS_DIMENSIONING);
		createTab(RAN_INTERFACES, isEditElement, RanInterfaceRanBsNodeContainer.class, UcmdbActionConst.RAN_BS_INTERFACES);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, RanBsManageDocumentContainer.class, UcmdbActionConst.RAN_BS_MANAGE_DOCUMENTS);
		createTab(ASSIGNED_CIRCUIT, isEditElement, ShowAssignedCircuitRanBsContainer.class,
				UcmdbActionConst.SHOW_ASSIGNED_CIRCUITS_RAN_BS_REPORT);
		createTab(DEVICE_IP_MANAGEMENT, isEditElement, DeviceManagementRanBsContainer.class);
		createTab(ASSET_HISTORY, isEditElement, RanBsHistoryContainer.class,
				UcmdbActionConst.SHOW_ASSET_HISTORY_RAN_BS_REPORT);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
