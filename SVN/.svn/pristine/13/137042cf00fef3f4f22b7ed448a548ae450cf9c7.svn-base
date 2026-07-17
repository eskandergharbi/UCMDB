package com.nettom.ace.ucmdb.ui.views.container.coppercable;

import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperCable;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.CopperCableView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.COPPER_CABLE, layout = CopperCablePage.class)
public class CopperCableViewContainer extends ContentContainer<InvCopperCable>{
	
	private static final long serialVersionUID = 6731859054419618943L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CopperCableView(UcmdbServices.getInstance().getInvCopperCableService()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.COPPER_CABLE_SHOW_REPORT);
	}
}
