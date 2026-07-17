package com.nettom.ace.ucmdb.ui.views.container.ethernetswitch;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvEthernetSwitch;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.LightPhysicalConfigurationView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ETHERNET_SWITCH_PAGE_PHYSICAL, layout = EthernetSwitchDetailsView.class)
public class PhysicalConfigurationViewEthernetSwitchContainer extends ContentContainer<InvEthernetSwitch> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);

		setContent(new LightPhysicalConfigurationView(UcmdbServices.getInstance().getInvLightPhysicalConfigurationService(),
				PossibleNodeType.EthernetSwitch, elementObjectId));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.INVENTORY_ON_ETHERNET_SWITCH);
	}
}
