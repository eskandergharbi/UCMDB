package com.nettom.ace.ucmdb.ui.views.container.dot1q;

import com.nettom.ace.ucmdb.domain.model.view.network.InvQinQMplsVlan;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.InvQinQMplsVlanView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.InvCustomVlanManagementPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.QINQ_MPLS_VLAN, layout = InvCustomVlanManagementPage.class)
public class QinqVlanMPLSViewContainer extends ContentContainer<InvQinQMplsVlan> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new InvQinQMplsVlanView(UcmdbServices.getInstance().getInvQinQMplsVlanService()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.QINQ_MPLS_VLAN_SHOW_REPORT);
	}
}