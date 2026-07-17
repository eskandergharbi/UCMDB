package com.nettom.ace.ucmdb.ui.views.container.fiberdistributionframe;

import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrame;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.gis.layers.FiberDistributionFrameLayerService;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.FiberDistributionFrameEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.FIBER_DISTRIBUTION_FRAME_GENERAL, layout = FiberDistributionFrameDetailsView.class)
public class InvFiberDistributionFrameEditContainer extends ContentContainer<InvFiberDistributionFrame> {

	private static final long serialVersionUID = 1L;

	protected GisContext gmapBuilder;

	public InvFiberDistributionFrameEditContainer(GisContext builder,FiberDistributionFrameLayerService fiberDistributionFrameLayerService) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
 		setContent(new FiberDistributionFrameEditComponent(elementObjectId, gmapBuilder, queryParameters));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_FIBER_DISTRIBUTION_FRAME);
	}
}
