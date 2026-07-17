package com.nettom.ace.ucmdb.ui.views.container.mgw;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMgw;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvMgwPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvMgwPage.class)
public class MgwDetailsView extends AbstractTabComponent<InvMgw> {

    private static final long serialVersionUID = 1L;

    private static final String MGW_ASSET_HISTORY = getTranslation("ucmdb.view.mgw.asset.history");

    public MgwDetailsView(GMapOverlay googleMapOverlay) {
        super(UcmdbServices.getInstance().getInvMgwService());
    }

    @Override
    protected void createTabs() {
        super.createTabs();

        createTab(ELEMENT, InvMgwEditContainer.class, UcmdbActionConst.MGW_ELEMENT);
        createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationMgwContainer.class,
                UcmdbActionConst.MGW_CUSTOMIZABLE_CONFIGURATION);
        createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkMgwContainer.class,
                UcmdbActionConst.CONNECTION_ON_MGW);
        createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewMgwContainer.class,
                UcmdbActionConst.INVENTORY_ON_MGW);
        createTab(IP_DATA, isEditElement, IpConfigurationMgwContainer.class, UcmdbActionConst.IP_CONFIGURATION_ON_MGW);
        createTab(VLAN, isEditElement, VlanMgwContainer.class, UcmdbActionConst.VLAN_ON_MGW);
        createTab(NETWORKING_TAB, isEditElement, NetworkingMgwContainer.class, UcmdbActionConst.MGW_NETWORKING);
        createTab(DIMENSIONING_TAB, isEditElement, DimensioningMgwContainer.class, UcmdbActionConst.MGW_DIMENSIONING);
        createTab(RAN_INTERFACES, isEditElement, RanInterfaceMgwContainer.class, UcmdbActionConst.MGW_INTERFACES);
        createTab(DOCUMENT_MANAGEMENT, isEditElement, InvMgwManageDocumentContainer.class,
                UcmdbActionConst.MGW_MANAGE_DOCUMENTS);
        createTab(MGW_ASSET_HISTORY, isEditElement, MgwAssetHistoryContainer.class,
                UcmdbActionConst.MGW_ASSET_HISTORY);
        createTab(NE_FAILURE_IMPACT_ANALYSIS, isEditElement, MgwFailureImpactAnalysisContainer.class,
                UcmdbActionConst.NE_FAILURE_IMPACT_ANALYSIS_ON_MGW);
        createTab(DEVICE_IP_MANAGEMENT, isEditElement, DeviceManagementMgwContainer.class);

        this.tabsContainer.removeAll();
        this.tabsContainer.add(tabs);
    }
}
