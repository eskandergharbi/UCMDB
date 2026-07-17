package com.nettom.ace.ucmdb.ui.views.container.xdslsplitter;

import com.nettom.ace.ucmdb.domain.model.view.network.InvXDSLSplitter;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.gis.layers.XdslSplitterLayerService;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.XDSLSplitterEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.XDSL_SPLITTER_PAGE_GENERAL, layout = XDSLSplitterDetailsView.class)
public class InvXDSLSplitterEditContainer extends ContentContainer<InvXDSLSplitter> {

	private static final long serialVersionUID = 1L;

	protected GisContext gmapBuilder;

	public InvXDSLSplitterEditContainer(GisContext builder,XdslSplitterLayerService xdslSplitterLayerService) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
 		setContent(new XDSLSplitterEditComponent(elementObjectId, gmapBuilder, queryParameters));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_XDSL_SPLITTER);
	}
}
