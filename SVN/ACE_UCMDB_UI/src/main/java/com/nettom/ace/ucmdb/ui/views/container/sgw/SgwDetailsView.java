package com.nettom.ace.ucmdb.ui.views.container.sgw;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgw;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvSgwPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvSgwPage.class)
public class SgwDetailsView extends AbstractTabComponent<InvSgw> {

    private static final long serialVersionUID = 5885654650181359405L;

    private static final String SGW_ASSET_HISTORY = getTranslation("ucmdb.view.sgw.asset.history");

    public SgwDetailsView(GMapOverlay googleMapOverlay) {
        super(UcmdbServices.getInstance().getInvSgwService());
    }

    @Override
    protected void createTabs() {
        super.createTabs();

        createTab(ELEMENT, SgwEditContainer.class, UcmdbActionConst.SGW_ELEMENT);
        createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationSgwContainer.class,
                UcmdbActionConst.SGW_CUSTOMIZABLE_CONFIGURATION);
        createTab(VLAN, isEditElement, VlanSgwContainer.class, UcmdbActionConst.VLAN_ON_SGW);
        createTab(RAN_INTERFACES, isEditElement, RanInterfaceSgwContainer.class, UcmdbActionConst.SGW_INTERFACES);
        createTab(IP_DATA, isEditElement, IpConfigurationSgwContainer.class, UcmdbActionConst.IP_CONFIGURATION_ON_SGW);
        createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationSgwContainer.class,
                UcmdbActionConst.INVENTORY_ON_SGW);
        createTab(NETWORKING_TAB, isEditElement, NetworkingSgwContainer.class, UcmdbActionConst.SGW_NETWORKING);
        createTab(DIMENSIONING_TAB, isEditElement, DimensioningSgwContainer.class, UcmdbActionConst.SGW_DIMENSIONING);
        createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkSgwContainer.class,
                UcmdbActionConst.CONNECTION_ON_SGW);
        createTab(DOCUMENT_MANAGEMENT, isEditElement, InvSgwManageDocumentContainer.class,
                UcmdbActionConst.SGW_MANAGE_DOCUMENTS);
        createTab(SGW_ASSET_HISTORY, isEditElement, SgwAssetHistoryContainer.class,
                UcmdbActionConst.SGW_ASSET_HISTORY);
        createTab(NE_FAILURE_IMPACT_ANALYSIS, isEditElement, SgwFailureImpactAnalysisContainer.class,
                UcmdbActionConst.NE_FAILURE_IMPACT_ANALYSIS_ON_SGW);
        createTab(DEVICE_IP_MANAGEMENT, isEditElement, DeviceManagementSgwContainer.class);
        
        this.tabsContainer.removeAll();
        this.tabsContainer.add(tabs);
    }
}
