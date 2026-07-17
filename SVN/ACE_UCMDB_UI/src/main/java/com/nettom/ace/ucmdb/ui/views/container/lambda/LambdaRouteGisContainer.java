package com.nettom.ace.ucmdb.ui.views.container.lambda;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaRoute;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.lambda.LambdaRouteGisComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.LAMBDA_MAP, layout = LambdaRouteDetailsView.class)
public class LambdaRouteGisContainer extends ContentContainer<InvLambdaRoute> {

	private static final long serialVersionUID = 1L;

	private final GMapOverlay googleMapOverlay;

	public LambdaRouteGisContainer(@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		this.googleMapOverlay = googleMapOverlay;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new LambdaRouteGisComponent(elementObjectId, googleMapOverlay));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.LAMBDA_SHOW_REPORT);
	}
}
