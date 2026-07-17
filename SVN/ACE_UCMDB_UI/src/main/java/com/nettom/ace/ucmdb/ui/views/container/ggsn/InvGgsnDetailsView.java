package com.nettom.ace.ucmdb.ui.views.container.ggsn;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGgsn;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvGgsnPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvGgsnPage.class)
public class InvGgsnDetailsView extends AbstractTabComponent<InvGgsn> {

    private static final long serialVersionUID = 1L;

    private static final String GGSN_ASSET_HISTORY = getTranslation("ucmdb.view.ggsn.asset.history");

    public InvGgsnDetailsView(GMapOverlay googleMapOverlay) {
        super(UcmdbServices.getInstance().getInvGgsnService());
    }

    @Override
    protected void createTabs() {
        super.createTabs();

        createTab(ELEMENT, InvGgsnEditContainer.class, UcmdbActionConst.GGSN_ELEMENT);
        createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationGgsnContainer.class,
                UcmdbActionConst.GGSN_CUSTOMIZABLE_CONFIGURATION);
        createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkGgsnContainer.class,
                UcmdbActionConst.CONNECTION_ON_GGSN);
        createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewGgsnContainer.class,
                UcmdbActionConst.INVENTORY_ON_GGSN);
        createTab(IP_DATA, isEditElement, IpConfigurationGgsnContainer.class,
                UcmdbActionConst.IP_CONFIGURATION_ON_GGSN);
        createTab(VLAN, isEditElement, VlanGgsnContainer.class, UcmdbActionConst.VLAN_ON_GGSN);
        createTab(NETWORKING_TAB, isEditElement, NetworkingGgsnContainer.class, UcmdbActionConst.GGSN_NETWORKING);
        createTab(DIMENSIONING_TAB, isEditElement, DimensioningGgsnContainer.class, UcmdbActionConst.GGSN_DIMENSIONING);
        createTab(RAN_INTERFACES, isEditElement, RanInterfaceGgsnContainer.class, UcmdbActionConst.GGSN_INTERFACES);
        createTab(DOCUMENT_MANAGEMENT, isEditElement, InvGgsnManageDocumentContainer.class,
                UcmdbActionConst.GGSN_MANAGE_DOCUMENTS);
        createTab(GGSN_ASSET_HISTORY, isEditElement, GgsnAssetHistoryContainer.class,
                UcmdbActionConst.GGSN_ASSET_HISTORY);
        createTab(NE_FAILURE_IMPACT_ANALYSIS, isEditElement, GgsnFailureImpactAnalysisContainer.class,
                UcmdbActionConst.NE_FAILURE_IMPACT_ANALYSIS_ON_GGSN);
        createTab(DEVICE_IP_MANAGEMENT, isEditElement, DeviceManagementGgsnContainer.class);

        this.tabsContainer.removeAll();
        this.tabsContainer.add(tabs);
    }
}
