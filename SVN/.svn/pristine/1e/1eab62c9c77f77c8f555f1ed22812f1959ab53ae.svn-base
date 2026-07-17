package com.nettom.ace.ucmdb.ui.views.container.lambdaroute;

import org.springframework.beans.factory.annotation.Autowired;

import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaRouteHop;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.dataprovider.LambdaRouteHopDataProvider;
import com.nettom.ace.ucmdb.ui.explorer.views.LambdaRouteHopView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.LambdaRouteHopPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.LAMBDA_ROUTE_GENERAL, layout = LambdaRouteHopPage.class)
public class LambdaRouteHopViewContainer extends ContentContainer<InvLambdaRouteHop> {

	private static final long serialVersionUID = 1L;

	@Autowired
	LambdaRouteHopDataProvider dataProvider;
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new LambdaRouteHopView(elementObjectId,dataProvider));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.LAMBDA_ROUTE_SHOW_REPORT);
	}
}