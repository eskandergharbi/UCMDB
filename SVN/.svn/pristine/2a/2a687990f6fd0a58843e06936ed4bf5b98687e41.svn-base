package com.nettom.ace.ucmdb.ui.page.ne;

import com.nettom.ace.ucmdb.domain.model.view.network.InvThreeGCell;
import com.nettom.ace.ucmdb.ui.views.container.nodeb.NodeBDetailsView;
import com.nettom.ace.ucmdb.ui.views.container.nodeb.ThreeGCellEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.nodeb.ThreeGCellNodeBContainer;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(NodeBDetailsView.class)
public class InvThreeGCellPage extends CellAbstractPage<InvThreeGCell, String> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public InvThreeGCellPage() {
		super(UcmdbServiceProvider.getInstance().getInvThreeGCellService());

	}
	@Override
	protected String getReportTabTitle() {
 		return "3G Cells";
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		if (reportTab == null)
			reportTab = openTab(getReportTabTitle(), ThreeGCellNodeBContainer.class, false, elementObjectId);
		buidTabBeforeEnter("New 3G Cell", "Edit ", ThreeGCellEditContainer.class, ThreeGCellEditContainer.class, event);

	}
}