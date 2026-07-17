package com.nettom.ace.ucmdb.ui.views.container.mgw;

import com.nettom.ace.ucmdb.domain.model.view.network.InvMgw;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.gis.layers.MgwLayerService;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.MgwEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.MGW_GENERAL, layout = MgwDetailsView.class)
public class InvMgwEditContainer extends ContentContainer<InvMgw> {

	private static final long serialVersionUID = 1L;

	protected GisContext gmapBuilder;
	
	public InvMgwEditContainer(GisContext builder, MgwLayerService mgwLayerService) {
		this.gmapBuilder=builder;
	}
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		QueryParameters queryParameters = event.getLocation().getQueryParameters();
		setContent(new MgwEditComponent(elementObjectId, gmapBuilder, queryParameters));
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_MGW);
	}
}