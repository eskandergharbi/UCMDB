package com.nettom.ace.ucmdb.ui.views.container.fiberdistributionframe;

import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrameCabinet;
import com.nettom.ace.ucmdb.ui.explorer.views.OdfPortView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.FIBER_DISTRIBUTION_PAGE_CONFIGURE_ODF_PORT, layout = FiberDistributionFrameDetailsView.class)
public class InvFiberDistributionFrameConfigureOdfPortContainer extends ContentContainer<InvFiberDistributionFrameCabinet> {

	private static final long serialVersionUID = -1913647826688366741L;
	
	private OdfPortView view;
	
	public InvFiberDistributionFrameConfigureOdfPortContainer() {
	}
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		view = new OdfPortView(elementObjectId);
		setContent(view);
	}
}
