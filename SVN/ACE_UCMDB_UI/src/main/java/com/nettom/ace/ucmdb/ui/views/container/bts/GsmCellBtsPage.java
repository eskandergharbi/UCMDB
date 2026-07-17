package com.nettom.ace.ucmdb.ui.views.container.bts;

import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmCell;
import com.nettom.ace.ucmdb.ui.page.ne.CellAbstractPage;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;
@ParentLayout(BtsDetailsView.class)
public class GsmCellBtsPage extends CellAbstractPage<GsmCell, String> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public GsmCellBtsPage() {
		super(UcmdbServiceProvider.getInstance().getGsmCellService());

	}
	@Override
	protected String getReportTabTitle() {
 		return "2G Cells";
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		if (reportTab == null)
			reportTab = openTab(getReportTabTitle(), GsmCellBtsContainer.class, false, elementObjectId);
		buidTabBeforeEnter("New 2G Cell", "Edit ", GsmCellEditContainer.class, GsmCellEditContainer.class, event);

	}
}
