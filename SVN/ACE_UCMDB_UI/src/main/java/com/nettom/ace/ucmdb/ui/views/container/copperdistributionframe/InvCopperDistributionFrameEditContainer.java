package com.nettom.ace.ucmdb.ui.views.container.copperdistributionframe;

import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrame;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.gis.layers.CopperDistributionFrameLayerService;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.CopperDistributionFrameEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.COPPER_DISTRIBUTION_GENERAL, layout = CopperDistributionFrameDetailsView.class)
public class InvCopperDistributionFrameEditContainer extends ContentContainer<InvCopperDistributionFrame> {

	private static final long serialVersionUID = 1L;

	protected GisContext gmapBuilder;

	public InvCopperDistributionFrameEditContainer(GisContext builder,CopperDistributionFrameLayerService distributionFrameLayerService) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
 		setContent(new CopperDistributionFrameEditComponent(elementObjectId, gmapBuilder, queryParameters));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_COPPER_DISTRIBUTION_FRAME);
	}
}
