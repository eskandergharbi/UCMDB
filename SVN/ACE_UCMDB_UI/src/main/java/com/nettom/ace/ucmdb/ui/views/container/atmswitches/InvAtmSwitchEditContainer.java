package com.nettom.ace.ucmdb.ui.views.container.atmswitches;

import com.nettom.ace.ucmdb.domain.model.view.network.InvAtmSwitch;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.gis.layers.AtmSwitchLayerService;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.AtmSwitchEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ATM_SWITCH_GENERAL, layout = InvAtmSwitchDetailsView.class)
public class InvAtmSwitchEditContainer extends ContentContainer<InvAtmSwitch> {

	private static final long serialVersionUID = 1L;

	protected GisContext gmapBuilder;

	public InvAtmSwitchEditContainer(GisContext builder, AtmSwitchLayerService atmSwitchLayerService) {
		this.gmapBuilder = builder;

	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new AtmSwitchEditComponent(elementObjectId, gmapBuilder, queryParameters));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_ATM_SWITCH);
	}
}