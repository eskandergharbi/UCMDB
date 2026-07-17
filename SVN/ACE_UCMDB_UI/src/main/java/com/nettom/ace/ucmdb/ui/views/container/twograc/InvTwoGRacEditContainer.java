package com.nettom.ace.ucmdb.ui.views.container.twograc;

import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRoutingArea;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.TwoGRoutingAreaEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value =  AppRouteConstant.TWOGRAC_GENERAL, layout = TwoGRacDetailsView.class)
public class InvTwoGRacEditContainer extends ContentContainer<InvRoutingArea> {

	private static final long serialVersionUID = 1L;

	protected GisContext gmapBuilder;

	public InvTwoGRacEditContainer(GisContext builder) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new TwoGRoutingAreaEditComponent(elementObjectId, gmapBuilder));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_TWOG_RAC);
	}
}