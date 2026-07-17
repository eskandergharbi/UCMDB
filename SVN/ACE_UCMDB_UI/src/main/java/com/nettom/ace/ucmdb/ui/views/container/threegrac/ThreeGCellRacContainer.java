package com.nettom.ace.ucmdb.ui.views.container.threegrac;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRoutingArea;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.ThreeGCellView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.THREEGRAC_THREEG_CELL, layout = ThreeGRacDetailsView.class)
public class ThreeGCellRacContainer extends ContentContainer<InvRoutingArea> {

	private static final long serialVersionUID = 1L;

	protected GMapOverlay googleMapOverlay;

	public ThreeGCellRacContainer(GMapOverlay googleMapOverlay) {
		this.googleMapOverlay = googleMapOverlay;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(
				new ThreeGCellView(UcmdbServices.getInstance().getInvThreeGCellService(), null, elementObjectId, null,true));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.THREEG_RAC_THREEG_CELL);
	}
}
