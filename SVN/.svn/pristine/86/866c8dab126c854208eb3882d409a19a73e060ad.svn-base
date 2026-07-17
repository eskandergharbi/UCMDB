package com.nettom.ace.ucmdb.ui.views.container.mta;

import com.nettom.ace.ucmdb.domain.model.view.network.InvMultiTechnologyAccess;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.MultiTechnologyAccessView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvMultiTechnologyAccessPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.MTA, layout = InvMultiTechnologyAccessPage.class)
public class InvMtaViewContainer extends ContentContainer<InvMultiTechnologyAccess> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new MultiTechnologyAccessView(UcmdbServices.getInstance().getInvMultiTechnologyAccessService()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.MTA_SHOW_REPORT);
	}
}
