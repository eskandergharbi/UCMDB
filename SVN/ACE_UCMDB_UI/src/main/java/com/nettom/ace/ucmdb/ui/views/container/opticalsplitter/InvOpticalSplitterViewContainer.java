package com.nettom.ace.ucmdb.ui.views.container.opticalsplitter;

import com.nettom.ace.ucmdb.domain.model.view.network.InvOpticalSplitter;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.OpticalSplitterView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvOpticalSplitterPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.OPTICAL_SPLITTER, layout = InvOpticalSplitterPage.class)
public class InvOpticalSplitterViewContainer extends ContentContainer<InvOpticalSplitter> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new OpticalSplitterView(UcmdbServices.getInstance().getInvOpticalSplitterService()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.OPTICAL_SPLITTER_SHOW_REPORT);
	}
}
