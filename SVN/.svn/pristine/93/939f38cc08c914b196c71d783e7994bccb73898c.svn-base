package com.nettom.ace.ucmdb.ui.views.container.coppercable;

import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperCable;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(CopperCablePage.class)
public class CopperCableDetailsView extends AbstractTabComponent<InvCopperCable> {

	private static final long serialVersionUID = 2261924507911288048L;
	private static final String COPPER_CABLE_ASSET_HISTORY = getTranslation("ucmdb.view.copper.cable.asset.history");
	
	public CopperCableDetailsView() {
		super(UcmdbServiceProvider.getInstance().getInvCopperCableService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, CopperCableEditContainer.class, UcmdbActionConst.COPPER_CABLE_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationCopperCableContainer.class,
				UcmdbActionConst.COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, InvCopperCableManageDocumentContainer.class,
				UcmdbActionConst.COPPER_CABLE_MANAGE_DOCUMENTS);
		createTab(COPPER_CABLE_ASSET_HISTORY, isEditElement, CopperCableAssetHistoryContainer.class,
				UcmdbActionConst.COPPER_CABLE_ASSET_HISTORY);
		tabs.setWidthFull();
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
