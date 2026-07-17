package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.CloudTechnology;
import com.nettom.ace.ucmdb.domain.service.view.InvVpnService;
import com.vaadin.flow.router.QueryParameters;

//@Route(value = AppRouteConstant.ROUTER_L2_VPN, layout = InventoryLayout.class)
public class L2VpnView extends VpnView {

	private static final long serialVersionUID = 1L;
	
	protected boolean l2Vpn;

	public L2VpnView(InvVpnService service, String elementId, CloudTechnology... cloudTechnology) {
		super(service, elementId, CloudTechnology.L2VPLS, CloudTechnology.L2VPWS);
	}
	
	public L2VpnView(InvVpnService service, String elementId, QueryParameters queryParameters,
			CloudTechnology... cloudTechnology) {
		super(service, elementId, queryParameters, CloudTechnology.L2VPLS, CloudTechnology.L2VPWS);
	}
}