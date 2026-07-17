package com.nettom.ace.ucmdb.ui.views.container.serviceinstanceinterface;

import com.nettom.ace.ucmdb.domain.model.view.network.InvServiceInstanceInterface;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.ServiceInstanceInterfaceView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvServiceInstanceInterfacePage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SERVICE_INSTANCE_INTERFACE_PAGE, layout = InvServiceInstanceInterfacePage.class)
public class InvServiceInstanceInterfaceViewContainer extends ContentContainer<InvServiceInstanceInterface> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new ServiceInstanceInterfaceView(UcmdbServices.getInstance().getInvServiceInstanceInterfaceService()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SERVICE_INSTANCE_INTERFACE_SHOW_REPORT);
	}
}