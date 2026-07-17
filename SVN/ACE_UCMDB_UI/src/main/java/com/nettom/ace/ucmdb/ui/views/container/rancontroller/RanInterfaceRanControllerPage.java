package com.nettom.ace.ucmdb.ui.views.container.rancontroller;

import com.nettom.ace.ucmdb.domain.model.view.logical.InvRanInterface;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.RanInterfaceAbstractPage;
import com.nettom.ace.ucmdb.ui.views.container.ranbs.RanInterfaceEditRanBsNodeContainer;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(RanControllerDetailsView.class)
public class RanInterfaceRanControllerPage extends RanInterfaceAbstractPage<InvRanInterface, String> {

	/**
	 *
	 */
	private static final String RAN_INTERFACES = getTranslation("ucmdb.page.tab.ranInterfaces");

	private static final long serialVersionUID = 7715229359506988884L;

	public RanInterfaceRanControllerPage() {
		super(UcmdbServices.getInstance().getInvRanInterfaceService());
	}
 
	@Override
	protected String getReportTabTitle() {
		return RAN_INTERFACES;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		if (reportTab == null)
			reportTab = openTab(getReportTabTitle(), RanInterfaceRanControllerContainer.class, false, elementObjectId);

		buidTabBeforeEnter("New Ran Interface", "Edit ", RanInterfaceEditRanControllerContainer.class,
				RanInterfaceEditRanBsNodeContainer.class, event);
	}

}
