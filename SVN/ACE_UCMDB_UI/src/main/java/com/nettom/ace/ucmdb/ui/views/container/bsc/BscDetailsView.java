package com.nettom.ace.ucmdb.ui.views.container.bsc;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvBscPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvBscPage.class)
public class BscDetailsView extends AbstractTabComponent<InvBsc> {

    private static final long serialVersionUID = -7788860350129627032L;

    private static final String BSC_ASSET_HISTORY = getTranslation("ucmdb.view.bsc.asset.history");

    public BscDetailsView(GMapOverlay googleMapOverlay) {
        super(UcmdbServices.getInstance().getInvBscService());
    }

    @Override
    protected void createTabs() {
        super.createTabs();
        createTab(ELEMENT, BscEditContainer.class, UcmdbActionConst.BSC_ELEMENT);
        createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationBscContainer.class,
                UcmdbActionConst.BSC_CUSTOMIZABLE_CONFIGURATION);
        createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkBscContainer.class,
                UcmdbActionConst.CONNECTION_ON_BSC);
        createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationBscContainer.class,
                UcmdbActionConst.INVENTORY_ON_BSC);
        createTab(IP_DATA, isEditElement, IpConfigurationBscContainer.class, UcmdbActionConst.IP_CONFIGURATION_ON_BSC);
        createTab(VLAN, isEditElement, VlanBscContainer.class, UcmdbActionConst.VLAN_ON_BSC);
        createTab(NETWORKING_TAB, isEditElement, NetworkingBscContainer.class, UcmdbActionConst.BSC_NETWORKING);
        createTab(DIMENSIONING_TAB, isEditElement, DimensioningBscContainer.class, UcmdbActionConst.BSC_DIMENSIONING);
        createTab(RAN_INTERFACES, isEditElement, RanInterfaceBscContainer.class, UcmdbActionConst.BSC_INTERFACES);
        createTab(DOCUMENT_MANAGEMENT, isEditElement, BscManageDocumentContainer.class,
                UcmdbActionConst.BSC_MANAGE_DOCUMENTS);
        createTab(BSC_ASSET_HISTORY, isEditElement, BscAssetHistoryContainer.class,
                UcmdbActionConst.BSC_ASSET_HISTORY);
        createTab(CREATE_PCU_CARD, isEditElement, CreatePcuCardBscContainer.class,
                UcmdbActionConst.CREATE_PCU_CARD_REPORT);
        createTab(ASSIGNED_CIRCUIT, isEditElement, ShowAssignedCircuitBscContainer.class,
                UcmdbActionConst.SHOW_ASSIGNED_CIRCUITS_BSC_REPORT);
        createTab(DEVICE_IP_MANAGEMENT, isEditElement, DeviceManagementBscContainer.class);

        tabs.setWidthFull();
        this.tabsContainer.removeAll();
        this.tabsContainer.add(tabs);
    }
}
