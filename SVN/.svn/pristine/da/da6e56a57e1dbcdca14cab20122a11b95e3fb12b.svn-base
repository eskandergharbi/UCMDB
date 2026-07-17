package com.nettom.ace.ucmdb.ui.views.container.xdslbox;

import com.nettom.ace.ucmdb.domain.model.view.network.InvXDSLBox;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.gis.layers.XdslBoxLayerService;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.XdslBoxEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.XDSL_BOX_PAGE_GENERAL, layout = XDSLBoxDetailsView.class)
public class InvXDSLBoxEditContainer extends ContentContainer<InvXDSLBox> {

	private static final long serialVersionUID = 1L;

	protected GisContext gmapBuilder;

	public InvXDSLBoxEditContainer(GisContext builder,XdslBoxLayerService xdslBoxLayerService) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
 		setContent(new XdslBoxEditComponent(elementObjectId, gmapBuilder, queryParameters));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_XDSL_BOX);
	}
}
