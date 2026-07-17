package com.nettom.ace.ucmdb.ui.views.container.enodeb;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvENodeBPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvENodeBPage.class)
public class ENodeBDetailsView extends AbstractTabComponent<InvENodeB> {

    private static final long serialVersionUID = 1L;

    private static final String ENODE_B_ASSET_HISTORY = getTranslation("ucmdb.view.enodeb.asset.history");

    public ENodeBDetailsView(GMapOverlay googleMapOverlay) {
        super(UcmdbServices.getInstance().getInvENodeBService());
    }

    @Override
    protected void createTabs() {
        super.createTabs();

        createTab(ELEMENT, InvENodeBEditContainer.class, UcmdbActionConst.ENODE_B_ELEMENT);
        createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationENodeBContainer.class,
                UcmdbActionConst.ENODE_B_CUSTOMIZABLE_CONFIGURATION);
        createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkENodeBContainer.class,
                UcmdbActionConst.CONNECTION_ON_ENODE_B);
        createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewENodeBContainer.class,
                UcmdbActionConst.INVENTORY_ON_ENODE_B);
        createTab(IP_DATA, isEditElement, IpConfigurationENodeBContainer.class,
                UcmdbActionConst.IP_CONFIGURATION_ON_ENODE_B);
        createTab(VLAN, isEditElement, VlanENodeBContainer.class, UcmdbActionConst.VLAN_ON_ENODE_B);
        createTab(NETWORKING_TAB, isEditElement, NetworkingENodeBContainer.class, UcmdbActionConst.ENODE_B_NETWORKING);
        createTab(DIMENSIONING_TAB, isEditElement, DimensioningENodeBContainer.class,
                UcmdbActionConst.ENODE_B_DIMENSIONING);
        createTab(RAN_INTERFACES, isEditElement, RanInterfaceENodeBContainer.class,
                UcmdbActionConst.ENODE_B_INTERFACES);
        createTab(FOURG_CELL_NUMBER, isEditElement, FourGCellENodeBContainer.class, UcmdbActionConst.ENODE_B_4G_CELL);
        createTab(DOCUMENT_MANAGEMENT, isEditElement, ENodeBManageDocumentContainer.class,
                UcmdbActionConst.ENODE_B_MANAGE_DOCUMENTS);
        createTab(ENODE_B_ASSET_HISTORY, isEditElement, EnodebAssetHistoryContainer.class,
                UcmdbActionConst.ENODEB_ASSET_HISTORY);
        createTab(ASSIGNED_CIRCUIT, isEditElement, ShowAssignedCircuitENodeBContainer.class,
                UcmdbActionConst.SHOW_ASSIGNED_CIRCUITS_ENODEB_REPORT);
        createTab(DEVICE_IP_MANAGEMENT, isEditElement, DeviceManagementENodeBContainer.class);

        this.tabsContainer.removeAll();
        this.tabsContainer.add(tabs);
    }
}
