package com.nettom.ace.ucmdb.ui.views.container.dot1q;

import com.nettom.ace.ucmdb.domain.model.view.network.InvQinQP2PIllVlan;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.InvQinQP2PIllVlanView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.InvCustomVlanManagementPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.INV_QINQ_P2P_ILL_VLAN, layout = InvCustomVlanManagementPage.class)
public class QinQVlanP2PILLViewContainer extends ContentContainer<InvQinQP2PIllVlan> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new InvQinQP2PIllVlanView(UcmdbServices.getInstance().getInvQinQP2PIllVlanService()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.QINQ_P2P_OUTER_VLAN_SHOW_REPORT);
	}
}