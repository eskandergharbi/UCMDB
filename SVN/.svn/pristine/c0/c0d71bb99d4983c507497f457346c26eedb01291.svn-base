package com.nettom.ace.ucmdb.ui.views.container.bts;

import com.nettom.ace.ucmdb.domain.model.view.network.InvGsmCell;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(GsmCellBtsPage.class)
public class GsmCellDetailsView extends AbstractTabComponent<InvGsmCell>{

	private static final long serialVersionUID = -3396319208400394140L;

	public GsmCellDetailsView() {
		super(UcmdbServices.getInstance().getInvGsmCellService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab("General", GsmCellEditContainer.class);
		createTab(DOCUMENT_MANAGEMENT,GsmCellManageDocumentContainer.class);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
