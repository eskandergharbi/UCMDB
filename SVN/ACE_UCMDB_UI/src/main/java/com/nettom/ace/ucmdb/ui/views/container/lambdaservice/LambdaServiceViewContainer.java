package com.nettom.ace.ucmdb.ui.views.container.lambdaservice;

import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.LambdaServiceView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.LambdaServicePage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.LAMBDA_SERVICE, layout = LambdaServicePage.class)
public class LambdaServiceViewContainer extends ContentContainer<InvLambdaService> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new LambdaServiceView(UcmdbServices.getInstance().getInvLambdaServiceService()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.LAMBDA_SERVICE_SHOW_REPORT);
	}
}