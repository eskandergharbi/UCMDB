package com.nettom.ace.ucmdb.ui.views.container.ranbs;

import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRanBsNode;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.gis.layers.RanBsLayerService;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.RanBsNodeEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.RANBS_GENERAL, layout = RanBsNodeDetailsView.class)
public class RanBsNodeEditContainer extends ContentContainer<InvRanBsNode> {

	private static final long serialVersionUID = -7173935316686209447L;

	protected GisContext gmapBuilder;

	public RanBsNodeEditContainer(GisContext builder, RanBsLayerService ranBsLayerService) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		QueryParameters queryParameters = event.getLocation().getQueryParameters();
		setContent(new RanBsNodeEditComponent(elementObjectId, gmapBuilder, queryParameters));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_RAN_BS);
	}
}
