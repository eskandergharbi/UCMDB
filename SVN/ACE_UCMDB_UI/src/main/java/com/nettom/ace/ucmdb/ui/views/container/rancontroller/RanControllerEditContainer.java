package com.nettom.ace.ucmdb.ui.views.container.rancontroller;

import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvSRanController;
import com.nettom.ace.ucmdb.domain.service.view.InvSRanControllerService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.SRanControllerEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.RANCONTROLLER_GENERAL, layout = RanControllerDetailsView.class)
public class RanControllerEditContainer extends ContentContainer<InvSRanController> {

	private static final long serialVersionUID = -4110723279199398246L;

	protected GisContext gmapBuilder;

	public RanControllerEditContainer(GisContext builder,
			InvSRanControllerService sRanControllerService) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		QueryParameters queryParameters = event.getLocation().getQueryParameters();
		setContent(new SRanControllerEditComponent(elementObjectId, gmapBuilder, queryParameters));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_RAN_CONTROLLER);
	}
}
