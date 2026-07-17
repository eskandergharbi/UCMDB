package com.nettom.ace.ucmdb.ui.views.container.subinterface;

import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvSubInterface;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.SubInterfaceView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvSubInterfacePage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SUB_INTERFACE_PAGE, layout = InvSubInterfacePage.class)
public class InvSubInterfaceViewContainer extends ContentContainer<InvSubInterface> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new SubInterfaceView(UcmdbServices.getInstance().getInvSubInterfaceService()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SERVICE_INSTANCE_INTERFACE_SHOW_REPORT);
	}
}