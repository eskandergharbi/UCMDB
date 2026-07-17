package com.nettom.ace.ucmdb.ui.views.container.router;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.CloudTechnology;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.L2VpnView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvL2VpnPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ROUTER_VPN + "/" + AppRouteConstant.ROUTER_L2_VPN, layout = InvL2VpnPage.class)
public class InvRouterL2VpnEditContainer extends ContentContainer<Vpn> {

	private static final long serialVersionUID = 1L;

	protected GMapOverlay googleMapOverlay;

	public InvRouterL2VpnEditContainer(GMapOverlay googleMapOverlay) {
		this.googleMapOverlay = googleMapOverlay;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		QueryParameters param = new QueryParameters(queryParameters);
		setContent(new L2VpnView(UcmdbServiceProvider.getInstance().getInvVpnService(), elementObjectId,
				param, CloudTechnology.L2VPLS, CloudTechnology.L2VPWS));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_VPN);
	}
}