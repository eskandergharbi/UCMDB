package com.nettom.ace.ucmdb.ui.views.container.fiberdistributionframe;

import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrameCabinet;
import com.nettom.ace.ucmdb.domain.service.view.InvFiberDistributionFrameCabinetService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.FiberDistributionFrameCabinetView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.FIBER_DISTRIBUTION_CABINET_CONFIGURE_ODF_CABINET, layout = FiberDistributionFrameDetailsView.class)
public class InvFiberDistributionFrameConfigureOdfCabinetContainer extends ContentContainer<InvFiberDistributionFrameCabinet>{

	private static final long serialVersionUID = -3842598079709153734L;

	private InvFiberDistributionFrameCabinetService cabinetService;
	private FiberDistributionFrameCabinetView view;
	
	public InvFiberDistributionFrameConfigureOdfCabinetContainer(InvFiberDistributionFrameCabinetService service) {
		this.cabinetService = service;
	}
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		view = new FiberDistributionFrameCabinetView(cabinetService,elementObjectId);
		add(view);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.FIBER_DISTRIBUTION_FRAME_CABINET);
	}
}
