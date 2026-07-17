package com.nettom.ace.ucmdb.ui.views.container.msc;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMsc;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvMscPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvMscPage.class)
public class MscDetailsView extends AbstractTabComponent<InvMsc> {

    private static final long serialVersionUID = 1L;

    private static final String MSC_ASSET_HISTORY = getTranslation("ucmdb.view.msc.asset.history");

    public MscDetailsView(GMapOverlay googleMapOverlay) {
        super(UcmdbServices.getInstance().getInvMscService());
    }

    @Override
    protected void createTabs() {
        super.createTabs();

        createTab(ELEMENT, InvMscEditContainer.class, UcmdbActionConst.MSC_ELEMENT);
        createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationMscContainer.class,
                UcmdbActionConst.MSC_CUSTOMIZABLE_CONFIGURATION);
        createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkMscContainer.class,
                UcmdbActionConst.CONNECTION_ON_MSC);
        createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewMscContainer.class,
                UcmdbActionConst.INVENTORY_ON_MSC);
        createTab(IP_DATA, isEditElement, IpConfigurationMscContainer.class, UcmdbActionConst.IP_CONFIGURATION_ON_MSC);
        createTab(VLAN, isEditElement, VlanMscContainer.class, UcmdbActionConst.VLAN_ON_MSC);
        createTab(NETWORKING_TAB, isEditElement, NetworkingMscContainer.class, UcmdbActionConst.MSC_NETWORKING);
        createTab(DIMENSIONING_TAB, isEditElement, DimensioningMscContainer.class, UcmdbActionConst.MSC_DIMENSIONING);
        createTab(RAN_INTERFACES, isEditElement, RanInterfaceMscContainer.class, UcmdbActionConst.MSC_INTERFACES);
        createTab(DOCUMENT_MANAGEMENT, isEditElement, InvMscManageDocumentContainer.class,
                UcmdbActionConst.MSC_MANAGE_DOCUMENTS);
        createTab(MSC_ASSET_HISTORY, isEditElement, MscAssetHistoryContainer.class,
                UcmdbActionConst.MSC_ASSET_HISTORY);
        createTab(DEVICE_IP_MANAGEMENT, isEditElement, DeviceManagementMscContainer.class);

        this.tabsContainer.removeAll();
        this.tabsContainer.add(tabs);
    }
}