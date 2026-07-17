package com.nettom.ace.ucmdb.ui.views.container.focable;

import com.nettom.ace.ucmdb.domain.model.view.network.InvFOCable;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.FOCableView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.FO_CABLE, layout = FoCablePage.class)
public class FoCableViewContainer extends ContentContainer<InvFOCable>{

	private static final long serialVersionUID = 3889144422862763393L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new FOCableView(UcmdbServices.getInstance().getInvFOCableService()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.FO_CABLE_SHOW_REPORT);
	}
}
