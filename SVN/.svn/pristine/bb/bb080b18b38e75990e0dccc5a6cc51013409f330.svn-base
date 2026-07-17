package com.nettom.ace.ucmdb.ui.views.container.mss;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMss;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvMssPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvMssPage.class)
public class InvMssDetailsView extends AbstractTabComponent<InvMss> {

    private static final long serialVersionUID = 1L;

    private static final String MSS_ASSET_HISTORY = getTranslation("ucmdb.view.mss.asset.history");

    public InvMssDetailsView(GMapOverlay googleMapOverlay) {
        super(UcmdbServices.getInstance().getInvMssService());
    }

    @Override
    protected void createTabs() {
        super.createTabs();

        createTab(ELEMENT, InvMssEditContainer.class, UcmdbActionConst.MSS_ELEMENT);
        createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationMssContainer.class,
                UcmdbActionConst.MSS_CUSTOMIZABLE_CONFIGURATION);
        createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkMssContainer.class,
                UcmdbActionConst.CONNECTION_ON_MSS);
        createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewMssContainer.class,
                UcmdbActionConst.INVENTORY_ON_MSS);
        createTab(IP_DATA, isEditElement, IpConfigurationMssContainer.class, UcmdbActionConst.IP_CONFIGURATION_ON_MSS);
        createTab(VLAN, isEditElement, VlanMssContainer.class, UcmdbActionConst.VLAN_ON_MSS);
        createTab(NETWORKING_TAB, isEditElement, NetworkingMssContainer.class, UcmdbActionConst.MSS_NETWORKING);
        createTab(DIMENSIONING_TAB, isEditElement, DimensioningMssContainer.class, UcmdbActionConst.MSS_DIMENSIONING);
        createTab(RAN_INTERFACES, isEditElement, RanInterfaceMssContainer.class, UcmdbActionConst.MSS_INTERFACES);
        createTab(MISCELLANEOUS, isEditElement, MiscellaneousContainer.class, UcmdbActionConst.MSS_MISCELLANEOUS);
        createTab(DOCUMENT_MANAGEMENT, isEditElement, InvMssManageDocumentContainer.class,
                UcmdbActionConst.MSS_MANAGE_DOCUMENTS);
        createTab(MSS_ASSET_HISTORY, isEditElement, MssAssetHistoryContainer.class,
                UcmdbActionConst.MSS_ASSET_HISTORY);
        createTab(NE_FAILURE_IMPACT_ANALYSIS, isEditElement, MssFailureImpactAnalysisContainer.class,
                UcmdbActionConst.NE_FAILURE_IMPACT_ANALYSIS_ON_MSS);
        createTab(DEVICE_IP_MANAGEMENT, isEditElement, DeviceManagementMssContainer.class);

        this.tabsContainer.removeAll();
        this.tabsContainer.add(tabs);
    }
}