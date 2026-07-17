package com.nettom.ace.ucmdb.ui.views.container.crlog;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.cr.view.InvCrLog;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.CRLOG_GENERAL, layout = CrLogDetailsView.class)
public class InvCrLogEditContainer extends ContentContainer<InvCrLog> {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected GMapOverlay googleMapOverlay;

	public InvCrLogEditContainer(GMapOverlay googleMapOverlay) {
		this.googleMapOverlay = googleMapOverlay;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
//		setContent(new TwoGLocationAreaEditComponent(elementObjectId, googleMapOverlay));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CR_LOG_SHOW_REPORT);
	}
}
