package com.nettom.ace.ucmdb.ui.views.container.opticalsplitter;

import com.nettom.ace.ucmdb.domain.model.view.network.InvOpticalSplitter;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.gis.layers.OpticalSplitterLayerService;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.OpticalSplitterEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.OPTICAL_SPLITTER_PAGE_GENERAL, layout = OpticalSplitterDetailsView.class)
public class InvOpticalSplitterEditContainer extends ContentContainer<InvOpticalSplitter> {

	private static final long serialVersionUID = 1L;

	protected GisContext gmapBuilder;

	public InvOpticalSplitterEditContainer(GisContext builder,OpticalSplitterLayerService opticalSplitterLayerService) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
 		setContent(new OpticalSplitterEditComponent(elementObjectId, gmapBuilder, queryParameters));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_OPTICAL_SPLITTER);
	}
}