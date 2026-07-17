package com.nettom.ace.ucmdb.ui.views.container.nodeb;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvNodeBPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvNodeBPage.class)
public class NodeBDetailsView extends AbstractTabComponent<InvNodeB> {

    private static final long serialVersionUID = -3396319208400394140L;
    private static final String NODE_B_ASSET_HISTORY = getTranslation("ucmdb.view.nodeb.asset.history");

    public NodeBDetailsView(GMapOverlay googleMapOverlay) {
        super(UcmdbServices.getInstance().getInvNodeBService());
    }

    @Override
    protected void createTabs() {
        super.createTabs();

        createTab(ELEMENT, NodeBEditContainer.class, UcmdbActionConst.NODE_B_ELEMENT);
        createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationNodeBContainer.class,
                UcmdbActionConst.NODE_B_CUSTOMIZABLE_CONFIGURATION);
        createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkNodeBContainer.class,
                UcmdbActionConst.CONNECTION_ON_NODE_B);
        createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewNodeBContainer.class,
                UcmdbActionConst.INVENTORY_ON_NODE_B);
        createTab(IP_DATA, isEditElement, IpConfigurationNodeBContainer.class,
                UcmdbActionConst.IP_CONFIGURATION_ON_NODE_B);
        createTab(VLAN, isEditElement, VlanNodeBContainer.class, UcmdbActionConst.VLAN_ON_NODE_B);
        createTab(NETWORKING_TAB, isEditElement, NetworkingNodeBContainer.class, UcmdbActionConst.NODE_B_NETWORKING);
        createTab(DIMENSIONING_TAB, isEditElement, DimensioningNodeBContainer.class,
                UcmdbActionConst.NODE_B_DIMENSIONING);
        createTab(RAN_INTERFACES, isEditElement, RanInterfaceNodeBContainer.class, UcmdbActionConst.NODE_B_INTERFACES);
        createTab(THREE_G_CELL_NUMBER, isEditElement, ThreeGCellNodeBContainer.class, UcmdbActionConst.NODE_B_3G_CELL);
        createTab(DOCUMENT_MANAGEMENT, isEditElement, NodeBManageDocumentContainer.class,
                UcmdbActionConst.NODE_B_MANAGE_DOCUMENTS);
        createTab(NODE_B_ASSET_HISTORY, isEditElement, NodebAssetHistoryContainer.class,
                  UcmdbActionConst.NODEB_ASSET_HISTORY);
        createTab(ASSIGNED_CIRCUIT, isEditElement, ShowAssignedCircuitNodeBContainer.class,
                UcmdbActionConst.SHOW_ASSIGNEE_CIRCUITS_NODEB_REPORT);
        createTab(DEVICE_IP_MANAGEMENT, isEditElement, DeviceManagementNodeBContainer.class);

        this.tabsContainer.removeAll();
        this.tabsContainer.add(tabs);
    }
}
