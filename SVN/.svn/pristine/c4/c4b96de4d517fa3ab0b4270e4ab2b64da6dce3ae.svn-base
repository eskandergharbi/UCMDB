package com.nettom.ace.ucmdb.ui.views.container.lambda;

import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaRoute;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.LambdaView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.LambdaRoutePage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.LAMBDA, layout = LambdaRoutePage.class)
public class InvLambdaViewContainer extends ContentContainer<InvLambdaRoute> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new LambdaView(UcmdbServices.getInstance().getInvLambdaRouteService()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.LAMBDA_SHOW_REPORT);
	}
}