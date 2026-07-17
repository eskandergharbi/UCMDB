package com.nettom.ace.ucmdb.ui.views.container.router;

import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.CellContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.VpnEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ROUTER_VPN + "/general", layout = RouterVpnPage.class)
public class RouterVpnEditContainer extends CellContentContainer<Vpn> {

	private static final long serialVersionUID = 1L;

	protected GisContext gmapBuilder;

	public RouterVpnEditContainer(GisContext builder) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
//		setContent(new VpnRouterForm(elementObjectId, PossibleNodeType.Router, queryParameters));
		setContent(new VpnEditComponent(elementObjectId, gmapBuilder, queryParameters));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_VPN);
	}
}