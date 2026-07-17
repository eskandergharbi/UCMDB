package com.nettom.ace.ucmdb.ui.views.container.fiberdistributionframe;

import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrameMagazine;
import com.nettom.ace.ucmdb.domain.service.view.InvFiberDistributionFrameMagazineService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.FiberDistributionFrameMagazineView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.FIBER_DISTRIBUTION_MAGAZINE_CONFIGURE_ODF_MAGAZINE, layout = FiberDistributionFrameDetailsView.class)
public class InvFiberDistributionFrameConfigureOdfMagazineContainer
		extends ContentContainer<InvFiberDistributionFrameMagazine> {

	private static final long serialVersionUID = -8956716937188265816L;

	private InvFiberDistributionFrameMagazineService magazineService;
	private FiberDistributionFrameMagazineView view;

	public InvFiberDistributionFrameConfigureOdfMagazineContainer(InvFiberDistributionFrameMagazineService service) {
		this.magazineService = service;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		view = new FiberDistributionFrameMagazineView(magazineService, elementObjectId);
		add(view);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.FIBER_DISTRIBUTION_FRAME_MAGAZINE_REPORT);
	}
}
