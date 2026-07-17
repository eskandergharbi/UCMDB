package com.nettom.ace.ucmdb.ui.views.container.threegsac;

import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvServiceArea;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.ThreeGSacView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.container.threeglac.ThreeGLacDetailsView;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.THREEGLAC_SAC, layout = ThreeGLacDetailsView.class)
public class InvThreeGSacViewContainer extends ContentContainer<InvServiceArea> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new ThreeGSacView(UcmdbServices.getInstance().getInvServiceAreaService(), elementObjectId));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.THREEG_LAC_SAC);
	}
}