package com.nettom.ace.ucmdb.ui.views.container.passivenode;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveElement;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.staticelement.PassiveCatalogPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(PassiveCatalogPage.class)
public class PassiveCatalogDetailsView extends AbstractTabComponent<InvPassiveElement> {

	private static final long serialVersionUID = -5185874317869322175L;

	public PassiveCatalogDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvPassiveElementService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, PassiveCatalogEditContainer.class, UcmdbActionConst.PASSIVE_CATALOG_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationPassiveCatalogContainer.class,
				UcmdbActionConst.PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, PassiveCatalogManageDocumentContainer.class,
				UcmdbActionConst.MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
