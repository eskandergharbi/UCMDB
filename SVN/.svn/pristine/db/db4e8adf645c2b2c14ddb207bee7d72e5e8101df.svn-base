package com.nettom.ace.ucmdb.ui.views.container.misctraffic;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMiscTraffic;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvMiscTrafficPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvMiscTrafficPage.class)
public class InvMiscTrafficDetailsView extends AbstractTabComponent<InvMiscTraffic> {

    private static final long serialVersionUID = -8939420597234277051L;

    private static final String MISCTRAFFIC_ASSET_HISTORY = getTranslation("ucmdb.view.misctraffic.asset.history");

    public InvMiscTrafficDetailsView(GMapOverlay googleMapOverlay) {
        super(UcmdbServices.getInstance().getInvMiscTrafficService());
    }

    @Override
    protected void createTabs() {
        super.createTabs();

        createTab(ELEMENT, InvMiscTrafficEditContainer.class, UcmdbActionConst.IP_MISC_TRAFFIC_ELEMENT);
        createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationMiscTrafficContainer.class,
                UcmdbActionConst.IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION);
        createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkMiscTrafficContainer.class,
                UcmdbActionConst.CONNECTION_ON_IP_MISC_TRAFFIC);
        createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewMiscTrafficContainer.class,
                UcmdbActionConst.INVENTORY_ON_IP_MISC_TRAFFIC);
        createTab(IP_DATA, isEditElement, IpConfigurationMiscTrafficContainer.class,
                UcmdbActionConst.IP_CONFIGURATION_ON_IP_MISC_TRAFFIC);
        createTab(VLAN, isEditElement, VlanMiscTrafficContainer.class, UcmdbActionConst.VLAN_ON_IP_MISC_TRAFFIC);
        createTab(DOCUMENT_MANAGEMENT, isEditElement, InvMiscTrafficManageDocumentContainer.class,
                UcmdbActionConst.MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC);
        createTab(MISCTRAFFIC_ASSET_HISTORY, isEditElement, MiscTrafficAssetHistoryContainer.class,
                UcmdbActionConst.MISCTRAFFIC_ASSET_HISTORY);
        createTab(ASSIGNED_CIRCUIT, isEditElement, ShowAssignedCircuitMiscTrafficContainer.class,
                UcmdbActionConst.SHOW_ASSIGNEE_CIRCUITS_MISC_TRAFFIC_REPORT);

        this.tabsContainer.removeAll();
        this.tabsContainer.add(tabs);
    }
}
