package com.nettom.ace.ucmdb.ui.views.container.rancontroller;

import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvSRanController;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.SRanControllerView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvSRanControllerPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.RANCONTROLLER, layout = InvSRanControllerPage.class)
public class InvRanControllerViewContainer extends ContentContainer<InvSRanController> {

	private static final long serialVersionUID = 2265147319344580828L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new SRanControllerView(UcmdbServices.getInstance().getInvSRanControllerService()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.RAN_CONTROLLER_SHOW_REPORT);
	}
}
