package com.nettom.ace.ucmdb.ui.views.container.xdslsplitter;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvXDSLSplitter;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvXDSLSplitterPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvXDSLSplitterPage.class)
public class XDSLSplitterDetailsView extends AbstractTabComponent<InvXDSLSplitter> {

    private static final long serialVersionUID = 1L;

    private static final String XDSL_SPLITTER_ASSET_HISTORY = getTranslation("ucmdb.view.xdsl.splitter.asset.history");

    public XDSLSplitterDetailsView(GMapOverlay googleMapOverlay) {
        super(UcmdbServices.getInstance().getInvXDSLSplitterService());
    }

    @Override
    protected void createTabs() {
        super.createTabs();

        createTab(ELEMENT, InvXDSLSplitterEditContainer.class, UcmdbActionConst.XDSL_SPLITTER_ELEMENT);
        createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationXDSLSplitterContainer.class,
                UcmdbActionConst.XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION);
        createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkXDSLSplitterContainer.class,
                UcmdbActionConst.CONNECTION_ON_XDSL_SPLITTER);
        createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewXDSLSplitterContainer.class,
                UcmdbActionConst.INVENTORY_ON_XDSL_SPLITTER);
        createTab(IP_DATA, isEditElement, IpConfigurationXDSLSplitterContainer.class,
                UcmdbActionConst.IP_CONFIGURATION_ON_XDSL_SPLITTER);
        createTab(VLAN, isEditElement, VlanXDSLSplitterContainer.class, UcmdbActionConst.VLAN_ON_XDSL_SPLITTER);
        createTab(DOCUMENT_MANAGEMENT, isEditElement, InvXDSLSplitterManageDocumentContainer.class,
                UcmdbActionConst.MANAGE_DOCUMENTS_ON_XDSL_SPLITTER);
        createTab(NE_FAILURE_IMPACT_ANALYSIS, isEditElement, XdslSplitterFailureImpactAnalysisContainer.class,
                UcmdbActionConst.NE_FAILURE_IMPACT_ANALYSIS_ON_XDSL_SPLITTER);
        createTab(XDSL_SPLITTER_ASSET_HISTORY, isEditElement, XDSLSplitterAssetHistoryContainer.class,
                UcmdbActionConst.XDSL_SPLITTER_ASSET_HISTORY);

        this.tabsContainer.removeAll();
        this.tabsContainer.add(tabs);
    }
}
