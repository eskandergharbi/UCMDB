package com.nettom.ace.ucmdb.ui.views.container.twoglac;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLocationArea;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.GsmCellView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.TWOGLAC_GSM_CELL, layout = TwoGLacDetailsView.class)
public class GsmCellTwoGLacContainer extends ContentContainer<InvLocationArea> {

	private static final long serialVersionUID = 1L;

	protected GMapOverlay googleMapOverlay;

	public GsmCellTwoGLacContainer(GMapOverlay googleMapOverlay) {
		this.googleMapOverlay = googleMapOverlay;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new GsmCellView(UcmdbServices.getInstance().getInvGsmCellService(), elementObjectId, null, null,true));
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.TWOG_LAC_GSM_CELL_REPORT);
	}
}
