package com.nettom.ace.ucmdb.ui.views.container.ipclocks;

import com.nettom.ace.ucmdb.domain.model.view.network.InvIpclk;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.gis.layers.IpclkLayerService;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.IpclkEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.IP_CLOCKS_GENERAL, layout = InvIpclkDetailsView.class)
public class InvIpclkEditContainer extends ContentContainer<InvIpclk> {

	private static final long serialVersionUID = 1L;

	protected GisContext gmapBuilder;

	public InvIpclkEditContainer(GisContext builder,IpclkLayerService ipclkLayerService) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		QueryParameters queryParameters = event.getLocation().getQueryParameters();
		setContent(new IpclkEditComponent(elementObjectId, gmapBuilder, queryParameters));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_IPCLK);
	}
}