package com.nettom.ace.ucmdb.ui.views.container.ethernetswitch;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.DeviceManagementView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = "ethernet-switch/ip-settings", layout = EthernetSwitchDetailsView.class)
public class DeviceManagementEthernetSwitchContainer extends ContentContainer<InvBsc> {

	private static final long serialVersionUID = -5028748291697214137L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);

		setContent(new DeviceManagementView(UcmdbServices.getInstance().getInvLogicalInterfaceService(),
				PossibleNodeType.EthernetSwitch, elementObjectId));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CONNECTION_ON_ETHERNET_SWITCH);
	}
}
