package com.nettom.ace.ucmdb.ui.views.container.internallinks;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLink;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.InvInternalLinkPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvInternalLinkPage.class)
public class InternalLinkDetailsView extends AbstractTabComponent<InvTransmissionLink> {

	private static final String PORT_ASSOCIATIONS = getTranslation("ucmdb.view.transmission.link.port.associations");
	private static final String INTERNAL_LINK_ASSET_HISTORY = getTranslation("ucmdb.view.internal.link.asset.history");
	private static final long serialVersionUID = 1L;

	public InternalLinkDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvTransmissionLinkService());

	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, InvInternalLinkEditContainer.class, UcmdbActionConst.INTERNAL_LINK_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationInternalLinkContainer.class,
				UcmdbActionConst.INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION);
		createTab(PORT_ASSOCIATIONS, isEditElement, PortAssociationsInternalLinkContainer.class,
				UcmdbActionConst.INTERNAL_LINK_PORT_ASSOCIATIONS);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, InvTransmissionLinkManageDocumentContainer.class,
				UcmdbActionConst.MANAGE_DOCUMENTS_ON_INTERNAL_LINK);
		createTab(INTERNAL_LINK_ASSET_HISTORY, isEditElement, InternalLinkAssetHistoryContainer.class,
				UcmdbActionConst.INTERNAL_LINK_ASSET_HISTORY);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
