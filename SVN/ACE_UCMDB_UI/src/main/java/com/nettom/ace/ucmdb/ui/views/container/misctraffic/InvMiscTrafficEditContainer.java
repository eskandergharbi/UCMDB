package com.nettom.ace.ucmdb.ui.views.container.misctraffic;

import com.nettom.ace.ucmdb.domain.model.view.network.InvMiscTraffic;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.MiscTrafficEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.MISC_TRAFFIC_GENERAL, layout = InvMiscTrafficDetailsView.class)
public class InvMiscTrafficEditContainer extends ContentContainer<InvMiscTraffic> {

	private static final long serialVersionUID = 1424688374279812694L;

	protected GisContext gmapBuilder;

	public InvMiscTrafficEditContainer(GisContext builder) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
 		setContent(new MiscTrafficEditComponent(elementObjectId, gmapBuilder, queryParameters));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_IT_MISC_TRAFFIC);
	}
}
