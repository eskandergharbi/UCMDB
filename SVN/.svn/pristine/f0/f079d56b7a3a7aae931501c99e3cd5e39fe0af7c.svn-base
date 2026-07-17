package com.nettom.ace.ucmdb.ui.views.container.coaxcable;

import com.nettom.ace.ucmdb.domain.model.view.network.InvCoaxCable;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.gis.layers.CoaxCableLayerService;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.CoaxCableEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.COAX_CABLE_GENERAL, layout = CoaxCableDetailsView.class)
public class CoaxCableEditContainer extends ContentContainer<InvCoaxCable>{

	private static final long serialVersionUID = -5294311812575668032L;
	
	protected GisContext gmapBuilder; 
	
	public CoaxCableEditContainer(GisContext builder,CoaxCableLayerService coaxCableLayerService) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
 	 	setContent(new CoaxCableEditComponent(elementObjectId, gmapBuilder));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_COAX_CABLE);
	}
}
