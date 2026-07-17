package com.nettom.ace.ucmdb.ui.views.container.bsc;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.VlanView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.BSC_PAGE_VLAN, layout = BscDetailsView.class)
public class VlanBscContainer extends ContentContainer<InvBsc> {

	private static final long serialVersionUID = -4063857796465381329L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(
				new VlanView(UcmdbServices.getInstance().getInvVlanService(), PossibleNodeType.BSC, elementObjectId));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.VLAN_ON_BSC);
	}
}
