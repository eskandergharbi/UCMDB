package com.nettom.ace.ucmdb.ui.views.container.ethernetswitch;

import com.nettom.ace.ucmdb.domain.model.view.network.InvEthernetSwitch;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.gis.layers.EthernetSwitchLayerService;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.EthernetSwitchEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ETHERNET_SWITCH_PAGE_GENERAL, layout = EthernetSwitchDetailsView.class)
public class InvEthernetSwitchEditContainer extends ContentContainer<InvEthernetSwitch> {

	private static final long serialVersionUID = 1L;

	protected GisContext gmapBuilder;

	public InvEthernetSwitchEditContainer(GisContext builder,EthernetSwitchLayerService ethernetSwitchLayerService) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
 		setContent(new EthernetSwitchEditComponent(elementObjectId, gmapBuilder, queryParameters));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_ETHERNET_SWITCH);
	}
}
