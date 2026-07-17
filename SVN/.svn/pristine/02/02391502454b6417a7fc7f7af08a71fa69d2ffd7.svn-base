package com.nettom.ace.ucmdb.ui.views.container.misctraffic;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMiscTraffic;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.VlanView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.MISC_TRAFFIC_VLAN, layout = InvMiscTrafficDetailsView.class)
public class VlanMiscTrafficContainer extends ContentContainer<InvMiscTraffic> {

	private static final long serialVersionUID = -9147796097025714955L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new VlanView(UcmdbServices.getInstance().getInvVlanService(), PossibleNodeType.MiscTraffic,
				elementObjectId));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.VLAN_ON_IP_MISC_TRAFFIC);
	}
}
