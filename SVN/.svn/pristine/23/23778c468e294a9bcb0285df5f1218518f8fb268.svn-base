package com.nettom.ace.ucmdb.ui.views.container.ospathways;

import com.nettom.ace.ucmdb.domain.model.view.network.InvOspPathway;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.gis.layers.OspPathwayLayerService;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.OspPathwaysEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.OSP_PATHWAY_PAGE_GENERAL, layout = OspPathwaysDetailsView.class)
public class OspPathwaysEditContainer extends ContentContainer<InvOspPathway> {

	private static final long serialVersionUID = 9086699749773114586L;

	protected GisContext gmapBuilder;

	public OspPathwaysEditContainer(GisContext builder,OspPathwayLayerService ospPathwayLayerService) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new OspPathwaysEditComponent(elementObjectId, gmapBuilder, queryParameters));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_OSP_PATHWAY);
	}
}
