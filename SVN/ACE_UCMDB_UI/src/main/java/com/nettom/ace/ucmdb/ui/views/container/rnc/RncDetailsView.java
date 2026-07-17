package com.nettom.ace.ucmdb.ui.views.container.rnc;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvRncPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvRncPage.class)
public class RncDetailsView extends AbstractTabComponent<InvRnc> {

    private static final long serialVersionUID = -4719141350068783819L;

    private static final String RNC_ASSET_HISTORY = getTranslation("ucmdb.view.rnc.asset.history");

    public RncDetailsView(GMapOverlay googleMapOverlay) {
        super(UcmdbServices.getInstance().getInvRncService());
    }

    @Override
    protected void createTabs() {
        tabs = new Tabs();

        createTab(ELEMENT, RncEditContainer.class, UcmdbActionConst.RNC_ELEMENT);
        createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkRncContainer.class,
                UcmdbActionConst.CONNECTION_ON_RNC);
        createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationRncContainer.class,
                UcmdbActionConst.RNC_CUSTOMIZABLE_CONFIGURATION);
        createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationRncContainer.class,
                UcmdbActionConst.INVENTORY_ON_RNC);
        createTab(IP_DATA, isEditElement, IpConfigurationRncContainer.class, UcmdbActionConst.IP_CONFIGURATION_ON_RNC);
        createTab(VLAN, isEditElement, VlanRncContainer.class, UcmdbActionConst.VLAN_ON_RNC);
        createTab(NETWORKING_TAB, isEditElement, NetworkingRncContainer.class, UcmdbActionConst.RNC_NETWORKING);
        createTab(DIMENSIONING_TAB, isEditElement, DimensioningRncContainer.class, UcmdbActionConst.RNC_DIMENSIONING);
        createTab(RAN_INTERFACES, isEditElement, RanInterfaceRncContainer.class, UcmdbActionConst.RNC_INTERFACES);
        createTab(DOCUMENT_MANAGEMENT, isEditElement, RncManageDocumentContainer.class,
                UcmdbActionConst.RNC_MANAGE_DOCUMENTS);
        createTab(RNC_ASSET_HISTORY, isEditElement, RncAssetHistoryContainer.class,
                UcmdbActionConst.RNC_ASSET_HISTORY);
        createTab(ASSIGNED_CIRCUIT, isEditElement, ShowAssignedCircuitRncContainer.class,
                UcmdbActionConst.SHOW_ASSIGNED_CIRCUITS_RNC_REPORT);
        createTab(NE_FAILURE_IMPACT_ANALYSIS, isEditElement, RncFailureImpactAnalysisContainer.class,
                UcmdbActionConst.NE_FAILURE_IMPACT_ANALYSIS_ON_RNC);
        createTab(DEVICE_IP_MANAGEMENT, isEditElement, DeviceManagementRncContainer.class);

        this.tabsContainer.removeAll();
        this.tabsContainer.add(tabs);
    }

}
