package com.nettom.ace.ucmdb.ui.views.container.vpn;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvVpn;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.VpnSiteEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.VPN_SITE, layout = VpnDetailsView.class)
public class InvVpnEditSiteContainer extends ContentContainer<InvVpn> {

	private static final long serialVersionUID = 1L;

	protected GMapOverlay googleMapOverlay;

	public InvVpnEditSiteContainer(GMapOverlay googleMapOverlay) {
		this.googleMapOverlay = googleMapOverlay;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new VpnSiteEditComponent(elementObjectId, googleMapOverlay));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_VPN_SITE_CONFIGURATION);
	}
}