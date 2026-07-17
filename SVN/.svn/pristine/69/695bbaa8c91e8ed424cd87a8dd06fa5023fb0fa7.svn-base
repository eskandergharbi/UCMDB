package com.nettom.ace.ucmdb.ui.views.container.coppercable;

import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperCable;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.gis.layers.CopperCableLayerService;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.CopperCableEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.COPPER_CABLE_GENERAL, layout = CopperCableDetailsView.class)
public class CopperCableEditContainer extends ContentContainer<InvCopperCable>{
	
	private static final long serialVersionUID = -1080012044642379047L;

	protected GisContext gmapBuilder; 
	
	public CopperCableEditContainer(GisContext builder,CopperCableLayerService copperCableLayerService) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
 	 	setContent(new CopperCableEditComponent(elementObjectId, gmapBuilder));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_COPPER_CABLE);
	}
}
