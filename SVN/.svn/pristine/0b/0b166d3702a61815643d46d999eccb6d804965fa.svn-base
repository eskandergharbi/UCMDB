package com.nettom.ace.ucmdb.ui.views.container.ont;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOnt;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvOntPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvOntPage.class)
public class OntDetailsView extends AbstractTabComponent<InvOnt> {

	private static final long serialVersionUID = 1L;
	private static final String ONT_ASSET_HISTORY = getTranslation("ucmdb.view.ont.asset.history");

	public OntDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvOntService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, InvOntEditContainer.class, UcmdbActionConst.ONT_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationOntContainer.class,
				UcmdbActionConst.ONT_CUSTOMIZABLE_CONFIGURATION);
		createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkOntContainer.class, UcmdbActionConst.ONT_CONNECTION);
		createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewOntContainer.class,
				UcmdbActionConst.ONT_INVENTORY);
		createTab(IP_DATA, isEditElement, IpConfigurationOntContainer.class, UcmdbActionConst.ONT_IP_CONFIGURATION);
		createTab(VLAN, isEditElement, VlanOntContainer.class, UcmdbActionConst.ONT_VLAN);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, OntManageDocumentContainer.class,
				UcmdbActionConst.MANAGE_DOCUMENTS_ON_ONT);
		createTab(LOGICAL_CONFIGURATION, isEditElement, OntOpenNEConfigurationPage.class,
				UcmdbActionConst.LOGICAL_CONFIGURATION_ON_ONT);
		createTab(ASSET_HISTORY, isEditElement, AssetTrackingAreaOntContainer.class,
				UcmdbActionConst.ASSET_TRACKING_AREA_ONT_REPORT);
		createTab(NE_FAILURE_IMPACT_ANALYSIS, isEditElement, OntFailureImpactAnalysisContainer.class,
				UcmdbActionConst.NE_FAILURE_IMPACT_ANALYSIS_ON_ONT);
		createTab(ONT_ASSET_HISTORY, isEditElement, OntAssetHistoryContainer.class,
				UcmdbActionConst.ONT_ASSET_HISTORY);
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
	
	public void selectTabByName(String name) {
	    tabs.getChildren()
	        .filter(component -> component instanceof com.vaadin.flow.component.tabs.Tab)
	        .map(component -> (com.vaadin.flow.component.tabs.Tab) component)
	        .filter(tab -> name.equalsIgnoreCase(tab.getLabel()))
	        .findFirst()
	        .ifPresent(tab -> tabs.setSelectedTab(tab));
	}
}
