package com.nettom.ace.ucmdb.ui.views.container.nodeb;

import com.nettom.ace.ucmdb.domain.model.view.network.InvThreeGCell;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvThreeGCellPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;


@ParentLayout(InvThreeGCellPage.class)
public class ThreeGCellDetailsView extends AbstractTabComponent<InvThreeGCell>{

	private static final long serialVersionUID = -3396319208400394140L;

	public ThreeGCellDetailsView() {
		super(UcmdbServices.getInstance().getInvThreeGCellService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab("General", ThreeGCellEditContainer.class);
		createTab(DOCUMENT_MANAGEMENT,ThreegCellManageDocumentContainer.class);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}