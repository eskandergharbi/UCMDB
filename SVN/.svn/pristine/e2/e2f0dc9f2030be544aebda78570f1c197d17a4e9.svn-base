package com.nettom.ace.ucmdb.ui.views.container.opticalsplitter;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOpticalSplitter;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvOpticalSplitterPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvOpticalSplitterPage.class)
public class OpticalSplitterDetailsView extends AbstractTabComponent<InvOpticalSplitter> {

	private static final long serialVersionUID = 1L;

	public OpticalSplitterDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvOpticalSplitterService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, InvOpticalSplitterEditContainer.class, UcmdbActionConst.OPTICAL_SPLITTER_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationOpticalSplitterContainer.class,
				UcmdbActionConst.OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION);
		createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkOpticalSplitterContainer.class,
				UcmdbActionConst.OPTICAL_SPLITTER_CONNECTION);
		createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewOpticalSplitterContainer.class,
				UcmdbActionConst.OPTICAL_SPLITTER_INVENTORY);
		createTab(IP_DATA, isEditElement, IpConfigurationOpticalSplitterContainer.class,
				UcmdbActionConst.OPTICAL_SPLITTER_IP_CONFIGURATION);
		createTab(VLAN, isEditElement, VlanOpticalSplitterContainer.class, UcmdbActionConst.OPTICAL_SPLITTER_VLAN);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, InvOpticalSplitterManageDocumentContainer.class,
				UcmdbActionConst.MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER);
		createTab(NE_FAILURE_IMPACT_ANALYSIS, isEditElement, OpticalSplitterFailureImpactAnalysisContainer.class,
				UcmdbActionConst.NE_FAILURE_IMPACT_ANALYSIS_ON_OPTICAL_SPLITTER);
	
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}