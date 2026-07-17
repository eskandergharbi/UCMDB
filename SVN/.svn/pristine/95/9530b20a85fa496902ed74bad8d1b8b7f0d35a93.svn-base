package com.nettom.ace.ucmdb.ui.views.container.mta;

import com.nettom.ace.ucmdb.domain.model.view.network.InvMultiTechnologyAccess;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.gis.layers.MtaLayerService;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.MultiTechnologyAccessEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.MTA_GENERAL, layout = MtaDetailsView.class)
public class InvMtaEditContainer extends ContentContainer<InvMultiTechnologyAccess> {

	private static final long serialVersionUID = 1L;

	protected GisContext gmapBuilder;

	public InvMtaEditContainer(GisContext builder,MtaLayerService mtaLayerService) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
 		setContent(new MultiTechnologyAccessEditComponent(elementObjectId, gmapBuilder, queryParameters));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_MTA);
	}
}
