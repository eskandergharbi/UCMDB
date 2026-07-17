package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.CloudTechnology;
import com.nettom.ace.ucmdb.domain.service.view.InvVpnService;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ROUTER_L3_VPN, layout = InventoryLayout.class)
public class L3VpnView extends VpnView {

	private static final long serialVersionUID = 1L;

	public L3VpnView(InvVpnService service, String elementId, CloudTechnology cloudTechnology) {
		super(service, elementId, CloudTechnology.L3VPN);
	}
	
	public L3VpnView(InvVpnService service, String elementId, QueryParameters queryParameters,
			CloudTechnology cloudTechnology) {
		super(service, elementId, queryParameters, CloudTechnology.L3VPN);
	}
}