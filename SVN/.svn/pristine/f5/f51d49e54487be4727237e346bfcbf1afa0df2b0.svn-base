package com.nettom.ace.ucmdb.ui.views.container.gnodeb;

import com.nettom.ace.ucmdb.domain.model.view.network.InvGNodeB;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.gis.layers.GNodeBLayerService;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.GNodeBEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.GNODEB_GENERAL, layout = GNodeBDetailsView.class)
public class InvGNodeBEditContainer extends ContentContainer<InvGNodeB> {

	private static final long serialVersionUID = 1L;

	protected GisContext gmapBuilder;

	public InvGNodeBEditContainer(GisContext builder,GNodeBLayerService gNodeBLayerService) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new GNodeBEditComponent(elementObjectId, gmapBuilder));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_GNODEB);
	}
}
