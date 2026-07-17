package com.nettom.ace.ucmdb.ui.views.container.lambdaroute;

import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaRouteHop;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.lambda.LambdaRouteHopEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.LAMBDA_ROUTE_HOP_GENERAL, layout = InvLambdaRouteHopDetailsView.class)
public class InvLambdaRouteEditContainer extends ContentContainer<InvLambdaRouteHop> {

	private static final long serialVersionUID = 1L;

	protected GisContext gmapBuilder;

	public InvLambdaRouteEditContainer(GisContext builder) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new LambdaRouteHopEditComponent(elementObjectId, gmapBuilder));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_LAMBDA_ROUTE);
	}
}