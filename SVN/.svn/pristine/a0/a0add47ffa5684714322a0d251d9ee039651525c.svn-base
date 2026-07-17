package com.nettom.ace.ucmdb.ui.views.container.coaxcable;

import com.nettom.ace.ucmdb.domain.model.view.network.InvCoaxCable;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(CoaxCablePage.class)
public class CoaxCableDetailsView extends AbstractTabComponent<InvCoaxCable> {

	private static final String COAX_CABLE_ASSET_HISTORY = getTranslation("ucmdb.view.coax.cable.asset.history");
	private static final long serialVersionUID = -4507954237678417387L;

	public CoaxCableDetailsView() {
		super(UcmdbServiceProvider.getInstance().getInvCoaxCableService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, CoaxCableEditContainer.class, UcmdbActionConst.COAX_CABLE_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationCoaxCableContainer.class,
				UcmdbActionConst.COAX_CABLE_CUSTOMIZABLE_CONFIGURATION);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, InvCoaxCableManageDocumentContainer.class,
				UcmdbActionConst.COAX_CABLE_MANAGE_DOCUMENTS);
		createTab(COAX_CABLE_ASSET_HISTORY, isEditElement, CoaxCableAssetHistoryContainer.class,
				UcmdbActionConst.COAX_CABLE_ASSET_HISTORY);
		
		tabs.setWidthFull();
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
