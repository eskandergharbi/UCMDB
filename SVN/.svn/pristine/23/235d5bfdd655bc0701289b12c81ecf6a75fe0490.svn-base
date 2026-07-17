package com.nettom.ace.ucmdb.ui.views.container.threegura;

import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRegistrationArea;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.ThreeGUraView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.container.threegrac.ThreeGRacDetailsView;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.THREEGRAC_SAC, layout = ThreeGRacDetailsView.class)
public class InvThreeGUraViewContainer extends ContentContainer<InvRegistrationArea> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new ThreeGUraView(UcmdbServices.getInstance().getInvRegistrationAreaService(), elementObjectId));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.THREEG_RAC_URA);
	}
}