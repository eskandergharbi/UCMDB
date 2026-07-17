package com.nettom.ace.ucmdb.ui.views.container.bts;

import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.gis.layers.BtsLayerService;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.BtsEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.BTS_GENERAL, layout = BtsDetailsView.class)
public class BtsEditContainer extends ContentContainer<InvBts> {

	private static final long serialVersionUID = 1L;

	protected GisContext gmapBuilder;
	
	public BtsEditContainer(GisContext builder, BtsLayerService btsLayerService) {
		this.gmapBuilder=builder;
	}
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		QueryParameters queryParameters = event.getLocation().getQueryParameters();
		setContent(new BtsEditComponent(elementObjectId, gmapBuilder, queryParameters));
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_BTS);
	}
}
