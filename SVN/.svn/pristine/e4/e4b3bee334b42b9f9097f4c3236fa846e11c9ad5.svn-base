package com.nettom.ace.ucmdb.ui.views.container.threeglac;

import com.nettom.ace.ucmdb.domain.model.view.network.InvLocationArea;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.ThreeGCellView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.THREEGLAC_THREEG_CELL, layout = ThreeGLacDetailsView.class)
public class ThreeGCellLocationAreaContainer extends ContentContainer<InvLocationArea> {

	private static final long serialVersionUID = 1L;

	public ThreeGCellLocationAreaContainer() {

	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(
				new ThreeGCellView(UcmdbServices.getInstance().getInvThreeGCellService(), elementObjectId, null, null,true));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.THREEG_LAC_THREEG_CELL);
	}
}
