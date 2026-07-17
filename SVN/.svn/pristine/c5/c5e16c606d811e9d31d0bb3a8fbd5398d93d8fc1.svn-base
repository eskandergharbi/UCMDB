package com.nettom.ace.ucmdb.ui.views.container.gnodeb;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGNodeB;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvGNodeBPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvGNodeBPage.class)
public class GNodeBDetailsView extends AbstractTabComponent<InvGNodeB> {

    private static final long serialVersionUID = 1L;

    private static final String GNODEB_ASSET_HISTORY = getTranslation("ucmdb.view.gnodeb.asset.history");

    public GNodeBDetailsView(GMapOverlay googleMapOverlay) {
        super(UcmdbServices.getInstance().getInvGNodeBService());
    }

    @Override
    protected void createTabs() {
        super.createTabs();

        createTab(ELEMENT, InvGNodeBEditContainer.class, UcmdbActionConst.GNODE_B_ELEMENT);
        createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationGNodeBContainer.class,
                UcmdbActionConst.GNODE_B_CUSTOMIZABLE_CONFIGURATION);
        createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkGNodeBContainer.class,
                UcmdbActionConst.CONNECTION_ON_GNODE_B);
        createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewGNodeBContainer.class,
                UcmdbActionConst.INVENTORY_ON_GNODE_B);
        createTab(IP_DATA, isEditElement, IpConfigurationGNodeBContainer.class,
                UcmdbActionConst.IP_CONFIGURATION_ON_GNODE_B);
        createTab(VLAN, isEditElement, VlanGNodeBContainer.class, UcmdbActionConst.VLAN_ON_GNODE_B);
        createTab(NETWORKING_TAB, isEditElement, NetworkingGNodeBContainer.class, UcmdbActionConst.GNODE_B_NETWORKING);
        createTab(DIMENSIONING_TAB, isEditElement, DimensioningGNodeBContainer.class,
                UcmdbActionConst.GNODE_B_DIMENSIONING);
        createTab(RAN_INTERFACES, isEditElement, RanInterfaceGNodeBContainer.class,
                UcmdbActionConst.GNODE_B_INTERFACES);
        createTab(DOCUMENT_MANAGEMENT, isEditElement, InvGNodeBManageDocumentContainer.class,
                UcmdbActionConst.GNODE_B_MANAGE_DOCUMENTS);
        createTab(GNODEB_ASSET_HISTORY, isEditElement, GnodebAssetHistoryContainer.class,
                UcmdbActionConst.GNODEB_ASSET_HISTORY);
        createTab(ASSIGNED_CIRCUIT, isEditElement, ShowAssignedCircuitGNodeBContainer.class,
                UcmdbActionConst.SHOW_ASSIGNED_CIRCUITS_GNODEB_REPORT);
        createTab(DEVICE_IP_MANAGEMENT, isEditElement, DeviceManagementGNodeBContainer.class);

        this.tabsContainer.removeAll();
        this.tabsContainer.add(tabs);
    }
}
