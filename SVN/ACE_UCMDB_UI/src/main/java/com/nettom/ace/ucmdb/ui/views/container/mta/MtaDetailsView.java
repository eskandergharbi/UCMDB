package com.nettom.ace.ucmdb.ui.views.container.mta;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMultiTechnologyAccess;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvMultiTechnologyAccessPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvMultiTechnologyAccessPage.class)
public class MtaDetailsView extends AbstractTabComponent<InvMultiTechnologyAccess> {

    private static final long serialVersionUID = 1L;

    private static final String ROUTING = getTranslation("ucmdb.view.router.edit.routing");
    
    private static final String MTA_ASSET_HISTORY = getTranslation("ucmdb.view.mta.asset.history");

    public MtaDetailsView(GMapOverlay googleMapOverlay) {
        super(UcmdbServices.getInstance().getInvMultiTechnologyAccessService());
    }

    @Override
    protected void createTabs() {
        super.createTabs();

        createTab(ELEMENT, InvMtaEditContainer.class, UcmdbActionConst.MTA_ELEMENT);
        createTab(CUSTOMIZABLE_CONFIGURATION,isEditElement,InvAdditionalInformationMtaContainer.class, UcmdbActionConst.MTA_CUSTOMIZABLE_CONFIGURATION);
        createTab(CONNECTED_TRANSMISSION,isEditElement,InvTrLinkMtaContainer.class, UcmdbActionConst.CONNECTION_ON_MTA);
        createTab(PHYSICAL_CONFIGURATION,isEditElement, PhysicalConfigurationViewMtaContainer.class, UcmdbActionConst.INVENTORY_ON_MTA);
        createTab(IP_DATA,isEditElement,IpConfigurationMtaContainer.class, UcmdbActionConst.IP_CONFIGURATION_ON_MTA);
        createTab(VLAN,isEditElement,VlanMtaContainer.class, UcmdbActionConst.VLAN_ON_MTA);
        createTab(NE_ASSOCIATION,isEditElement,NeAssociationMtaContainer.class, UcmdbActionConst.MTA_NE_ASSOCIATION);
        createTab(DOCUMENT_MANAGEMENT, isEditElement, InvMtaManageDocumentContainer.class, UcmdbActionConst.MTA_MANAGE_DOCUMENTS);
        createTab(ROUTING, isEditElement, MtaRoutingContainer.class);
        createTab(MTA_ASSET_HISTORY, isEditElement, MtaAssetHistoryContainer.class,
                  UcmdbActionConst.MTA_ASSET_HISTORY);
        createTab(LOGICAL_CONFIGURATION, isEditElement, MtaOpenNEConfigurationPage.class, UcmdbActionConst.LOGICAL_CONFIGURATION_ON_MTA);
        createTab(NE_FAILURE_IMPACT_ANALYSIS, isEditElement, MtaFailureImpactAnalysisContainer.class, UcmdbActionConst.NE_FAILURE_IMPACT_ANALYSIS_ON_MTA);
        this.tabsContainer.removeAll();
        this.tabsContainer.add(tabs);
    }
	
	/*@Override
    public void beforeEnter(BeforeEnterEvent event) {
		String path = event.getLocation().getPath();
        if (path.matches(".*multi-technology-access-page/logical-configuration($|/.*)")) {
            selectTabByName(LOGICAL_CONFIGURATION);
        }
        super.beforeEnter(event);
    }
	*/
	public void selectTabByName(String name) {
	    tabs.getChildren()
	        .filter(component -> component instanceof com.vaadin.flow.component.tabs.Tab)
	        .map(component -> (com.vaadin.flow.component.tabs.Tab) component)
	        .filter(tab -> name.equalsIgnoreCase(tab.getLabel()))
	        .findFirst()
	        .ifPresent(tab -> tabs.setSelectedTab(tab));
	}


}
