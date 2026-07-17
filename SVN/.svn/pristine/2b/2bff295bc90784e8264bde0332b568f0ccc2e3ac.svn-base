package com.nettom.ace.ucmdb.ui.views.container.transmissionlink;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLink;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.InvTransmissionLinkPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvTransmissionLinkPage.class)
public class TransmissionLinkDetailsView extends AbstractTabComponent<InvTransmissionLink> {

	private static final String PORT_ASSOCIATIONS = getTranslation("ucmdb.view.transmission.link.port.associations");
	private static final String TR_LINK_ASSET_HISTORY = getTranslation("ucmdb.view.tr.link.asset.history");

	private static final long serialVersionUID = 1L;
	
	public TransmissionLinkDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvTransmissionLinkService());
	}
	
	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, TransmissionLinkEditContainer.class, UcmdbActionConst.TRANSMISSION_LINK_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationTrLinkContainer.class, UcmdbActionConst.TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION);
		createTab(PORT_ASSOCIATIONS, isEditElement, PortAssociationsContainer.class, UcmdbActionConst.TRANSMISSION_LINK_PORT_ASSOCIATIONS);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, InvTransmissionLinkManageDocumentContainer.class, UcmdbActionConst.TRANSMISSION_LINK_MANAGE_DOCUMENTS);
		createTab(TR_LINK_FAILURE_IMPACT_ANALYSIS, isEditElement, TransmissionLinkFailureImpactAnalysis.class, UcmdbActionConst.FAILURE_IMPACT_ANALYSIS_ON_LINK);
		createTab(TR_LINK_ASSET_HISTORY, isEditElement, TransmissionLinkAssetHistoryContainer.class, UcmdbActionConst.TR_LINK_ASSET_HISTORY);
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
