package com.nettom.ace.ucmdb.ui.views.container.twograc;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRoutingArea;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.GsmCellView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.TWOGRAC_GSM_CELL, layout = TwoGRacDetailsView.class)
public class GsmCellTwoGRacContainer extends ContentContainer<InvRoutingArea> {

	private static final long serialVersionUID = 1L;
	
	protected GMapOverlay googleMapOverlay;

	public GsmCellTwoGRacContainer(GMapOverlay googleMapOverlay) {
		this.googleMapOverlay = googleMapOverlay;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new GsmCellView(UcmdbServices.getInstance().getInvGsmCellService(), null, elementObjectId, null,true));
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.TWOG_RAC_GSM_CELL_REPORT);
	}
}
