package com.nettom.ace.ucmdb.ui.views.container.enodeb;

import com.nettom.ace.ucmdb.domain.model.view.network.InvLteCell;
import com.nettom.ace.ucmdb.ui.page.ne.CellAbstractPage;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(ENodeBDetailsView.class)
public class FourGCellNodeBPage extends CellAbstractPage<InvLteCell, String> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public FourGCellNodeBPage() {
		super(UcmdbServiceProvider.getInstance().getInvLteCellService());

	}
	@Override
	protected String getReportTabTitle() {
 		return "4G Cells";
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		if (reportTab == null)
			reportTab = openTab(getReportTabTitle(), FourGCellENodeBContainer.class, false, elementObjectId);
		buidTabBeforeEnter("New 4G Cell", "Edit ", FourGCellEditContainer.class, FourGCellEditContainer.class, event);

	}
}
