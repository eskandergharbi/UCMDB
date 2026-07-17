package com.nettom.ace.ucmdb.ui.views.container.router;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.CloudTechnology;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.VpnView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.router.BeforeEnterEvent;

//@Route(value = "vpn/l3-vpn", layout = InvL3VpnPage.class)
public class InvRouterL3VpnEditContainer extends ContentContainer<InvRouter> {

	private static final long serialVersionUID = 1L;

	protected GMapOverlay googleMapOverlay;

	public InvRouterL3VpnEditContainer(GMapOverlay googleMapOverlay) {
		this.googleMapOverlay = googleMapOverlay;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new VpnView(UcmdbServiceProvider.getInstance().getInvVpnService(), elementObjectId,
				CloudTechnology.L3VPN));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_VPN);
	}
}