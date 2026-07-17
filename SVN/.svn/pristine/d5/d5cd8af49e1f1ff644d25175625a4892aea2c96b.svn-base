package com.nettom.ace.ucmdb.ui.views.container.sgsn;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgsn;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvSgsnPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvSgsnPage.class)
public class InvSgsnDetailsView extends AbstractTabComponent<InvSgsn> {

    private static final long serialVersionUID = 1L;

    private static final String SGSN_ASSET_HISTORY = getTranslation("ucmdb.view.sgsn.asset.history");

    public InvSgsnDetailsView(GMapOverlay googleMapOverlay) {
        super(UcmdbServices.getInstance().getInvSgsnService());
    }

    @Override
    protected void createTabs() {
        super.createTabs();

        createTab(ELEMENT, InvSgsnEditContainer.class, UcmdbActionConst.SGSN_ELEMENT);
        createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationSgsnContainer.class,
                UcmdbActionConst.SGSN_CUSTOMIZABLE_CONFIGURATION);
        createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkSgsnContainer.class,
                UcmdbActionConst.CONNECTION_ON_SGSN);
        createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewSgsnContainer.class,
                UcmdbActionConst.INVENTORY_ON_SGSN);
        createTab(IP_DATA, isEditElement, IpConfigurationSgsnContainer.class,
                UcmdbActionConst.IP_CONFIGURATION_ON_SGSN);
        createTab(VLAN, isEditElement, VlanSgsnContainer.class, UcmdbActionConst.VLAN_ON_SGSN);
        createTab(NETWORKING_TAB, isEditElement, NetworkingSgsnContainer.class, UcmdbActionConst.SGSN_NETWORKING);
        createTab(DIMENSIONING_TAB, isEditElement, DimensioningSgsnContainer.class, UcmdbActionConst.SGSN_DIMENSIONING);
        createTab(RAN_INTERFACES, isEditElement, RanInterfaceSgsnContainer.class, UcmdbActionConst.SGSN_INTERFACES);
        createTab(DOCUMENT_MANAGEMENT, isEditElement, InvSgsnManageDocumentContainer.class,
                UcmdbActionConst.SGSN_MANAGE_DOCUMENTS);
        createTab(SGSN_ASSET_HISTORY, isEditElement, SgsnAssetHistoryContainer.class,
                UcmdbActionConst.SGSN_ASSET_HISTORY);
        createTab(NE_FAILURE_IMPACT_ANALYSIS, isEditElement, SgsnFailureImpactAnalysisContainer.class,
                UcmdbActionConst.NE_FAILURE_IMPACT_ANALYSIS_ON_SGSN);
        createTab(DEVICE_IP_MANAGEMENT, isEditElement, DeviceManagementSgsnContainer.class);

        this.tabsContainer.removeAll();
        this.tabsContainer.add(tabs);
    }
}